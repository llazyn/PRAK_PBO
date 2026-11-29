package PBO_PRAK_P8;
import java.util.Scanner;

public class Faktorial {

    static int faktorial(int n) {
        int hasil = 1;

        for (int i = 1; i <= n; i++) {
            hasil *= i;
        }

        return hasil;
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        System.out.print("Masukkan angka: ");
        int angka = s.nextInt();

        if (angka < 0) {
            System.out.println("Faktorial tidak berlaku untuk bilangan negatif!");
        } else {
            System.out.println("Nilai faktorial " + angka +
                    " = " + faktorial(angka));
        }

        s.close();
    }
}
