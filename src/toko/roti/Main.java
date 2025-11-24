/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package toko.roti;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.UUID;

public class Main {
    
    private static ArrayList<ProdukRoti> katalog = new ArrayList<>();
    private static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
   
        katalog.add(new RotiTawar("RT001","Roti Tawar Original",12000,10,"Tepung Terigu",400,false));
        katalog.add(new RotiManis("RM001","Roti Coklat Isi",15000,8,"Coklat",80,true));

        boolean running = true;
        while(running) {
            tampilMenu();
            System.out.print("Pilih menu: ");
            int pilihan = Integer.parseInt(input.nextLine());
            switch(pilihan) {
                case 1:
                    tambahDataRoti();
                    break;
                case 2:
                    lihatSemuaRoti();
                    break;
                case 3:
                    cariRoti();
                    break;
                case 4:
                    ubahRoti();
                    break;
                case 5:
                    cekStatusStok();
                    break;
                case 6:
                    buatTransaksi();
                    break;
                case 7:
                    System.out.println("Keluar. Terima kasih!");
                    running = false;
                    break;
                default:
                    System.out.println("Pilihan tidak valid.");
            }
        }
    }

    private static void tampilMenu() {
        System.out.println("=== APLIKASI PRODUKSI TOKO ROTI ===");
        System.out.println("1. Input Data Roti");
        System.out.println("2. Lihat Semua Roti");
        System.out.println("3. Cari Roti Berdasarkan Nama");
        System.out.println("4. Edit Data Roti");
        System.out.println("5. Cek Status / Stok");
        System.out.println("6. Buat Transaksi Penjualan");
        System.out.println("7. Keluar");
    }

    private static void tambahDataRoti() {
        System.out.print("Masukkan kode produk: ");
        String kode = input.nextLine();
        System.out.print("Masukkan nama: ");
        String nama = input.nextLine();
        System.out.print("Masukkan harga: ");
        double harga = Double.parseDouble(input.nextLine());
        System.out.print("Masukkan stok: ");
        int stok = Integer.parseInt(input.nextLine());
        System.out.print("Kategori (Tawar/Manis): ");
        String kategori = input.nextLine().trim();

        if(kategori.equalsIgnoreCase("Tawar")) {
            System.out.print("Jenis tepung: ");
            String jenis = input.nextLine();
            System.out.print("Berat (gram): ");
            int berat = Integer.parseInt(input.nextLine());
            System.out.print("Tanpa gula? (true/false): ");
            boolean tg = Boolean.parseBoolean(input.nextLine());
            katalog.add(new RotiTawar(kode,nama,harga,stok,jenis,berat,tg));
        } else {
            System.out.print("Rasa: ");
            String rasa = input.nextLine();
            System.out.print("Isi (gram): ");
            int isi = Integer.parseInt(input.nextLine());
            System.out.print("Ada isian? (true/false): ");
            boolean ada = Boolean.parseBoolean(input.nextLine());
            katalog.add(new RotiManis(kode,nama,harga,stok,rasa,isi,ada));
        }
        System.out.println("Produk berhasil ditambahkan.");
    }

    private static void lihatSemuaRoti() {
        System.out.println("--- Daftar Produk Roti ---");
        for(ProdukRoti p : katalog) {
            p.tampilInfo();
        }
    }

    private static void cariRoti() {
        System.out.print("Masukkan nama yang dicari: ");
        String key = input.nextLine().toLowerCase();
        boolean found = false;
        for(ProdukRoti p : katalog) {
            if(p.getNama().toLowerCase().contains(key)) {
                p.tampilInfo();
                found = true;
            }
        }
        if(!found) System.out.println("Tidak ada produk dengan nama tersebut.");
    }

    private static void ubahRoti() {
        System.out.print("Masukkan kode produk yang ingin diubah: ");
        String kode = input.nextLine();
        ProdukRoti target = null;
        for(ProdukRoti p : katalog) {
            if(p.getKode().equalsIgnoreCase(kode)) {
                target = p; break;
            }
        }
        if(target == null) {
            System.out.println("Produk tidak ditemukan.");
            return;
        }
        System.out.print("Nama baru (enter untuk tidak merubah): ");
        String nama = input.nextLine();
        if(!nama.isEmpty()) target.setNama(nama);
        System.out.print("Harga baru (enter untuk tidak merubah): ");
        String hargaStr = input.nextLine();
        if(!hargaStr.isEmpty()) target.setHarga(Double.parseDouble(hargaStr));
        System.out.print("Stok baru (enter untuk tidak merubah): ");
        String stokStr = input.nextLine();
        if(!stokStr.isEmpty()) target.setStok(Integer.parseInt(stokStr));
        System.out.println("Data produk berhasil diperbarui.");
    }

    private static void cekStatusStok() {
        System.out.println("--- Status Stok ---");
        for(ProdukRoti p : katalog) {
            String status = p.getStok() > 0 ? "Tersedia" : "Habis";
            System.out.println(p.getKode() + " | " + p.getNama() + " -> " + status + " (Stok: " + p.getStok() + ")");
        }
    }

    private static void buatTransaksi() {
        System.out.print("Masukkan jumlah item berbeda pada transaksi: ");
        int jenis = Integer.parseInt(input.nextLine());
        Penjualan penjualan = new Penjualan(UUID.randomUUID().toString().substring(0,8));
        for(int i=0;i<jenis;i++) {
            System.out.print("Masukkan kode produk: ");
            String kode = input.nextLine();
            ProdukRoti found = null;
            for(ProdukRoti p : katalog) {
                if(p.getKode().equalsIgnoreCase(kode)) { found = p; break; }
            }
            if(found == null) {
                System.out.println("Produk tidak ditemukan, lewati item ini.");
                continue;
            }
            System.out.print("Jumlah: ");
            int qty = Integer.parseInt(input.nextLine());
            if(qty > found.getStok()) {
                System.out.println("Stok tidak cukup. Stok tersisa: " + found.getStok());
                continue;
            }
            
            found.updateStok(-qty);
            penjualan.tambahProduk(found, qty);
        }
        penjualan.tampilkanTransaksi();
        System.out.println("Transaksi selesai. Terima kasih.");
    }
}
