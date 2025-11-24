/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package toko.roti;
import java.util.ArrayList;
import java.util.Date;
import java.text.SimpleDateFormat;

public class Penjualan {
    private String idTransaksi;
    private ArrayList<ProdukRoti> daftarProduk;
    private ArrayList<Integer> jumlah; 
    private String tanggal;
    private double totalHarga;

    public Penjualan(String idTransaksi) {
        this.idTransaksi = idTransaksi;
        this.daftarProduk = new ArrayList<>();
        this.jumlah = new ArrayList<>();
        this.tanggal = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
        this.totalHarga = 0.0;
    }

    // Getter
    public String getIdTransaksi() { return idTransaksi; }
    public String getTanggal() { return tanggal; }
    public double getTotalHarga() { return totalHarga; }

    // Method 1: tambah produk composition / membuat objek produk baru 
    public void tambahProduk(ProdukRoti produk, int qty) {
        if(qty <= 0) return;
        ProdukRoti copy = new ProdukRoti(produk.getKode(), produk.getNama(), produk.getHarga(), qty, produk.getKategori());
        this.daftarProduk.add(copy);
        this.jumlah.add(qty);
        this.totalHarga += copy.totalHarga(qty);
    }

    // Method 2: tampilkan ringkasan transaksi
    public void tampilkanTransaksi() {
        System.out.println("=== Transaksi ID: " + idTransaksi + " | Tanggal: " + tanggal + " ===");
        for(int i=0;i<daftarProduk.size();i++) {
            ProdukRoti p = daftarProduk.get(i);
            int q = jumlah.get(i);
            System.out.println((i+1) + ". " + p.getNama() + " (Kode: " + p.getKode() + ") x" + q + " => " + p.totalHarga(q));
        }
        System.out.println("Total Harga: " + totalHarga);
    }

    // Method 3: hitung total item
    public int totalItem() {
        int sum = 0;
        for(Integer q : jumlah) sum += q;
        return sum;
    }

}
