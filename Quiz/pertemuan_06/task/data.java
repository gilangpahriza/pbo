package Quiz.pertemuan_06.task;

public class data {
    private double saldo;
    private double tagihanUKT;
    private boolean uktLunas;

    // Constructor
    public data() {
        this.saldo = 0;
        this.tagihanUKT = 1200000;
        this.uktLunas = false;
    }

    // Getter & Setter
    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public double getTagihanUKT() {
        return tagihanUKT;
    }

    public void setTagihanUKT(double tagihanUKT) {
        this.tagihanUKT = tagihanUKT;
    }

    public boolean isUktLunas() {
        return uktLunas;
    }

    public void setUktLunas(boolean uktLunas) {
        this.uktLunas = uktLunas;
    }

    // Fungsi Tambah pemasukan
    public void masukkan(double jumlah) {
        if (jumlah > 0) {
            setSaldo(getSaldo() + jumlah);
            System.out.println("Pemasukan berhasil.");
        } else {
            System.out.println("Jumlah tidak valid.");
        }
    }

    // Fungsi Mencatat pengeluaran
    public void pengeluaran(double jumlah) {
        if (jumlah <= 0) {
            System.out.println("Jumlah tidak valid.");
        } else if (jumlah <= getSaldo()) {
            setSaldo(getSaldo() - jumlah);
            System.out.println("Pengeluaran berhasil.");
        } else {
            System.out.println("Saldo tidak mencukupi.");
        }
    }

    // Fungsi Melihat saldo
    public void lihatSaldo() {
        System.out.println("Saldo saat ini: Rp" + getSaldo());
    }

    // Fungsi Mengecek kondisi keuangan
    public void cekuang() {
        if (getSaldo() > 500000) {
            System.out.println("Saldo aman banget.");
        } else if (getSaldo() > 0) {
            System.out.println("Keuangan menipis");
        } else {
            System.out.println("Saldo habis");
        }
    }

    // Cek status UKT
    public void cekUKT() {
        System.out.println("\n=== STATUS UKT ===");
        System.out.println("Tagihan UKT: Rp" + getTagihanUKT());

        if (isUktLunas()) {
            System.out.println("Status UKT: LUNAS");
            System.out.println("Tagihan sudah dibayar.");
        } else {
            System.out.println("Status UKT: BELUM LUNAS");
            System.out.println("Silakan lakukan pembayaran UKT.");
        }

        System.out.println("Saldo saat ini: Rp" + getSaldo());
    }

    // Bayar UKT
    public void bayarUKT() {
        if (isUktLunas()) {
            System.out.println("UKT sudah lunas.");
        } else if (getSaldo() >= getTagihanUKT()) {
            setSaldo(getSaldo() - getTagihanUKT());
            setUktLunas(true);
            System.out.println("Pembayaran UKT berhasil.");
            System.out.println("Nominal: Rp" + getTagihanUKT());
            System.out.println("Status UKT: LUNAS");
            System.out.println("Sisa saldo: Rp" + getSaldo());
        } else {
            System.out.println("Saldo tidak cukup untuk membayar UKT.");
            System.out.println("Tagihan UKT: Rp" + getTagihanUKT());
            System.out.println("Saldo saat ini: Rp" + getSaldo());
        }
    }
}