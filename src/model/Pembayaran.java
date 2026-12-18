package model;

import java.time.Duration;
import java.time.LocalDateTime;

public class Pembayaran {
    private TiketParkir tiket;
    private LocalDateTime waktuKeluar;
    private long durasiJam;
    private double totalBiaya;

    public Pembayaran(TiketParkir tiket) {
        this.tiket = tiket;
        this.waktuKeluar = LocalDateTime.now();
    }

    public double hitungBiaya() {
        long menit = Duration.between(tiket.getWaktuMasuk(), waktuKeluar).toMinutes();
        this.durasiJam = Math.max(1, (long) Math.ceil(menit / 60.0));

        double tarifPerJam = tiket.getKendaraan().getJenis().equalsIgnoreCase("Mobil") ? 5000 : 2000;
        this.totalBiaya = durasiJam * tarifPerJam;
        return totalBiaya;
    }

    public Transaksi bayar(String idTransaksi, double uangBayar) {
        if (uangBayar < totalBiaya) {
            return null;
        }
        double kembalian = uangBayar - totalBiaya;
        tiket.setAktif(false);
        tiket.getSlot().setTersedia(true);
        return new Transaksi(idTransaksi, tiket, waktuKeluar, durasiJam, totalBiaya, uangBayar, kembalian);
    }

    public double getTotalBiaya() {
        return totalBiaya;
    }

    public long getDurasiJam() {
        return durasiJam;
    }
}
