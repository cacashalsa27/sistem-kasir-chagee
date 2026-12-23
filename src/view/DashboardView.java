private controller.DashboardController dashboard;

public DashboardView() {
    initComponents();

    dashboard = new controller.DashboardController(
        lblPenjualan,
        lblTransaksi
    );
}

btnLogout.addActionListener(e -> {
    dashboard.logout(() -> {
        this.dispose();
        new LoginView().setVisible(true);
    });
});