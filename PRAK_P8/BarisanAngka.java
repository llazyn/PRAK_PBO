package PBO_PRAK_P8;

public class BarisanAngka {

    static void tampilkanAngka(int[] angka) {
        System.out.print("Barisan angka: ");
        for (int i = 0; i < angka.length; i++) {
            System.out.print(angka[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int[] angka = {6, 12, 24, 48, 96};
        tampilkanAngka(angka);
    }
}

