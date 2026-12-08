// PERTEMUAN 10 - Polymorphism
// SUPERCLASS Layanan: method hitungBiaya() dan deskripsi() akan di-override
// oleh setiap subclass -> satu nama method, banyak "bentuk" perilaku.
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

    // OVERLOADING: nama sama (hitungBiaya), parameter berbeda -> dipilih saat kompilasi
    public double hitungBiaya(double jumlah, boolean antar) {
        double biaya = hitungBiaya(jumlah);      // memakai versi override milik subclass
        return antar ? biaya + 5000 : biaya;     // biaya antar Rp5.000
    }

    public String deskripsi() {
        return nama + " - Rp" + harga + " (tarif dasar)";
    }

    // toString() milik class Object di-override, sehingga
    // System.out.println(objekLayanan) otomatis memanggil deskripsi() yang sesuai
    @Override
    public String toString() {
        return deskripsi();
    }
}
