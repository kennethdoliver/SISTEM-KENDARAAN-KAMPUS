public class Main {
    public static void main(String[] args) {
        Kendaraan k1 = new BusKampus("Bus A", 30);
        Kendaraan k2 = new MobilOperasional("Mobil B", 5, "Angkut barang");
        Kendaraan k3 = new SepedaListrik("Sepeda C", 1);

        Kendaraan k4 = new Kendaraan("Skuter Kampus", 1) {
            void bergerak() {
                System.out.println("Skuter kampus berjalan santai");
            }

            void info() {
                System.out.println("Nama: " + nama);
                System.out.println("Kapasitas: " + kapasitas + " orang");
            }
        };

        Kendaraan[] daftar = {k1, k2, k3, k4};

        for (Kendaraan k : daftar) {
            k.bergerak();
            k.info();
            System.out.println("-------------------");
        }
    }
}