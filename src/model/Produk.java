
package model;

public class Produk {

    private int idMenu;
    private int idKategori;
    private String namaMenu;
    private String kategori;
    private int hargaM;
    private int hargaL;

    // Constructor lama agar KasirView tetap kompatibel
    public Produk(String namaMenu, String kategori, int hargaM, int hargaL) {
        this(0, 0, namaMenu, kategori, hargaM, hargaL);
    }

    public Produk(String namaMenu, int hargaM, int hargaL) {
        this(0, 0, namaMenu, "Lainnya", hargaM, hargaL);
    }

    // Constructor untuk data dari API
    public Produk(
            int idMenu,
            int idKategori,
            String namaMenu,
            String kategori,
            int hargaM,
            int hargaL
    ) {
        this.idMenu = idMenu;
        this.idKategori = idKategori;
        this.namaMenu = namaMenu;
        this.kategori = kategori;
        this.hargaM = hargaM;
        this.hargaL = hargaL;
    }

    public int getIdMenu() {
        return idMenu;
    }

    public int getIdKategori() {
        return idKategori;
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
        if ("L".equalsIgnoreCase(ukuran)) {
            return hargaL;
        }
        return hargaM;
    }
}
