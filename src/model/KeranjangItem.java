
package model;

public class KeranjangItem {

    private Produk produk;
    private String ukuran;
    private int harga;
    private int jumlah;

    public KeranjangItem(Produk produk, String ukuran) {
        this.produk = produk;
        this.ukuran = ukuran;
        this.harga = produk.getHarga(ukuran);
        this.jumlah = 1;
    }

    public Produk getProduk() {
        return produk;
    }

    public String getUkuran() {
        return ukuran;
    }

    public int getHarga() {
        return harga;
    }

    public int getJumlah() {
        return jumlah;
    }

    public int getSubtotal() {
        return harga * jumlah;
    }

    public void tambahJumlah() {
        jumlah++;
    }

    public void kurangiJumlah() {
        if (jumlah > 1) {
            jumlah--;
        }
    }

    public String getNamaPesanan() {
        return produk.getNamaMenu() + " (" + ukuran + ")";
    }
}
