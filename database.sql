CREATE DATABASE IF NOT EXISTS db_administrasi_desa;
USE db_administrasi_desa;

CREATE TABLE IF NOT EXISTS admin (
  id INT AUTO_INCREMENT PRIMARY KEY,
  username VARCHAR(50) NOT NULL UNIQUE,
  password VARCHAR(100) NOT NULL
);
INSERT IGNORE INTO admin(username,password) VALUES ('admin','admin123');

CREATE TABLE IF NOT EXISTS penduduk (
  id INT AUTO_INCREMENT PRIMARY KEY,
  nik VARCHAR(16) NOT NULL UNIQUE,
  nama VARCHAR(100) NOT NULL,
  jenis_kelamin ENUM('Laki-laki','Perempuan') NOT NULL,
  alamat TEXT NOT NULL,
  no_hp VARCHAR(20)
);

CREATE TABLE IF NOT EXISTS surat (
  id INT AUTO_INCREMENT PRIMARY KEY,
  nomor_surat VARCHAR(50) NOT NULL UNIQUE,
  nik_penduduk VARCHAR(16) NOT NULL,
  jenis_surat VARCHAR(100) NOT NULL,
  keperluan TEXT,
  tanggal DATE NOT NULL,
  status VARCHAR(30) NOT NULL DEFAULT 'Selesai',
  CONSTRAINT fk_surat_penduduk FOREIGN KEY (nik_penduduk) REFERENCES penduduk(nik)
);

CREATE TABLE IF NOT EXISTS mutasi_penduduk (
  id INT AUTO_INCREMENT PRIMARY KEY,
  nik VARCHAR(16) NOT NULL,
  jenis_mutasi ENUM('Masuk','Pindah','Lahir','Meninggal') NOT NULL,
  tanggal DATE NOT NULL,
  keterangan TEXT,
  FOREIGN KEY (nik) REFERENCES penduduk(nik)
);
