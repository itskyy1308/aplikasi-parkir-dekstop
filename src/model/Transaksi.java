package model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transaksi {
    private String idTransaksi;
    private TiketParkir tiket;
    private LocalDateTime waktuKeluar;
    private long durasiJam;
    private double totalBiaya;
    private double uangBayar;
    private double kembalian;

    public Transaksi(String idTransaksi, TiketParkir tiket, LocalDateTime waktuKeluar,
                     long durasiJam, double totalBiaya, double uangBayar, double kembalian) {
        this.idTransaksi = idTransaksi;
        this.tiket = tiket;
        this.waktuKeluar = waktuKeluar;
        this.durasiJam = durasiJam;
        this.totalBiaya = totalBiaya;
        this.uangBayar = uangBayar;
        this.kembalian = kembalian;
    }

    public double getTotalBiaya() {
        return totalBiaya;
    }

    public String konfirmasiSelesai() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
        return "=== STRUK PEMBAYARAN PARKIR ===\n"
                + "ID Transaksi : " + idTransaksi + "\n"
                + "ID Tiket     : " + tiket.getIdTiket() + "\n"
                + "Plat Nomor   : " + tiket.getKendaraan().getPlatNomor() + "\n"
                + "Jenis        : " + tiket.getKendaraan().getJenis() + "\n"
                + "Waktu Masuk  : " + tiket.getWaktuMasuk().format(fmt) + "\n"
                + "Waktu Keluar : " + waktuKeluar.format(fmt) + "\n"
                + "Durasi       : " + durasiJam + " jam\n"
                + "Total Biaya  : Rp " + totalBiaya + "\n"
                + "Uang Bayar   : Rp " + uangBayar + "\n"
                + "Kembalian    : Rp " + kembalian + "\n"
                + "Status       : TRANSAKSI SELESAI\n"
                + "===============================";
    }
}
