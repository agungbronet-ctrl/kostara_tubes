
<?php
header('Content-Type: application/json');
require_once 'koneksi.php';

try {
    $stmt = $pdo->query("
        SELECT
            b.id_pembayaran,
            b.id_penghuni,
            p.nama_penghuni,
            b.tanggal_bayar,
            b.bulan_bayar,
            b.jumlah_bayar,
            b.metode_pembayaran,
            b.status_pembayaran
        FROM tbl_pembayaran b
        INNER JOIN tbl_penghuni p
            ON b.id_penghuni = p.id_penghuni
        ORDER BY b.id_pembayaran DESC
    ");

    $rows = $stmt->fetchAll(PDO::FETCH_ASSOC);

    $data = [];

    foreach ($rows as $row) {
        $data[] = [
            "id_pembayaran" => (string)$row['id_pembayaran'],
            "id_penghuni" => (string)$row['id_penghuni'],
            "nama_penghuni" => (string)$row['nama_penghuni'],
            "tanggal_bayar" => (string)($row['tanggal_bayar'] ?? ''),
            "bulan_bayar" => (string)$row['bulan_bayar'],
            "jumlah_bayar" => (string)$row['jumlah_bayar'],
            "metode_pembayaran" => (string)($row['metode_pembayaran'] ?? ''),
            "status_pembayaran" => (string)$row['status_pembayaran']
        ];
    }

    echo json_encode([
        "success" => true,
        "message" => "Data pembayaran berhasil dimuat",
        "data" => $data
    ]);

} catch (PDOException $e) {
    echo json_encode([
        "success" => false,
        "message" => "Gagal memuat data pembayaran: " . $e->getMessage(),
        "data" => []
    ]);
}
?>
