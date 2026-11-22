package P7;
import java.util.Scanner;

public class PersegiPanjang {

    // Method menghitung keliling
    static double hitungKeliling(double panjang, double lebar) {
        return 2 * (panjang + lebar);
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        System.out.print("Masukkan panjang: ");
        double panjang = s.nextDouble();

        System.out.print("Masukkan lebar: ");
        double lebar = s.nextDouble();

        double keliling = hitungKeliling(panjang, lebar);

        System.out.println("Keliling persegi panjang: " + keliling);

        s.close();
    }
}

