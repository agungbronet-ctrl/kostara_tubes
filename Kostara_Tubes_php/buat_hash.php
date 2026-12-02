
<?php
$password_saya = 'Kostara123';
$password_bcrypt = password_hash($password_saya, PASSWORD_DEFAULT);

echo "Password Asli: " . $password_saya . "<br>";
echo "Hasil Hash Password: <br><br>";
echo $password_bcrypt;
?>
