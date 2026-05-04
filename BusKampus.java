class BusKampus extends Kendaraan {
    int kapasitas;

    BusKampus(String nama, int kecepatan, int kapasitas) {
        super(nama, kecepatan);
        this.kapasitas = kapasitas;
    }

    @Override
    void bergerak() {
        System.out.println("Bus kampus berjalan di rute kampus");
    }

    @Override
    void info() {
        System.out.println("Bus: " + nama + ", Kecepatan: " + kecepatan + ", Kapasitas: " + kapasitas);
    }
}