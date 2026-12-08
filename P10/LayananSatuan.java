// Subclass: dihitung per pcs (jas, selimut, dll)
public class LayananSatuan extends Layanan {
    public LayananSatuan(String nama, int harga) {
        super(nama, harga);
    }

    @Override
    public double hitungBiaya(double pcs) {
        return harga * (int) pcs;
    }

    @Override
    public String deskripsi() {
        return nama + " - Rp" + harga + "/pcs (hitungan per potong)";
    }
}
