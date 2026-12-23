package view;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class LoginView extends JFrame {

    private static final Color NAVY = new Color(19, 63, 134);
    private static final Color BIRU = new Color(31, 95, 192);
    private static final Color LATAR = new Color(240, 243, 250);
    private static final Color TEKS = new Color(17, 27, 43);
    private static final Color ABU = new Color(83, 99, 125);
    private static final Color BIRU_MUDA = new Color(190, 209, 240);

    public LoginView() {
        super("CHAGEE - Login");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1200, 750);
        setMinimumSize(new Dimension(1000, 650));
        setLocationRelativeTo(null);
        setLayout(new GridLayout(1, 2));
        add(panelKiri());
        add(panelKanan());
    }

    private JPanel panelKiri() {
        JPanel logo = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        logo.setOpaque(false);
        JPanel kotak = new Bulat(new Color(230, 238, 250), 14);
        kotak.setPreferredSize(new Dimension(48, 48));
        kotak.setLayout(new BorderLayout());
        JLabel c = label("C", 20, true, NAVY);
        c.setHorizontalAlignment(SwingConstants.CENTER);
        kotak.add(c);
        JPanel nama = new JPanel(new GridLayout(2, 1));
        nama.setOpaque(false);
        nama.setBorder(new EmptyBorder(0, 14, 0, 0));
        nama.add(label("Chagee", 20, true, Color.WHITE));
        nama.add(label("Sistem kasir", 13, false, BIRU_MUDA));
        logo.add(kotak);
        logo.add(nama);

        JPanel tengah = new JPanel(new GridBagLayout());
        tengah.setOpaque(false);
        GridBagConstraints g = kolom();
        g.anchor = GridBagConstraints.WEST;
        tengah.add(label("<html>Satu layar untuk<br>semua pesanan teh.</html>", 40, true, Color.WHITE), g);
        g.insets = new Insets(20, 0, 0, 0);
        tengah.add(label("<html>Catat penjualan, kelola daftar menu dan cek<br>"
                + "riwayat transaksi outlet dari satu tempat.</html>", 16, false, BIRU_MUDA), g);

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(NAVY);
        panel.setBorder(new EmptyBorder(55, 60, 50, 40));
        panel.add(logo, BorderLayout.NORTH);
        panel.add(tengah);
        panel.add(label("Outlet Kemang \u00b7 Shift pagi 07.30 \u2013 15.00", 13, false, BIRU_MUDA),
                BorderLayout.SOUTH);
        return panel;
    }

    private JPanel panelKanan() {
        JTextField txtUsername = new JTextField(28);
        JPasswordField txtPassword = new JPasswordField(28);

        JButton btnLogin = new JButton("Masuk") {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = halus(g);
                g2.setColor(isEnabled() ? BIRU : BIRU_MUDA);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 16, 16);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        btnLogin.setFont(new Font("SansSerif", Font.BOLD, 15));
        btnLogin.setForeground(Color.WHITE);
        btnLogin.setContentAreaFilled(false);
        btnLogin.setBorder(new EmptyBorder(16, 0, 16, 0));
        btnLogin.setFocusPainted(false);
        btnLogin.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        JPanel form = new JPanel(new GridBagLayout());
        form.setOpaque(false);
        GridBagConstraints g = kolom();
        form.add(label("Masuk ke kasir", 30, true, TEKS), g);
        g.insets = new Insets(10, 0, 0, 0);
        form.add(label("Gunakan akun kasir yang diberikan outlet.", 14, false, ABU), g);
        g.insets = new Insets(28, 0, 8, 0);
        form.add(label("Nama pengguna", 13, true, TEKS), g);
        g.insets = new Insets(0, 0, 0, 0);
        form.add(input(txtUsername), g);
        g.insets = new Insets(20, 0, 8, 0);
        form.add(label("Kata sandi", 13, true, TEKS), g);
        g.insets = new Insets(0, 0, 0, 0);
        form.add(input(txtPassword), g);
        g.insets = new Insets(22, 0, 0, 0);
        form.add(btnLogin, g);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(LATAR);
        panel.add(form);
        getRootPane().setDefaultButton(btnLogin);

        new controller.LoginController(this, txtUsername, txtPassword, btnLogin, () -> {
            new MainView().setVisible(true);
            dispose();
        });
        return panel;
    }

    private JPanel input(JTextField field) {
        field.setFont(new Font("SansSerif", Font.PLAIN, 15));
        field.setBorder(null);
        field.setOpaque(false);
        JPanel bungkus = new Bulat(Color.WHITE, 16);
        bungkus.setLayout(new BorderLayout());
        bungkus.setBorder(new EmptyBorder(14, 18, 14, 18));
        bungkus.add(field);
        return bungkus;
    }

    private static GridBagConstraints kolom() {
        GridBagConstraints g = new GridBagConstraints();
        g.gridx = 0;
        g.weightx = 1;
        g.fill = GridBagConstraints.HORIZONTAL;
        return g;
    }

    private static JLabel label(String teks, int ukuran, boolean tebal, Color warna) {
        JLabel l = new JLabel(teks);
        l.setFont(new Font("SansSerif", tebal ? Font.BOLD : Font.PLAIN, ukuran));
        l.setForeground(warna);
        return l;
    }

    private static Graphics2D halus(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        return g2;
    }

    // Panel dengan sudut membulat
    private static class Bulat extends JPanel {
        private final Color warna;
        private final int radius;

        Bulat(Color warna, int radius) {
            this.warna = warna;
            this.radius = radius;
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = halus(g);
            g2.setColor(warna);
            g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, radius, radius);
            g2.setColor(new Color(188, 200, 220));
            g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, radius, radius);
            g2.dispose();
        }
    }
}