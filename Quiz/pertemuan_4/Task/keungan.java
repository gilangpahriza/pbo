package Quiz.pertemuan_4.Task;

import java.util.Scanner;

public class keungan {
    static Scanner input = new Scanner(System.in);
    static double saldo = 0;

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

    public static void main(String[] args) {
        int pilihan;
        do {
            System.out.println("=== MENU KEUANGAN MAHASISWA ===");
            System.out.println("1. Tambah pemasukan");
            System.out.println("2. Catat pengeluaran");
            System.out.println("3. Lihat saldo");
            System.out.println("4. Cek kondisi keuangan");
            System.out.println("5. Keluar");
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
                    System.out.println("Program selesai.");
                    break;
                default:
                    System.out.println("Pilihan tidak tersedia!");
            }
        } while (true);
        
    }
}
