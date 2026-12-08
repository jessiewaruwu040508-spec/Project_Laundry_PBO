// SUBCLASS kedua dari Orang -> Hierarchical Inheritance (Pelanggan & Karyawan)
public class Karyawan extends Orang {
    private String posisi;

    public Karyawan(String nama, String noHp, String posisi) {
        super(nama, noHp);
        this.posisi = posisi;
    }

    public String getPosisi() { return posisi; }

    @Override
    public String info() {
        return super.info() + " - " + posisi;
    }
}
