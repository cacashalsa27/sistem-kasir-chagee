
package controller;

import Api.AuthApiClient;
import com.google.gson.JsonObject;
import java.text.NumberFormat;
import java.util.Locale;
import javax.swing.*;
import model.Session;

public class DashboardController {

    private final AuthApiClient api = new AuthApiClient();

    private final JLabel lblPenjualan;
    private final JLabel lblTransaksi;

    public DashboardController(
            JLabel lblPenjualan,
            JLabel lblTransaksi
    ) {

        this.lblPenjualan = lblPenjualan;
        this.lblTransaksi = lblTransaksi;

        muat();
    }

    public void muat() {

        new SwingWorker<JsonObject, Void>() {

            @Override
            protected JsonObject doInBackground() throws Exception {
                return api.dashboard();
            }

            @Override
            protected void done() {

                try {

                    JsonObject data = get();

                    NumberFormat format =
                            NumberFormat.getIntegerInstance(
                                    new Locale("id", "ID")
                            );

                    lblPenjualan.setText(
                            "Rp " + format.format(
                                    data.get("totalPenjualan").getAsDouble()
                            )
                    );

                    lblTransaksi.setText(
                            data.get("totalTransaksi").getAsString()
                    );

                } catch (Exception ex) {

                    lblPenjualan.setText("Gagal memuat");
                    lblTransaksi.setText("-");
                }
            }

        }.execute();
    }

    public void logout(Runnable setelahLogout) {

        String token = Session.getToken();

        Session.akhiri();

        new SwingWorker<Void, Void>() {

            @Override
            protected Void doInBackground() throws Exception {
                api.logout(token);
                return null;
            }

        }.execute();

        setelahLogout.run();
    }
}
