package PRAK_P9_SOAL5;

public class Games extends Produk {
    Games(String judul, String penulis) {
        super(judul, penulis);
    }

    void getInfoProduk() {
        System.out.println("Judul Games: " + judul);
        System.out.println("Penulis: " + penulis);
    }
}

