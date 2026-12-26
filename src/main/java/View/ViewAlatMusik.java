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
import java.awt.geom.Path2D;
import javax.swing.BorderFactory;
import javax.swing.DefaultListCellRenderer;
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
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;
import javax.swing.UIManager;
import javax.swing.WindowConstants;
import javax.swing.border.AbstractBorder;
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
    private static final Color HEADER_DARK    = new Color(0x162D4C);
    private static final Color HEADER_ACCENT  = new Color(0x234876);
    private static final Color TEKS_UTAMA     = new Color(0x1E293B);
    private static final Color TEKS_SEKUNDER  = new Color(0x64748B);
    private static final Color PLACEHOLDER    = new Color(0x94A3B8);

    private static final Color LATAR          = new Color(0xF1F5F9);
    private static final Color KARTU          = Color.WHITE;
    private static final Color GARIS_KARTU    = new Color(0xE2E8F0);
    private static final Color GARIS_INPUT    = new Color(0xCBD5E1);
    private static final Color GARIS_HOVER    = new Color(0x94A3B8);
    private static final Color FOKUS_BIRU     = new Color(0x2563EB);
    private static final Color FOKUS_RING     = new Color(0xDBEAFE);

    private static final Color HIJAU          = new Color(0x16A34A);
    private static final Color HIJAU_HOVER    = new Color(0x15803D);
    private static final Color ORANYE         = new Color(0xD97706);
    private static final Color ORANYE_HOVER   = new Color(0xB45309);
    private static final Color MERAH          = new Color(0xDC2626);
    private static final Color MERAH_HOVER    = new Color(0xB91C1C);
    private static final Color ABU_TOMBOL     = new Color(0xF1F5F9);
    private static final Color ABU_HOVER      = new Color(0xE2E8F0);

    private static final Color BARIS_GENAP    = Color.WHITE;
    private static final Color BARIS_GANJIL   = new Color(0xF8FAFC);
    private static final Color BARIS_PILIH    = new Color(0xDBEAFE);
    private static final Color TEKS_PILIH     = new Color(0x1E3A8A);

    private static final Font FONT_LABEL      = new Font("Segoe UI", Font.BOLD, 13);
    private static final Font FONT_INPUT      = new Font("Segoe UI", Font.PLAIN, 14);
    private static final Font FONT_TOMBOL     = new Font("Segoe UI", Font.BOLD, 13);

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
        setMinimumSize(new Dimension(700, 580));
        pack();
        setLocationRelativeTo(null); // tampil di tengah layar
    }

    // ---------- 1. Membuat komponen ----------
    private void inisialisasiKomponen() {
        txtNama = new PlaceholderTextField("Contoh: Gitar Akustik Yamaha");

        cmbJenis = buatComboBox(new String[]{
            "Petik", "Gesek", "Tiup", "Pukul", "Keyboard", "Elektrik"
        });
        cmbKondisi = buatComboBox(new String[]{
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

    private JComboBox<String> buatComboBox(String[] items) {
        JComboBox<String> cb = new JComboBox<>(items);
        cb.setFont(FONT_INPUT);
        cb.setForeground(TEKS_UTAMA);
        cb.setBackground(Color.WHITE);
        cb.setPreferredSize(new Dimension(340, 38));
        cb.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        cb.setUI(new ModernComboBoxUI());
        cb.setBorder(new InteractiveInputBorder(cb));

        cb.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value,
                    int index, boolean isSelected, boolean cellHasFocus) {
                JLabel lbl = (JLabel) super.getListCellRendererComponent(
                        list, value, index, isSelected, cellHasFocus);
                lbl.setFont(FONT_INPUT);
                if (index == -1) {
                    lbl.setBorder(BorderFactory.createEmptyBorder(0, 2, 0, 4));
                } else {
                    lbl.setBorder(BorderFactory.createEmptyBorder(7, 13, 7, 13));
                }
                if (isSelected && index != -1) {
                    lbl.setBackground(BARIS_PILIH);
                    lbl.setForeground(TEKS_PILIH);
                } else {
                    lbl.setBackground(Color.WHITE);
                    lbl.setForeground(TEKS_UTAMA);
                }
                return lbl;
            }
        });
        return cb;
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
        });

        tblAlat = new JTable(tableModel);
        tblAlat.setRowHeight(36);
        tblAlat.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tblAlat.setForeground(TEKS_UTAMA);
        tblAlat.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tblAlat.setShowVerticalLines(false);
        tblAlat.setShowHorizontalLines(true);
        tblAlat.setGridColor(new Color(0xEEF2F6));
        tblAlat.setIntercellSpacing(new Dimension(0, 1));
        tblAlat.setSelectionBackground(BARIS_PILIH);
        tblAlat.setSelectionForeground(TEKS_PILIH);
        tblAlat.setFillsViewportHeight(true);
        tblAlat.setFocusable(false);

        // Proporsi lebar kolom
        tblAlat.getColumnModel().getColumn(0).setPreferredWidth(280);
        tblAlat.getColumnModel().getColumn(1).setPreferredWidth(160);
        tblAlat.getColumnModel().getColumn(2).setPreferredWidth(160);

        // Header tabel kustom tanpa border bevel bawaan Metal/Windows
        JTableHeader header = tblAlat.getTableHeader();
        header.setPreferredSize(new Dimension(0, 40));
        header.setReorderingAllowed(false);
        header.setDefaultRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object v,
                    boolean sel, boolean foc, int row, int col) {
                JLabel lbl = (JLabel) super.getTableCellRendererComponent(t, v, sel, foc, row, col);
                lbl.setFont(new Font("Segoe UI", Font.BOLD, 13));
                lbl.setBackground(HEADER_DARK);
                lbl.setForeground(Color.WHITE);
                lbl.setHorizontalAlignment(SwingConstants.LEFT);
                lbl.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createMatteBorder(0, 0, 0,
                                col < t.getColumnCount() - 1 ? 1 : 0, new Color(0x2B4870)),
                        BorderFactory.createEmptyBorder(0, 14, 0, 14)));
                return lbl;
            }
        });

        // Renderer baris zebra & badge status Kondisi
        tblAlat.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object v,
                    boolean sel, boolean foc, int row, int col) {
                Color rowBg = sel ? BARIS_PILIH : (row % 2 == 0 ? BARIS_GENAP : BARIS_GANJIL);
                if (col == 2 && v != null) {
                    return new StatusBadgeCell(v.toString(), rowBg);
                }
                JLabel c = (JLabel) super.getTableCellRendererComponent(t, v, sel, false, row, col);
                c.setBackground(rowBg);
                c.setForeground(sel ? TEKS_PILIH : TEKS_UTAMA);
                c.setFont(new Font("Segoe UI", col == 0 ? Font.BOLD : Font.PLAIN, 13));
                c.setBorder(BorderFactory.createEmptyBorder(0, 14, 0, 14));
                return c;
            }
        });
    }

    // ---------- 3. Menyusun tata letak ----------
    private void susunTampilan() {
        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(LATAR);
        setContentPane(root);

        // Header judul dengan gradasi halus
        JPanel header = new JPanel(new BorderLayout(0, 3)) {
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
        g.insets = new Insets(14, 0, 0, 0);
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
        sp.setPreferredSize(new Dimension(640, 210));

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
    // Komponen UI Kustom (Placeholder Input, ComboBox Modern, Tombol & Badge)
    // =========================================================================

    /**
     * TextField modern dengan placeholder yang tetap terlihat jelas saat kosong
     * tanpa mengganggu nilai getText() pada Controller.
     */
    private static class PlaceholderTextField extends JTextField {

        private final String placeholder;
        private boolean hovered = false;

        PlaceholderTextField(String placeholder) {
            this.placeholder = placeholder;
            setFont(FONT_INPUT);
            setForeground(TEKS_UTAMA);
            setCaretColor(FOKUS_BIRU);
            setOpaque(false);
            setPreferredSize(new Dimension(340, 38));
            setBorder(BorderFactory.createEmptyBorder(6, 13, 6, 13));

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
                    repaint();
                }
            });
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_LCD_HRGB);

            int w = getWidth();
            int h = getHeight();
            int arc = 10;

            // Ring fokus luar yang lembut
            if (isFocusOwner()) {
                g2.setColor(FOKUS_RING);
                g2.fillRoundRect(0, 0, w, h, arc + 2, arc + 2);
            }

            // Latar putih kotak input
            g2.setColor(Color.WHITE);
            g2.fillRoundRect(2, 2, w - 4, h - 4, arc, arc);

            // Garis tepi (border)
            if (isFocusOwner()) {
                g2.setColor(FOKUS_BIRU);
                g2.setStroke(new BasicStroke(1.6f));
            } else {
                g2.setColor(hovered ? GARIS_HOVER : GARIS_INPUT);
                g2.setStroke(new BasicStroke(1f));
            }
            g2.drawRoundRect(2, 2, w - 5, h - 5, arc, arc);
            g2.dispose();

            super.paintComponent(g);

            // Gambar teks placeholder saat input kosong
            if (getText().isEmpty() && placeholder != null && !placeholder.isEmpty()) {
                Graphics2D gp = (Graphics2D) g.create();
                gp.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_LCD_HRGB);
                gp.setFont(getFont());
                gp.setColor(PLACEHOLDER);
                Insets ins = getInsets();
                FontMetrics fm = gp.getFontMetrics();
                int y = (h - fm.getHeight()) / 2 + fm.getAscent();
                gp.drawString(placeholder, ins.left, y);
                gp.dispose();
            }
        }
    }

    /**
     * Border interaktif untuk JComboBox agar seragam dengan PlaceholderTextField.
     */
    private static class InteractiveInputBorder extends AbstractBorder {

        private boolean hovered = false;

        InteractiveInputBorder(JComponent comp) {
            comp.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseEntered(MouseEvent e) {
                    hovered = true;
                    comp.repaint();
                }

                @Override
                public void mouseExited(MouseEvent e) {
                    hovered = false;
                    comp.repaint();
                }
            });
            comp.addFocusListener(new FocusAdapter() {
                @Override
                public void focusGained(FocusEvent e) {
                    comp.repaint();
                }

                @Override
                public void focusLost(FocusEvent e) {
                    comp.repaint();
                }
            });
        }

        @Override
        public void paintBorder(Component c, Graphics g, int x, int y, int w, int h) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            int arc = 10;
            boolean focused = c.isFocusOwner();

            if (focused) {
                g2.setColor(FOKUS_RING);
                g2.setStroke(new BasicStroke(3f));
                g2.drawRoundRect(x + 1, y + 1, w - 3, h - 3, arc + 1, arc + 1);
                g2.setColor(FOKUS_BIRU);
                g2.setStroke(new BasicStroke(1.6f));
            } else {
                g2.setColor(hovered ? GARIS_HOVER : GARIS_INPUT);
                g2.setStroke(new BasicStroke(1f));
            }
            g2.drawRoundRect(x + 2, y + 2, w - 5, h - 5, arc, arc);
            g2.dispose();
        }

        @Override
        public Insets getBorderInsets(Component c) {
            return new Insets(5, 11, 5, 8);
        }
    }

    /**
     * UI JComboBox bersih tanpa border ganda Metal dan dengan ikon chevron modern.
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
            g.setColor(Color.WHITE);
            g.fillRect(bounds.x, bounds.y, bounds.width, bounds.height);
        }

        @Override
        protected ComboPopup createPopup() {
            BasicComboPopup popup = new BasicComboPopup(comboBox);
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
     * Sel badge berwarna untuk kolom Kondisi pada JTable.
     */
    private static class StatusBadgeCell extends JPanel {

        StatusBadgeCell(String status, Color rowBg) {
            setLayout(new FlowLayout(FlowLayout.LEFT, 14, 6));
            setBackground(rowBg);

            Color pillBg;
            Color pillFg;
            if ("Baik".equalsIgnoreCase(status)) {
                pillBg = new Color(0xDCFCE7);
                pillFg = new Color(0x15803D);
            } else if ("Rusak Ringan".equalsIgnoreCase(status)) {
                pillBg = new Color(0xFEF3C7);
                pillFg = new Color(0xB45309);
            } else {
                pillBg = new Color(0xFEE2E2);
                pillFg = new Color(0xB91C1C);
            }

            JLabel pill = new JLabel(status) {
                @Override
                protected void paintComponent(Graphics g) {
                    Graphics2D g2 = (Graphics2D) g.create();
                    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    g2.setColor(pillBg);
                    g2.fillRoundRect(0, 0, getWidth(), getHeight(), 14, 14);
                    g2.dispose();
                    super.paintComponent(g);
                }
            };
            pill.setFont(new Font("Segoe UI", Font.BOLD, 12));
            pill.setForeground(pillFg);
            pill.setBorder(BorderFactory.createEmptyBorder(3, 10, 3, 10));
            add(pill);
        }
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
