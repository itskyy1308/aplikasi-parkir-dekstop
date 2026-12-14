package model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class TiketParkir {
    private String idTiket;
    private Kendaraan kendaraan;
    private SlotParkir slot;
    private LocalDateTime waktuMasuk;
    private boolean aktif;

    public TiketParkir(String idTiket, Kendaraan kendaraan, SlotParkir slot) {
        this.idTiket = idTiket;
        this.kendaraan = kendaraan;
        this.slot = slot;
        this.waktuMasuk = LocalDateTime.now();
        this.aktif = true;
    }

    public String getIdTiket() {
        return idTiket;
    }

    public Kendaraan getKendaraan() {
        return kendaraan;
    }

    public SlotParkir getSlot() {
        return slot;
    }

    public LocalDateTime getWaktuMasuk() {
        return waktuMasuk;
    }

    public boolean isAktif() {
        return aktif;
    }

    public void setAktif(boolean aktif) {
        this.aktif = aktif;
    }

    public String tampilkanTiket() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
        return "=== TIKET PARKIR MASUK ===\n"
                + "ID Tiket   : " + idTiket + "\n"
                + "Plat Nomor : " + kendaraan.getPlatNomor() + "\n"
                + "Jenis      : " + kendaraan.getJenis() + "\n"
                + "Slot       : " + slot.getKodeSlot() + "\n"
                + "Waktu Masuk: " + waktuMasuk.format(fmt) + "\n"
                + "==========================";
    }
}