// Pesanan memakai tipe Layanan (superclass). Objek aslinya bisa subclass apa saja.
// Method hitungBiaya() yang dijalankan ditentukan saat program berjalan (dynamic binding).
public class Pesanan {
    private static int jumlahPesanan = 0;
    private static double totalPendapatan = 0;

    private int nomor;
    private Pelanggan pelanggan;
    private Layanan layanan;          // UPCASTING: tipe Layanan, isi bisa LayananExpress, dll
    private double jumlah;

    public Pesanan(Pelanggan pelanggan, Layanan layanan, double jumlah) {
        jumlahPesanan++;
        this.nomor = jumlahPesanan;
        this.pelanggan = pelanggan;
        this.layanan = layanan;
        setJumlah(jumlah);
        totalPendapatan += hitungBayar();
    }

    public static int getJumlahPesanan() { return jumlahPesanan; }
    public static double getTotalPendapatan() { return totalPendapatan; }

    public int getNomor() { return nomor; }
    public Pelanggan getPelanggan() { return pelanggan; }
    public Layanan getLayanan() { return layanan; }

    public void setJumlah(double jumlah) {
        if (jumlah > 0) this.jumlah = jumlah;
        else System.out.println("Jumlah harus lebih dari 0, nilai tidak diubah.");
    }

    public double hitungTotal() {
        return layanan.hitungBiaya(jumlah);       // POLYMORPHISM (overriding)
    }

    public double hitungDiskon() {
        double total = hitungTotal();
        double diskon = (total >= 200000) ? total * 0.05 : 0;
        if (layanan instanceof BisaDiskon) {
            diskon = ((BisaDiskon) layanan).hitungDiskon(total);   // DOWNCASTING
        }
        return diskon;
    }

    public double hitungBayar() { return hitungTotal() - hitungDiskon(); }

    // OVERLOADING #1: cetakNota() tanpa parameter
    public void cetakNota() {
        System.out.println("\n------------ NOTA #" + nomor + " ------------");
        System.out.printf("%-12s : %s\n", "Pelanggan", pelanggan.info());
        System.out.printf("%-12s : %s\n", "Layanan", layanan.getNama());
        System.out.printf("%-12s : %.0f\n", "Jumlah", jumlah);
        System.out.printf("%-12s : %10.0f\n", "Total", hitungTotal());
        System.out.printf("%-12s : %10.0f\n", "Diskon", hitungDiskon());
        System.out.printf("%-12s : %10.0f\n", "Bayar", hitungBayar());
        System.out.println("------------------------------");
    }

    // OVERLOADING #2: nama sama, parameter berbeda (menerima Orang/Karyawan kasir)
    public void cetakNota(Orang kasir) {
        cetakNota();
        System.out.println("Dilayani oleh : " + kasir.info());   // info() polymorphic
    }

    public String ringkas() {
        return "#" + nomor + " " + pelanggan.getNama() + " | " + layanan.getNama()
               + " | Rp" + (long) hitungBayar();
    }
}
