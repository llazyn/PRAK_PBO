package P7;

class Civitas {
    String nama;
    String fakultas;

    void tampilkanData() {
        System.out.println("Nama: " + nama);
        System.out.println("Fakultas: " + fakultas);
    }
}

class Dosen extends Civitas {
    String mataKuliah;

    void tampilkanDosen() {
        tampilkanData();
        System.out.println("Mata Kuliah: " + mataKuliah);
    }
}

class Mahasiswa extends Civitas {
    String NPM;

    void tampilkanMahasiswa() {
        tampilkanData();
        System.out.println("NPM: " + NPM);
    }
}

class Staff extends Civitas {
    String jabatan;

    void tampilkanStaff() {
        tampilkanData();
        System.out.println("Jabatan: " + jabatan);
    }
}

public class MainWe {
    public static void main(String[] args) {

        Dosen d = new Dosen();
        d.nama = "Pak Lalan";
        d.fakultas = "Teknik";
        d.mataKuliah = "PBO";

        Mahasiswa m = new Mahasiswa();
        m.nama = "Dhabith";
        m.fakultas = "Teknik";
        m.NPM = "5520125065";

        Staff s = new Staff();
        s.nama = "Pak Agus";
        s.fakultas = "Teknik";
        s.jabatan = "Administrasi";

        System.out.println("=== DATA DOSEN ===");
        d.tampilkanDosen();

        System.out.println("\n=== DATA MAHASISWA ===");
        m.tampilkanMahasiswa();

        System.out.println("\n=== DATA STAFF ===");
        s.tampilkanStaff();
    }
}

