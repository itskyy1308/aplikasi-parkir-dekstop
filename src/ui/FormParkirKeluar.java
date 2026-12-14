package ui;

import model.Pembayaran;
import model.TiketParkir;
import model.Transaksi;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class FormParkirKeluar extends JFrame {
    private ArrayList<TiketParkir> daftarTiket;
    private ArrayList<Transaksi> daftarTransaksi;
    private Runnable onUpdateCallback;

    private JTextField txtIdTiket, txtUangBayar;
    private JLabel lblDetailKendaraan, lblTotalBiaya;

    private TiketParkir tiketAktif;
    private Pembayaran pembayaranAktif;

    public FormParkirKeluar(ArrayList<TiketParkir> daftarTiket, ArrayList<Transaksi> daftarTransaksi, Runnable onUpdateCallback) {
        this.daftarTiket = daftarTiket;
        this.daftarTransaksi = daftarTransaksi;
        this.onUpdateCallback = onUpdateCallback;

        setTitle("Form Parkir Keluar & Pembayaran");
        setSize(450, 320);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        initComponents();
    }

    private void initComponents() {
        JPanel panel = new JPanel(new GridLayout(6, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        panel.add(new JLabel("ID Tiket"));
        JPanel cariPanel = new JPanel(new BorderLayout(5, 0));
        txtIdTiket = new JTextField();
        JButton btnCari = new JButton("Cari");
        cariPanel.add(txtIdTiket, BorderLayout.CENTER);
        cariPanel.add(btnCari, BorderLayout.EAST);
        panel.add(cariPanel);

        panel.add(new JLabel("Data Kendaraan:"));
        lblDetailKendaraan = new JLabel("-");
        panel.add(lblDetailKendaraan);

        panel.add(new JLabel("Total Biaya Parkir:"));
        lblTotalBiaya = new JLabel("Rp 0");
        lblTotalBiaya.setFont(new Font("SansSerif", Font.BOLD, 14));
        lblTotalBiaya.setForeground(new Color(204, 0, 0));
        panel.add(lblTotalBiaya);

        panel.add(new JLabel("Uang Bayar (Rp):"));
        txtUangBayar = new JTextField();
        txtUangBayar.setEnabled(false);
        panel.add(txtUangBayar);

        panel.add(new JLabel(""));
        panel.add(new JLabel(""));

        JButton btnTutup = new JButton("Tutup");
        JButton btnBayar = new JButton("Proses Pembayaran");
        btnBayar.setBackground(new Color(0, 123, 255));
        btnBayar.setForeground(Color.WHITE);

        panel.add(btnTutup);
        panel.add(btnBayar);

        add(panel);

        btnTutup.addActionListener(e -> dispose());
        btnCari.addActionListener(e -> cariTiket());
        btnBayar.addActionListener(e -> prosesPembayaran());
    }

    private void cariTiket() {
        String idTiket = txtIdTiket.getText().trim();
        if (idTiket.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Masukkan ID Tiket terlebih dahulu!");
            return;
        }

        // 2. Ambil Data & 3. Data Tiket
        tiketAktif = null;
        for (TiketParkir t : daftarTiket) {
            if (t.getIdTiket().equalsIgnoreCase(idTiket) && t.isAktif()) {
                tiketAktif = t;
                break;
            }
        }

        if (tiketAktif == null) {
            JOptionPane.showMessageDialog(this, "ID Tiket tidak ditemukan atau sudah keluar!", "Tidak Ditemukan", JOptionPane.ERROR_MESSAGE);
            lblDetailKendaraan.setText("-");
            lblTotalBiaya.setText("Rp 0");
            txtUangBayar.setEnabled(false);
            return;
        }

        // 4. Hitung Biaya
        pembayaranAktif = new Pembayaran(tiketAktif);
        double biaya = pembayaranAktif.hitungBiaya();

        lblDetailKendaraan.setText(tiketAktif.getKendaraan().getPlatNomor() + " (" + tiketAktif.getKendaraan().getJenis() + " - Slot " + tiketAktif.getSlot().getKodeSlot() + ")");
        lblTotalBiaya.setText("Rp " + (long) biaya + " (" + pembayaranAktif.getDurasiJam() + " jam)");
        txtUangBayar.setEnabled(true);
        txtUangBayar.requestFocus();
    }

    private void prosesPembayaran() {
        if (tiketAktif == null || pembayaranAktif == null) {
            JOptionPane.showMessageDialog(this, "Cari ID Tiket terlebih dahulu!");
            return;
        }

        double uangBayar;
        try {
            uangBayar = Double.parseDouble(txtUangBayar.getText().trim());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Masukkan nominal uang yang valid!", "Error Input", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // 5. Bayar
        String idTransaksi = "TRX-" + String.format("%03d", daftarTransaksi.size() + 1);
        Transaksi transaksi = pembayaranAktif.bayar(idTransaksi, uangBayar);

        if (transaksi == null) {
            JOptionPane.showMessageDialog(this, "Uang bayar kurang dari total biaya!", "Pembayaran Gagal", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // 6. Konfirmasi & 7. Transaksi Selesai
        daftarTransaksi.add(transaksi);
        if (onUpdateCallback != null) {
            onUpdateCallback.run();
        }

        JOptionPane.showMessageDialog(this, transaksi.konfirmasiSelesai(), "Transaksi Selesai", JOptionPane.INFORMATION_MESSAGE);
        dispose();
    }
}