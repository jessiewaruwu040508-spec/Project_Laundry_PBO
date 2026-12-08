// Sama seperti P5-6 (tidak berubah)
public class Pelanggan {
    private String nama;
    private String noHp;

    public Pelanggan(String nama, String noHp) {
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
}
