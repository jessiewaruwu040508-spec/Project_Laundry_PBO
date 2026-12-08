// PERTEMUAN 11 - Exception Handling
// Pesanan sekarang MELONTARKAN exception (throw) saat data tidak valid,
// dan method rata-rata melempar ArithmeticException bila belum ada pesanan.
public class Pesanan {
    private static int jumlahPesanan = 0;
    private static double totalPendapatan = 0;

    private int nomor;
    private Pelanggan pelanggan;
    private Layanan layanan;
    private double jumlah;

    public Pesanan(Pelanggan pelanggan, Layanan layanan, double jumlah) {
        // Validasi DULU sebelum counter bertambah, supaya pesanan gagal tidak ikut terhitung
        if (pelanggan == null || layanan == null) {
            throw new IllegalArgumentException("Pelanggan dan layanan tidak boleh kosong.");
        }
        setJumlah(jumlah);               // bisa melempar IllegalArgumentException

        jumlahPesanan++;
        this.nomor = jumlahPesanan;
        this.pelanggan = pelanggan;
        this.layanan = layanan;
        totalPendapatan += hitungBayar();
    }

    public static int getJumlahPesanan() { return jumlahPesanan; }
    public static double getTotalPendapatan() { return totalPendapatan; }

    // THROW: rata-rata per pesanan tidak bisa dihitung jika belum ada pesanan
    public static double getRataRata() {
        if (jumlahPesanan == 0) {
            throw new ArithmeticException("Belum ada pesanan, rata-rata tidak bisa dihitung.");
        }
        return totalPendapatan / jumlahPesanan;
    }

    public int getNomor() { return nomor; }
    public Pelanggan getPelanggan() { return pelanggan; }
    public Layanan getLayanan() { return layanan; }

    // THROW: jumlah harus lebih dari 0
    public void setJumlah(double jumlah) {
        if (jumlah <= 0) {
            throw new IllegalArgumentException("Jumlah harus lebih dari 0.");
        }
        this.jumlah = jumlah;
    }

    public double hitungTotal() { return layanan.hitungBiaya(jumlah); }

    public double hitungDiskon() {
        double total = hitungTotal();
        double diskon = (total >= 200000) ? total * 0.05 : 0;
        if (layanan instanceof BisaDiskon) {
            diskon = ((BisaDiskon) layanan).hitungDiskon(total);
        }
        return diskon;
    }

    public double hitungBayar() { return hitungTotal() - hitungDiskon(); }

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

    public void cetakNota(Orang kasir) {
        cetakNota();
        System.out.println("Dilayani oleh : " + kasir.info());
    }

    public String ringkas() {
        return "#" + nomor + " " + pelanggan.getNama() + " | " + layanan.getNama()
               + " | Rp" + (long) hitungBayar();
    }
}
