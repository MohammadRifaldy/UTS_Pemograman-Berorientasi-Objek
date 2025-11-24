/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package toko.roti;
public class RotiTawar extends ProdukRoti {
    private String jenisTepung;
    private int beratGram;
    private boolean tanpaGula;

    // Constructor berparameter
    public RotiTawar(String kode, String nama, double harga, int stok, String jenisTepung, int beratGram, boolean tanpaGula) {
        super(kode, nama, harga, stok, "Tawar");
        this.jenisTepung = jenisTepung;
        this.beratGram = beratGram;
        this.tanpaGula = tanpaGula;
    }

    // Getter / Setter
    public String getJenisTepung() { return jenisTepung; }
    public void setJenisTepung(String jenisTepung) { this.jenisTepung = jenisTepung; }

    public int getBeratGram() { return beratGram; }
    public void setBeratGram(int beratGram) { this.beratGram = beratGram; }

    public boolean isTanpaGula() { return tanpaGula; }
    public void setTanpaGula(boolean tanpaGula) { this.tanpaGula = tanpaGula; }

    // Method 1: tampilkan detail roti tawar
    public void tampilDetail() {
        tampilInfo();
        System.out.println(" -> Jenis Tepung: " + jenisTepung + " | Berat: " + beratGram + "gr | Tanpa Gula: " + (tanpaGula ? "Ya" : "Tidak"));
    }

    // Method 2: estimate rasa/ketahanan (misal: hari sebelum basi)
    public int estimasiKetahananHari() {
        return 2 + (tanpaGula ? 0 : 1); // contoh sederhana
    }
}
