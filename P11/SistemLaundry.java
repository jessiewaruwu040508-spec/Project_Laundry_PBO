import java.util.InputMismatchException;
import java.util.Scanner;

// PERTEMUAN 11 - Exception Handling
// Perkembangan dari P10: input yang salah tidak lagi membuat program berhenti,
// melainkan ditangani dengan try-catch, ditanya ulang dengan while(true) + break.
public class SistemLaundry {

    // try-catch + while(true): ulangi sampai pengguna memasukkan bilangan bulat
    static int bacaInt(Scanner ctk, String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                int nilai = ctk.nextInt();
                ctk.nextLine();                       // buang sisa Enter
                return nilai;                         // valid -> keluar dari perulangan
            } catch (InputMismatchException e) {
                System.out.println("Input harus berupa bilangan bulat.");
                ctk.nextLine();                       // kosongkan papan ketik
            }
        }
    }

    // Sama, untuk bilangan desimal
    static double bacaDouble(Scanner ctk, String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                double nilai = ctk.nextDouble();
                ctk.nextLine();
                return nilai;
            } catch (InputMismatchException e) {
                System.out.println("Input harus berupa angka.");
                ctk.nextLine();
            }
        }
    }

    public static void main(String[] args) {
        Scanner ctk = new Scanner(System.in);

        Layanan[] daftarLayanan = {
            new LayananKiloan("Reguler", 7000),
            new LayananExpress("Express", 8000),
            new LayananSatuan("Jas", 25000),
            new LayananMember("Member Kiloan", 6000)
        };

        Orang kasir = new Karyawan("Rina", "081300001111", "Kasir");
        Pesanan[] daftarPesanan = new Pesanan[20];
        int n = 0;
        int menu = 0;

        System.out.println("=== SISTEM LAUNDRY (P11 - Exception Handling) ===");
        System.out.println("Kasir bertugas : " + kasir.info());

        // try ... finally: Scanner selalu ditutup walau terjadi exception tak terduga
        try {
            do {
                System.out.println("\n1. Terima pesanan");
                System.out.println("2. Daftar layanan");
                System.out.println("3. Daftar pesanan");
                System.out.println("4. Demo polymorphism");
                System.out.println("5. Demo exception handling");
                System.out.println("6. Keluar");
                menu = bacaInt(ctk, "Pilih menu : ");

                // catch (Exception e): jaring pengaman untuk kesalahan yang tidak terduga
                try {
                    switch (menu) {
                        case 1:
                            if (n >= daftarPesanan.length) {
                                System.out.println("Daftar pesanan penuh.");
                                break;
                            }

                            // --- Data pelanggan: ulangi sampai valid (exception dari setter Orang) ---
                            Pelanggan p;
                            while (true) {
                                System.out.print("Nama pelanggan : ");
                                String nama = ctk.nextLine();
                                System.out.print("No HP          : ");
                                String hp = ctk.nextLine();
                                System.out.print("Member? (y/n)  : ");
                                boolean member = ctk.nextLine().equalsIgnoreCase("y");
                                try {
                                    p = new Pelanggan(nama, hp, member);
                                    break;
                                } catch (IllegalArgumentException e) {
                                    System.out.println("Data tidak valid: " + e.getMessage() + "\n");
                                }
                            }

                            // --- Pilih layanan: index di luar array -> ArrayIndexOutOfBoundsException ---
                            for (int i = 0; i < daftarLayanan.length; i++) {
                                System.out.println((i + 1) + ". " + daftarLayanan[i]);
                            }
                            Layanan layananDipilih = null;
                            while (true) {
                                int pilih = bacaInt(ctk, "Pilihan layanan : ");
                                try {
                                    layananDipilih = daftarLayanan[pilih - 1];
                                    break;
                                } catch (ArrayIndexOutOfBoundsException e) {
                                    System.out.println("Pilihan harus 1 sampai " + daftarLayanan.length
                                                       + " (" + e.getMessage() + ")");
                                }
                            }

                            // --- Jumlah: setter Pesanan melempar IllegalArgumentException jika <= 0 ---
                            while (true) {
                                double jumlah = bacaDouble(ctk, "Jumlah (kg / pcs) : ");
                                try {
                                    daftarPesanan[n] = new Pesanan(p, layananDipilih, jumlah);
                                    break;
                                } catch (IllegalArgumentException e) {
                                    System.out.println("Gagal membuat pesanan: " + e.getMessage());
                                }
                            }

                            daftarPesanan[n].cetakNota(kasir);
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
                            // ArithmeticException dilempar oleh getRataRata() jika belum ada pesanan
                            try {
                                System.out.printf("Rata-rata/pesanan: Rp%.0f\n", Pesanan.getRataRata());
                            } catch (ArithmeticException e) {
                                System.out.println("Rata-rata/pesanan: -  (" + e.getMessage() + ")");
                            }
                            break;

                        case 4:
                            DemoPolimorfisme.jalankan(daftarLayanan);
                            break;

                        case 5:
                            DemoException.jalankan(daftarLayanan);
                            break;

                        case 6:
                            System.out.println("Terima kasih.");
                            break;

                        default:
                            System.out.println("Menu tidak tersedia.");
                    }
                } catch (Exception e) {
                    System.out.println("\nTerjadi kesalahan tak terduga.");
                    System.out.println("Nama kelas Exception : " + e.getClass().getSimpleName());
                    System.out.println("Pesan                : " + e.getMessage());
                }
            } while (menu != 6);
        } finally {
            ctk.close();
            System.out.println("Program selesai (blok finally dijalankan).");
        }
    }
}
