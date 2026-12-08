// Pesanan kini memakai objek Layanan (polimorfisme: tipe Layanan, isinya bisa subclass apa saja)
public class Pesanan {
    private static int jumlahPesanan = 0;
    private static double totalPendapatan = 0;

    private int nomor;
    private Pelanggan pelanggan;
    private Layanan layanan;
    private double jumlah;          // kg atau pcs sesuai layanan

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

    public void setJumlah(double jumlah) {
        if (jumlah > 0) this.jumlah = jumlah;
        else System.out.println("Jumlah harus lebih dari 0, nilai tidak diubah.");
    }

    public double hitungTotal() {
        return layanan.hitungBiaya(jumlah);       // method yang dipanggil mengikuti jenis objek aslinya
    }

    public double hitungDiskon() {
        double total = hitungTotal();
        double diskon = (total >= 200000) ? total * 0.05 : 0;
        if (layanan instanceof BisaDiskon) {       // layanan member punya diskon sendiri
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
}
