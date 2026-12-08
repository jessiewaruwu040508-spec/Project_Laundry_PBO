// SUPERCLASS: Layanan (kode umum untuk semua jenis layanan laundry)
public class Layanan {
    protected String nama;
    protected int harga;      // harga per kg / per pcs

    public Layanan(String nama, int harga) {
        this.nama = nama;
        this.harga = harga;
    }

    public String getNama() { return nama; }
    public int getHarga() { return harga; }

    // Method yang akan di-override oleh subclass
    public double hitungBiaya(double jumlah) {
        return harga * jumlah;
    }
}
