<?php
header('Content-Type: application/json');
require_once 'koneksi.php';

$id_penghuni = trim($_POST['id_penghuni'] ?? '');

if (empty($id_penghuni)) {
    echo json_encode(["success" => false, "message" => "ID penghuni tidak ditemukan"]);
    exit;
}

try {
    $stmt = $pdo->prepare("DELETE FROM tbl_penghuni WHERE id_penghuni = ?");
    $stmt->execute([$id_penghuni]);
    echo json_encode(["success" => true, "message" => "Data penghuni berhasil dihapus"]);
} catch (PDOException $e) {
    echo json_encode(["success" => false, "message" => "Gagal menghapus data penghuni: " . $e->getMessage()]);
}
?>