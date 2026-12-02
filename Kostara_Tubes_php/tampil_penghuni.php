
<?php
header('Content-Type: application/json');
require_once 'koneksi.php';

try {
    $stmt = $pdo->query("
        SELECT
            p.id_penghuni,
            p.id_kamar,
            k.nomor_kamar,
            p.nama_penghuni,
            p.no_hp,
            p.email,
            p.alamat_asal,
            p.tanggal_masuk,
            p.status_penghuni
        FROM tbl_penghuni p
        LEFT JOIN tbl_kamar k
            ON p.id_kamar = k.id_kamar
        ORDER BY p.id_penghuni DESC
    ");

    $rows = $stmt->fetchAll(PDO::FETCH_ASSOC);

    $data = [];

    foreach ($rows as $row) {
        $data[] = [
            "id_penghuni" => (string)$row['id_penghuni'],
            "id_kamar" => (string)($row['id_kamar'] ?? ''),
            "nomor_kamar" => (string)($row['nomor_kamar'] ?? ''),
            "nama_penghuni" => (string)$row['nama_penghuni'],
            "no_hp" => (string)$row['no_hp'],
            "email" => (string)($row['email'] ?? ''),
            "alamat_asal" => (string)($row['alamat_asal'] ?? ''),
            "tanggal_masuk" => (string)$row['tanggal_masuk'],
            "status_penghuni" => (string)$row['status_penghuni']
        ];
    }

    echo json_encode([
        "success" => true,
        "message" => "Data penghuni berhasil dimuat",
        "data" => $data
    ]);

} catch (PDOException $e) {
    echo json_encode([
        "success" => false,
        "message" => "Gagal memuat data penghuni: " . $e->getMessage(),
        "data" => []
    ]);
}
?>
