<?php
header('Content-Type: application/json');
require_once 'koneksi.php';

$id_kamar = $_POST['id_kamar'] ?? '';

if (empty($id_kamar)) {
    echo json_encode(["success" => false, "message" => "ID Kamar tidak ditemukan"]);
    exit;
}

try {
    $stmt = $pdo->prepare("DELETE FROM tbl_kamar WHERE id_kamar = ?");
    $stmt->execute([$id_kamar]);
    echo json_encode(["success" => true, "message" => "Data kamar berhasil dihapus"]);
} catch (PDOException $e) {
    echo json_encode(["success" => false, "message" => "Gagal menghapus data: " . $e->getMessage()]);
}
?>