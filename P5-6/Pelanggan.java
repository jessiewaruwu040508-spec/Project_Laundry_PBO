// PERTEMUAN 5-6 - Encapsulation
// Class Pelanggan: atribut private, diakses lewat getter & setter
public class Pelanggan {
    private String nama;
    private String noHp;

    // Constructor: nama sama dengan class, tanpa return type
    public Pelanggan(String nama, String noHp) {
        this.nama = nama;
        this.noHp = noHp;
    }

    // Getter (read only)
    public String getNama() { return nama; }
    public String getNoHp() { return noHp; }

    // Setter (write) + validasi
    public void setNama(String nama) {
        if (nama != null && !nama.trim().isEmpty()) {
            this.nama = nama;
        } else {
            System.out.println("Nama tidak boleh kosong.");
        }
    }

    public void setNoHp(String noHp) {
        if (noHp.length() >= 10) {
            this.noHp = noHp;
        } else {
            System.out.println("Nomor HP minimal 10 digit.");
        }
    }
}
