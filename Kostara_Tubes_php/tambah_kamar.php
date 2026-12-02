<?php
header('Content-Type: application/json');
require_once 'koneksi.php';

$nomor_kamar = trim($_POST['nomor_kamar'] ?? '');
$tipe_kamar = trim($_POST['tipe_kamar'] ?? '');
$harga_per_bulan = trim($_POST['harga_per_bulan'] ?? '');
$fasilitas = trim($_POST['fasilitas'] ?? '');
$status_kamar = trim($_POST['status_kamar'] ?? 'Tersedia');

if (empty($nomor_kamar) || empty($tipe_kamar) || empty($harga_per_bulan) || empty($status_kamar)) {
    echo json_encode(["success" => false, "message" => "Semua field wajib diisi"]);
    exit;
}

try {
    $stmt = $pdo->prepare(
        "INSERT INTO tbl_kamar (nomor_kamar, tipe_kamar, harga_per_bulan, fasilitas, status_kamar)
         VALUES (?, ?, ?, ?, ?)"
    );
    $stmt->execute([$nomor_kamar, $tipe_kamar, $harga_per_bulan, $fasilitas, $status_kamar]);
    echo json_encode(["success" => true, "message" => "Data kamar berhasil ditambahkan"]);
} catch (PDOException $e) {
    echo json_encode(["success" => false, "message" => "Gagal menambah data: " . $e->getMessage()]);
}
?>