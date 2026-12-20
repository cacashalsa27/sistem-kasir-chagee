import javax.swing.SwingUtilities;
import view.MainView;

public class App {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MainView aplikasi = new MainView();
            aplikasi.setVisible(true);
        });
    }
}