// PERTEMUAN 8-9 - Inheritance
// SUPERCLASS: Orang (kelas induk untuk Pelanggan dan Karyawan)
public class Orang {
    protected String nama;      // protected: bisa diakses kelas turunan
    protected String noHp;

    public Orang(String nama, String noHp) {
        this.nama = nama;
        this.noHp = noHp;
    }

    public String getNama() { return nama; }
    public String getNoHp() { return noHp; }

    public void setNama(String nama) {
        if (nama != null && !nama.trim().isEmpty()) this.nama = nama;
        else System.out.println("Nama tidak boleh kosong.");
    }

    public void setNoHp(String noHp) {
        if (noHp.length() >= 10) this.noHp = noHp;
        else System.out.println("Nomor HP minimal 10 digit.");
    }

    public String info() {
        return nama + " (" + noHp + ")";
    }
}
