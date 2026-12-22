
package controller;

import Api.KasirChangeeApiClient;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import model.Produk;

public class ProdukController {

    private final KasirChangeeApiClient api;

    public ProdukController() {
        api = new KasirChangeeApiClient();
    }

    public List<Produk> ambilSemuaProduk() throws IOException {

        JsonObject response = api.get("/produk");
        JsonArray data = response.getAsJsonArray("data");

        Map<Integer, ProdukSementara> daftar = new LinkedHashMap<>();

        for (int i = 0; i < data.size(); i++) {

            JsonObject item = data.get(i).getAsJsonObject();

            int idMenu = item.get("id_menu").getAsInt();
            int idKategori = item.get("id_kategori").getAsInt();
            String nama = item.get("nama_menu").getAsString();
            String kategori = item.get("kategori_menu").getAsString();

            int idCup = item.get("id_cup").getAsInt();
            int harga = item.get("harga").getAsBigDecimal().intValue();

            ProdukSementara produk = daftar.get(idMenu);

            if (produk == null) {
                produk = new ProdukSementara(
                        idMenu, idKategori, nama, kategori
                );
                daftar.put(idMenu, produk);
            }

            if (idCup == 1) {
                produk.hargaM = harga;
            } else if (idCup == 2) {
                produk.hargaL = harga;
            }
        }

        List<Produk> hasil = new ArrayList<>();

        for (ProdukSementara item : daftar.values()) {
            hasil.add(new Produk(
                    item.idMenu,
                    item.idKategori,
                    item.nama,
                    item.kategori,
                    item.hargaM,
                    item.hargaL
            ));
        }

        return hasil;
    }

    public List<JsonObject> ambilKategori() throws IOException {

        JsonObject response = api.get("/produk/kategori");
        JsonArray data = response.getAsJsonArray("data");

        List<JsonObject> hasil = new ArrayList<>();

        for (int i = 0; i < data.size(); i++) {
            hasil.add(data.get(i).getAsJsonObject());
        }

        return hasil;
    }

    // Fungsi tambah menu
    public JsonObject tambahProduk(
            String namaMenu,
            int idKategori,
            int hargaM,
            int hargaL
    ) throws IOException {

        JsonObject body = new JsonObject();

        body.addProperty("nama_menu", namaMenu);
        body.addProperty("id_kategori", idKategori);
        body.addProperty("harga_m", hargaM);
        body.addProperty("harga_l", hargaL);

        return api.post("/produk", body);
    }

    
    // Fungsi edit menu
    public JsonObject editProduk(
            int idMenu,
            String namaMenu,
            int idKategori,
            int hargaM,
            int hargaL
    ) throws IOException {

        JsonObject body = new JsonObject();

        body.addProperty("nama_menu", namaMenu);
        body.addProperty("id_kategori", idKategori);
        body.addProperty("harga_m", hargaM);
        body.addProperty("harga_l", hargaL);

        return api.put("/produk/" + idMenu, body);
    }

    // Fungsi hapus menu
    public JsonObject hapusProduk(int idMenu) throws IOException {
        return api.delete("/produk/" + idMenu);
    }

    // Class sementara untuk menggabungkan harga M dan L
    private static class ProdukSementara {

        int idMenu;
        int idKategori;
        String nama;
        String kategori;
        int hargaM;
        int hargaL;

        ProdukSementara(
                int idMenu,
                int idKategori,
                String nama,
                String kategori
        ) {
            this.idMenu = idMenu;
            this.idKategori = idKategori;
            this.nama = nama;
            this.kategori = kategori;
        }
    }
}
