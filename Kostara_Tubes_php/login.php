<?php
header('Content-Type: application/json');

require_once 'koneksi.php';

$username = trim($_POST['username'] ?? '');
$password = $_POST['password'] ?? '';

if (empty($username) || empty($password)) {
    echo json_encode([
        "success" => false,
        "message" => "Username dan Password tidak boleh kosong"
    ]);
    exit;
}

try {
    $stmt = $pdo->prepare(
        "SELECT * FROM tbl_admin WHERE username = ?"
    );

    $stmt->execute([$username]);
    $admin = $stmt->fetch();

    // Memeriksa username dan password
    if (!$admin) {
        echo json_encode([
            "success" => false,
            "message" => "USERNAME TIDAK DITEMUKAN"
        ]);

    } elseif (!password_verify($password, $admin['password'])) {
        echo json_encode([
            "success" => false,
            "message" => "PASSWORD TIDAK COCOK"
        ]);

    } else {
        echo json_encode([
            "success" => true,
            "message" => "Login Berhasil",
            "data" => [
                "id_admin" => $admin['id_admin'],
                "nama" => $admin['nama'],
                "username" => $admin['username'],
                "email" => $admin['email']
            ]
        ]);
    }

} catch (PDOException $e) {
    echo json_encode([
        "success" => false,
        "message" => "Terjadi kesalahan pada server"
    ]);
}
?>