package Quiz.pertemuan_06.task;

import java.util.Scanner;

// Class utama
public class Keuangan {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // Membuat objek
        data D = new data();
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
            int pilihan = input.nextInt();
            switch (pilihan) {
                case 1:
                    System.out.print("Masukkan pemasukan: Rp");
                    double masuk = input.nextDouble();
                    D.masukkan(masuk);
                    break;
                case 2:
                    System.out.print("Masukkan pengeluaran: Rp");
                    double keluar = input.nextDouble();
                    D.pengeluaran(keluar);
                    break;
                case 3:
                    D.lihatSaldo();
                    break;
                case 4:
                    D.cekuang();
                    break;
                case 5:
                    D.cekUKT();
                    break;
                case 6:
                    D.bayarUKT();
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