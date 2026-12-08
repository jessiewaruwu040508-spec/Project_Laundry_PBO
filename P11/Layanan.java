// SUPERCLASS Layanan (polymorphism: hitungBiaya & deskripsi di-override subclass)
public class Layanan {
    protected String nama;
    protected int harga;

    public Layanan(String nama, int harga) {
        this.nama = nama;
        this.harga = harga;
    }

    public String getNama() { return nama; }
    public int getHarga() { return harga; }

    public double hitungBiaya(double jumlah) {
        return harga * jumlah;
    }

    // OVERLOADING: parameter berbeda
    public double hitungBiaya(double jumlah, boolean antar) {
        double biaya = hitungBiaya(jumlah);
        return antar ? biaya + 5000 : biaya;
    }

    public String deskripsi() {
        return nama + " - Rp" + harga + " (tarif dasar)";
    }

    @Override
    public String toString() {
        return deskripsi();
    }
}
