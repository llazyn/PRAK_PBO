package P7;
import java.util.Scanner;

public class TebakTanggal {

    static int tebak(int bulan, int tanggal) {
        int hasil = ((bulan * 2 + 5) * 50) + tanggal - 250;
        return hasil;
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        System.out.print("Masukkan bulan lahir (1-12): ");
        int bulan = s.nextInt();

        System.out.print("Masukkan tanggal lahir (1-31): ");
        int tanggal = s.nextInt();

        int hasil = tebak(bulan, tanggal);

        System.out.println("Hasil akhir: " + hasil);
        System.out.println("Bulan lahir: " + (hasil / 100));
        System.out.println("Tanggal lahir: " + (hasil % 100));

        s.close();
    }
}

