package Main;

import Controller.ControllerAlatMusik;
import View.ViewAlatMusik;
import javax.swing.UIManager;

/**
 * Entry point aplikasi Pendataan Alat Musik.
 */
public class Main {

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
        }

        java.awt.EventQueue.invokeLater(() -> {
            ViewAlatMusik view = new ViewAlatMusik();
            new ControllerAlatMusik(view);
            view.tampilkan();
        });
    }
}
