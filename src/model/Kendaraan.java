package model;

public class Kendaraan {
    private String platNomor;
    private String jenis; // "Motor" atau "Mobil"

    public Kendaraan(String platNomor, String jenis) {
        this.platNomor = platNomor.toUpperCase();
        this.jenis = jenis;
    }

    public String getPlatNomor() {
        return platNomor;
    }

    public String getJenis() {
        return jenis;
    }

    // Sesuai langkah 6 di Sequence Diagram: Kendaraan -> buatTiket() -> TiketParkir
    public TiketParkir buatTiket(String idTiket, SlotParkir slot) {
        slot.setTersedia(false);
        return new TiketParkir(idTiket, this, slot);
    }
}