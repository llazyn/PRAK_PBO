package PBO_PRAK_P8;
import java.util.Scanner;

class Kasir {
    double harga;
    int jumlah;
    double diskon;

    Kasir(double harga) {
        this.harga = harga;
        this.jumlah = 1;
        this.diskon = 0;
    }

    Kasir(double harga, int jumlah) {
        this.harga = harga;
        this.jumlah = jumlah;
        this.diskon = 0;
    }

    Kasir(double harga, int jumlah, double diskon) {
        this.harga = harga;
        this.jumlah = jumlah;
        this.diskon = diskon;
    }

    double hitungTotal() {
        double total = harga * jumlah;
        return total - (total * diskon / 100);
    }

    void tampilkan() {
        System.out.println("Harga barang : " + harga);
        System.out.println("Jumlah barang: " + jumlah);
        System.out.println("Diskon       : " + diskon + "%");
        System.out.println("Total harga  : " + hitungTotal());
    }
}

public class ProgramKasir {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        System.out.println("===== PROGRAM KASIR =====");
        System.out.println("1. Input harga saja");
        System.out.println("2. Input harga dan jumlah");
        System.out.println("3. Input semua data");
        System.out.print("Pilih menu: ");
        int pilihan = s.nextInt();

        if (pilihan == 1) {
            System.out.print("Masukkan harga: ");
            double harga = s.nextDouble();
            Kasir barang = new Kasir(harga);
            barang.tampilkan();

        } else if (pilihan == 2) {
            System.out.print("Masukkan harga: ");
            double harga = s.nextDouble();
            System.out.print("Masukkan jumlah: ");
            int jumlah = s.nextInt();
            Kasir barang = new Kasir(harga, jumlah);
            barang.tampilkan();

        } else if (pilihan == 3) {
            System.out.print("Masukkan harga: ");
            double harga = s.nextDouble();
            System.out.print("Masukkan jumlah: ");
            int jumlah = s.nextInt();
            System.out.print("Masukkan diskon (%): ");
            double diskon = s.nextDouble();
            Kasir barang = new Kasir(harga, jumlah, diskon);
            barang.tampilkan();

        } else {
            System.out.println("Pilihan tidak tersedia!");
        }
        s.close();
    }
}

