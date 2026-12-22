package view;

import javax.swing.*;
import java.awt.*;

public class MainView extends JFrame {

    private CardLayout cardLayout;
    private JPanel contentPanel;

    private JButton tombolAktif;

    private final Color warnaSidebar = new Color(25, 45, 75);
    private final Color warnaAktif = new Color(38, 105, 190);

    public MainView() {

        setTitle("CHAGEE - Sistem Kasir");
        setSize(1200, 750);
        setMinimumSize(new Dimension(1000, 650));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout());

        buatSidebar();
        buatKonten();
    }

    private void buatSidebar() {

        JPanel sidebar = new JPanel();
        sidebar.setPreferredSize(new Dimension(230, 0));
        sidebar.setBackground(warnaSidebar);
        sidebar.setLayout(new BorderLayout());

        JLabel logo = new JLabel("CHAGEE POS");
        logo.setFont(new Font("Arial", Font.BOLD, 23));
        logo.setForeground(Color.WHITE);
        logo.setBorder(BorderFactory.createEmptyBorder(
                35, 20, 30, 10
        ));

        JPanel menu = new JPanel();
        menu.setLayout(new BoxLayout(menu, BoxLayout.Y_AXIS));
        menu.setBackground(warnaSidebar);
        menu.setBorder(BorderFactory.createEmptyBorder(
                5, 10, 10, 10
        ));

        tambahMenu(menu, "Dashboard", "Dashboard");
        tambahMenu(menu, "Penjualan", "Penjualan");
        tambahMenu(menu, "Management Menu", "Management");
        tambahMenu(menu, "Riwayat Transaksi", "Riwayat");

        JButton logout = buatTombol("Logout");

        logout.addActionListener(e -> {

            int pilihan = JOptionPane.showConfirmDialog(
                    this,
                    "Apakah kamu yakin ingin keluar?",
                    "Konfirmasi Logout",
                    JOptionPane.YES_NO_OPTION
            );

            if (pilihan == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        });

        JPanel bagianBawah = new JPanel(new BorderLayout());
        bagianBawah.setBackground(warnaSidebar);
        bagianBawah.setBorder(BorderFactory.createEmptyBorder(
                10, 10, 20, 10
        ));

        bagianBawah.add(logout, BorderLayout.NORTH);

        sidebar.add(logo, BorderLayout.NORTH);
        sidebar.add(menu, BorderLayout.CENTER);
        sidebar.add(bagianBawah, BorderLayout.SOUTH);

        add(sidebar, BorderLayout.WEST);
    }

    private void tambahMenu(
            JPanel panel,
            String teks,
            String halaman
    ) {

        JButton tombol = buatTombol(teks);

        tombol.addActionListener(e -> {

            cardLayout.show(contentPanel, halaman);

            if (tombolAktif != null) {
                tombolAktif.setBackground(warnaSidebar);
            }

            tombolAktif = tombol;
            tombolAktif.setBackground(warnaAktif);
        });

        panel.add(tombol);

        if (halaman.equals("Dashboard")) {
            tombolAktif = tombol;
            tombol.setBackground(warnaAktif);
        }
    }

    private JButton buatTombol(String teks) {

        JButton tombol = new JButton(teks);

        tombol.setFont(new Font("Arial", Font.PLAIN, 14));
        tombol.setForeground(Color.WHITE);
        tombol.setBackground(warnaSidebar);

        tombol.setHorizontalAlignment(SwingConstants.LEFT);

        tombol.setBorder(BorderFactory.createEmptyBorder(
                9, 15, 9, 10
        ));

        tombol.setMaximumSize(new Dimension(
                Integer.MAX_VALUE, 42
        ));

        tombol.setPreferredSize(new Dimension(200, 42));

        tombol.setFocusPainted(false);
        tombol.setBorderPainted(false);
        tombol.setAlignmentX(Component.LEFT_ALIGNMENT);

        return tombol;
    }

    private void buatKonten() {

        cardLayout = new CardLayout();
        contentPanel = new JPanel(cardLayout);

        contentPanel.add(
                halamanPlaceholder("Dashboard"),
                "Dashboard"
        );

        contentPanel.add(
                new KasirView(),
                "Penjualan"
        );

        contentPanel.add(
                new ProdukView(),
                "Management"
        );

        contentPanel.add(
                new TransaksiView(),
                "Riwayat"
        );

        add(contentPanel, BorderLayout.CENTER);

        cardLayout.show(contentPanel, "Dashboard");
    }

    private JPanel halamanPlaceholder(String judul) {

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(242, 245, 249));

        JLabel label = new JLabel(judul, SwingConstants.CENTER);
        label.setFont(new Font("Arial", Font.BOLD, 28));

        panel.add(label, BorderLayout.CENTER);

        return panel;
    }
}
