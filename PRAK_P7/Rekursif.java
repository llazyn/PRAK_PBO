package P7;

public class Rekursif {

    static void HitungMundur(int angka) {
        if (angka == 0) {
            System.out.println("Selesai!");
            return;
        }
        System.out.println(angka);
        HitungMundur(angka - 1);
    }

    public static void main(String[] args) {
        HitungMundur(5);
    }
}

