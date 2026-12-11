package keuangan;

public class Transaksi {
    private String namaMhs;
    private String jenisTransaksi;
    private double nominal;

    public Transaksi(String namaMhs, String jenisTransaksi, double nominal) {
        this.namaMhs = namaMhs;
        this.jenisTransaksi = jenisTransaksi;
        this.nominal = nominal;
    }

    public Transaksi(String namaMhs, double nominalUKT) {
        this.namaMhs = namaMhs;
        this.jenisTransaksi = "Bayar UKT";
        this.nominal = nominalUKT;
    }

    public String getNamaMhs() { return namaMhs; }
    public String getJenisTransaksi() { return jenisTransaksi; }
    public double getNominal() { return nominal; }
}