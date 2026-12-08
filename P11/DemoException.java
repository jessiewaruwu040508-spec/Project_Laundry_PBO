// PERTEMUAN 11 - Demo semua jenis Exception Handling dari modul
public class DemoException {

    // THROWS: method menyatakan bahwa ia bisa melontarkan Exception ke pemanggil
    public static double hitungBayarAman(Layanan l, double jumlah) throws Exception {
        if (jumlah <= 0) {
            throw new Exception("Jumlah untuk " + l.getNama() + " harus lebih dari 0.");
        }
        return l.hitungBiaya(jumlah);
    }

    // CATCH lalu THROW ULANG (rethrow): ditangani di sini, lalu dilempar lagi ke pemanggil
    public static double hitungBayarLog(Layanan l, double jumlah) throws Exception {
        try {
            return hitungBayarAman(l, jumlah);
        } catch (Exception e) {
            System.out.println("  [di hitungBayarLog] Terjadi Exception: " + e.getMessage());
            throw e;                       // pelontaran exception kembali
        }
    }

    private static Pelanggan cariPelanggan(String nama) {
        return null;
    }

    public static void jalankan(Layanan[] daftar) {

        // 1. try ... catch (satu jenis exception)
        System.out.println("\n===== 1. try-catch: ArrayIndexOutOfBoundsException =====");
        int[] beratHarian = {3, 5, 2, 4, 6};
        try {
            System.out.println("Berat hari ke-6 = " + beratHarian[5]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Index 5 tidak valid. Pesan: " + e.getMessage());
        }

        // 2. Multi-catch: beberapa catch untuk beberapa jenis exception
        System.out.println("\n===== 2. Multi-catch =====");
        String[] masukan = {"abc", "7", "2"};
        for (String teks : masukan) {
            try {
                int idx = Integer.parseInt(teks);                    // bisa NumberFormatException
                System.out.println("Layanan ke-" + idx + " = " + daftar[idx].getNama());  // bisa ArrayIndexOutOfBounds
            } catch (NumberFormatException e) {
                System.out.println("\"" + teks + "\" bukan bilangan.");
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println(teks + " di luar daftar layanan (0 sampai " + (daftar.length - 1) + ").");
            }
        }

        // 2b. Satu catch untuk banyak jenis exception (multi-catch dengan tanda |)
        try {
            Object o = "teks";
            Integer angka = (Integer) o;                             // ClassCastException
            System.out.println("Angka = " + angka);
        } catch (ClassCastException | NullPointerException e) {
            System.out.println("Multi-catch (|) menangkap: " + e.getClass().getSimpleName());
        }

        // 3. catch (Exception e): menangkap semua exception, tampilkan nama kelasnya
        System.out.println("\n===== 3. catch (Exception e) =====");
        try {
            Pelanggan p = cariPelanggan("Zzz");
            System.out.println(p.getNama());
        } catch (Exception e) {
            System.out.println("Nama kelas Exception : " + e.getClass().getSimpleName());
            System.out.println("Pesan                : " + e.getMessage());
        }
        try {
            int hasil = 10 / (beratHarian.length - 5);               // ArithmeticException
            System.out.println(hasil);
        } catch (Exception e) {
            System.out.println("Nama kelas Exception : " + e.getClass().getSimpleName());
            System.out.println("Pesan                : " + e.getMessage());
        }

        // 4. try ... finally
        System.out.println("\n===== 4. try-catch-finally =====");
        for (int idx = 0; idx <= 4; idx += 4) {                      // idx 0 (valid) dan 4 (tidak valid)
            try {
                System.out.println("Layanan: " + daftar[idx].getNama());
                System.out.println("Tidak terjadi exception");
            } catch (Exception e) {
                System.out.println("Terjadi exception: " + e.getClass().getSimpleName());
            } finally {
                System.out.println("Bagian finally selalu dijalankan\n");
            }
        }

        // 5. throw + throws
        System.out.println("===== 5. throw dan throws =====");
        try {
            System.out.println("Biaya valid   : Rp" + (long) hitungBayarAman(daftar[0], 3));
            System.out.println("Biaya invalid : Rp" + (long) hitungBayarAman(daftar[0], -2));
        } catch (Exception e) {
            System.out.println("Terjadi exception di jalankan(): " + e.getMessage());
        }

        // 6. rethrow (catch lalu throw ulang)
        System.out.println("\n===== 6. Pelontaran ulang (rethrow) =====");
        try {
            hitungBayarLog(daftar[1], 0);
        } catch (Exception e) {
            System.out.println("  [di jalankan] Menerima exception yang sama: " + e.getMessage());
        }
    }
}
