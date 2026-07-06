package com.mycompany.toko;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

public class Barang {
    private String kodeBarang;
    private String namaBarang;
    private int harga;
    private int stok;
    
    private final Koneksi kon = new Koneksi();
    private final Connection connection = kon.getKoneksi();

    // Getter dan Setter
    public String getKodeBarang() { return kodeBarang; }
    public void setKodeBarang(String kodeBarang) { this.kodeBarang = kodeBarang; }

    public String getNamaBarang() { return namaBarang; }
    public void setNamaBarang(String namaBarang) { this.namaBarang = namaBarang; }

    public int getHarga() { return harga; }
    public void setHarga(int harga) { this.harga = harga; }

    public int getStok() { return stok; }
    public void setStok(int stok) { this.stok = stok; }

    // Method Simpan Data
    public boolean simpan() {
        String sql = "INSERT INTO barang (kode_barang, nama_barang, harga, stok) VALUES (?, ?, ?, ?)";
        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setString(1, kodeBarang);
            ps.setString(2, namaBarang);
            ps.setInt(3, harga);
            ps.setInt(4, stok);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.err.println("Error Simpan: " + e.getMessage());
            return false;
        }
    }

    // Method Tampil Data (ArrayList)
    public ArrayList<Barang> tampil() {
        ArrayList<Barang> list = new ArrayList<>();
        String sql = "SELECT * FROM barang";
        try {
            Statement st = connection.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                Barang b = new Barang();
                b.setKodeBarang(rs.getString("kode_barang"));
                b.setNamaBarang(rs.getString("nama_barang"));
                b.setHarga(rs.getInt("harga"));
                b.setStok(rs.getInt("stok"));
                list.add(b);
            }
        } catch (SQLException e) {
            System.err.println("Error Tampil: " + e.getMessage());
        }
        return list;
    }

    boolean hapus(String kode) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    public ArrayList<Barang> cariKode(String kodeCari) {

    ArrayList<Barang> list = new ArrayList<>();

    String sql = "SELECT * FROM barang WHERE kode_barang LIKE ?";

    try {

        PreparedStatement ps = connection.prepareStatement(sql);

        ps.setString(1, "%" + kodeCari + "%");

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {

            Barang b = new Barang();

            b.setKodeBarang(rs.getString("kode_barang"));
            b.setNamaBarang(rs.getString("nama_barang"));
            b.setHarga(rs.getInt("harga"));
            b.setStok(rs.getInt("stok"));

            list.add(b);

        }

    } catch (SQLException e) {

        System.err.println(e.getMessage());

    }

    return list;

}
}