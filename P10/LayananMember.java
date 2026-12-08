// extends LayananKiloan + implements BisaDiskon
public class LayananMember extends LayananKiloan implements BisaDiskon {
    public LayananMember(String nama, int harga) {
        super(nama, harga);
    }

    @Override
    public double hitungDiskon(double total) {
        return total * 0.10;
    }

    @Override
    public String deskripsi() {
        return nama + " - Rp" + harga + "/kg, diskon member 10%";
    }
}
