
package controller;

import java.util.ArrayList;
import java.util.List;
import model.KeranjangItem;
import model.Produk;

public class KasirController {

    private final List<KeranjangItem> keranjang = new ArrayList<>();

    public void tambahPesanan(Produk produk, String ukuran) {

        for (KeranjangItem item : keranjang) {

            if (item.getProduk().getNamaMenu().equals(produk.getNamaMenu())
                    && item.getUkuran().equals(ukuran)) {

                item.tambahJumlah();
                return;
            }
        }

        keranjang.add(new KeranjangItem(produk, ukuran));
    }

    public void tambahJumlah(int index) {
        if (index >= 0 && index < keranjang.size()) {
            keranjang.get(index).tambahJumlah();
        }
    }

    public void kurangiJumlah(int index) {
        if (index >= 0 && index < keranjang.size()) {
            KeranjangItem item = keranjang.get(index);

            if (item.getJumlah() > 1) {
                item.kurangiJumlah();
            } else {
                keranjang.remove(index);
            }
        }
    }

    public void hapusPesanan(int index) {
        if (index >= 0 && index < keranjang.size()) {
            keranjang.remove(index);
        }
    }

    public List<KeranjangItem> getKeranjang() {
        return new ArrayList<>(keranjang);
    }

    public int getTotal() {

        int total = 0;

        for (KeranjangItem item : keranjang) {
            total += item.getSubtotal();
        }

        return total;
    }

    public void kosongkanKeranjang() {
        keranjang.clear();
    }
}
