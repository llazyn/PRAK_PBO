package PBO_PRAK_P8;
import java.util.Scanner;

public class Biner {

    static String konversiBiner(int angka) {
        if (angka == 0) {
            return "0";
        }
        String hasil = "";
        while (angka > 0) {
            hasil = (angka % 2) + hasil;
            angka = angka / 2;
        }
        return hasil;
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        System.out.print("Masukkan bilangan bulat: ");
        int angka = s.nextInt();

        if (angka < 0) {
            System.out.println("Masukkan bilangan nonnegatif!");
        } else {
            System.out.println("Bilangan biner: "
                    + konversiBiner(angka));
        }
        s.close();
    }
}

