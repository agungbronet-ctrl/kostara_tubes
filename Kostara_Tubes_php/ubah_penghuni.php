<?php
header('Content-Type: application/json');
require_once 'koneksi.php';

$id_penghuni = trim($_POST['id_penghuni'] ?? '');
$id_kamar = trim($_POST['id_kamar'] ?? '');
$nama_penghuni = trim($_POST['nama_penghuni'] ?? '');
$no_hp = trim($_POST['no_hp'] ?? '');
$email = trim($_POST['email'] ?? '');
$alamat_asal = trim($_POST['alamat_asal'] ?? '');
$tanggal_masuk = trim($_POST['tanggal_masuk'] ?? '');
$status_penghuni = trim($_POST['status_penghuni'] ?? 'Aktif');

if (empty($id_penghuni) || empty($nama_penghuni) || empty($no_hp) || empty($tanggal_masuk) || empty($status_penghuni)) {
    echo json_encode(["success" => false, "message" => "Semua field wajib diisi"]);
    exit;
}

try {
    $id_kamar_valid = null;

    if ($id_kamar !== '') {
        $cek = $pdo->prepare(
            "SELECT id_kamar FROM tbl_kamar
             WHERE CAST(id_kamar AS CHAR) = ? OR nomor_kamar = ?
             LIMIT 1"
        );
        $cek->execute([$id_kamar, $id_kamar]);
        $kamar = $cek->fetch(PDO::FETCH_ASSOC);

        if (!$kamar) {
            echo json_encode(["success" => false, "message" => "Data kamar tidak ditemukan"]);
            exit;
        }
        $id_kamar_valid = $kamar['id_kamar'];
    }

    $stmt = $pdo->prepare(
        "UPDATE tbl_penghuni
         SET id_kamar = ?, nama_penghuni = ?, no_hp = ?, email = ?, alamat_asal = ?, tanggal_masuk = ?, status_penghuni = ?
         WHERE id_penghuni = ?"
    );
    $stmt->execute([
        $id_kamar_valid,
        $nama_penghuni,
        $no_hp,
        $email !== '' ? $email : null,
        $alamat_asal !== '' ? $alamat_asal : null,
        $tanggal_masuk,
        $status_penghuni,
        $id_penghuni
    ]);

    echo json_encode(["success" => true, "message" => "Data penghuni berhasil diubah"]);
} catch (PDOException $e) {
    echo json_encode(["success" => false, "message" => "Gagal mengubah data penghuni: " . $e->getMessage()]);
}
?>