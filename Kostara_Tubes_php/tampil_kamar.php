<?php
header('Content-Type: application/json');
require_once 'koneksi.php';

try {
    $stmt = $pdo->query(
        "SELECT id_kamar, nomor_kamar, tipe_kamar, harga_per_bulan, fasilitas, status_kamar
         FROM tbl_kamar
         ORDER BY id_kamar DESC"
    );
    $rows = $stmt->fetchAll(PDO::FETCH_ASSOC);
    $data = [];

    foreach ($rows as $row) {
        $data[] = [
            "id_kamar" => (string)$row['id_kamar'],
            "nomor_kamar" => (string)$row['nomor_kamar'],
            "tipe_kamar" => (string)$row['tipe_kamar'],
            "harga_per_bulan" => (string)$row['harga_per_bulan'],
            "fasilitas" => (string)($row['fasilitas'] ?? ''),
            "status_kamar" => (string)$row['status_kamar']
        ];
    }

    echo json_encode([
        "success" => true,
        "message" => "Data kamar berhasil dimuat",
        "data" => $data
    ]);
} catch (PDOException $e) {
    echo json_encode([
        "success" => false,
        "message" => "Gagal mengambil data: " . $e->getMessage(),
        "data" => []
    ]);
}
?>