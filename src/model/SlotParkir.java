package model;

public class SlotParkir {
    private String kodeSlot;
    private String kategori; // "Motor" atau "Mobil"
    private boolean tersedia;

    public SlotParkir(String kodeSlot, String kategori) {
        this.kodeSlot = kodeSlot;
        this.kategori = kategori;
        this.tersedia = true;
    }

    public String getKodeSlot() {
        return kodeSlot;
    }

    public String getKategori() {
        return kategori;
    }

    public boolean isTersedia() {
        return tersedia;
    }

    public void setTersedia(boolean tersedia) {
        this.tersedia = tersedia;
    }

    @Override
    public String toString() {
        return kodeSlot + " (" + kategori + ") - " + (tersedia ? "Tersedia" : "Terisi");
    }
}