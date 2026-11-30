package PRAK_P9_SOAL6;

public class Komik extends Produk {
    private int jumlahHalaman;

    Komik(int jumlahHalaman, String judul, String penulis) {
        super(judul, penulis);
        this.jumlahHalaman = jumlahHalaman;
    }

    void getInfoProdukK() {
        System.out.println("-=-=-= INFORMASI KOMIK =-=-=-");
        System.out.println("Judul: " + judul);
        System.out.println("Penulis: " + penulis);
        System.out.println("Jumlah Halaman: " + jumlahHalaman);
    }
}

