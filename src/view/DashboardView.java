package view;

import java.awt.*;
import javax.swing.*;

public class DashboardView extends JPanel {

    private final JLabel lblPenjualan = new JLabel("-");
    private final JLabel lblTransaksi = new JLabel("-");
    private final controller.DashboardController dashboard;

    public DashboardView() {
        super(new BorderLayout(0, 20));
        setBackground(new Color(242, 245, 249));
        setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        JLabel judul = new JLabel("Dashboard");
        judul.setFont(new Font("Arial", Font.BOLD, 28));

        JPanel kartu = new JPanel(new GridLayout(1, 2, 16, 0));
        kartu.setOpaque(false);
        kartu.add(kartu("Total Penjualan Hari Ini", lblPenjualan));
        kartu.add(kartu("Total Transaksi Hari Ini", lblTransaksi));

        JPanel atas = new JPanel(new BorderLayout(0, 20));
        atas.setOpaque(false);
        atas.add(judul, BorderLayout.NORTH);
        atas.add(kartu);
        add(atas, BorderLayout.NORTH);

        dashboard = new controller.DashboardController(lblPenjualan, lblTransaksi);
    }

    private JPanel kartu(String judul, JLabel nilai) {
        nilai.setFont(new Font("Arial", Font.BOLD, 32));
        JPanel panel = new JPanel(new GridLayout(2, 1, 0, 10));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 24, 20, 24));
        panel.add(new JLabel(judul));
        panel.add(nilai);
        return panel;
    }

    public void muat() {
        dashboard.muat();
    }

    public void logout(Runnable setelahLogout) {
        dashboard.logout(setelahLogout);
    }
}