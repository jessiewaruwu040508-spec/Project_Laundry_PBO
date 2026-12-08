// MULTILEVEL: Layanan -> LayananKiloan -> LayananExpress
public class LayananExpress extends LayananKiloan {
    public LayananExpress(String nama, int harga) {
        super(nama, harga);
    }

    @Override
    public double hitungBiaya(double kg) {
        return super.hitungBiaya(kg) * 1.5;   // tarif kiloan + 50% biaya kilat
    }
}
