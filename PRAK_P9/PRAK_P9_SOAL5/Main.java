package PRAK_P9_SOAL5;

public class Main {
    public static void main(String[] args) {
        Komik k = new Komik("Naruto", "Masashi Kishimoto");
        Games g = new Games("Mobile Legends", "Moonton");

        System.out.println("-=-=-= INFORMASI PRODUK =-=-=-");
        k.getInfoProduk();
        System.out.println();
        g.getInfoProduk();
    }
}

