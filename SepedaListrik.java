class SepedaListrik extends Kendaraan {

    SepedaListrik(String nama, int kapasitas) {
        super(nama, kapasitas);
    }

    void bergerak() {
        System.out.println("Sepeda listrik bergerak tanpa bensin");
    }

    void info() {
        System.out.println("Nama: " + nama);
        System.out.println("Kapasitas: " + kapasitas + " orang");
    }
}