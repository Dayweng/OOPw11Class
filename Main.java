public class Main {
    public static void main(String[] args) {

        Kendaraan[] daftar = new Kendaraan[4];

        daftar[0] = new BusKampus("Bus BA", 40, 30);
        daftar[1] = new MobilOperasional("Mobil Pak Dosen", 150, "Gedung A");
        daftar[2] = new SepedaListrik("Sepedanya John Michael", 5, 80);

        //Anonymous Class
        daftar[3] = new Kendaraan("Skuter Rektorat", 100) {
            @Override
            void bergerak() {
                System.out.println("Skuter rektorar bergerak seperti max verstappen");
            }

            @Override
            void info() {
                System.out.println("Skuter: " + nama + ", Kecepatan: " + kecepatan);
            }
        };

        //System Print Daftar Kendaraan
        System.out.println("=== DAFTAR KENDARAAN KAMPUS ===");

        for (Kendaraan k : daftar) {
            k.info();
            k.bergerak();
            System.out.println("--------------------------");
        }
    }
}