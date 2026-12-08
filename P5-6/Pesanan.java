// Class Pesanan: membungkus data dan perilaku satu transaksi laundry
public class Pesanan {
    private Pelanggan pelanggan;
    private String jenisLayanan;
    private double berat;
    private int hargaPerKg;

    public Pesanan(Pelanggan pelanggan, String jenisLayanan, double berat, int hargaPerKg) {
        this.pelanggan = pelanggan;
        this.jenisLayanan = jenisLayanan;
        setBerat(berat);               // lewat setter supaya ikut divalidasi
        this.hargaPerKg = hargaPerKg;
    }

    // Getter
    public Pelanggan getPelanggan() { return pelanggan; }
    public String getJenisLayanan() { return jenisLayanan; }
    public double getBerat() { return berat; }
    public int getHargaPerKg() { return hargaPerKg; }

    // Setter dengan validasi (data terlindungi)
    public void setBerat(double berat) {
        if (berat > 0) {
            this.berat = berat;
        } else {
            System.out.println("Berat harus lebih dari 0, nilai tidak diubah.");
        }
    }

    // Method perilaku
    public double hitungTotal() {
        return Math.ceil(berat) * hargaPerKg;
    }

    public double hitungDiskon() {
        double total = hitungTotal();
        return (total >= 200000) ? total * 0.05 : 0;
    }

    public void cetakNota() {
        System.out.println("\n------------ NOTA ------------");
        System.out.printf("%-12s : %s (%s)\n", "Pelanggan", pelanggan.getNama(), pelanggan.getNoHp());
        System.out.printf("%-12s : %s\n", "Layanan", jenisLayanan);
        System.out.printf("%-12s : %.0f kg\n", "Berat", Math.ceil(berat));
        System.out.printf("%-12s : %10.0f\n", "Total", hitungTotal());
        System.out.printf("%-12s : %10.0f\n", "Diskon", hitungDiskon());
        System.out.printf("%-12s : %10.0f\n", "Bayar", hitungTotal() - hitungDiskon());
        System.out.println("------------------------------");
    }
}
