import model.SlotParkir;
import model.TiketParkir;
import model.Transaksi;
import model.User;
import ui.FormLogin;
import ui.FormParkirKeluar;
import ui.FormParkirMasuk;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class MainApp extends JFrame {
    private static ArrayList<SlotParkir> daftarSlot = new ArrayList<>();
    private static ArrayList<TiketParkir> daftarTiket = new ArrayList<>();
    private static ArrayList<Transaksi> daftarTransaksi = new ArrayList<>();
    private static boolean dataInitialized = false;

    private User currentUser;
    private DefaultTableModel modelSlot;
    private DefaultTableModel modelParkirAktif;
    private JLabel lblPendapatan;

    public MainApp(User user) {
        this.currentUser = user;
        inisialisasiDataAwal();

        setTitle("Sistem Parkir Kendaraan - Login sebagai: " + user.getUsername() + " (" + user.getRole() + ")");
        setSize(860, 480);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        initComponents();
        refreshDataTabel();
    }

    private void inisialisasiDataAwal() {
        if (!dataInitialized) {
            daftarSlot.add(new SlotParkir("M-01", "Motor"));
            daftarSlot.add(new SlotParkir("M-02", "Motor"));
            daftarSlot.add(new SlotParkir("M-03", "Motor"));
            daftarSlot.add(new SlotParkir("M-04", "Motor"));
            daftarSlot.add(new SlotParkir("B-01", "Mobil"));
            daftarSlot.add(new SlotParkir("B-02", "Mobil"));
            daftarSlot.add(new SlotParkir("B-03", "Mobil"));
            dataInitialized = true;
        }
    }

    private void initComponents() {
        setLayout(new BorderLayout(10, 10));

        // Header Atas menggunakan BorderLayout agar tidak kepotong
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(new Color(33, 37, 41));
        topPanel.setBorder(BorderFactory.createEmptyBorder(10, 12, 10, 12));

        // Panel Kiri: Tombol Aksi
        JPanel leftButtons = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        leftButtons.setOpaque(false);

        JButton btnMasuk = new JButton("+ Kendaraan Masuk");
        btnMasuk.setBackground(new Color(40, 167, 69));
        btnMasuk.setForeground(Color.WHITE);
        btnMasuk.setFocusPainted(false);

        JButton btnKeluar = new JButton("- Kendaraan Keluar & Bayar");
        btnKeluar.setBackground(new Color(0, 123, 255));
        btnKeluar.setForeground(Color.WHITE);
        btnKeluar.setFocusPainted(false);

        JButton btnLaporan = new JButton("Laporan Pendapatan");
        btnLaporan.setFocusPainted(false);

        leftButtons.add(btnMasuk);
        leftButtons.add(btnKeluar);
        if (currentUser.getRole().equalsIgnoreCase("Admin")) {
            leftButtons.add(btnLaporan);
        }

        // Panel Kanan: Total Pendapatan + Tombol Logout
        JPanel rightButtons = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 0));
        rightButtons.setOpaque(false);

        lblPendapatan = new JLabel("Total Pendapatan: Rp 0");
        lblPendapatan.setForeground(Color.WHITE);
        lblPendapatan.setFont(new Font("SansSerif", Font.BOLD, 13));

        JButton btnLogout = new JButton("Logout");
        btnLogout.setBackground(new Color(220, 53, 69));
        btnLogout.setForeground(Color.WHITE);
        btnLogout.setFocusPainted(false);

        if (currentUser.getRole().equalsIgnoreCase("Admin")) {
            rightButtons.add(lblPendapatan);
        }
        rightButtons.add(btnLogout);

        topPanel.add(leftButtons, BorderLayout.WEST);
        topPanel.add(rightButtons, BorderLayout.EAST);

        add(topPanel, BorderLayout.NORTH);

        // Panel Tengah: 2 Tabel Berdampingan
        JPanel centerPanel = new JPanel(new GridLayout(1, 2, 12, 0));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(0, 12, 12, 12));

        modelSlot = new DefaultTableModel(new String[]{"Kode Slot", "Kategori", "Status"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        JTable tblSlot = new JTable(modelSlot);
        JScrollPane scrollSlot = new JScrollPane(tblSlot);
        scrollSlot.setBorder(BorderFactory.createTitledBorder("Monitoring Ketersediaan Slot"));

        modelParkirAktif = new DefaultTableModel(new String[]{"ID Tiket", "Plat Nomor", "Jenis", "Slot", "Jam Masuk"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        JTable tblAktif = new JTable(modelParkirAktif);
        JScrollPane scrollAktif = new JScrollPane(tblAktif);
        scrollAktif.setBorder(BorderFactory.createTitledBorder("Kendaraan Sedang Parkir"));

        centerPanel.add(scrollSlot);
        centerPanel.add(scrollAktif);

        add(centerPanel, BorderLayout.CENTER);

        // Event Listeners
        btnMasuk.addActionListener(e -> new FormParkirMasuk(daftarSlot, daftarTiket, this::refreshDataTabel).setVisible(true));
        btnKeluar.addActionListener(e -> new FormParkirKeluar(daftarTiket, daftarTransaksi, this::refreshDataTabel).setVisible(true));
        btnLaporan.addActionListener(e -> tampilkanLaporan());
        btnLogout.addActionListener(e -> {
            dispose();
            new FormLogin(user -> new MainApp(user).setVisible(true)).setVisible(true);
        });
    }

    public void refreshDataTabel() {
        modelSlot.setRowCount(0);
        for (SlotParkir s : daftarSlot) {
            modelSlot.addRow(new Object[]{
                    s.getKodeSlot(),
                    s.getKategori(),
                    s.isTersedia() ? "Tersedia" : "Terisi"
            });
        }

        modelParkirAktif.setRowCount(0);
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("HH:mm:ss");
        for (TiketParkir t : daftarTiket) {
            if (t.isAktif()) {
                modelParkirAktif.addRow(new Object[]{
                        t.getIdTiket(),
                        t.getKendaraan().getPlatNomor(),
                        t.getKendaraan().getJenis(),
                        t.getSlot().getKodeSlot(),
                        t.getWaktuMasuk().format(fmt)
                });
            }
        }

        double total = 0;
        for (Transaksi trx : daftarTransaksi) {
            total += trx.getTotalBiaya();
        }
        lblPendapatan.setText("Total Pendapatan: Rp " + (long) total);
    }

    private void tampilkanLaporan() {
        if (daftarTransaksi.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Belum ada transaksi selesai.", "Laporan", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        StringBuilder sb = new StringBuilder("=== REKAP TRANSAKSI SELESAI ===\n\n");
        double total = 0;
        for (Transaksi trx : daftarTransaksi) {
            sb.append(trx.konfirmasiSelesai()).append("\n\n");
            total += trx.getTotalBiaya();
        }
        sb.append("TOTAL PENDAPATAN: Rp ").append((long) total);

        JTextArea textArea = new JTextArea(sb.toString(), 18, 35);
        textArea.setEditable(false);
        JOptionPane.showMessageDialog(this, new JScrollPane(textArea), "Laporan Pendapatan", JOptionPane.INFORMATION_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new FormLogin(user -> new MainApp(user).setVisible(true)).setVisible(true);
        });
    }
}