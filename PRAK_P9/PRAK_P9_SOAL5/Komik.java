package PRAK_P9_SOAL5;

public class Komik extends Produk {
    Komik(String judul, String penulis) {
        super(judul, penulis);
    }

    void getInfoProduk() {
        System.out.println("Judul Komik: " + judul);
        System.out.println("Penulis: " + penulis);
    }
}

