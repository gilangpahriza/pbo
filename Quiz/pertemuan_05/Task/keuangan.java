package Quiz.pertemuan_05.Task;

import java.util.Scanner;

public class keuangan {
    static Scanner input = new Scanner(System.in);
    static double saldo = 0;
    static double tagihanUKT = 1200000;
    static boolean uktLunas = false;

    // Fungsi Tambah pemasukan
    static double pemasukan(double jumlah) {
        if (jumlah > 0) {
            saldo = saldo + jumlah;
            System.out.println("Pemasukan berhasil!");
        } else {
            System.out.println("Jumlah tidak valid!");
        }
        return saldo;
    }

    // Fungsi Mencatat pengeluaran
    static double pengeluaran(double jumlah) {
        if (jumlah <= 0) {
            System.out.println("Jumlah tidak valid!");
        } else if (jumlah <= saldo) {
            saldo = saldo - jumlah;
            System.out.println("Pengeluaran berhasil!");
        } else {
            System.out.println("Saldo tidak mencukupi!");
        }
        return saldo;
    }

    // Fungsi Melihat saldo
    static void lihatSaldo() {
        System.out.println("Saldo saat ini: Rp" + saldo);
    }

    // Fungsi Mengecek kondisi keuangan
    static void cekKeuangan() {
        if (saldo > 500000) {
            System.out.println("Keuangan aman");
        } else if (saldo > 0) {
            System.out.println("Keuangan menipis");
        } else {
            System.out.println("Saldo habis");
        }
    }

    // Cek status UKT
    static void cekUKT() {
        System.out.println("\n=== STATUS UKT ===");
        System.out.println("Tagihan UKT: Rp" + tagihanUKT);

        if (uktLunas) {
            System.out.println("Status UKT: LUNAS");
            System.out.println("Tagihan sudah dibayar.");
        } else {
            System.out.println("Status UKT: BELUM LUNAS");
            System.out.println("Silakan lakukan pembayaran UKT.");
        }

        System.out.println("Saldo saat ini: Rp" + saldo);
    }

    // Bayar UKT
    static void bayarUKT() {
        if (uktLunas) {
            System.out.println("UKT sudah lunas.");
        } else if (saldo >= tagihanUKT) {
            saldo = saldo - tagihanUKT;
            uktLunas = true;
            System.out.println("Pembayaran UKT berhasil.");
            System.out.println("Nominal: Rp" + tagihanUKT);
            System.out.println("Status UKT: LUNAS");
            System.out.println("Sisa saldo: Rp" + saldo);
        } else {
            System.out.println("Saldo tidak cukup untuk membayar UKT.");
            System.out.println("Tagihan UKT: Rp" + tagihanUKT);
            System.out.println("Saldo saat ini: Rp" + saldo);
        }
    }

    public static void main(String[] args) {
        int pilihan;
        do {
            System.out.println("=== MENU KEUANGAN MAHASISWA ===");
            System.out.println("1. Tambah pemasukan");
            System.out.println("2. Catat pengeluaran");
            System.out.println("3. Lihat saldo");
            System.out.println("4. Cek kondisi keuangan");
            System.out.println("5. Cek status UKT");
            System.out.println("6. Bayar UKT");
            System.out.println("7. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = input.nextInt();

            switch (pilihan) {
                case 1:
                    System.out.print("Masukkan pemasukan : Rp ");
                    double masuk = input.nextDouble();
                    pemasukan(masuk);
                    break;
                case 2:
                    System.out.print("Masukkan pengeluaran : Rp ");
                    double keluar = input.nextDouble();
                    pengeluaran(keluar);
                    break;
                case 3:
                    lihatSaldo();
                    break;
                case 4:
                    cekKeuangan();
                    break;
                case 5:
                    cekUKT();
                    break;
                case 6:
                    bayarUKT();
                    break;
                case 7:
                    System.out.println("Program selesai.");
                    break;
                default:
                    System.out.println("Pilihan tidak tersedia!");
            }
        } while (pilihan != 7);
        input.close();
    }
}
