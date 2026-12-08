import java.util.Scanner;

public class SistemLaundry {
    public static void main(String[] args) {
        Scanner ctk = new Scanner(System.in);
        System.out.println("=== SISTEM LAUNDRY ===");
        System.out.print("Nama pelanggan : ");
        String nama = ctk.nextLine();
        System.out.print("No HP          : ");
        String hp = ctk.nextLine();

        System.out.println("Layanan: 1=Reguler  2=Express  3=Setrika saja");
        System.out.print("Pilihan : ");
        int pilihan = ctk.nextInt();

        String layanan;
        int harga;
        switch (pilihan) {
            case 1: layanan = "Reguler";      harga = 7000;  break;
            case 2: layanan = "Express";      harga = 12000; break;
            case 3: layanan = "Setrika saja"; harga = 4000;  break;
            default:
                System.out.println("Pilihan salah.");
                return;
        }

        System.out.print("Berat (kg) : ");
        double berat = ctk.nextDouble();

        Pelanggan p = new Pelanggan(nama, hp);          // membuat objek
        Pesanan psn = new Pesanan(p, layanan, berat, harga);
        psn.cetakNota();

        // Demo enkapsulasi: data tidak bisa diubah sembarangan
        System.out.println("\n[Demo enkapsulasi]");
        psn.setBerat(-5);                // ditolak oleh setter
        p.setNoHp("123");                // ditolak oleh setter
        // psn.berat = -5;               // ERROR kompilasi: berat bersifat private
        System.out.println("Berat tetap : " + psn.getBerat() + " kg");
    }
}
