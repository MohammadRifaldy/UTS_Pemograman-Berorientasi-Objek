/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package toko.roti;
public class ProdukRoti {
    private String kode; 
    private String nama;
    private double harga;
    private int stok;
    private String kategori; 

    // Constructor berparameter
    public ProdukRoti(String kode, String nama, double harga, int stok, String kategori) {
        this.kode = kode;
        this.nama = nama;
        this.harga = harga;
        this.stok = stok;
        this.kategori = kategori;
    }

    // Getter dan Setter
    public String getKode() { return kode; }
    public void setKode(String kode) { this.kode = kode; }

    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }

    public double getHarga() { return harga; }
    public void setHarga(double harga) { this.harga = harga; }

    public int getStok() { return stok; }
    public void setStok(int stok) { this.stok = stok; }

    public String getKategori() { return kategori; }
    public void setKategori(String kategori) { this.kategori = kategori; }

    // Method 1: tampilkan info singkat produk
    public void tampilInfo() {
        System.out.println("Kode: " + kode + " | Nama: " + nama + " | Harga: " + harga + " | Stok: " + stok + " | Kategori: " + kategori);
    }

    // Method 2: update stok tambah/kurang
    public void updateStok(int delta) {
        this.stok += delta;
        if(this.stok < 0) this.stok = 0;
    }

    // Method 3: hitung total harga untuk jumlah tertentu
    public double totalHarga(int qty) {
        return this.harga * qty;
    }
}

