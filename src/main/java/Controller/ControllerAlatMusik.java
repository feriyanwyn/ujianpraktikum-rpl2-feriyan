package Controller;

import Model.AlatMusik;
import View.ViewAlatMusik;
import java.util.Collections;
import java.util.List;
import javax.swing.JOptionPane;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import service.AlatMusikService;

/**
 * Controller MVC untuk menghubungkan ViewAlatMusik dengan AlatMusikService (Spring).
 */
public class ControllerAlatMusik {

    private final ViewAlatMusik view;
    private AlatMusikService service;
    private List<AlatMusik> daftarAlat = Collections.emptyList();
    private int selectedId = -1;

    public ControllerAlatMusik(ViewAlatMusik view) {
        this.view = view;

        try {
            // Inisialisasi Spring IoC Container dari applicationContext.xml
            ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");
            // Mengambil bean proxy Spring AOP dengan ID "alatMusikService"
            this.service = (AlatMusikService) context.getBean("alatMusikService");

            initController();
            muatData();
        } catch (Throwable ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(view,
                    "Gagal menginisialisasi koneksi database/Spring:\n" + ex.getMessage(),
                    "Kesalahan Koneksi",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void initController() {
        view.btnSimpan.addActionListener(e -> simpanAlat());
        view.btnUbah.addActionListener(e -> ubahAlat());
        view.btnHapus.addActionListener(e -> hapusAlat());
        view.btnReset.addActionListener(e -> bersihkanForm());

        // Mengisi form otomatis saat baris tabel dipilih
        view.tblAlat.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int selectedRow = view.tblAlat.getSelectedRow();
                if (selectedRow != -1 && selectedRow < daftarAlat.size()) {
                    AlatMusik alat = daftarAlat.get(selectedRow);
                    selectedId = alat.getIdAlat();

                    view.txtNama.setText(alat.getNamaAlat());
                    view.cmbJenis.setSelectedItem(alat.getJenisAlat());
                    view.cmbKondisi.setSelectedItem(alat.getKondisi());
                }
            }
        });
    }

    private void muatData() {
        try {
            daftarAlat = service.getAll();
            tampilkanData();
        } catch (Throwable ex) {
            JOptionPane.showMessageDialog(view,
                    "Gagal memuat data dari database:\n" + ex.getMessage(),
                    "Kesalahan Database",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void simpanAlat() {
        String nama = view.txtNama.getText().trim();
        Object jenisObj = view.cmbJenis.getSelectedItem();
        Object kondisiObj = view.cmbKondisi.getSelectedItem();

        if (nama.isEmpty() || jenisObj == null || kondisiObj == null) {
            JOptionPane.showMessageDialog(view, "Semua data harus diisi!");
            return;
        }

        try {
            AlatMusik alat = new AlatMusik(nama, jenisObj.toString(), kondisiObj.toString());
            service.simpan(alat);

            muatData();
            bersihkanForm();
            JOptionPane.showMessageDialog(view, "Data berhasil disimpan via Spring Service!");
        } catch (Throwable ex) {
            JOptionPane.showMessageDialog(view,
                    "Gagal menyimpan data:\n" + ex.getMessage(),
                    "Kesalahan Database",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void ubahAlat() {
        if (selectedId == -1) {
            JOptionPane.showMessageDialog(view, "Pilih baris pada tabel terlebih dahulu yang ingin diubah!");
            return;
        }

        String nama = view.txtNama.getText().trim();
        Object jenisObj = view.cmbJenis.getSelectedItem();
        Object kondisiObj = view.cmbKondisi.getSelectedItem();

        if (nama.isEmpty() || jenisObj == null || kondisiObj == null) {
            JOptionPane.showMessageDialog(view, "Semua data harus diisi!");
            return;
        }

        try {
            AlatMusik alat = new AlatMusik(nama, jenisObj.toString(), kondisiObj.toString());
            alat.setIdAlat(selectedId);

            service.update(alat);

            muatData();
            bersihkanForm();
            JOptionPane.showMessageDialog(view, "Data berhasil diperbarui via Spring Service!");
        } catch (Throwable ex) {
            JOptionPane.showMessageDialog(view,
                    "Gagal memperbarui data:\n" + ex.getMessage(),
                    "Kesalahan Database",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void hapusAlat() {
        int selectedRow = view.tblAlat.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(view, "Pilih data di tabel yang ingin dihapus!");
            return;
        }

        AlatMusik alatDipilih = daftarAlat.get(selectedRow);
        int konfirmasi = JOptionPane.showConfirmDialog(
                view,
                "Yakin ingin menghapus \"" + alatDipilih.getNamaAlat() + "\"?",
                "Konfirmasi Hapus",
                JOptionPane.YES_NO_OPTION);

        if (konfirmasi != JOptionPane.YES_OPTION) {
            return;
        }

        try {
            service.hapus(alatDipilih.getIdAlat());

            muatData();
            bersihkanForm();
            JOptionPane.showMessageDialog(view, "Data berhasil dihapus via Spring Service!");
        } catch (Throwable ex) {
            JOptionPane.showMessageDialog(view,
                    "Gagal menghapus data:\n" + ex.getMessage(),
                    "Kesalahan Database",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void tampilkanData() {
        view.tableModel.setRowCount(0);
        for (AlatMusik alat : daftarAlat) {
            view.tableModel.addRow(new Object[]{
                alat.getNamaAlat(),
                alat.getJenisAlat(),
                alat.getKondisi()
            });
        }
    }

    private void bersihkanForm() {
        selectedId = -1;
        view.txtNama.setText("");
        if (view.cmbJenis.getItemCount() > 0) {
            view.cmbJenis.setSelectedIndex(0);
        }
        if (view.cmbKondisi.getItemCount() > 0) {
            view.cmbKondisi.setSelectedIndex(0);
        }
        view.tblAlat.clearSelection();
    }
}
