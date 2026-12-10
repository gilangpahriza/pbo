package Quiz.pertemuan_10.Task;

public class MainKendaraan {
    public static void main(String[] args) {
        Kendaraan kendaraanUmum = new Kendaraan();
        Kendaraan mobilSaya = new Mobil();
        Kendaraan motorSaya = new Motor();
        Kendaraan pesawatSaya = new Pesawat();

        System.out.println("=== DEMO POLYMORPHISM KENDARAAN ===");
        kendaraanUmum.caraBergerak();
        kendaraanUmum.suaraKlakson();

        System.out.println();
        mobilSaya.caraBergerak();
        mobilSaya.suaraKlakson();

        System.out.println();
        motorSaya.caraBergerak();
        motorSaya.suaraKlakson();

        System.out.println();
        pesawatSaya.caraBergerak();
        pesawatSaya.suaraKlakson();
    }
}