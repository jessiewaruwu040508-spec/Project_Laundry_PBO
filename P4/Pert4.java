import java.util.Scanner;

public class Pert4 {

    public static double hitungHarga(double berat, int hargaPerKg) {
        return Math.ceil(berat) * hargaPerKg;
    }

    public static double hitungDiskon(double total) {
        if (total >= 200000) return total * 0.05;
        return 0;
    }

    public static int hargaLayanan(int pilihan) {
        switch (pilihan) {
            case 1:  return 7000;
            case 2:  return 12000;
            case 3:  return 4000;
            default: return 0;
        }
    }

    public static void cetakNota(String nama, double berat, double total, double diskon) {
        System.out.println("\n------------ NOTA ------------");
        System.out.printf("%-12s : %s\n", "Pelanggan", nama);
        System.out.printf("%-12s : %.0f kg\n", "Berat", Math.ceil(berat));
        System.out.printf("%-12s : %.0f\n", "Total", total);
        System.out.printf("%-12s : %.0f\n", "Diskon", diskon);
        System.out.printf("%-12s : %.0f\n", "Bayar", total - diskon);
        System.out.println("------------------------------");
    }

    public static void tambahAntarValue(double total) {
        total = total + 5000;
        System.out.printf("  %-27s : %.0f\n", "Di dalam method (value)", total);
    }

    public static void tambahAntarReference(double[] daftarTotal) {
        for (int i = 0; i < daftarTotal.length; i++) {
            daftarTotal[i] = daftarTotal[i] + 5000;
        }
    }

    public static int jumlahBerat(int[] berat, int n) {
        if (n == 0) return 0;
        return berat[n - 1] + jumlahBerat(berat, n - 1);
    }

    public static void main(String[] args) {
        Scanner ctk = new Scanner(System.in);
        System.out.println("=== SISTEM LAUNDRY ===");
        System.out.print("Nama pelanggan : ");
        String nama = ctk.nextLine();
        System.out.println("Layanan: 1=Reguler  2=Express  3=Setrika saja");
        System.out.print("Pilihan        : ");
        int pilihan = ctk.nextInt();
        int harga = hargaLayanan(pilihan);
        if (harga == 0) {
            System.out.println("Pilihan salah.");
            return;
        }
        System.out.print("Berat (kg)     : ");
        double berat = ctk.nextDouble();

        double total  = hitungHarga(berat, harga);
        double diskon = hitungDiskon(total);
        cetakNota(nama, berat, total, diskon);

        System.out.println("\n[Demo value parameter]");
        double x = total;
        tambahAntarValue(x);
        System.out.printf("  %-27s : %.0f\n", "Setelah method, x tetap", x);

        System.out.println("\n[Demo reference parameter]");
        double[] daftar = {total, 50000, 80000};
        tambahAntarReference(daftar);
        System.out.printf("  %-27s : %.0f\n", "Setelah method, daftar[0]", daftar[0]);

        System.out.println("\n[Demo rekursif]");
        int[] beratMingguan = {3, 5, 2, 4, 6};
        System.out.printf("  %-27s : %d kg\n", "Total berat 5 hari", jumlahBerat(beratMingguan, beratMingguan.length));
    }
}