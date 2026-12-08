import java.util.Scanner;

public class Pert3 {
    public static void main(String[] args) {
        Scanner ctk = new Scanner(System.in);

        System.out.println("=== SISTEM LAUNDRY ===");
        System.out.print("Nama pelanggan : ");
        String nama = ctk.nextLine();

        System.out.println("Pilih layanan: 1=Reguler  2=Express  3=Setrika saja");
        System.out.print("Pilihan : ");
        int pilihan = ctk.nextInt();

        String namaLayanan;
        int hargaPerKg;
        switch (pilihan) {
            case 1: namaLayanan = "Reguler";      hargaPerKg = 7000;  break;
            case 2: namaLayanan = "Express";      hargaPerKg = 12000; break;
            case 3: namaLayanan = "Setrika saja"; hargaPerKg = 4000;  break;
            default:
                System.out.println("Pilihan layanan salah, program berhenti.");
                return;
        }

        System.out.print("Berat cucian (kg) : ");
        double berat = ctk.nextDouble();

        if (berat <= 0) {
            System.out.println("Berat harus lebih dari 0.");
            return;
        }

        double beratHitung = Math.ceil(berat);
        long total = (long) (beratHitung * hargaPerKg);

        long diskon;
        if (total >= 200000)
            diskon = (long) (0.05 * total);
        else
            diskon = 0;
        long bayarAkhir = total - diskon;

        String level;
        if (bayarAkhir >= 200000)      level = "GOLD";
        else if (bayarAkhir >= 100000) level = "SILVER";
        else                           level = "REGULER";

        String antar = (beratHitung >= 5) ? "Gratis antar" : "Ambil sendiri";

        System.out.println("\n------------ NOTA ------------");
        System.out.printf("%-15s : %s\n", "Pelanggan", nama);
        System.out.printf("%-15s : %s\n", "Layanan", namaLayanan);
        System.out.printf("%-15s : %.0f kg\n", "Berat dihitung", beratHitung);
        System.out.printf("%-15s : %10d\n", "Total", total);
        System.out.printf("%-15s : %10d\n", "Diskon", diskon);
        System.out.printf("%-15s : %10d\n", "Bayar", bayarAkhir);
        System.out.printf("%-15s : %s\n", "Level", level);
        System.out.printf("%-15s : %s\n", "Pengambilan", antar);
        System.out.println("------------------------------");
    }
}
