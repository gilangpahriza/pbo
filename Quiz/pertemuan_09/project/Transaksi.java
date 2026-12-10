package Quiz.pertemuan_09.project;

// ENCAPSULATION: Semua atribut dibuat "private" agar terlindungi dan hanya diakses lewat Getter
public class Transaksi {
    private String namaMhs;
    private String jenisTransaksi;
    private double nominal;

    // CONSTRUCTOR  1: Digunakan saat mencatat pemasukan atau pengeluaran (Menu 1 & 2)
    public Transaksi(String namaMhs, String jenisTransaksi, double nominal) {
        this.namaMhs = namaMhs;
        this.jenisTransaksi = jenisTransaksi;
        this.nominal = nominal;
    }

    // CONSTRUCTOR 2: Digunakan saat mencatat pembayaran UKT (Menu 6)
    public Transaksi(String namaMhs, double nominalUKT) {
        this.namaMhs = namaMhs;
        this.jenisTransaksi = "Bayar UKT";
        this.nominal = nominalUKT;
    }

    // Method Getter untuk membaca data atribut private
    public String getNamaMhs() { return namaMhs; }
    public String getJenisTransaksi() { return jenisTransaksi; }
    public double getNominal() { return nominal; }
}