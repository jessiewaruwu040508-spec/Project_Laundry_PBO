// Multilevel: Layanan -> LayananKiloan -> LayananExpress
public class LayananExpress extends LayananKiloan {
    public LayananExpress(String nama, int harga) {
        super(nama, harga);
    }

    @Override
    public double hitungBiaya(double kg) {
        return super.hitungBiaya(kg) * 1.5;      // tarif kiloan + 50% biaya kilat
    }

    @Override
    public String deskripsi() {
        return nama + " - Rp" + harga + "/kg + 50% (selesai 1 hari)";
    }
}
