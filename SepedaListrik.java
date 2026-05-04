class SepedaListrik extends Kendaraan {
    int baterai;

    SepedaListrik(String nama, int kecepatan, int baterai) {
        super(nama, kecepatan);
        this.baterai = baterai;
    }

    @Override
    void bergerak() {
        System.out.println("Sepeda listrik berjalan dengan tenaga baterai");
    }

    @Override
    void info() {
        System.out.println("Sepeda: " + nama + ", Kecepatan: " + kecepatan + ", Baterai: " + baterai + "%");
    }
}