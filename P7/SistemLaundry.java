import java.util.Scanner;

// P7: bisa input banyak pesanan, memakai counter static, dan menjalankan demo memory
public class SistemLaundry {
    public static void main(String[] args) {
        Scanner ctk = new Scanner(System.in);
        Pesanan[] daftar = new Pesanan[10];
        int n = 0;
        String lagi;

        System.out.println("=== SISTEM LAUNDRY ===");
        do {
            System.out.print("Nama pelanggan : ");
            String nama = ctk.nextLine();
            System.out.print("No HP          : ");
            String hp = ctk.nextLine();
            System.out.println("Layanan: 1=Reguler  2=Express  3=Setrika saja");
            System.out.print("Pilihan : ");
            int pilihan = ctk.nextInt();

            String layanan; int harga;
            switch (pilihan) {
                case 1: layanan = "Reguler";      harga = 7000;  break;
                case 2: layanan = "Express";      harga = 12000; break;
                case 3: layanan = "Setrika saja"; harga = 4000;  break;
                default:
                    System.out.println("Pilihan salah, pesanan dibatalkan.");
                    layanan = null; harga = 0;
            }
            if (layanan != null) {
                System.out.print("Berat (kg) : ");
                double berat = ctk.nextDouble();
                daftar[n] = new Pesanan(new Pelanggan(nama, hp), layanan, berat, harga);
                daftar[n].cetakNota();
                n++;
            }
            System.out.print("Tambah pesanan lagi? (y/n) : ");
            lagi = ctk.next();
            ctk.nextLine();   // buang sisa Enter agar nextLine() berikutnya tidak terlewat
        } while (lagi.equalsIgnoreCase("y") && n < daftar.length);

        // Memanggil member static lewat nama class
        System.out.println("\n===== REKAP =====");
        System.out.println("Jumlah pesanan  : " + Pesanan.getJumlahPesanan());
        System.out.printf("Total pendapatan: Rp%.0f\n", Pesanan.getTotalPendapatan());

        MemoryDemo.jalankan();
    }
}
