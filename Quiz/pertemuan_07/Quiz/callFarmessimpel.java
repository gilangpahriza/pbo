package Quiz.pertemuan_07.Quiz;
public class callFarmessimpel {

    public static double hitungTotal(double harga, int jumlah) {
        double total;
        total = harga * jumlah;
        return total;
    }

    public static void main(String[] args) {
        double harga = 15000;
        int jumlah = 3;
        double hasil;

        hasil = hitungTotal(harga, jumlah);

        System.out.println("Harga Barang: Rp" + harga);
        System.out.println("Jumlah Barang: " + jumlah);
        System.out.println("Total Harga: Rp" + hasil);
    }
}