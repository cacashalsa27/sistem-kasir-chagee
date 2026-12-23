
package controller;

import Api.AuthApiClient;
import com.google.gson.JsonObject;
import java.awt.Component;
import javax.swing.*;
import model.Session;

public class LoginController {

    public LoginController(
            Component parent,
            JTextField txtUsername,
            JPasswordField txtPassword,
            JButton btnLogin,
            Runnable setelahLogin
    ) {

        AuthApiClient api = new AuthApiClient();

        btnLogin.addActionListener(e -> {

            String username = txtUsername.getText().trim();
            String password = new String(txtPassword.getPassword());

            if (username.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(
                        parent,
                        "Username dan password wajib diisi."
                );
                return;
            }

            btnLogin.setEnabled(false);

            new SwingWorker<JsonObject, Void>() {

                @Override
                protected JsonObject doInBackground() throws Exception {
                    return api.login(username, password);
                }

                @Override
                protected void done() {

                    btnLogin.setEnabled(true);

                    try {
                        JsonObject data = get();

                        Session.mulai(
                                data.get("token").getAsString(),
                                data.get("namaUser").getAsString()
                        );

                        setelahLogin.run();

                    } catch (Exception ex) {

                        JOptionPane.showMessageDialog(
                                parent,
                                "Login gagal: " + ex.getMessage()
                        );

                        txtPassword.setText("");
                    }
                }

            }.execute();
        });
    }
}
