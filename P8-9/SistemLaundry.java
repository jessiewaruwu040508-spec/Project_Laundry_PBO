import java.util.Scanner;

public class SistemLaundry {
    public static void main(String[] args) {
        Scanner ctk = new Scanner(System.in);

        // Daftar layanan: array bertipe Layanan berisi berbagai subclass (polimorfisme)
        Layanan[] daftarLayanan = {
            new LayananKiloan("Reguler (kg)", 7000),
            new LayananExpress("Express (kg)", 8000),
            new LayananSatuan("Jas / pcs", 25000),
            new LayananMember("Member Kiloan (kg)", 6000)
        };

        Karyawan kasir = new Karyawan("Rina", "081300001111", "Kasir");
        System.out.println("=== SISTEM LAUNDRY ===");
        System.out.println("Kasir bertugas : " + kasir.info());

        System.out.print("\nNama pelanggan : ");
        String nama = ctk.nextLine();
        System.out.print("No HP          : ");
        String hp = ctk.nextLine();
        System.out.print("Member? (y/n)  : ");
        boolean member = ctk.next().equalsIgnoreCase("y");

        System.out.println("\nPilih layanan:");
        for (int i = 0; i < daftarLayanan.length; i++) {
            System.out.printf("%d. %-20s Rp%d\n", i + 1, daftarLayanan[i].getNama(), daftarLayanan[i].getHarga());
        }
        System.out.print("Pilihan : ");
        int pilih = ctk.nextInt();
        if (pilih < 1 || pilih > daftarLayanan.length) {
            System.out.println("Pilihan salah.");
            return;
        }   

        System.out.print("Jumlah (kg / pcs) : ");
        double jumlah = ctk.nextDouble();

        Pelanggan p = new Pelanggan(nama, hp, member);
        Pesanan psn = new Pesanan(p, daftarLayanan[pilih - 1], jumlah);
        psn.cetakNota();

        System.out.println("Jumlah pesanan   : " + Pesanan.getJumlahPesanan());
        System.out.printf("Total pendapatan : Rp%.0f\n", Pesanan.getTotalPendapatan());
    }
}
