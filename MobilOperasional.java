class MobilOperasional extends Kendaraan {
    String fungsi;

    MobilOperasional(String nama, int kapasitas, String fungsi) {
        super(nama, kapasitas);
        this.fungsi = fungsi;
    }

    void bergerak() {
        System.out.println("Mobil operasional digunakan staf kampus");
    }

    void info() {
        System.out.println("Nama: " + nama);
        System.out.println("Kapasitas: " + kapasitas + " orang");
        System.out.println("Fungsi: " + fungsi);
    }
}