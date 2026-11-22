package P7;

class Mahasiswa {
    String nama;
    int umur;

    void tampilkanData() {
        System.out.println("Nama: " + nama);
        System.out.println("Umur: " + umur);
    }
}

public class Data {
    public static void main(String[] args) {
        Mahasiswa mhs = new Mahasiswa();

        mhs.nama = "Andi";
        mhs.umur = 20;

        mhs.tampilkanData();
    }
}

