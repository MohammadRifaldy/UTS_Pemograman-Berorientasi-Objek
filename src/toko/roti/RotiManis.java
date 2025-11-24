/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package toko.roti;
public class RotiManis extends ProdukRoti {
    private String rasa; 
    private int isiGram;
    private boolean adaIsian;

    // Constructor berparameter
    public RotiManis(String kode, String nama, double harga, int stok, String rasa, int isiGram, boolean adaIsian) {
        super(kode, nama, harga, stok, "Manis");
        this.rasa = rasa;
        this.isiGram = isiGram;
        this.adaIsian = adaIsian;
    }

    // Getter / Setter
    public String getRasa() { return rasa; }
    public void setRasa(String rasa) { this.rasa = rasa; }

    public int getIsiGram() { return isiGram; }
    public void setIsiGram(int isiGram) { this.isiGram = isiGram; }

    public boolean isAdaIsian() { return adaIsian; }
    public void setAdaIsian(boolean adaIsian) { this.adaIsian = adaIsian; }

    // Method 1: tampilkan detail roti manis
    public void tampilDetail() {
        tampilInfo();
        System.out.println(" -> Rasa: " + rasa + " | Isi: " + isiGram + "gr | Ada Isian: " + (adaIsian ? "Ya" : "Tidak"));
    }

    // Method 2: upgrade isi (menambah isi gram)
    public void tambahIsi(int tambahan) {
        if(tambahan > 0) {
            this.isiGram += tambahan;
        }
    }
}
