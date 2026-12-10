package Quiz.pertemuan_09.project;

import java.util.Scanner;

public class Mhs {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Inisialisasi objek langsung dari masing-masing Subclass (tersimpan di Heap Memory)
        MahasiswaReguler mhsReguler = new MahasiswaReguler("Budi");
        MahasiswaBeasiswa mhsBeasiswa = new MahasiswaBeasiswa("Siti");

        // Array untuk menyimpan riwayat transaksi keuangan
        Transaksi[] dataTransaksi = new Transaksi[50];
        int totalTransaksi = 0;

     
        while (true) {
            System.out.println("\n=== PILIH AKUN MAHASISWA ===");
            System.out.println("1. " + mhsReguler.getNama() + " (" + mhsReguler.getJalurMasuk() + ")");
            System.out.println("2. " + mhsBeasiswa.getNama() + " (" + mhsBeasiswa.getJalurMasuk() + ")");
            System.out.println("0. Keluar Program");
            System.out.print("Pilih mahasiswa: ");
            int pilihMhs = input.nextInt();

            if (pilihMhs == 0) {
                System.out.println("Program selesai.");
                break;
            }

            if (pilihMhs != 1 && pilihMhs != 2) {
                System.out.println("Pilihan tidak tersedia!");
                continue;
            }

           
            while (true) {
                String namaAktif = (pilihMhs == 1) ? mhsReguler.getNama() : mhsBeasiswa.getNama();

                System.out.println("\n=== MENU KEUANGAN (" + namaAktif.toUpperCase() + ") ===");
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

                    if (pilihMhs == 1) {
                        mhsReguler.masukkan(masuk);
                    } else {
                        mhsBeasiswa.masukkan(masuk);
                    }

                    if (masuk > 0) {
                        // Menyimpan transaksi menggunakan Constructor Overloading 1
                        dataTransaksi[totalTransaksi] = new Transaksi(namaAktif, "Pemasukan", masuk);
                        totalTransaksi++;
                    }

                } else if (pilihan == 2) {
                    System.out.print("Masukkan pengeluaran: Rp");
                    double keluar = input.nextDouble();
                    double saldoAwal = (pilihMhs == 1) ? mhsReguler.getSaldo() : mhsBeasiswa.getSaldo();

                    if (pilihMhs == 1) {
                        mhsReguler.pengeluaran(keluar);
                    } else {
                        mhsBeasiswa.pengeluaran(keluar);
                    }

                    if (keluar > 0 && keluar <= saldoAwal) {
                        // Menyimpan transaksi menggunakan Constructor Overloading 1
                        dataTransaksi[totalTransaksi] = new Transaksi(namaAktif, "Pengeluaran", keluar);
                        totalTransaksi++;
                    }

                } else if (pilihan == 3) {
                    if (pilihMhs == 1) mhsReguler.lihatSaldo();
                    else mhsBeasiswa.lihatSaldo();

                } else if (pilihan == 4) {
                    if (pilihMhs == 1) mhsReguler.cekuang();
                    else mhsBeasiswa.cekuang();

                } else if (pilihan == 5) {
                    if (pilihMhs == 1) mhsReguler.cekUKT();
                    else mhsBeasiswa.cekUKT();

                } else if (pilihan == 6) {
                    boolean belumLunas = (pilihMhs == 1) ? !mhsReguler.getUktLunas() : !mhsBeasiswa.getUktLunas();

                    if (pilihMhs == 1) {
                        mhsReguler.bayarUKT();
                        if (belumLunas && mhsReguler.getUktLunas()) {
                            dataTransaksi[totalTransaksi] = new Transaksi(namaAktif, mhsReguler.getTagihanUKT());
                            totalTransaksi++;
                        }
                    } else {
                        mhsBeasiswa.bayarUKT();
                        if (belumLunas && mhsBeasiswa.getUktLunas()) {
                            dataTransaksi[totalTransaksi] = new Transaksi(namaAktif, mhsBeasiswa.getTagihanUKT());
                            totalTransaksi++;
                        }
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