package ui;

import model.Kendaraan;
import model.SlotParkir;
import model.TiketParkir;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class FormParkirMasuk extends JFrame {
    private ArrayList<SlotParkir> daftarSlot;
    private ArrayList<TiketParkir> daftarTiket;
    private Runnable onUpdateCallback;

    private JTextField txtPlat;
    private JComboBox<String> cbJenis;
    private JLabel lblInfoSlot;

    public FormParkirMasuk(ArrayList<SlotParkir> daftarSlot, ArrayList<TiketParkir> daftarTiket, Runnable onUpdateCallback) {
        this.daftarSlot = daftarSlot;
        this.daftarTiket = daftarTiket;
        this.onUpdateCallback = onUpdateCallback;

        setTitle("Form Parkir Masuk");
        setSize(400, 260);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        initComponents();
    }

    private void initComponents() {
        JPanel panel = new JPanel(new GridLayout(4, 2, 10, 12));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        panel.add(new JLabel("Plat Nomor:"));
        txtPlat = new JTextField();
        panel.add(txtPlat);

        panel.add(new JLabel("Jenis Kendaraan:"));
        cbJenis = new JComboBox<>(new String[]{"Motor", "Mobil"});
        panel.add(cbJenis);

        panel.add(new JLabel("Status Slot:"));
        lblInfoSlot = new JLabel("Otomatis cek saat simpan");
        lblInfoSlot.setForeground(new Color(0, 102, 204));
        panel.add(lblInfoSlot);

        JButton btnBatal = new JButton("Tutup");
        JButton btnSimpan = new JButton("Cetak Tiket Masuk");
        btnSimpan.setBackground(new Color(40, 167, 69));
        btnSimpan.setForeground(Color.WHITE);

        panel.add(btnBatal);
        panel.add(btnSimpan);

        add(panel);

        btnBatal.addActionListener(e -> dispose());
        btnSimpan.addActionListener(e -> prosesMasuk());
    }

    private void prosesMasuk() {
        String plat = txtPlat.getText().trim();
        String jenis = (String) cbJenis.getSelectedItem();

        if (plat.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Plat nomor wajib diisi!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // 3. Cek Slot & 4. Tersedia
        SlotParkir slotTersedia = cekSlotTersedia(jenis);
        if (slotTersedia == null) {
            JOptionPane.showMessageDialog(this, "Slot parkir untuk " + jenis + " sudah penuh!", "Penuh", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // 5. Buat Objek Kendaraan
        Kendaraan kendaraan = new Kendaraan(plat, jenis);

        // 6. Buat Tiket
        String idTiket = "T-" + String.format("%03d", daftarTiket.size() + 1);
        TiketParkir tiket = kendaraan.buatTiket(idTiket, slotTersedia);
        daftarTiket.add(tiket);

        if (onUpdateCallback != null) {
            onUpdateCallback.run();
        }

        // 7. Tampilkan Tiket via Pop-up
        JOptionPane.showMessageDialog(this, tiket.tampilkanTiket(), "Tiket Parkir Berhasil Dibuat", JOptionPane.INFORMATION_MESSAGE);
        txtPlat.setText("");
        dispose();
    }

    private SlotParkir cekSlotTersedia(String jenis) {
        for (SlotParkir slot : daftarSlot) {
            if (slot.getKategori().equalsIgnoreCase(jenis) && slot.isTersedia()) {
                return slot;
            }
        }
        return null;
    }
}