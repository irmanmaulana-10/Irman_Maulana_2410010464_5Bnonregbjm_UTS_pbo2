package id.desa.app;

import java.sql.*;
import java.util.*;

public class DbCrud {
    public static boolean login(String username, String password) throws SQLException {
        String sql = "SELECT id FROM admin WHERE username=? AND password=?";
        try (Connection c=ConfigDB.getConnection(); PreparedStatement p=c.prepareStatement(sql)) {
            p.setString(1,username); p.setString(2,password);
            try (ResultSet r=p.executeQuery()) { return r.next(); }
        }
    }
    public static int hitung(String tabel) throws SQLException {
        if (!Set.of("penduduk","surat","mutasi_penduduk").contains(tabel)) throw new IllegalArgumentException("Tabel tidak diizinkan");
        try (Connection c=ConfigDB.getConnection(); Statement s=c.createStatement(); ResultSet r=s.executeQuery("SELECT COUNT(*) FROM "+tabel)) { r.next(); return r.getInt(1); }
    }
    public static List<Object[]> getPenduduk(String keyword) throws SQLException {
        List<Object[]> rows=new ArrayList<>(); String sql="SELECT nik,nama,jenis_kelamin,alamat,no_hp FROM penduduk WHERE nik LIKE ? OR nama LIKE ? ORDER BY nama";
        try(Connection c=ConfigDB.getConnection();PreparedStatement p=c.prepareStatement(sql)){p.setString(1,"%"+keyword+"%");p.setString(2,"%"+keyword+"%");try(ResultSet r=p.executeQuery()){while(r.next())rows.add(new Object[]{r.getString(1),r.getString(2),r.getString(3),r.getString(4),r.getString(5)});}}
        return rows;
    }
    public static void simpanPenduduk(String nik,String nama,String jk,String alamat,String hp)throws SQLException{
        try(Connection c=ConfigDB.getConnection();PreparedStatement p=c.prepareStatement("INSERT INTO penduduk(nik,nama,jenis_kelamin,alamat,no_hp) VALUES(?,?,?,?,?)")){p.setString(1,nik);p.setString(2,nama);p.setString(3,jk);p.setString(4,alamat);p.setString(5,hp);p.executeUpdate();}
    }
    public static void ubahPenduduk(String nik,String nama,String jk,String alamat,String hp)throws SQLException{
        try(Connection c=ConfigDB.getConnection();PreparedStatement p=c.prepareStatement("UPDATE penduduk SET nama=?,jenis_kelamin=?,alamat=?,no_hp=? WHERE nik=?")){p.setString(1,nama);p.setString(2,jk);p.setString(3,alamat);p.setString(4,hp);p.setString(5,nik);p.executeUpdate();}
    }
    public static void hapusPenduduk(String nik)throws SQLException{try(Connection c=ConfigDB.getConnection();PreparedStatement p=c.prepareStatement("DELETE FROM penduduk WHERE nik=?")){p.setString(1,nik);p.executeUpdate();}}
    public static List<Object[]> getSurat()throws SQLException{
        List<Object[]> rows=new ArrayList<>();String sql="SELECT s.nomor_surat,p.nama,s.jenis_surat,s.keperluan,s.tanggal,s.status FROM surat s JOIN penduduk p ON p.nik=s.nik_penduduk ORDER BY s.id DESC";
        try(Connection c=ConfigDB.getConnection();Statement st=c.createStatement();ResultSet r=st.executeQuery(sql)){while(r.next())rows.add(new Object[]{r.getString(1),r.getString(2),r.getString(3),r.getString(4),r.getDate(5),r.getString(6)});}return rows;
    }
    public static void simpanSurat(String nomor,String nik,String jenis,String keperluan)throws SQLException{
        try(Connection c=ConfigDB.getConnection();PreparedStatement p=c.prepareStatement("INSERT INTO surat(nomor_surat,nik_penduduk,jenis_surat,keperluan,tanggal,status) VALUES(?,?,?,?,CURDATE(),'Selesai')")){p.setString(1,nomor);p.setString(2,nik);p.setString(3,jenis);p.setString(4,keperluan);p.executeUpdate();}
    }
    public static List<Object[]> getMutasi()throws SQLException{
        List<Object[]> rows=new ArrayList<>();String sql="SELECT m.id,m.nik,p.nama,m.jenis_mutasi,m.tanggal,m.keterangan FROM mutasi_penduduk m JOIN penduduk p ON p.nik=m.nik ORDER BY m.id DESC";
        try(Connection c=ConfigDB.getConnection();Statement s=c.createStatement();ResultSet r=s.executeQuery(sql)){while(r.next())rows.add(new Object[]{r.getInt(1),r.getString(2),r.getString(3),r.getString(4),r.getDate(5),r.getString(6)});}return rows;
    }
    public static void simpanMutasi(String nik,String jenis,String keterangan)throws SQLException{
        try(Connection c=ConfigDB.getConnection();PreparedStatement p=c.prepareStatement("INSERT INTO mutasi_penduduk(nik,jenis_mutasi,tanggal,keterangan) VALUES(?,?,CURDATE(),?)")){p.setString(1,nik);p.setString(2,jenis);p.setString(3,keterangan);p.executeUpdate();}
    }
}
