//Kang maaf initeh saya ngerjainnya di aplikas yg ada dihp, jdi ngumpulinnya kaya begini kang
//soal 1
class Bentuk {
    double luas() {
        return 0;
    }
}

class PersegiPanjang extends Bentuk {
    double luas() {
        return 10 * 5;
    }
}

class BujurSangkar extends Bentuk {
    double luas() {
        return 4 * 4;
    }
}

class Segitiga extends Bentuk {
    double luas() {
        return 0.5 * 6 * 8;
    }
}

class Lingkaran extends Bentuk {
    double luas() {
        return 3.14 * 7 * 7;
    }
}

public class soal1 {
    public static void main(String[] args) {
        Bentuk a = new PersegiPanjang();
        Bentuk b = new BujurSangkar();
        Bentuk c = new Segitiga();
        Bentuk d = new Lingkaran();

        System.out.println("Persegi Panjang: " + a.luas());
        System.out.println("Bujur Sangkar: " + b.luas());
        System.out.println("Segitiga: " + c.luas());
        System.out.println("Lingkaran: " + d.luas());
    }
}

//soal 2
interface Universitas {
    void tampilkan();
}

class Data implements Universitas {
    public void tampilkan() {
        System.out.println("Data Universitas Cianjur");
        System.out.println("Nama: Universitas Suryakancana");
        System.out.println("Alamat: Pasir Gede");
        System.out.println("Telepon: 08123-3210-3123");
        System.out.println("Provinsi: Jawa Barat");
        System.out.println("Negara: Indonesia");
    }
}

public class soal2 {
    public static void main(String[] args) {
        Data d = new Data();
        d.tampilkan();
    }
}

//soal3
class Mahasiswa {
    String nama = "Dhabith";
    String npm = "5520125065";

    void informasi() {
        System.out.println("Nama: " + nama);
        System.out.println("NPM: " + npm);
    }
}

class TeknikInformatika extends Mahasiswa {
    void informasi() {
        super.informasi();
        System.out.println("Prodi: Teknik Informatika");
    }
}

class TeknikSipil extends Mahasiswa {
    void informasi() {
        super.informasi();
        System.out.println("Prodi: Teknik Sipil");
    }
}

public class soal3 {
    public static void main(String[] args) {
        TeknikInformatika a = new TeknikInformatika();
        TeknikSipil b = new TeknikSipil();

        a.informasi();
        System.out.println();
        b.informasi();
    }
}

//soal4
class Mahasiswa {
    protected String nama = "Dhabith";
    protected String npm = "5520125065";
}

class TeknikInformatika extends Mahasiswa {
    void tampilkan() {
        System.out.println("Nama: " + nama);
        System.out.println("NPM: " + npm);
    }
}

public class soal4 {
    public static void main(String[] args) {
        TeknikInformatika a = new TeknikInformatika();
        a.tampilkan();
    }
}

//soal5
class Mahasiswa {
    private String nama;
    private String npm;

    void setNama(String n) {
        nama = n;
    }

    void setNpm(String n) {
        npm = n;
    }

    String getNama() {
        return nama;
    }

    String getNpm() {
        return npm;
    }
}

public class soal5 {
    public static void main(String[] args) {
        Mahasiswa m = new Mahasiswa();

        m.setNama("Dhabith");
        m.setNpm("5520125065");

        System.out.println("Nama: " + m.getNama());
        System.out.println("NPM: " + m.getNpm());
    }
}

//soal6
abstract class Mahasiswa {
    String nama = "Dhabith";
    String npm = "5520125065";

    abstract void informasi();
}

class TeknikInformatika extends Mahasiswa {
    void informasi() {
        System.out.println("Nama: " + nama);
        System.out.println("NPM: " + npm);
    }
}

public class soal6 {
    public static void main(String[] args) {
        TeknikInformatika m = new TeknikInformatika();
        m.informasi();
    }
}

//soal7
class Kendaraan {
    String model;

    void informasi() {
        System.out.println("Model: " + model);
    }
}

class Mobil extends Kendaraan {
    String nama = "Toyota";
    String jenis = "Mobil Pribadi";

    void informasi() {
        System.out.println("MOBIL");
        super.informasi();
        System.out.println("Nama: " + nama);
        System.out.println("Jenis: " + jenis);
    }
}

class Pesawat extends Kendaraan {
    String nama = "Garuda";
    String jenis = "Pesawat Penumpang";

    void informasi() {
        System.out.println("PESAWAT");
        super.informasi();
        System.out.println("Nama: " + nama);
        System.out.println("Jenis: " + jenis);
    }
}

class KapalLaut extends Kendaraan {
    String nama = "Pelni";
    String jenis = "Kapal Penumpang";

    void informasi() {
        System.out.println("KAPAL LAUT");
        super.informasi();
        System.out.println("Nama: " + nama);
        System.out.println("Jenis: " + jenis);
    }
}

public class soal7 {
    public static void main(String[] args) {
        Mobil a = new Mobil();
        a.model = "Avanza";
        a.informasi();

        System.out.println();

        Pesawat b = new Pesawat();
        b.model = "Boeing 737";
        b.informasi();

        System.out.println();

        KapalLaut c = new KapalLaut();
        c.model = "KM Kelud";
        c.informasi();
    }
}