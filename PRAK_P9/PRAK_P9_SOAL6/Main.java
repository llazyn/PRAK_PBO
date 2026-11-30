package PRAK_P9_SOAL6;

public class Main {
    public static void main(String[] args) {
        Komik k = new Komik(
            120,
            "Naruto",
            "Masashi Kishimoto"
        );
        Games g = new Games(
            5,
            "Mobile Legends",
            "Moonton"
        );

        k.getInfoProdukK();
        System.out.println();
        g.getInfoProdukG();
    }
}

