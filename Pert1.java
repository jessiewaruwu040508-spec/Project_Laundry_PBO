public class Pert1 {
    public static void main(String[] args) {
        System.out.println("=== SISTEM LAUNDRY ===");
        System.out.println("Hallo Pemrograman Berorientasi Objek");
        System.out.println("------------------------");

        int berat = 3;
        int hargaPerKg = 7000;
        int total = berat * hargaPerKg;
        System.out.println("Berat cucian   : " + berat + " kg");
        System.out.println("Harga per kg   : Rp" + hargaPerKg);
        System.out.println("Total bayar    : Rp" + total);

        double alas = 10, tinggi = 6;
        System.out.println("Luas segitiga        : " + (0.5 * alas * tinggi));

        double panjang = 120, lebar = 60;
        System.out.println("Luas persegi panjang : " + (panjang * lebar));

        double r = 25;
        System.out.println("Keliling lingkaran   : " + (2 * 3.14 * r));
    }
}
