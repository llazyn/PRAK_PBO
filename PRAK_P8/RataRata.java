package PBO_PRAK_P8;

class Hasil {
    double rataRata;

    Hasil(double rataRata) {
        this.rataRata = rataRata;
    }
}

class DataNilai {
    double[] nilai;

    DataNilai(double[] nilai) {
        this.nilai = nilai;
    }

    Hasil hitungRataRata() {
        double total = 0;
        for (int i = 0; i < nilai.length; i++) {
            total += nilai[i];
        }
        double rata = total / nilai.length;
        return new Hasil(rata);
    }
}

public class RataRata {
    public static void main(String[] args) {
        double[] nilai = {80, 90, 85, 95, 100};
        DataNilai data = new DataNilai(nilai);
        Hasil hasil = data.hitungRataRata();
        System.out.println("Rata-rata nilai: "
                + hasil.rataRata);
    }
}

