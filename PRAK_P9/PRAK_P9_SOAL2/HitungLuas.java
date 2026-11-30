package PRAK_P9_SOAL2;

public class HitungLuas extends Segitiga {
    HitungLuas(double alas, double tinggi) {
        super(alas, tinggi);
    }
    
    double luas() {
        return 0.5 * alas * tinggi;
    }
    
    void tampilkanHasil() {
        System.out.println("Alas segitiga  : " + alas);
        System.out.println("Tinggi segitiga: " + tinggi);
        System.out.println("Luas segitiga  : " + luas());
    }
}

