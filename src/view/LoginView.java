package view;

import java.awt.*;
import javax.swing.*;

public class LoginView extends JFrame {

    public LoginView() {
        super("CHAGEE - Login");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(420, 360);
        setLocationRelativeTo(null);

        JTextField txtUsername = new JTextField();
        JPasswordField txtPassword = new JPasswordField();
        JButton btnLogin = new JButton("Masuk");
        btnLogin.setBackground(new Color(38, 105, 190));
        btnLogin.setForeground(Color.WHITE);

        JLabel judul = new JLabel("Masuk ke kasir", SwingConstants.CENTER);
        judul.setFont(new Font("Arial", Font.BOLD, 24));

        JPanel panel = new JPanel(new GridLayout(0, 1, 0, 8));
        panel.setBorder(BorderFactory.createEmptyBorder(30, 45, 35, 45));
        panel.add(judul);
        panel.add(new JLabel("Nama pengguna"));
        panel.add(txtUsername);
        panel.add(new JLabel("Kata sandi"));
        panel.add(txtPassword);
        panel.add(btnLogin);
        add(panel);
        getRootPane().setDefaultButton(btnLogin);

        new controller.LoginController(this, txtUsername, txtPassword, btnLogin, () -> {
            new MainView().setVisible(true);
            dispose();
        });
    }
}