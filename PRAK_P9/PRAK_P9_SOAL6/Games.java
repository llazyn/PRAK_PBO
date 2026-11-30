package PRAK_P9_SOAL6;

public class Games extends Produk {
    private int waktuMain;

    Games(int waktuMain, String judul, String penulis) {
        super(judul, penulis);
        this.waktuMain = waktuMain;
    }

    void getInfoProdukG() {
        System.out.println("-=-=-= INFORMASI GAMES =-=-=-");
        System.out.println("Judul: " + judul);
        System.out.println("Penulis: " + penulis);
        System.out.println("Waktu Main: " + waktuMain + " jam");
    }
}

