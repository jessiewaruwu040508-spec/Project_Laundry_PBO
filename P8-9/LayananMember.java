// MULTIPLE INHERITANCE (via interface): extends LayananKiloan + implements BisaDiskon
public class LayananMember extends LayananKiloan implements BisaDiskon {
    public LayananMember(String nama, int harga) {
        super(nama, harga);
    }

    @Override
    public double hitungDiskon(double total) {
        return total * 0.10;                   // member dapat diskon 10%
    }
}
