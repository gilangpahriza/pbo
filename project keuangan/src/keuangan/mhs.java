package keuangan;

import java.util.Scanner;

public class mhs {

    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {

        data mahasiswa = new data();

        int pilihan;

        while (true) {

            System.out.println("\n=== MENU KEUANGAN MAHASISWA ===");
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

                    double masuk;

                    System.out.print("Masukkan pemasukan: Rp");
                    masuk = input.nextDouble();

                    //Calling Sequence
                    mahasiswa.masukkan(masuk);

                    break;

                case 2:

                    double keluar;

                    System.out.print("Masukkan pengeluaran: Rp");
                    keluar = input.nextDouble();

                    //Calling Sequence
                    mahasiswa.pengeluaran(keluar);

                    break;

                case 3:

                    mahasiswa.lihatSaldo();

                    break;

                case 4:

                    mahasiswa.cekuang();

                    break;

                case 5:

                    mahasiswa.cekUKT();

                    break;

                case 6:

                    mahasiswa.bayarUKT();

                    break;

                case 7:

                    System.out.println("Program selesai.");

                    input.close();

                    return;

                default:

                    System.out.println("Pilihan tidak tersedia!");
            }
        }
    }
}
