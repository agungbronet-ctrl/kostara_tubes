<?php
header('Content-Type: application/json');

require_once 'koneksi.php';
$nama = trim($_POST['nama'] ?? '');
$username = trim($_POST['username'] ?? '');
$email = trim($_POST['email'] ?? '');
$password = $_POST['password'] ?? '';
if (
    empty($nama) ||
    empty($username) ||
    empty($email) ||
    empty($password)
) {
    echo json_encode([
        "success" => false,
        "message" => "Semua data wajib diisi"
    ]);
    exit;
}

if (!filter_var($email, FILTER_VALIDATE_EMAIL)) {
    echo json_encode([
        "success" => false,
        "message" => "Format email tidak valid"
    ]);
    exit;
}
if (strlen($password) < 8) {
    echo json_encode([
        "success" => false,
        "message" => "Password minimal 8 karakter"
    ]);
    exit;
}

try {
    $cek = $pdo->prepare(
        "SELECT id_admin FROM tbl_admin
         WHERE username = ? OR email = ?"
    );

    $cek->execute([$username, $email]);

    if ($cek->fetch()) {
        echo json_encode([
            "success" => false,
            "message" => "Username atau email sudah digunakan"
        ]);
        exit;
    }

    $password_hash = password_hash($password, PASSWORD_DEFAULT);
    $stmt = $pdo->prepare(
        "INSERT INTO tbl_admin
         (nama, username, email, password)
         VALUES (?, ?, ?, ?)"
    );

    $stmt->execute([
        $nama,
        $username,
        $email,
        $password_hash
    ]);

    echo json_encode([
        "success" => true,
        "message" => "Registrasi berhasil"
    ]);

} catch (PDOException $e) {
    echo json_encode([
        "success" => false,
        "message" => "Registrasi gagal karena kesalahan server"
    ]);
}
?>