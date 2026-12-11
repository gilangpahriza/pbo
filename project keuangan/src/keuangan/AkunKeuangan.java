package keuangan;

public class AkunKeuangan {
    protected String nama;
    protected double saldo;
    protected double tagihanUKT;
    protected boolean uktLunas;

    public AkunKeuangan(String nama, double tagihanUKT) {
        this.nama = nama;
        this.saldo = 0.0;
        this.tagihanUKT = tagihanUKT;
        this.uktLunas = false;
    }

    public String getNama() { return nama; }
    public double getSaldo() { return saldo; }
    public double getTagihanUKT() { return tagihanUKT; }
    public boolean getUktLunas() { return uktLunas; }

    public void setSaldo(double saldo) {
        if (saldo >= 0) {
            this.saldo = saldo;
        }
    }

    public void setUktLunas(boolean status) {
        this.uktLunas = status;
    }

    public void masukkan(double jumlah) {
        if (jumlah > 0) {
            setSaldo(getSaldo() + jumlah);
            System.out.println("\nPemasukan berhasil.");
            System.out.println("Jumlah pemasukan: Rp" + (long) jumlah);
            System.out.println("Saldo sekarang: Rp" + (long) getSaldo());
        } else {
            System.out.println("Jumlah tidak valid.");
        }
    }

    public void pengeluaran(double jumlah) {
        if (jumlah <= 0) {
            System.out.println("Jumlah tidak valid.");
        } else if (jumlah <= getSaldo()) {
            setSaldo(getSaldo() - jumlah);
            System.out.println("\nPengeluaran berhasil.");
            System.out.println("Jumlah pengeluaran: Rp" + (long) jumlah);
            System.out.println("Sisa saldo: Rp" + (long) getSaldo());
        } else {
            System.out.println("Saldo tidak cukup.");
        }
    }

    public void lihatSaldo() {
        System.out.println("\n=== INFORMASI SALDO (" + nama + ") ===");
        System.out.println("Saldo saat ini: Rp" + (long) getSaldo());
    }

    public void cekuang() {
        System.out.println("\n=== KONDISI KEUANGAN ===");
        if (getSaldo() > 500000) {
            System.out.println("Saldo aman banget.");
        } else if (getSaldo() > 0) {
            System.out.println("Saldo tipis.");
        } else {
            System.out.println("Tidak ada saldo.");
        }
    }

    // Method dasar yang akan di-override oleh masing-masing Subclass (Polymorphism)
    public String getJalurMasuk() {
        return "Umum";
    }

    public void cekUKT() {
        System.out.println("\n=== STATUS UKT (" + getJalurMasuk().toUpperCase() + ") ===");
        System.out.println("Tagihan UKT: Rp" + (long) getTagihanUKT());
        if (getUktLunas()) {
            System.out.println("Status UKT: LUNAS");
        } else {
            System.out.println("Status UKT: BELUM LUNAS");
            System.out.println("Silakan lakukan pembayaran UKT.");
        }
        System.out.println("Saldo saat ini: Rp" + (long) getSaldo());
    }

    public void bayarUKT() {
        System.out.println("\n=== PEMBAYARAN UKT ===");
        if (getUktLunas()) {
            System.out.println("UKT sudah lunas.");
        } else if (getSaldo() >= getTagihanUKT()) {
            setSaldo(getSaldo() - getTagihanUKT());
            setUktLunas(true);
            System.out.println("Pembayaran UKT berhasil.");
            System.out.println("Nominal pembayaran: Rp" + (long) getTagihanUKT());
            System.out.println("Status UKT: LUNAS");
            System.out.println("Sisa saldo: Rp" + (long) getSaldo());
        } else {
            System.out.println("Saldo tidak cukup untuk membayar UKT.");
            System.out.println("Tagihan UKT: Rp" + (long) getTagihanUKT());
            System.out.println("Saldo saat ini: Rp" + (long) getSaldo());
        }
    }
}