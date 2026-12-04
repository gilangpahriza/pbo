package keuangan;

 class data {
    private double saldo;
    private double tagihanUKT;
    private boolean uktLunas;

    // Constructor
    public data() {
        this.saldo = 0.0;
        this.tagihanUKT = 1200000.0;
        this.uktLunas = false;
    }


    public double getSaldo() {
        return saldo;
    }

    public double getTagihanUKT() {
        return tagihanUKT;
    }

    public boolean getUktLunas() {
        return uktLunas;
    }

    // Setter
    public void setSaldo(double saldo) {
        if (saldo >= 0) {
            this.saldo = saldo;
        }
    }

    public void setUktLunas(boolean status) {
        this.uktLunas = status;
    }

    //pemasukan
    public void masukkan(double jumlah) {  
        double saldoAwal = getSaldo();
        double saldoBaru;
        if (jumlah > 0) {
            saldoBaru = saldoAwal + jumlah;
            setSaldo(saldoBaru);

            System.out.println("\nPemasukan berhasil.");
            System.out.println("Jumlah pemasukan: Rp" + jumlah);
            System.out.println("Saldo sekarang: Rp" + getSaldo());

        } else {
            System.out.println("Jumlah tidak valid.");
        }
    }

    // Pengeluaran
    public void pengeluaran(double jumlah) {
        double saldoAwal = getSaldo();
        if (jumlah <= 0) {
            System.out.println("Jumlah tidak valid.");
        } else if (jumlah <= saldoAwal) {
            double saldoBaru = saldoAwal - jumlah;
            setSaldo(saldoBaru);
            System.out.println("\nPengeluaran berhasil.");
            System.out.println("Jumlah pengeluaran: Rp" + jumlah);
            System.out.println("Sisa saldo: Rp" + getSaldo());

        } else {

            System.out.println("Saldo tidak cukup.");
        }
    }

    // Lihat saldo
    public void lihatSaldo() {

        double saldoSekarang = getSaldo();

        System.out.println("\n=== INFORMASI SALDO ===");
        System.out.println("Saldo saat ini: Rp" + saldoSekarang);
    }

    // Cek kondisi keuangan
    public void cekuang() {

        double saldoSekarang = getSaldo();

        System.out.println("\n=== KONDISI KEUANGAN ===");

        if (saldoSekarang > 500000) {

            System.out.println("Saldo aman banget.");

        } else if (saldoSekarang > 0) {

            System.out.println("Saldo tipis.");

        } else {

            System.out.println("Tidak ada saldo.");
        }
    }

    // Cek status UKT
    public void cekUKT() {
        double tagihan = getTagihanUKT();
        double saldoSekarang = getSaldo();
        boolean status = getUktLunas();

        System.out.println("\n=== STATUS UKT ===");
        System.out.println("Tagihan UKT: Rp" + tagihan);

        if (status) {

            System.out.println("Status UKT: LUNAS");

        } else {

            System.out.println("Status UKT: BELUM LUNAS");
            System.out.println("Silakan lakukan pembayaran UKT.");
        }

        System.out.println("Saldo saat ini: Rp" + saldoSekarang);
    }

    // Bayar UKT
    public void bayarUKT() {
        double tagihan = getTagihanUKT();
        double saldoSekarang = getSaldo();
        boolean status = getUktLunas();

        System.out.println("\n=== PEMBAYARAN UKT ===");

        if (status) {

            System.out.println("UKT sudah lunas.");

        } else if (saldoSekarang >= tagihan) {

            double sisaSaldo = saldoSekarang - tagihan;

            // Memperbarui data objek yang sama
            setSaldo(sisaSaldo);
            setUktLunas(true);

            System.out.println("Pembayaran UKT berhasil.");
            System.out.println("Nominal pembayaran: Rp" + tagihan);
            System.out.println("Status UKT: LUNAS");
            System.out.println("Sisa saldo: Rp" + getSaldo());

        } else {

            System.out.println("Saldo tidak cukup untuk membayar UKT.");
            System.out.println("Tagihan UKT: Rp" + tagihan);
            System.out.println("Saldo saat ini: Rp" + saldoSekarang);
        }
    }
}
