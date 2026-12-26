package View;

import java.awt.BasicStroke;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;
import java.awt.geom.Path2D;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListCellRenderer;
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;
import javax.swing.UIManager;
import javax.swing.WindowConstants;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.plaf.basic.BasicComboBoxUI;
import javax.swing.plaf.basic.BasicComboPopup;
import javax.swing.plaf.basic.ComboPopup;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;

/**
 * View (tampilan) aplikasi Pendataan Alat Musik.
 * Hanya berisi komponen GUI; logika bisnis berada di ControllerAlatMusik.
 */
public class ViewAlatMusik extends JFrame {

    // ===== Palet warna modern =====
    private static final Color HEADER_DARK        = new Color(0x162D4C);
    private static final Color HEADER_ACCENT      = new Color(0x234B7E);
    private static final Color TEKS_UTAMA         = new Color(0x1E293B);
    private static final Color TEKS_SEKUNDER      = new Color(0x64748B);
    private static final Color PLACEHOLDER_IDLE   = new Color(0x7C8BA1);
    private static final Color PLACEHOLDER_FOKUS  = new Color(0x94A3B8);

    private static final Color LATAR              = new Color(0xF1F5F9);
    private static final Color KARTU              = Color.WHITE;
    private static final Color GARIS_KARTU        = new Color(0xDCE3EC);
    private static final Color GARIS_INPUT        = new Color(0xB8C4D4);
    private static final Color GARIS_HOVER        = new Color(0x7C8FA6);
    private static final Color FOKUS_BIRU         = new Color(0x2563EB);
    private static final Color FOKUS_RING         = new Color(0xDBEAFE);

    private static final Color HIJAU              = new Color(0x16A34A);
    private static final Color HIJAU_HOVER        = new Color(0x15803D);
    private static final Color ORANYE             = new Color(0xD97706);
    private static final Color ORANYE_HOVER       = new Color(0xB45309);
    private static final Color MERAH              = new Color(0xDC2626);
    private static final Color MERAH_HOVER        = new Color(0xB91C1C);
    private static final Color ABU_TOMBOL         = new Color(0xF1F5F9);
    private static final Color ABU_HOVER          = new Color(0xE2E8F0);

    private static final Color BARIS_GENAP        = Color.WHITE;
    private static final Color BARIS_GANJIL       = new Color(0xF8FAFC);
    private static final Color BARIS_PILIH        = new Color(0xDBEAFE);
    private static final Color TEKS_PILIH         = new Color(0x1E3A8A);

    private static final Font FONT_LABEL          = new Font("Segoe UI", Font.BOLD, 13);
    private static final Font FONT_INPUT          = new Font("Segoe UI", Font.PLAIN, 14);
    private static final Font FONT_PLACEHOLDER    = new Font("Segoe UI", Font.ITALIC, 13);
    private static final Font FONT_TOMBOL         = new Font("Segoe UI", Font.BOLD, 13);

    // ===== Komponen yang diakses Controller =====
    public JTextField txtNama;
    public JComboBox<String> cmbJenis;
    public JComboBox<String> cmbKondisi;
    public JButton btnSimpan;
    public JButton btnUbah;
    public JButton btnHapus;
    public JButton btnReset;
    public JTable tblAlat;
    public DefaultTableModel tableModel;
    private JLabel lblTotalData;

    public ViewAlatMusik() {
        inisialisasiKomponen();
        inisialisasiTabel();
        susunTampilan();

        setTitle("Aplikasi Pendataan Alat Musik");
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(720, 600));
        pack();
        setLocationRelativeTo(null); // tampil di tengah layar
    }

    // ---------- 1. Membuat komponen ----------
    private void inisialisasiKomponen() {
        txtNama = new PlaceholderTextField("Masukkan nama alat musik (cth: Gitar Akustik Yamaha)...");
        txtNama.setToolTipText("Masukkan nama alat musik");

        cmbJenis = new ModernComboBox<>(new String[]{
            "Petik", "Gesek", "Tiup", "Pukul", "Keyboard", "Elektrik"
        });
        cmbKondisi = new ModernComboBox<>(new String[]{
            "Baik", "Rusak Ringan", "Rusak Berat"
        });

        btnSimpan = new ModernButton("Simpan", HIJAU, HIJAU_HOVER, Color.WHITE, null);
        btnUbah   = new ModernButton("Ubah", ORANYE, ORANYE_HOVER, Color.WHITE, null);
        btnHapus  = new ModernButton("Hapus", MERAH, MERAH_HOVER, Color.WHITE, null);
        btnReset  = new ModernButton("Reset", ABU_TOMBOL, ABU_HOVER, TEKS_UTAMA, GARIS_INPUT);

        lblTotalData = new JLabel("0 Data") {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(0xEFF6FF));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 14, 14);
                g2.setColor(new Color(0xBFDBFE));
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 14, 14);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        lblTotalData.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lblTotalData.setForeground(FOKUS_BIRU);
        lblTotalData.setBorder(BorderFactory.createEmptyBorder(4, 12, 4, 12));
    }

    // ---------- 2. Tabel ----------
    private void inisialisasiTabel() {
        tableModel = new DefaultTableModel(new Object[]{"Nama Alat", "Jenis", "Kondisi"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tableModel.addTableModelListener(e -> {
            int count = tableModel.getRowCount();
            lblTotalData.setText(count + " Data");
            if (tblAlat != null) {
                tblAlat.repaint();
            }
        });

        tblAlat = new JTable(tableModel) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                if (getRowCount() == 0) {
                    Graphics2D g2 = (Graphics2D) g.create();
                    g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING,
                            RenderingHints.VALUE_TEXT_ANTIALIAS_LCD_HRGB);
                    g2.setFont(new Font("Segoe UI", Font.ITALIC, 13));
                    g2.setColor(TEKS_SEKUNDER);
                    String msg = "Belum ada data alat musik. Isi form di atas lalu klik Simpan.";
                    FontMetrics fm = g2.getFontMetrics();
                    int x = (getWidth() - fm.stringWidth(msg)) / 2;
                    int y = Math.max(44, getHeight() / 2);
                    g2.drawString(msg, Math.max(16, x), y);
                    g2.dispose();
                }
            }
        };
        tblAlat.setRowHeight(38);
        tblAlat.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tblAlat.setForeground(TEKS_UTAMA);
        tblAlat.setBackground(Color.WHITE);
        tblAlat.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tblAlat.setShowVerticalLines(false);
        tblAlat.setShowHorizontalLines(true);
        tblAlat.setGridColor(new Color(0xE8EEF5));
        tblAlat.setIntercellSpacing(new Dimension(0, 1));
        tblAlat.setSelectionBackground(BARIS_PILIH);
        tblAlat.setSelectionForeground(TEKS_PILIH);
        tblAlat.setFillsViewportHeight(true);
        tblAlat.setFocusable(false);

        // Proporsi lebar kolom
        tblAlat.getColumnModel().getColumn(0).setPreferredWidth(290);
        tblAlat.getColumnModel().getColumn(1).setPreferredWidth(160);
        tblAlat.getColumnModel().getColumn(2).setPreferredWidth(160);

        // Header tabel kustom tanpa border bevel bawaan Metal/Windows
        JTableHeader header = tblAlat.getTableHeader();
        header.setPreferredSize(new Dimension(0, 40));
        header.setReorderingAllowed(false);
        header.setBackground(HEADER_DARK);
        header.setDefaultRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object v,
                    boolean sel, boolean foc, int row, int col) {
                JLabel lbl = (JLabel) super.getTableCellRendererComponent(t, v, sel, foc, row, col);
                lbl.setOpaque(true);
                lbl.setFont(new Font("Segoe UI", Font.BOLD, 13));
                lbl.setBackground(HEADER_DARK);
                lbl.setForeground(Color.WHITE);
                lbl.setHorizontalAlignment(SwingConstants.LEFT);
                lbl.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createMatteBorder(0, 0, 0,
                                col < t.getColumnCount() - 1 ? 1 : 0, new Color(0x2B4A73)),
                        BorderFactory.createEmptyBorder(0, 14, 0, 14)));
                return lbl;
            }
        });

        // Renderer sel zebra & badge status Kondisi berbasis Graphics2D
        StatusBadgeRenderer badgeRenderer = new StatusBadgeRenderer();
        DefaultTableCellRenderer textRenderer = new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object v,
                    boolean sel, boolean foc, int row, int col) {
                JLabel c = (JLabel) super.getTableCellRendererComponent(t, v, sel, false, row, col);
                Color rowBg = sel ? BARIS_PILIH : (row % 2 == 0 ? BARIS_GENAP : BARIS_GANJIL);
                c.setOpaque(true);
                c.setBackground(rowBg);
                c.setForeground(sel ? TEKS_PILIH : TEKS_UTAMA);
                c.setFont(new Font("Segoe UI", col == 0 ? Font.BOLD : Font.PLAIN, 13));
                c.setBorder(BorderFactory.createEmptyBorder(0, 14, 0, 14));
                return c;
            }
        };
        tblAlat.getColumnModel().getColumn(0).setCellRenderer(textRenderer);
        tblAlat.getColumnModel().getColumn(1).setCellRenderer(textRenderer);
        tblAlat.getColumnModel().getColumn(2).setCellRenderer(badgeRenderer);
    }

    // ---------- 3. Menyusun tata letak ----------
    private void susunTampilan() {
        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(LATAR);
        setContentPane(root);

        // Header judul dengan gradasi halus
        JPanel header = new JPanel(new BorderLayout(0, 4)) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setPaint(new GradientPaint(0, 0, HEADER_DARK, getWidth(), 0, HEADER_ACCENT));
                g2.fillRect(0, 0, getWidth(), getHeight());
                g2.dispose();
            }
        };
        header.setOpaque(false);
        header.setBorder(BorderFactory.createEmptyBorder(18, 26, 18, 26));

        JLabel judul = new JLabel("PENDATAAN ALAT MUSIK");
        judul.setFont(new Font("Segoe UI", Font.BOLD, 21));
        judul.setForeground(Color.WHITE);

        JLabel sub = new JLabel("Pengelolaan data alat musik, jenis, dan kondisi berbasis MVC, Spring & Hibernate");
        sub.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        sub.setForeground(new Color(0xCBD5E1));

        header.add(judul, BorderLayout.NORTH);
        header.add(sub, BorderLayout.SOUTH);
        root.add(header, BorderLayout.NORTH);

        // Bagian tengah: kartu form + kartu tabel
        JPanel isi = new JPanel(new BorderLayout(0, 14));
        isi.setOpaque(false);
        isi.setBorder(BorderFactory.createEmptyBorder(16, 22, 20, 22));

        isi.add(buatPanelForm(), BorderLayout.NORTH);
        isi.add(buatPanelTabel(), BorderLayout.CENTER);

        root.add(isi, BorderLayout.CENTER);
    }

    private JPanel buatPanelForm() {
        RoundedCard kartu = new RoundedCard();
        kartu.setLayout(new GridBagLayout());
        kartu.setBorder(BorderFactory.createEmptyBorder(18, 22, 20, 22));

        GridBagConstraints g = new GridBagConstraints();
        g.anchor = GridBagConstraints.WEST;

        // Judul seksi form
        JLabel lblSeksi = new JLabel("Form Data Alat Musik");
        lblSeksi.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblSeksi.setForeground(HEADER_DARK);
        g.gridx = 0;
        g.gridy = 0;
        g.gridwidth = 2;
        g.insets = new Insets(0, 0, 12, 0);
        kartu.add(lblSeksi, g);

        g.gridwidth = 1;
        tambahBaris(kartu, g, 1, "Nama Alat", txtNama);
        tambahBaris(kartu, g, 2, "Jenis", cmbJenis);
        tambahBaris(kartu, g, 3, "Kondisi", cmbKondisi);

        // Baris tombol aksi (sejajar persis dengan sisi kiri input)
        JPanel tombol = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        tombol.setOpaque(false);
        tombol.add(btnSimpan);
        tombol.add(jarakHorizontal(10));
        tombol.add(btnUbah);
        tombol.add(jarakHorizontal(10));
        tombol.add(btnHapus);
        tombol.add(jarakHorizontal(10));
        tombol.add(btnReset);

        g.gridx = 1;
        g.gridy = 4;
        g.weightx = 1;
        g.fill = GridBagConstraints.HORIZONTAL;
        g.insets = new Insets(14, 2, 0, 0);
        kartu.add(tombol, g);

        return kartu;
    }

    private JPanel buatPanelTabel() {
        RoundedCard kartuTabel = new RoundedCard();
        kartuTabel.setLayout(new BorderLayout(0, 10));
        kartuTabel.setBorder(BorderFactory.createEmptyBorder(14, 18, 18, 18));

        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setOpaque(false);

        JLabel lblDaftar = new JLabel("Daftar Alat Musik");
        lblDaftar.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblDaftar.setForeground(HEADER_DARK);

        topBar.add(lblDaftar, BorderLayout.WEST);
        topBar.add(lblTotalData, BorderLayout.EAST);

        JScrollPane sp = new JScrollPane(tblAlat);
        sp.setBorder(BorderFactory.createLineBorder(GARIS_KARTU));
        sp.getViewport().setBackground(Color.WHITE);
        JPanel corner = new JPanel();
        corner.setBackground(HEADER_DARK);
        sp.setCorner(JScrollPane.UPPER_RIGHT_CORNER, corner);
        sp.setPreferredSize(new Dimension(650, 220));

        kartuTabel.add(topBar, BorderLayout.NORTH);
        kartuTabel.add(sp, BorderLayout.CENTER);
        return kartuTabel;
    }

    private Component jarakHorizontal(int px) {
        JPanel spacer = new JPanel();
        spacer.setOpaque(false);
        spacer.setPreferredSize(new Dimension(px, 1));
        return spacer;
    }

    private void tambahBaris(JPanel p, GridBagConstraints g, int baris, String label, JComponent input) {
        JLabel l = new JLabel(label);
        l.setFont(FONT_LABEL);
        l.setForeground(TEKS_UTAMA);
        g.gridx = 0;
        g.gridy = baris;
        g.weightx = 0;
        g.fill = GridBagConstraints.NONE;
        g.insets = new Insets(5, 0, 5, 22);
        p.add(l, g);

        g.gridx = 1;
        g.weightx = 1;
        g.fill = GridBagConstraints.HORIZONTAL;
        g.insets = new Insets(5, 0, 5, 0);
        p.add(input, g);
    }

    public void tampilkan() {
        setVisible(true);
    }

    // =========================================================================
    // Helper Gambar Kotak Input Seragam (TextField & ComboBox)
    // =========================================================================

    private static void paintInputBox(Graphics g, int w, int h, boolean focused, boolean hovered) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        int arc = 10;

        if (focused) {
            g2.setColor(FOKUS_RING);
            g2.fillRoundRect(0, 0, w, h, arc + 3, arc + 3);
        }

        g2.setColor(Color.WHITE);
        g2.fillRoundRect(2, 2, w - 4, h - 4, arc, arc);

        if (focused) {
            g2.setColor(FOKUS_BIRU);
            g2.setStroke(new BasicStroke(1.6f));
        } else {
            g2.setColor(hovered ? GARIS_HOVER : GARIS_INPUT);
            g2.setStroke(new BasicStroke(1.1f));
        }
        g2.drawRoundRect(2, 2, w - 5, h - 5, arc, arc);
        g2.dispose();
    }

    // =========================================================================
    // Komponen UI Kustom (Placeholder Input, ComboBox Modern, Tombol & Badge)
    // =========================================================================

    /**
     * TextField modern dengan placeholder yang tetap terlihat jelas saat kosong
     * (baik saat fokus maupun tidak fokus) serta tombol hapus cepat (x) saat terisi,
     * tanpa mengganggu nilai getText() pada Controller.
     */
    private static class PlaceholderTextField extends JTextField {

        private final String placeholder;
        private boolean hovered = false;
        private boolean clearHovered = false;

        PlaceholderTextField(String placeholder) {
            this.placeholder = placeholder;
            setFont(FONT_INPUT);
            setForeground(TEKS_UTAMA);
            setCaretColor(FOKUS_BIRU);
            setOpaque(false);
            setPreferredSize(new Dimension(360, 40));
            setBorder(BorderFactory.createEmptyBorder(7, 14, 7, 34));

            addFocusListener(new FocusAdapter() {
                @Override
                public void focusGained(FocusEvent e) {
                    repaint();
                }

                @Override
                public void focusLost(FocusEvent e) {
                    repaint();
                }
            });

            addMouseListener(new MouseAdapter() {
                @Override
                public void mouseEntered(MouseEvent e) {
                    hovered = true;
                    repaint();
                }

                @Override
                public void mouseExited(MouseEvent e) {
                    hovered = false;
                    clearHovered = false;
                    setCursor(Cursor.getPredefinedCursor(Cursor.TEXT_CURSOR));
                    repaint();
                }

                @Override
                public void mousePressed(MouseEvent e) {
                    if (!getText().isEmpty() && getClearButtonBounds().contains(e.getPoint())) {
                        setText("");
                        requestFocusInWindow();
                    }
                }
            });

            addMouseMotionListener(new MouseMotionAdapter() {
                @Override
                public void mouseMoved(MouseEvent e) {
                    boolean onClear = !getText().isEmpty() && getClearButtonBounds().contains(e.getPoint());
                    if (onClear != clearHovered) {
                        clearHovered = onClear;
                        setCursor(Cursor.getPredefinedCursor(
                                onClear ? Cursor.HAND_CURSOR : Cursor.TEXT_CURSOR));
                        repaint();
                    }
                }
            });

            getDocument().addDocumentListener(new DocumentListener() {
                @Override
                public void insertUpdate(DocumentEvent e) {
                    repaint();
                }

                @Override
                public void removeUpdate(DocumentEvent e) {
                    if (getText().isEmpty()) {
                        clearHovered = false;
                        setCursor(Cursor.getPredefinedCursor(Cursor.TEXT_CURSOR));
                    }
                    repaint();
                }

                @Override
                public void changedUpdate(DocumentEvent e) {
                    repaint();
                }
            });
        }

        private Rectangle getClearButtonBounds() {
            int size = 20;
            return new Rectangle(getWidth() - size - 10, (getHeight() - size) / 2, size, size);
        }

        @Override
        protected void paintComponent(Graphics g) {
            paintInputBox(g, getWidth(), getHeight(), isFocusOwner(), hovered);

            super.paintComponent(g);

            // Gambar teks placeholder saat input kosong
            if (getText().isEmpty() && placeholder != null && !placeholder.isEmpty()) {
                Graphics2D gp = (Graphics2D) g.create();
                gp.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING,
                        RenderingHints.VALUE_TEXT_ANTIALIAS_LCD_HRGB);
                gp.setFont(FONT_PLACEHOLDER);
                gp.setColor(isFocusOwner() ? PLACEHOLDER_FOKUS : PLACEHOLDER_IDLE);
                Insets ins = getInsets();
                FontMetrics fm = gp.getFontMetrics();
                int y = (getHeight() - fm.getHeight()) / 2 + fm.getAscent();
                gp.drawString(placeholder, ins.left + 1, y);
                gp.dispose();
            } else if (!getText().isEmpty()) {
                // Tombol clear (x) kecil di sisi kanan saat ada teks
                Graphics2D gc = (Graphics2D) g.create();
                gc.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                Rectangle r = getClearButtonBounds();
                if (clearHovered) {
                    gc.setColor(new Color(0xE2E8F0));
                    gc.fillOval(r.x, r.y, r.width, r.height);
                }
                gc.setColor(clearHovered ? TEKS_UTAMA : PLACEHOLDER_FOKUS);
                gc.setStroke(new BasicStroke(1.5f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
                int cx = r.x + r.width / 2;
                int cy = r.y + r.height / 2;
                gc.drawLine(cx - 3, cy - 3, cx + 3, cy + 3);
                gc.drawLine(cx + 3, cy - 3, cx - 3, cy + 3);
                gc.dispose();
            }
        }
    }

    /**
     * JComboBox modern yang memakai gambar kotak input seragam dengan PlaceholderTextField.
     */
    private static class ModernComboBox<E> extends JComboBox<E> {

        private boolean hovered = false;

        ModernComboBox(E[] items) {
            super(items);
            setFont(FONT_INPUT);
            setForeground(TEKS_UTAMA);
            setBackground(Color.WHITE);
            setOpaque(false);
            setPreferredSize(new Dimension(360, 40));
            setBorder(BorderFactory.createEmptyBorder(6, 14, 6, 8));
            setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            setUI(new ModernComboBoxUI());

            addMouseListener(new MouseAdapter() {
                @Override
                public void mouseEntered(MouseEvent e) {
                    hovered = true;
                    repaint();
                }

                @Override
                public void mouseExited(MouseEvent e) {
                    hovered = false;
                    repaint();
                }
            });

            addFocusListener(new FocusAdapter() {
                @Override
                public void focusGained(FocusEvent e) {
                    repaint();
                }

                @Override
                public void focusLost(FocusEvent e) {
                    repaint();
                }
            });

            setRenderer(new ComboItemRenderer<>());
        }

        @Override
        protected void paintComponent(Graphics g) {
            paintInputBox(g, getWidth(), getHeight(), isFocusOwner() || isPopupVisible(), hovered);
            super.paintComponent(g);
        }
    }

    /**
     * Renderer item JComboBox berbasis JLabel murni agar teks pilihan selalu tampak jelas
     * baik di dalam kotak utama maupun saat daftar dropdown dibuka.
     */
    private static class ComboItemRenderer<E> extends JLabel implements ListCellRenderer<E> {

        ComboItemRenderer() {
            setFont(FONT_INPUT);
        }

        @Override
        public Component getListCellRendererComponent(JList<? extends E> list, E value,
                int index, boolean isSelected, boolean cellHasFocus) {
            setText(value == null ? "" : value.toString());
            setFont(FONT_INPUT);

            if (index == -1) {
                // Tampilan nilai terpilih di dalam kotak ComboBox yang tertutup
                setOpaque(false);
                setForeground(TEKS_UTAMA);
                setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 4));
            } else {
                // Tampilan daftar pilihan saat dropdown dibuka
                setOpaque(true);
                setBorder(BorderFactory.createEmptyBorder(8, 14, 8, 14));
                if (isSelected) {
                    setBackground(BARIS_PILIH);
                    setForeground(TEKS_PILIH);
                } else {
                    setBackground(Color.WHITE);
                    setForeground(TEKS_UTAMA);
                }
            }
            return this;
        }
    }

    /**
     * UI JComboBox bersih tanpa border ganda Metal/Windows dan menjaga warna teks
     * tetap gelap (tidak tertimpa selectionForeground putih saat fokus setelah memilih).
     */
    private static class ModernComboBoxUI extends BasicComboBoxUI {

        @Override
        protected JButton createArrowButton() {
            JButton btn = new JButton() {
                @Override
                protected void paintComponent(Graphics g) {
                    Graphics2D g2 = (Graphics2D) g.create();
                    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    int cx = getWidth() / 2;
                    int cy = getHeight() / 2;
                    Path2D chevron = new Path2D.Float();
                    chevron.moveTo(cx - 4.5, cy - 2);
                    chevron.lineTo(cx, cy + 2.5);
                    chevron.lineTo(cx + 4.5, cy - 2);
                    g2.setColor(TEKS_SEKUNDER);
                    g2.setStroke(new BasicStroke(1.8f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
                    g2.draw(chevron);
                    g2.dispose();
                }
            };
            btn.setOpaque(false);
            btn.setContentAreaFilled(false);
            btn.setBorderPainted(false);
            btn.setFocusPainted(false);
            btn.setPreferredSize(new Dimension(30, 30));
            return btn;
        }

        @Override
        public void paintCurrentValueBackground(Graphics g, Rectangle bounds, boolean hasFocus) {
            // Dibiarkan transparan agar kotak membulat ModernComboBox tetap utuh
        }

        @Override
        public void paintCurrentValue(Graphics g, Rectangle bounds, boolean hasFocus) {
            ListCellRenderer<Object> renderer = comboBox.getRenderer();
            Component c = renderer.getListCellRendererComponent(
                    listBox, comboBox.getSelectedItem(), -1, false, false);
            c.setFont(comboBox.getFont());
            c.setForeground(comboBox.isEnabled() ? TEKS_UTAMA : TEKS_SEKUNDER);
            c.setBackground(Color.WHITE);
            if (c instanceof JComponent jc) {
                jc.setOpaque(false);
            }
            boolean shouldValidate = c instanceof JPanel;
            currentValuePane.paintComponent(
                    g, c, comboBox, bounds.x, bounds.y, bounds.width, bounds.height, shouldValidate);
        }

        @Override
        protected ComboPopup createPopup() {
            BasicComboPopup popup = new BasicComboPopup(comboBox) {
                @Override
                protected void configureList() {
                    super.configureList();
                    list.setBackground(Color.WHITE);
                    list.setForeground(TEKS_UTAMA);
                    list.setSelectionBackground(BARIS_PILIH);
                    list.setSelectionForeground(TEKS_PILIH);
                    list.setFont(FONT_INPUT);
                }
            };
            popup.setBorder(BorderFactory.createLineBorder(GARIS_INPUT, 1));
            return popup;
        }
    }

    /**
     * Tombol aksi bersudut membulat dengan efek hover yang konsisten di semua OS/L&F.
     */
    private static class ModernButton extends JButton {

        private final Color bgNormal;
        private final Color bgHover;
        private final Color borderCol;
        private boolean hovered = false;

        ModernButton(String text, Color bgNormal, Color bgHover, Color fg, Color borderCol) {
            super(text);
            this.bgNormal = bgNormal;
            this.bgHover = bgHover;
            this.borderCol = borderCol;
            setFont(FONT_TOMBOL);
            setForeground(fg);
            setOpaque(false);
            setContentAreaFilled(false);
            setBorderPainted(false);
            setFocusPainted(false);
            setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            setPreferredSize(new Dimension(108, 36));

            addMouseListener(new MouseAdapter() {
                @Override
                public void mouseEntered(MouseEvent e) {
                    hovered = true;
                    repaint();
                }

                @Override
                public void mouseExited(MouseEvent e) {
                    hovered = false;
                    repaint();
                }
            });
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            Color fill = getModel().isPressed() ? bgHover.darker() : (hovered ? bgHover : bgNormal);
            if (borderCol != null && getModel().isPressed()) {
                fill = bgHover;
            }
            g2.setColor(fill);
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
            if (borderCol != null) {
                g2.setColor(borderCol);
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 10, 10);
            }
            g2.dispose();
            super.paintComponent(g);
        }
    }

    /**
     * Panel kartu putih bersudut membulat.
     */
    private static class RoundedCard extends JPanel {

        RoundedCard() {
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(KARTU);
            g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 14, 14);
            g2.setColor(GARIS_KARTU);
            g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 14, 14);
            g2.dispose();
            super.paintComponent(g);
        }
    }

    /**
     * Renderer badge pil berwarna untuk kolom Kondisi pada JTable.
     */
    private static class StatusBadgeRenderer extends DefaultTableCellRenderer {

        private String statusText = "";
        private Color pillBg = Color.WHITE;
        private Color pillFg = TEKS_UTAMA;

        @Override
        public Component getTableCellRendererComponent(JTable t, Object v,
                boolean sel, boolean foc, int row, int col) {
            super.getTableCellRendererComponent(t, "", sel, false, row, col);
            Color rowBg = sel ? BARIS_PILIH : (row % 2 == 0 ? BARIS_GENAP : BARIS_GANJIL);
            setOpaque(true);
            setBackground(rowBg);

            statusText = v == null ? "" : v.toString();
            if ("Baik".equalsIgnoreCase(statusText)) {
                pillBg = new Color(0xDCFCE7);
                pillFg = new Color(0x15803D);
            } else if ("Rusak Ringan".equalsIgnoreCase(statusText)) {
                pillBg = new Color(0xFEF3C7);
                pillFg = new Color(0xB45309);
            } else {
                pillBg = new Color(0xFEE2E2);
                pillFg = new Color(0xB91C1C);
            }
            return this;
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (statusText.isEmpty()) {
                return;
            }
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING,
                    RenderingHints.VALUE_TEXT_ANTIALIAS_LCD_HRGB);
            g2.setFont(new Font("Segoe UI", Font.BOLD, 12));
            FontMetrics fm = g2.getFontMetrics();

            int padX = 11;
            int pillW = fm.stringWidth(statusText) + padX * 2;
            int pillH = 24;
            int x = 14;
            int y = (getHeight() - pillH) / 2;

            g2.setColor(pillBg);
            g2.fillRoundRect(x, y, pillW, pillH, 12, 12);

            g2.setColor(pillFg);
            int textY = y + (pillH - fm.getHeight()) / 2 + fm.getAscent();
            g2.drawString(statusText, x + padX, textY);
            g2.dispose();
        }
    }

    // Untuk uji tampilan View secara mandiri
    public static void main(String[] args) {
        System.setProperty("awt.useSystemAAFontSettings", "on");
        System.setProperty("swing.aatext", "true");
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
        }
        java.awt.EventQueue.invokeLater(() -> new ViewAlatMusik().tampilkan());
    }
}
