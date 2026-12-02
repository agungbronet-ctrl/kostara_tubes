<?php
header('Content-Type: application/json');
require_once 'koneksi.php';

$id_kamar = $_POST['id_kamar'] ?? '';
$nomor_kamar = $_POST['nomor_kamar'] ?? '';
$tipe_kamar = $_POST['tipe_kamar'] ?? '';
$harga_per_bulan = $_POST['harga_per_bulan'] ?? '';
$fasilitas = $_POST['fasilitas'] ?? '';
$status_kamar = $_POST['status_kamar'] ?? '';

if (empty($id_kamar) || empty($nomor_kamar) || empty($tipe_kamar) || empty($harga_per_bulan) || empty($status_kamar)) {
    echo json_encode(["success" => false, "message" => "Semua field wajib diisi"]);
    exit;
}

try {
    $stmt = $pdo->prepare("UPDATE tbl_kamar SET nomor_kamar = ?, tipe_kamar = ?, harga_per_bulan = ?, fasilitas = ?, status_kamar = ? WHERE id_kamar = ?");
    $stmt->execute([$nomor_kamar, $tipe_kamar, $harga_per_bulan, $fasilitas, $status_kamar, $id_kamar]);
    echo json_encode(["success" => true, "message" => "Data kamar berhasil diubah"]);
} catch (PDOException $e) {
    echo json_encode(["success" => false, "message" => "Gagal mengubah data: " . $e->getMessage()]);
}
?>