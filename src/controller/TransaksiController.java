
package controller;

import Api.KasirChangeeApiClient;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import model.Transaksi;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class TransaksiController {

    private final KasirChangeeApiClient api;

    public TransaksiController() {
        api = new KasirChangeeApiClient();
    }

    // Mengambil daftar transaksi
    public List<Transaksi> ambilTransaksi(
            int halaman,
            int jumlahData
    ) throws IOException {

        return ambilTransaksi(halaman, jumlahData, "", "", "", "");
    }

    // Pencarian transaksi
    public List<Transaksi> ambilTransaksi(
            int halaman,
            int jumlahData,
            String pencarian
    ) throws IOException {

        return ambilTransaksi(
                halaman, jumlahData, pencarian, "", "", ""
        );
    }

    // Pencarian dan filter transaksi
    public List<Transaksi> ambilTransaksi(
            int halaman,
            int jumlahData,
            String pencarian,
            String tanggal,
            String idPembayaran,
            String idPenyajian
    ) throws IOException {

        StringBuilder endpoint = new StringBuilder(
                "/transaksi?page=" + halaman
                        + "&per_page=" + jumlahData
        );

        tambahParameter(endpoint, "search", pencarian);
        tambahParameter(endpoint, "tanggal", tanggal);
        tambahParameter(endpoint, "id_pembayaran", idPembayaran);
        tambahParameter(endpoint, "id_penyajian", idPenyajian);

        JsonObject response = api.get(endpoint.toString());

        List<Transaksi> daftarTransaksi = new ArrayList<>();

        if (!response.get("success").getAsBoolean()) {
            return daftarTransaksi;
        }

        JsonArray data = response
                .getAsJsonObject("data")
                .getAsJsonArray("transaksi");

        for (int i = 0; i < data.size(); i++) {

            JsonObject item = data.get(i).getAsJsonObject();

            Transaksi transaksi = new Transaksi(
                    item.get("id_transaksi").getAsInt(),
                    item.get("tanggal").getAsString(),
                    item.get("waktu").getAsString(),
                    item.get("id_user").getAsInt(),
                    item.get("id_penyajian").getAsInt(),
                    item.get("total_transaksi").getAsDouble(),
                    item.get("total_bayar").getAsDouble(),
                    item.get("id_pembayaran").getAsInt(),
                    item.get("uang").getAsDouble(),
                    item.get("kembalian").getAsDouble()
            );

            daftarTransaksi.add(transaksi);
        }

        return daftarTransaksi;
    }


    // Mengambil detail transaksi berdasarkan ID
    public JsonObject ambilDetailTransaksi(int idTransaksi)
            throws IOException {

        JsonObject response = api.get(
                "/transaksi/" + idTransaksi
        );

        if (!response.get("success").getAsBoolean()) {
            return null;
        }

        return response.getAsJsonObject("data");
    }

    // Menambahkan parameter jika nilainya tidak kosong
    private void tambahParameter(
            StringBuilder endpoint,
            String nama,
            String nilai
    ) {

        if (nilai != null && !nilai.trim().isEmpty()) {

            endpoint.append("&")
                    .append(nama)
                    .append("=")
                    .append(URLEncoder.encode(
                            nilai.trim(),
                            StandardCharsets.UTF_8
                    ));
        }
    }
}
