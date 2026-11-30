package PRAK_P9_SOAL3;

public class Kubus {
    private double sisi;

    public void setSisi(double sisi) {
        this.sisi = sisi;
    }

    public double getSisi() {
        return sisi;
    }

    public double hitungVolume() {
        return sisi * sisi * sisi;
    }

    public void tampilkanHasil() {
        System.out.println("Panjang sisi kubus: " + sisi);
        System.out.println("Volume kubus: " + hitungVolume());
    }
}
