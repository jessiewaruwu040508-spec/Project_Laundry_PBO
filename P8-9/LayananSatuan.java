// Subclass lain dari Layanan (Hierarchical): dihitung per pcs (jas, selimut, dll)
public class LayananSatuan extends Layanan {
    public LayananSatuan(String nama, int harga) {
        super(nama, harga);
    }

    @Override
    public double hitungBiaya(double pcs) {
        return harga * (int) pcs;
    }
}
