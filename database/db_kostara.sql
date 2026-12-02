-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Dec 01, 2026 at 05:04 PM
-- Server version: 10.4.32-MariaDB
-- PHP Version: 8.2.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `db_kostara`
--

-- --------------------------------------------------------

--
-- Table structure for table `tbl_admin`
--

CREATE TABLE `tbl_admin` (
  `id_admin` int(11) NOT NULL,
  `nama` varchar(50) NOT NULL,
  `username` varchar(50) NOT NULL,
  `password` varchar(100) NOT NULL,
  `email` varchar(225) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `tbl_admin`
--

INSERT INTO `tbl_admin` (`id_admin`, `nama`, `username`, `password`, `email`) VALUES
(1, 'Admin Kostara', 'adminkostara', '$2y$10$JjkbhsbTBTScCJs1C1uGr.G/lCikWfB3h6ix4qxzJjkQ5iclUZIji', 'admin@kostara.com'),
(2, 'AgungPratama', 'adminAgung', '$2y$10$.uYjJJN7fV/wXHFqIOOX.exz9wzHQT6T1vBvr.P4qfMPJEkcgE3Qi', 'agung@gmail.com'),
(3, 'ciacia', 'cia234', '$2y$10$PeX0YGAGjh84rhUJ5RT9GOHL/pPQ6KOCCHpQE81qmJIu6HawniyAG', 'cia123@gmail.com'),
(4, 'Odiy', 'odi266', '$2y$10$mRxf/XHlciboPyuZKCUwDeqHwzU/GOHgAERt5TVa8GewpT4ZUg9i.', 'odi234@gmail.com');

-- --------------------------------------------------------

--
-- Table structure for table `tbl_kamar`
--

CREATE TABLE `tbl_kamar` (
  `id_kamar` int(11) NOT NULL,
  `nomor_kamar` varchar(10) NOT NULL,
  `tipe_kamar` varchar(50) NOT NULL,
  `harga_per_bulan` decimal(12,2) NOT NULL,
  `fasilitas` text DEFAULT NULL,
  `status_kamar` enum('Tersedia','Terisi') DEFAULT 'Tersedia'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `tbl_kamar`
--

INSERT INTO `tbl_kamar` (`id_kamar`, `nomor_kamar`, `tipe_kamar`, `harga_per_bulan`, `fasilitas`, `status_kamar`) VALUES
(1, 'A01', 'Standar', 500000.00, 'Kasur, Lemari, Meja', 'Tersedia'),
(2, 'A02', 'Standar', 500000.00, 'Kasur, Lemari, Meja', 'Tersedia'),
(3, 'B01', 'Premium', 800000.00, 'Kasur, Lemari, AC, Kamar Mandi Dalam', 'Tersedia'),
(4, 'B02', 'Premium', 800000.00, 'Kasur, Lemari, AC, Kamar Mandi Dalam', 'Tersedia'),
(5, 'C01', 'VIP', 1000000.00, 'Kasur, Lemari, AC, WiFi, Kamar Mandi Dalam', 'Tersedia'),
(6, 'C02', 'Premium', 900000.00, 'Kasur, Lemari, AC', 'Terisi'),
(8, 'C05', 'Standar', 500000.00, 'Kipas angin', 'Tersedia');

-- --------------------------------------------------------

--
-- Table structure for table `tbl_pembayaran`
--

CREATE TABLE `tbl_pembayaran` (
  `id_pembayaran` int(11) NOT NULL,
  `id_penghuni` int(11) NOT NULL,
  `tanggal_bayar` date DEFAULT NULL,
  `bulan_bayar` varchar(20) NOT NULL,
  `jumlah_bayar` decimal(12,2) NOT NULL,
  `metode_pembayaran` enum('Tunai','Transfer') DEFAULT NULL,
  `status_pembayaran` enum('Lunas','Belum Lunas') DEFAULT 'Belum Lunas'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `tbl_pembayaran`
--

INSERT INTO `tbl_pembayaran` (`id_pembayaran`, `id_penghuni`, `tanggal_bayar`, `bulan_bayar`, `jumlah_bayar`, `metode_pembayaran`, `status_pembayaran`) VALUES
(1, 1, '2022-08-10', 'Agustus', 900000.00, 'Transfer', 'Lunas'),
(2, 2, '2022-08-10', 'Agustus', 500000.00, 'Transfer', 'Belum Lunas');

-- --------------------------------------------------------

--
-- Table structure for table `tbl_penghuni`
--

CREATE TABLE `tbl_penghuni` (
  `id_penghuni` int(11) NOT NULL,
  `id_kamar` int(11) DEFAULT NULL,
  `nama_penghuni` varchar(100) NOT NULL,
  `no_hp` varchar(20) NOT NULL,
  `email` varchar(100) DEFAULT NULL,
  `alamat_asal` text DEFAULT NULL,
  `tanggal_masuk` date NOT NULL,
  `status_penghuni` enum('Aktif','Tidak Aktif') DEFAULT 'Aktif'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `tbl_penghuni`
--

INSERT INTO `tbl_penghuni` (`id_penghuni`, `id_kamar`, `nama_penghuni`, `no_hp`, `email`, `alamat_asal`, `tanggal_masuk`, `status_penghuni`) VALUES
(1, 6, 'oyikk', '081918987542', 'odi123@gmail.com', 'Belitung', '2021-01-10', 'Aktif'),
(2, 8, 'agung', '08123356788', 'agung123@gmail.com', 'Bangka', '2021-10-01', 'Aktif');

--
-- Indexes for dumped tables
--

--
-- Indexes for table `tbl_admin`
--
ALTER TABLE `tbl_admin`
  ADD PRIMARY KEY (`id_admin`);

--
-- Indexes for table `tbl_kamar`
--
ALTER TABLE `tbl_kamar`
  ADD PRIMARY KEY (`id_kamar`),
  ADD UNIQUE KEY `nomor_kamar` (`nomor_kamar`);

--
-- Indexes for table `tbl_pembayaran`
--
ALTER TABLE `tbl_pembayaran`
  ADD PRIMARY KEY (`id_pembayaran`),
  ADD KEY `id_penghuni` (`id_penghuni`);

--
-- Indexes for table `tbl_penghuni`
--
ALTER TABLE `tbl_penghuni`
  ADD PRIMARY KEY (`id_penghuni`),
  ADD KEY `id_kamar` (`id_kamar`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `tbl_admin`
--
ALTER TABLE `tbl_admin`
  MODIFY `id_admin` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=5;

--
-- AUTO_INCREMENT for table `tbl_kamar`
--
ALTER TABLE `tbl_kamar`
  MODIFY `id_kamar` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=11;

--
-- AUTO_INCREMENT for table `tbl_pembayaran`
--
ALTER TABLE `tbl_pembayaran`
  MODIFY `id_pembayaran` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=3;

--
-- AUTO_INCREMENT for table `tbl_penghuni`
--
ALTER TABLE `tbl_penghuni`
  MODIFY `id_penghuni` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=3;

--
-- Constraints for dumped tables
--

--
-- Constraints for table `tbl_pembayaran`
--
ALTER TABLE `tbl_pembayaran`
  ADD CONSTRAINT `tbl_pembayaran_ibfk_1` FOREIGN KEY (`id_penghuni`) REFERENCES `tbl_penghuni` (`id_penghuni`);

--
-- Constraints for table `tbl_penghuni`
--
ALTER TABLE `tbl_penghuni`
  ADD CONSTRAINT `tbl_penghuni_ibfk_1` FOREIGN KEY (`id_kamar`) REFERENCES `tbl_kamar` (`id_kamar`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
