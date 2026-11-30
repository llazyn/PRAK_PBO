package PRAK_P9_SOAL1;

public class Main {
    public static void main(String[] args) {

        Hewan h = new Hewan();
        HewanBerkakiDua dua = new HewanBerkakiDua();
        HewanBerkakiEnam enam = new HewanBerkakiEnam();
        HewanBerkakiEmpat empat = new HewanBerkakiEmpat();
        HewanBerkakiDelapan delapan = new HewanBerkakiDelapan();

        h.tampilkanJenis();

        dua.tampilkan();
        enam.tampilkan();
        empat.tampilkan();
        delapan.tampilkan();

        System.out.println("\nContoh hewan:");

        dua.contoh();
        enam.contoh();
        empat.contoh();
        delapan.contoh();
    }
}

