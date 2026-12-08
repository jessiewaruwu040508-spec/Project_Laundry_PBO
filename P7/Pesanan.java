// PERTEMUAN 7: ditambah variabel static & method static
public class Pesanan {
    // VARIABEL STATIC: milik class, dipakai bersama oleh semua objek
    private static int jumlahPesanan = 0;
    private static double totalPendapatan = 0;

    private int nomor;                 // variabel instance: tiap objek punya sendiri
    private Pelanggan pelanggan;
    private String jenisLayanan;
    private double berat;
    private int hargaPerKg;

    public Pesanan(Pelanggan pelanggan, String jenisLayanan, double berat, int hargaPerKg) {
        jumlahPesanan++;               // setiap objek baru menambah counter bersama
        this.nomor = jumlahPesanan;
        this.pelanggan = pelanggan;
        this.jenisLayanan = jenisLayanan;
        setBerat(berat);
        this.hargaPerKg = hargaPerKg;
        totalPendapatan += hitungTotal() - hitungDiskon();
    }

    // METHOD STATIC: dipanggil lewat nama class (Pesanan.getJumlahPesanan())
    public static int getJumlahPesanan() { return jumlahPesanan; }
    public static double getTotalPendapatan() { return totalPendapatan; }

    public int getNomor() { return nomor; }
    public Pelanggan getPelanggan() { return pelanggan; }
    public String getJenisLayanan() { return jenisLayanan; }
    public double getBerat() { return berat; }
    public int getHargaPerKg() { return hargaPerKg; }

    public void setBerat(double berat) {
        if (berat > 0) this.berat = berat;
        else System.out.println("Berat harus lebih dari 0, nilai tidak diubah.");
    }

    public double hitungTotal() { return Math.ceil(berat) * hargaPerKg; }

    public double hitungDiskon() {
        double total = hitungTotal();
        return (total >= 200000) ? total * 0.05 : 0;
    }

    public void cetakNota() {
        System.out.println("\n------------ NOTA #" + nomor + " ------------");
        System.out.printf("%-12s : %s (%s)\n", "Pelanggan", pelanggan.getNama(), pelanggan.getNoHp());
        System.out.printf("%-12s : %s\n", "Layanan", jenisLayanan);
        System.out.printf("%-12s : %.0f kg\n", "Berat", Math.ceil(berat));
        System.out.printf("%-12s : %10.0f\n", "Total", hitungTotal());
        System.out.printf("%-12s : %10.0f\n", "Diskon", hitungDiskon());
        System.out.printf("%-12s : %10.0f\n", "Bayar", hitungTotal() - hitungDiskon());
        System.out.println("------------------------------");
    }
}
