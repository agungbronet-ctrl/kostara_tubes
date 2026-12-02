<?php
header('Content-Type: application/json');
require_once 'koneksi.php';

$id_pembayaran = trim($_POST['id_pembayaran'] ?? '');

if (empty($id_pembayaran)) {
    echo json_encode(["success" => false, "message" => "ID pembayaran tidak ditemukan"]);
    exit;
}

try {
    $stmt = $pdo->prepare("DELETE FROM tbl_pembayaran WHERE id_pembayaran = ?");
    $stmt->execute([$id_pembayaran]);
    echo json_encode(["success" => true, "message" => "Pembayaran berhasil dihapus"]);
} catch (PDOException $e) {
    echo json_encode(["success" => false, "message" => "Gagal menghapus pembayaran: " . $e->getMessage()]);
}
?>