// Subclass: dihitung per kg, berat dibulatkan ke atas
public class LayananKiloan extends Layanan {
    public LayananKiloan(String nama, int harga) {
        super(nama, harga);
    }

    @Override
    public double hitungBiaya(double kg) {
        return Math.ceil(kg) * harga;
    }

    @Override
    public String deskripsi() {
        return nama + " - Rp" + harga + "/kg (berat dibulatkan ke atas)";
    }
}
