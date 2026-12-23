package view;

public class LoginView extends javax.swing.JFrame {

    public LoginView() {
        initComponents();

        new controller.LoginController(
            this,
            txtUsername,
            txtPassword,
            btnLogin,
            () -> {
                new MainView().setVisible(true);
                dispose();
            }
        );
    }
}