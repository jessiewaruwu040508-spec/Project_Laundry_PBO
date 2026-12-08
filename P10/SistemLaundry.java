import java.util.Scanner;

public class SistemLaundry {
    public static void main(String[] args) {
        Scanner ctk = new Scanner(System.in);

        // Array bertipe Layanan berisi bermacam subclass (upcasting)
        Layanan[] daftarLayanan = {
            new LayananKiloan("Reguler", 7000),
            new LayananExpress("Express", 8000),
            new LayananSatuan("Jas", 25000),
            new LayananMember("Member Kiloan", 6000)
        };

        Orang kasir = new Karyawan("Rina", "081300001111", "Kasir");   // upcasting: Karyawan -> Orang
        Pesanan[] daftarPesanan = new Pesanan[20];
        int n = 0;
        int menu;

        System.out.println("=== SISTEM LAUNDRY (P10 - Polymorphism) ===");
        System.out.println("Kasir bertugas : " + kasir.info());

        do {
            System.out.println("\n1. Terima pesanan");
            System.out.println("2. Daftar layanan");
            System.out.println("3. Daftar pesanan");
            System.out.println("4. Demo polymorphism");
            System.out.println("5. Keluar");
            System.out.print("Pilih menu : ");
            menu = ctk.nextInt();
            ctk.nextLine();

            switch (menu) {
                case 1:
                    if (n >= daftarPesanan.length) {
                        System.out.println("Daftar pesanan penuh.");
                        break;
                    }
                    System.out.print("Nama pelanggan : ");
                    String nama = ctk.nextLine();
                    System.out.print("No HP          : ");
                    String hp = ctk.nextLine();
                    System.out.print("Member? (y/n)  : ");
                    boolean member = ctk.nextLine().equalsIgnoreCase("y");

                    for (int i = 0; i < daftarLayanan.length; i++) {
                        System.out.println((i + 1) + ". " + daftarLayanan[i]);   // toString polymorphic
                    }
                    System.out.print("Pilihan layanan : ");
                    int pilih = ctk.nextInt();
                    if (pilih < 1 || pilih > daftarLayanan.length) {
                        ctk.nextLine();
                        System.out.println("Pilihan salah.");
                        break;
                    }
                    System.out.print("Jumlah (kg / pcs) : ");
                    double jumlah = ctk.nextDouble();
                    ctk.nextLine();

                    Pelanggan p = new Pelanggan(nama, hp, member);
                    daftarPesanan[n] = new Pesanan(p, daftarLayanan[pilih - 1], jumlah);
                    daftarPesanan[n].cetakNota(kasir);    // overloading: versi dengan parameter
                    n++;
                    break;

                case 2:
                    System.out.println("\n--- Daftar Layanan ---");
                    for (Layanan l : daftarLayanan) {
                        System.out.println(l);
                    }
                    break;

                case 3:
                    System.out.println("\n--- Daftar Pesanan ---");
                    if (n == 0) System.out.println("(belum ada pesanan)");
                    for (int i = 0; i < n; i++) {
                        System.out.println(daftarPesanan[i].ringkas());
                    }
                    System.out.println("Jumlah pesanan   : " + Pesanan.getJumlahPesanan());
                    System.out.printf("Total pendapatan : Rp%.0f\n", Pesanan.getTotalPendapatan());
                    break;

                case 4:
                    DemoPolimorfisme.jalankan(daftarLayanan);
                    break;

                case 5:
                    System.out.println("Terima kasih.");
                    break;

                default:
                    System.out.println("Menu tidak tersedia.");
            }
        } while (menu != 5);
    }
}
