class BusKampus extends Kendaraan {

    BusKampus(String nama, int kapasitas) {
        super(nama, kapasitas);
    }

    void bergerak() {
        System.out.println("Bus kampus berjalan di area kampus");
    }

    void info() {
        System.out.println("Nama: " + nama);
        System.out.println("Kapasitas: " + kapasitas + " penumpang");
    }
}