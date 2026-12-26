package View;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;
import javax.swing.UIManager;
import javax.swing.WindowConstants;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;

/**
 * View (tampilan) aplikasi Pendataan Alat Musik.
 * Hanya berisi komponen GUI; logika bisnis berada di ControllerAlatMusik.
 */
public class ViewAlatMusik extends JFrame {

    // ===== Palet warna =====
    private static final Color BIRU_TUA     = new Color(0x1E3A5F);
    private static final Color BIRU         = new Color(0x2F6FDE);
    private static final Color HIJAU        = new Color(0x2E9E5B);
    private static final Color ORANYE       = new Color(0xE08A00);
    private static final Color MERAH        = new Color(0xD64545);
    private static final Color LATAR        = new Color(0xF4F6FA);
    private static final Color GARIS        = new Color(0xD5DBE5);
    private static final Color BARIS_GANJIL = new Color(0xF0F5FF);

    // ===== Komponen yang diakses Controller =====
    public JTextField txtNama;
    public JComboBox<String> cmbJenis;
    public JComboBox<String> cmbKondisi;
    public JButton btnSimpan;
    public JButton btnUbah;
    public JButton btnHapus;
    public JTable tblAlat;
    public DefaultTableModel tableModel;

    public ViewAlatMusik() {
        inisialisasiKomponen();
        inisialisasiTabel();
        susunTampilan();

        setTitle("Aplikasi Pendataan Alat Musik");
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(640, 520));
        pack();
        setLocationRelativeTo(null); // tampil di tengah layar
    }

    // ---------- 1. Membuat komponen ----------
    private void inisialisasiKomponen() {
        txtNama = buatTextField();

        cmbJenis = buatComboBox(new String[]{
            "Petik", "Gesek", "Tiup", "Pukul", "Keyboard", "Elektrik"
        });
        cmbKondisi = buatComboBox(new String[]{
            "Baik", "Rusak Ringan", "Rusak Berat"
        });

        btnSimpan = buatTombol("Simpan", HIJAU);
        btnUbah   = buatTombol("Ubah", ORANYE);
        btnHapus  = buatTombol("Hapus", MERAH);
    }

    private JTextField buatTextField() {
        JTextField tf = new JTextField();
        tf.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        tf.setPreferredSize(new Dimension(300, 34));
        tf.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(GARIS, 1, true),
                BorderFactory.createEmptyBorder(4, 10, 4, 10)));
        return tf;
    }

    private JComboBox<String> buatComboBox(String[] items) {
        JComboBox<String> cb = new JComboBox<>(items);
        cb.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        cb.setPreferredSize(new Dimension(300, 34));
        cb.setBackground(Color.WHITE);
        return cb;
    }

    private JButton buatTombol(String teks, Color warna) {
        JButton b = new JButton(teks);
        b.setFont(new Font("Segoe UI", Font.BOLD, 13));
        b.setForeground(Color.WHITE);
        b.setBackground(warna);
        b.setOpaque(true);
        b.setBorderPainted(false);
        b.setFocusPainted(false);
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        b.setPreferredSize(new Dimension(110, 36));
        return b;
    }

    // ---------- 2. Tabel ----------
    private void inisialisasiTabel() {
        // Sel tabel tidak bisa diedit langsung; edit melalui form + tombol Ubah
        tableModel = new DefaultTableModel(new Object[]{"Nama Alat", "Jenis", "Kondisi"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tblAlat = new JTable(tableModel);
        tblAlat.setRowHeight(30);
        tblAlat.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tblAlat.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tblAlat.setShowVerticalLines(false);
        tblAlat.setGridColor(GARIS);
        tblAlat.setSelectionBackground(new Color(0xCFE0FF));
        tblAlat.setSelectionForeground(Color.BLACK);
        tblAlat.setFillsViewportHeight(true);

        // Header tabel
        JTableHeader header = tblAlat.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 13));
        header.setBackground(BIRU_TUA);
        header.setForeground(Color.WHITE);
        header.setPreferredSize(new Dimension(0, 34));
        header.setReorderingAllowed(false);
        DefaultTableCellRenderer hr = (DefaultTableCellRenderer) header.getDefaultRenderer();
        hr.setHorizontalAlignment(SwingConstants.LEFT);

        // Baris selang-seling (zebra)
        tblAlat.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object v,
                    boolean sel, boolean foc, int row, int col) {
                Component c = super.getTableCellRendererComponent(t, v, sel, foc, row, col);
                if (!sel) {
                    c.setBackground(row % 2 == 0 ? Color.WHITE : BARIS_GANJIL);
                }
                setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));
                return c;
            }
        });
    }

    // ---------- 3. Menyusun tata letak ----------
    private void susunTampilan() {
        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(LATAR);
        setContentPane(root);

        // Header judul
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(BIRU_TUA);
        header.setBorder(BorderFactory.createEmptyBorder(16, 24, 16, 24));
        JLabel judul = new JLabel("PENDATAAN ALAT MUSIK");
        judul.setFont(new Font("Segoe UI", Font.BOLD, 22));
        judul.setForeground(Color.WHITE);
        JLabel sub = new JLabel("Pengelolaan data alat, jenis, dan kondisi dengan pola MVC");
        sub.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        sub.setForeground(new Color(0xBFD0EA));
        header.add(judul, BorderLayout.NORTH);
        header.add(sub, BorderLayout.SOUTH);
        root.add(header, BorderLayout.NORTH);

        // Bagian tengah: kartu form + tabel
        JPanel isi = new JPanel(new BorderLayout(0, 14));
        isi.setOpaque(false);
        isi.setBorder(BorderFactory.createEmptyBorder(18, 24, 24, 24));

        isi.add(buatPanelForm(), BorderLayout.NORTH);

        JScrollPane sp = new JScrollPane(tblAlat);
        sp.setBorder(BorderFactory.createLineBorder(GARIS));
        sp.getViewport().setBackground(Color.WHITE);
        sp.setPreferredSize(new Dimension(600, 240));
        isi.add(sp, BorderLayout.CENTER);

        root.add(isi, BorderLayout.CENTER);
    }

    private JPanel buatPanelForm() {
        JPanel kartu = new JPanel(new GridBagLayout());
        kartu.setBackground(Color.WHITE);
        kartu.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(GARIS),
                BorderFactory.createEmptyBorder(16, 18, 16, 18)));

        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(5, 5, 5, 5);
        g.anchor = GridBagConstraints.WEST;

        tambahBaris(kartu, g, 0, "Nama Alat", txtNama);
        tambahBaris(kartu, g, 1, "Jenis", cmbJenis);
        tambahBaris(kartu, g, 2, "Kondisi", cmbKondisi);

        // Baris tombol aksi
        JPanel tombol = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        tombol.setOpaque(false);
        tombol.add(btnSimpan);
        tombol.add(btnUbah);
        tombol.add(btnHapus);
        g.gridx = 1;
        g.gridy = 3;
        g.insets = new Insets(14, 5, 0, 5);
        kartu.add(tombol, g);

        return kartu;
    }

    private void tambahBaris(JPanel p, GridBagConstraints g, int baris, String label, JComponent input) {
        JLabel l = new JLabel(label);
        l.setFont(new Font("Segoe UI", Font.BOLD, 13));
        l.setForeground(BIRU_TUA);
        g.gridx = 0;
        g.gridy = baris;
        g.weightx = 0;
        g.fill = GridBagConstraints.NONE;
        p.add(l, g);

        g.gridx = 1;
        g.weightx = 1;
        g.fill = GridBagConstraints.HORIZONTAL;
        p.add(input, g);
    }

    public void tampilkan() {
        setVisible(true);
    }

    // Untuk uji tampilan View secara mandiri
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
        }
        java.awt.EventQueue.invokeLater(() -> new ViewAlatMusik().tampilkan());
    }
}
