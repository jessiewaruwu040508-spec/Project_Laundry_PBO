// Demo konsep Polymorphism dari materi sesi 10
public class DemoPolimorfisme {

    public static void jalankan(Layanan[] daftar) {

        // 1. RUNTIME POLYMORPHISM (method overriding + dynamic binding)
        // Satu baris kode yang sama, hasilnya berbeda untuk tiap jenis objek.
        System.out.println("\n===== 1. Overriding: hitungBiaya() untuk 3 kg / 3 pcs =====");
        for (Layanan l : daftar) {
            System.out.printf("%-22s -> Rp%.0f\n", l.getNama(), l.hitungBiaya(3));
        }

        // 2. UPCASTING + toString(): println bisa mencetak objek apa saja
        System.out.println("\n===== 2. Upcasting & toString() =====");
        Layanan x = new LayananExpress("Express Kilat", 8000);   // subclass ditampung di tipe superclass
        System.out.println(x);                                    // memanggil deskripsi() versi Express
        for (Layanan l : daftar) {
            System.out.println(l);                                // sama, tapi tiap objek beda cetakannya
        }

        // 3. DOWNCASTING dengan instanceof
        System.out.println("\n===== 3. instanceof & Downcasting =====");
        for (Layanan l : daftar) {
            if (l instanceof BisaDiskon) {
                BisaDiskon d = (BisaDiskon) l;
                System.out.printf("%-22s bisa diskon, diskon dari Rp100000 = Rp%.0f\n",
                                  l.getNama(), d.hitungDiskon(100000));
            } else {
                System.out.printf("%-22s tidak punya diskon khusus\n", l.getNama());
            }
        }

        // 4. Polymorphism pada kelas Orang (Pelanggan & Karyawan)
        System.out.println("\n===== 4. Array Orang: info() berbeda tiap subclass =====");
        Orang[] orang = {
            new Pelanggan("Budi", "081234567890", true),
            new Pelanggan("Sari", "081298765432", false),
            new Karyawan("Rina", "081300001111", "Kasir"),
            new Karyawan("Dedi", "081300002222", "Tukang Setrika")
        };
        for (Orang o : orang) {
            System.out.println(o.info());
        }

        // 5. COMPILE-TIME POLYMORPHISM (method overloading)
        System.out.println("\n===== 5. Overloading: hitungBiaya() =====");
        Layanan reguler = daftar[0];
        System.out.printf("hitungBiaya(3)        -> Rp%.0f (tanpa antar)\n", reguler.hitungBiaya(3));
        System.out.printf("hitungBiaya(3, true)  -> Rp%.0f (+ biaya antar)\n", reguler.hitungBiaya(3, true));
    }
}
