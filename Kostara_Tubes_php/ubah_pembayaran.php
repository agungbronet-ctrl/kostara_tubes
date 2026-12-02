<?php
header('Content-Type: application/json');
require_once 'koneksi.php';

$id_pembayaran = trim($_POST['id_pembayaran'] ?? '');
$id_penghuni = trim($_POST['id_penghuni'] ?? '');
$tanggal_bayar = trim($_POST['tanggal_bayar'] ?? '');
$bulan_bayar = trim($_POST['bulan_bayar'] ?? '');
$jumlah_bayar = trim($_POST['jumlah_bayar'] ?? '');
$metode_pembayaran = trim($_POST['metode_pembayaran'] ?? '');
$status_pembayaran = trim($_POST['status_pembayaran'] ?? '');

if (empty($id_pembayaran) || empty($id_penghuni) || empty($bulan_bayar) || empty($jumlah_bayar) || empty($status_pembayaran)) {
    echo json_encode(["success" => false, "message" => "Semua field wajib diisi"]);
    exit;
}

try {
    $stmt = $pdo->prepare(
        "UPDATE tbl_pembayaran
         SET id_penghuni = ?, tanggal_bayar = ?, bulan_bayar = ?, jumlah_bayar = ?, metode_pembayaran = ?, status_pembayaran = ?
         WHERE id_pembayaran = ?"
    );
    $stmt->execute([
        $id_penghuni,
        $tanggal_bayar !== '' ? $tanggal_bayar : null,
        $bulan_bayar,
        $jumlah_bayar,
        $metode_pembayaran !== '' ? $metode_pembayaran : null,
        $status_pembayaran,
        $id_pembayaran
    ]);
    echo json_encode(["success" => true, "message" => "Pembayaran berhasil diubah"]);
} catch (PDOException $e) {
    echo json_encode(["success" => false, "message" => "Gagal mengubah pembayaran: " . $e->getMessage()]);
}
?>