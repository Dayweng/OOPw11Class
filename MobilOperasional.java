class MobilOperasional extends Kendaraan {
    String tujuan;

    MobilOperasional(String nama, int kecepatan, String tujuan) {
        super(nama, kecepatan);
        this.tujuan = tujuan;
    }

    @Override
    void bergerak() {
        System.out.println("Mobil operasional menuju " + tujuan);
    }

    @Override
    void info() {
        System.out.println("Mobil: " + nama + ", Kecepatan: " + kecepatan + ", Tujuan: " + tujuan);
    }
}