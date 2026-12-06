# Pertemuan 05 — Function, Array & Looping

## 📖 Deskripsi
Pertemuan kelima membahas penggabungan antara **Function (Method)**, **Array**, dan **Looping** dalam bahasa pemrograman Java pada mata kuliah Pemrograman Berorientasi Objek (CSF308).

Pada pertemuan ini dipelajari cara menyimpan sekumpulan data bertipe sama dalam struktur Array, menelusuri dan memproses data menggunakan perulangan, mengintegrasikan *method* dengan alur menu dan logika transaksi, serta mengembangkannya pada studi kasus **Sistem Pengelolaan Keuangan Mahasiswa (`Quiz.pertemuan_5.keuangan`)** yang dilengkapi fitur pengecekan dan pembayaran UKT.

---

## ✨ Tujuan Pembelajaran
Setelah mempelajari materi pada pertemuan ini, diharapkan mahasiswa mampu:
- Memahami konsep struktur data Array (indeks, ukuran tetap, dan pengaksesan elemen) dalam Java
- Mendeklarasikan, menginisialisasi, serta menelusuri elemen array menggunakan perulangan `for` dan *enhanced for loop* (`for-each`)
- Mengirimkan array maupun nilai ke dalam *method* untuk memproses data secara terstruktur
- Mengintegrasikan fungsi, array, dan perulangan ke dalam studi kasus **Sistem Pengelolaan Keuangan Mahasiswa** (termasuk fitur *Cek Status UKT* dan *Bayar UKT*)

---

## 🧠 Materi Ringkas

### 1. Apa itu Array dalam Java?
Array adalah struktur data yang digunakan untuk menyimpan sekumpulan elemen dengan tipe data yang sama dalam satu nama variabel yang tersusun secara berurutan di memori.

**Karakteristik Utama Array:**
- **Homogen:** Seluruh elemen di dalam satu array harus memiliki tipe data yang sama (misalnya semuanya `String` atau semuanya `double`)
- **Berbasis Indeks (Zero-Based Indexing):** Pengaksesan elemen dimulai dari indeks ke-0 hingga indeks ke-`(length - 1)`
- **Ukuran Tetap (Fixed Size):** Kapasitas atau panjang array ditentukan saat pertama kali dibuat dan diakses melalui properti `.length`

**Deklarasi & Inisialisasi Array:**
```java
// Cara 1: Deklarasi dengan menentukan kapasitas terlebih dahulu
double[] riwayatTransaksi = new double[3];
riwayatTransaksi[0] = 9000000;
riwayatTransaksi[1] = -100000;
riwayatTransaksi[2] = -1200000;

// Cara 2: Deklarasi langsung dengan nilai awal
String[] daftarMenu = {
    "Tambah pemasukan",
    "Catat pengeluaran",
    "Lihat saldo",
    "Cek kondisi keuangan",
    "Cek status UKT",
    "Bayar UKT",
    "Keluar"
};
```

### 2. Mengolah Array dengan Perulangan (Looping)
Untuk menampilkan, mencari, atau memperbarui seluruh isi array secara efisien, digunakan struktur perulangan:

#### 2.1 Menggunakan `for` Loop Standar
Digunakan ketika membutuhkan nomor indeks secara eksplisit (misalnya untuk penomoran menu atau mengakses elemen berdasarkan posisi indeks).
```java
for (int i = 0; i < daftarMenu.length; i++) {
    System.out.println((i + 1) + ". " + daftarMenu[i]);
}
```

#### 2.2 Menggunakan *Enhanced for Loop* (`for-each`)
Digunakan untuk membaca seluruh elemen array secara berurutan tanpa perlu mengelola indeks secara manual.
```java
for (String menu : daftarMenu) {
    System.out.println("- " + menu);
}
```

### 3. Mengintegrasikan Array ke dalam Method
Array maupun variabel dapat diproses di dalam *method* terpisah agar kode bersifat modular—misalnya untuk memvalidasi transaksi, menghitung saldo, memeriksa kondisi keuangan, serta mengecek dan memproses pembayaran UKT.
```java
public static boolean cukupSaldoUKT(double saldoSaatIni, double tagihan) {
    return saldoSaatIni >= tagihan;
}
```

---

## 💻 Implementasi Program (Studi Kasus: Pengelolaan Keuangan Mahasiswa)

Program ini mengimplementasikan *method* modular (`pemasukan`, `pengeluaran`, `lihatSaldo`, `cekKeuangan`, `cekUKT`, dan `bayarUKT`) dengan perulangan menu serta penambahan fitur pengecekan dan pembayaran tagihan UKT.

```java
package Quiz.pertemuan_5;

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
```

### Contoh Output Program
```text
=== MENU KEUANGAN MAHASISWA ===
1. Tambah pemasukan
2. Catat pengeluaran
3. Lihat saldo
4. Cek kondisi keuangan
5. Cek status UKT
6. Bayar UKT
7. Keluar
Pilih menu: 1
Masukkan pemasukan : Rp 9000000
Pemasukan berhasil!
=== MENU KEUANGAN MAHASISWA ===
1. Tambah pemasukan
2. Catat pengeluaran
3. Lihat saldo
4. Cek kondisi keuangan
5. Cek status UKT
6. Bayar UKT
7. Keluar
Pilih menu: 3
Saldo saat ini: Rp9000000.0
=== MENU KEUANGAN MAHASISWA ===
1. Tambah pemasukan
2. Catat pengeluaran
3. Lihat saldo
4. Cek kondisi keuangan
5. Cek status UKT
6. Bayar UKT
7. Keluar
Pilih menu: 2
Masukkan pengeluaran : Rp 100000
Pengeluaran berhasil!
=== MENU KEUANGAN MAHASISWA ===
1. Tambah pemasukan
2. Catat pengeluaran
3. Lihat saldo
4. Cek kondisi keuangan
5. Cek status UKT
6. Bayar UKT
7. Keluar
Pilih menu: 5

=== STATUS UKT ===
Tagihan UKT: Rp1200000.0
Status UKT: BELUM LUNAS
Silakan lakukan pembayaran UKT.
Saldo saat ini: Rp8900000.0
=== MENU KEUANGAN MAHASISWA ===
1. Tambah pemasukan
2. Catat pengeluaran
3. Lihat saldo
4. Cek kondisi keuangan
5. Cek status UKT
6. Bayar UKT
7. Keluar
Pilih menu: 6
Pembayaran UKT berhasil.
Nominal: Rp1200000.0
Status UKT: LUNAS
Sisa saldo: Rp7700000.0
=== MENU KEUANGAN MAHASISWA ===
1. Tambah pemasukan
2. Catat pengeluaran
3. Lihat saldo
4. Cek kondisi keuangan
5. Cek status UKT
6. Bayar UKT
7. Keluar
Pilih menu: 7
Program selesai.
```[cite: 10]

---

## 📝 Tugas Praktikum 05
**Project — Sistem Pengelolaan Keuangan Mahasiswa (`Quiz.pertemuan_5.keuangan`)**
Mengembangkan program pengelolaan keuangan mahasiswa dengan struktur *method* yang terpisah serta tambahan fitur **Cek Status UKT (`cekUKT()`)** dan **Bayar UKT (`bayarUKT()`)** dalam menu interaktif berulang.

---

## 🗂️ Struktur File
```text
pertemuan_5/
 ├── laporan/
 │   └── LAPORAN 5_20250801003_moch gilang pahriza.pdf
 ├── Task/
 │   └── keuangan.java
 └── README.MD
```

---

## 📚 Kesimpulan
Pada pertemuan kelima telah dipelajari cara mengintegrasikan **Function (Method)**, **Array**, dan **Looping** dalam bahasa Java untuk mengelola data dan alur program secara terstruktur, yang diterapkan pada pengembangan **Sistem Pengelolaan Keuangan Mahasiswa** dengan penambahan fitur pengecekan status dan pembayaran UKT.