package keuangan;

import java.util.Scanner;

public class Mhs {

    // POLYMORPHISM: Parameter bertipe Superclass (AkunKeuangan[])
    public static void cetakDaftarAkun(AkunKeuangan[] daftarAkun) {
        for (int i = 0; i < daftarAkun.length; i++) {
            System.out.println((i + 1) + ". " + daftarAkun[i].getNama() + " (" + daftarAkun[i].getJalurMasuk() + ")");
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // POLYMORPHISM: Array bertipe Superclass menampung objek Subclass yang berbeda
        AkunKeuangan[] daftarMhs = {
            new MahasiswaReguler("Budi"),
            new MahasiswaBeasiswa("Siti")
        };

        Transaksi[] dataTransaksi = new Transaksi[50];
        int totalTransaksi = 0;

        while (true) {
            System.out.println("\n=== PILIH AKUN MAHASISWA ===");
            cetakDaftarAkun(daftarMhs);
            System.out.println("0. Keluar Program");
            System.out.print("Pilih mahasiswa: ");
            int pilihMhs = input.nextInt();

            if (pilihMhs == 0) {
                System.out.println("Program selesai.");
                break;
            }

            if (pilihMhs < 1 || pilihMhs > daftarMhs.length) {
                System.out.println("Pilihan tidak tersedia!");
                continue;
            }

            // POLYMORPHISM: Referensi bertipe Superclass menunjuk ke objek Subclass yang dipilih
            AkunKeuangan mahasiswa = daftarMhs[pilihMhs - 1];

            while (true) {
                System.out.println("\n=== MENU KEUANGAN (" + mahasiswa.getNama().toUpperCase() + ") ===");
                System.out.println("1. Tambah pemasukan");
                System.out.println("2. Catat pengeluaran");
                System.out.println("3. Lihat saldo");
                System.out.println("4. Cek kondisi keuangan");
                System.out.println("5. Cek status UKT");
                System.out.println("6. Bayar UKT");
                System.out.println("7. Lihat riwayat transaksi");
                System.out.println("8. Ganti mahasiswa");
                System.out.print("Pilih menu: ");

                int pilihan = input.nextInt();

                if (pilihan == 1) {
                    System.out.print("Masukkan pemasukan: Rp");
                    double masuk = input.nextDouble();
                    mahasiswa.masukkan(masuk);

                    if (masuk > 0) {
                        dataTransaksi[totalTransaksi] = new Transaksi(mahasiswa.getNama(), "Pemasukan", masuk);
                        totalTransaksi++;
                    }

                } else if (pilihan == 2) {
                    System.out.print("Masukkan pengeluaran: Rp");
                    double keluar = input.nextDouble();
                    double saldoAwal = mahasiswa.getSaldo();
                    mahasiswa.pengeluaran(keluar);

                    if (keluar > 0 && keluar <= saldoAwal) {
                        dataTransaksi[totalTransaksi] = new Transaksi(mahasiswa.getNama(), "Pengeluaran", keluar);
                        totalTransaksi++;
                    }

                } else if (pilihan == 3) {
                    mahasiswa.lihatSaldo();

                } else if (pilihan == 4) {
                    mahasiswa.cekuang();

                } else if (pilihan == 5) {
                    mahasiswa.cekUKT();

                } else if (pilihan == 6) {
                    boolean belumLunas = !mahasiswa.getUktLunas();
                    mahasiswa.bayarUKT();

                    if (belumLunas && mahasiswa.getUktLunas()) {
                        dataTransaksi[totalTransaksi] = new Transaksi(mahasiswa.getNama(), mahasiswa.getTagihanUKT());
                        totalTransaksi++;
                    }

                } else if (pilihan == 7) {
                    System.out.println("\n=== RIWAYAT TRANSAKSI ===");
                    if (totalTransaksi == 0) {
                        System.out.println("Belum ada transaksi.");
                    } else {
                        for (int i = 0; i < totalTransaksi; i++) {
                            System.out.println((i + 1) + ". " + dataTransaksi[i].getNamaMhs() + " | "
                                    + dataTransaksi[i].getJenisTransaksi() + " : Rp" + (long) dataTransaksi[i].getNominal());
                        }
                    }

                } else if (pilihan == 8) {
                    break;

                } else {
                    System.out.println("Pilihan tidak tersedia!");
                }
            }
        }

        input.close();
    }
}