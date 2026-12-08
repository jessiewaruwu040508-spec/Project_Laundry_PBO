// SUPERCLASS Orang. P11: setter melempar exception (throw) jika data tidak valid
public class Orang {
    protected String nama;
    protected String noHp;

    public Orang(String nama, String noHp) {
        setNama(nama);          // lewat setter agar ikut divalidasi
        setNoHp(noHp);
    }

    public String getNama() { return nama; }
    public String getNoHp() { return noHp; }

    // THROW: melontarkan IllegalArgumentException bila argumen tidak sesuai
    public void setNama(String nama) {
        if (nama == null || nama.trim().isEmpty()) {
            throw new IllegalArgumentException("Nama tidak boleh kosong.");
        }
        this.nama = nama;
    }

    public void setNoHp(String noHp) {
        if (noHp == null || noHp.length() < 10 || !noHp.matches("\\d+")) {
            throw new IllegalArgumentException("Nomor HP minimal 10 digit dan hanya berisi angka.");
        }
        this.noHp = noHp;
    }

    public String info() {
        return nama + " (" + noHp + ")";
    }
}
