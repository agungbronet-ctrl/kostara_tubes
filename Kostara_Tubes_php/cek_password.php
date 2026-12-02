<?php
require_once 'koneksi.php';

$username = 'adminkostara';
$password = 'Kostara123';

$stmt = $pdo->prepare(
    "SELECT * FROM tbl_admin WHERE username = ?"
);

$stmt->execute([$username]);
$user = $stmt->fetch();

if ($user) {
    if (password_verify($password, $user['password'])) {
        echo "PASSWORD COCOK";
    } else {
        echo "PASSWORD TIDAK COCOK";
    }
} else {
    echo "USERNAME TIDAK DITEMUKAN";
}
?>