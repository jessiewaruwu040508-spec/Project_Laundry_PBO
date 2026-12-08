// PERTEMUAN 7 - Memory Management (call stack & call frames) dalam konteks laundry
public class MemoryDemo {

    // 1. A Typical Calling Sequence: main -> prosesPesanan -> hitung -> cetak
    public static void prosesPesanan() {
        System.out.println("Starting prosesPesanan");
        System.out.println("prosesPesanan calling hitung");
        hitung();
        System.out.println("prosesPesanan calling cetak");
        cetak();
        System.out.println("Leaving prosesPesanan");
    }

    public static void hitung() {
        System.out.println("Starting hitung");
        System.out.println("Leaving hitung");
    }

    public static void cetak() {
        System.out.println("Starting cetak");
        System.out.println("Leaving cetak");
    }

    // 2. Call Frames - Simple Variables (tipe primitif disalin ke frame baru)
    public static double hitungTotal(double berat) {
        double temp;                    // variabel lokal di frame hitungTotal
        temp = Math.ceil(berat) * 7000;
        return temp;
    }

    // 3. Call Frames - Reference Variables (yang disimpan di frame adalah alamat objek)
    public static void tampilkan(Pelanggan a, Pelanggan b, Pelanggan c) {
        System.out.println(a.getNama());
        System.out.println(b.getNama());
        System.out.println(c.getNama());
    }

    public static void ubahNama(Pelanggan p) {
        p.setNama("Nama Diubah");       // objek asli ikut berubah (alamat sama)
    }

    public static void jalankan() {
        System.out.println("\n===== 1. Typical Calling Sequence =====");
        System.out.println("Starting main");
        System.out.println("main calling prosesPesanan");
        prosesPesanan();
        System.out.println("Leaving main");

        System.out.println("\n===== 2. Call Frames - Simple Variables =====");
        double berat = 2.3;             // di frame main
        double total;                   // di frame main
        total = hitungTotal(berat);     // frame baru, berat disalin
        System.out.println("Total untuk " + berat + " kg = " + total);

        System.out.println("\n===== 3. Call Frames - Reference Variables =====");
        Pelanggan p1 = new Pelanggan("Budi", "081234567890");   // objek di heap
        Pelanggan p2 = new Pelanggan("Sari", "081298765432");
        Pelanggan p3 = new Pelanggan("Andi", "081211122233");
        tampilkan(p1, p2, p3);
        ubahNama(p1);
        System.out.println("Setelah ubahNama, p1 = " + p1.getNama());
    }
}
