package Quiz.pertemuan_09.project;

// SUPERCLASS: Kelas induk yang menyimpan atribut dan method umum untuk semua jenis mahasiswa
public class AkunKeuangan {
    // Access modifier 'protected' agar atribut ini bisa diwarisi dan diakses langsung oleh Subclass
    protected String nama;
    protected double saldo;
    protected double tagihanUKT;
    protected boolean uktLunas;

    // Constructor Superclass untuk menginisialisasi data dasar keuangan mahasiswa
    public AkunKeuangan(String nama, double tagihanUKT) {
        this.nama = nama;
        this.saldo = 0.0;
        this.tagihanUKT = tagihanUKT;
        this.uktLunas = false;
    }

    // Method Getter & Setter untuk mengambil dan mengubah nilai atribut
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

    // Method untuk menambah pemasukan ke saldo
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

    // Method untuk mencatat pengeluaran dan mengurangi saldo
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

    // Menampilkan saldo saat ini
    public void lihatSaldo() {
        System.out.println("\n=== INFORMASI SALDO (" + nama + ") ===");
        System.out.println("Saldo saat ini: Rp" + (long) getSaldo());
    }

    // Mengecek kondisi aman/tipisnya saldo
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

    // Menampilkan informasi status UKT
    public void cekUKT() {
        System.out.println("\n=== STATUS UKT (" + nama.toUpperCase() + ") ===");
        System.out.println("Tagihan UKT: Rp" + (long) getTagihanUKT());
        if (getUktLunas()) {
            System.out.println("Status UKT: LUNAS");
        } else {
            System.out.println("Status UKT: BELUM LUNAS");
            System.out.println("Silakan lakukan pembayaran UKT.");
        }
        System.out.println("Saldo saat ini: Rp" + (long) getSaldo());
    }

    // Method untuk memproses pembayaran UKT dari saldo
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