package view;

public class DashboardView extends javax.swing.JFrame {

    private controller.DashboardController dashboard;

    public DashboardView() {
        initComponents();

        // Menghubungkan dashboard dengan data penjualan
        dashboard = new controller.DashboardController(
            lblPenjualan,
            lblTransaksi
        );

        // Fungsi tombol Logout
        btnLogout.addActionListener(e -> {
            dashboard.logout(() -> {
                new LoginView().setVisible(true);
                dispose();
            });
        });
    }
}