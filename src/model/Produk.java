
package model;

public class Produk {

    private String namaMenu;
    private String kategori;
    private int hargaM;
    private int hargaL;

    public Produk(String namaMenu, String kategori, int hargaM, int hargaL) {
        this.namaMenu = namaMenu;
        this.kategori = kategori;
        this.hargaM = hargaM;
        this.hargaL = hargaL;
    }

    // Constructor lama agar kode sebelumnya tetap kompatibel
    public Produk(String namaMenu, int hargaM, int hargaL) {
        this(namaMenu, "Lainnya", hargaM, hargaL);
    }

    public String getNamaMenu() {
        return namaMenu;
    }

    public String getKategori() {
        return kategori;
    }

    public int getHargaM() {
        return hargaM;
    }

    public int getHargaL() {
        return hargaL;
    }

    public int getHarga(String ukuran) {
        if (ukuran.equalsIgnoreCase("M")) {
            return hargaM;
        }

        return hargaL;
    }
}
