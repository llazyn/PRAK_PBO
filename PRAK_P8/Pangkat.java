package PBO_PRAK_P8;
import java.util.Scanner;

public class Pangkat {

    static int hitungPangkat(int angka, int pangkat) {
        int hasil = 1;

        for (int i = 1; i <= pangkat; i++) {
            hasil *= angka;
        }

        return hasil;
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        System.out.print("Masukkan bilangan: ");
        int angka = s.nextInt();

        System.out.print("Masukkan pangkat: ");
        int pangkat = s.nextInt();

        if (pangkat < 0) {
            System.out.println("Pangkat harus bilangan nonnegatif!");
        } else {
            System.out.println(angka + "^" + pangkat + " = "
                    + hitungPangkat(angka, pangkat));
        }

        s.close();
    }
}

