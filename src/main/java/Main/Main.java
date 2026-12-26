package Main;

import Controller.ControllerAlatMusik;
import View.ViewAlatMusik;

/**
 * Entry point aplikasi Pendataan Alat Musik.
 */
public class Main {

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> {
            ViewAlatMusik view = new ViewAlatMusik();
            new ControllerAlatMusik(view);
            view.tampilkan();
        });
    }
}
