# Pertemuan 04 — Function and Parameter

## 📖 Deskripsi
Pertemuan keempat membahas konsep modularisasi kode menggunakan **Function (Method)** dan **Parameter** dalam bahasa pemrograman Java pada mata kuliah Pemrograman Berorientasi Objek (CSF308).

Pada pertemuan ini dipelajari cara memecah program menjadi beberapa sub-program (*method*) yang lebih terstruktur dan dapat digunakan kembali (*reusable*), perbedaan antara *method* bertipe `void` dan *method* yang mengembalikan nilai (*return value*), mekanisme pengiriman argumen melalui parameter, serta penerapannya pada studi kasus **Sistem Pengelolaan Keuangan Mahasiswa** (Tugas Praktikum 4).

---

## ✨ Tujuan Pembelajaran
Setelah mempelajari materi pada pertemuan ini, diharapkan mahasiswa mampu:
- Memahami konsep fungsi (*method*) dan manfaat modularisasi dalam pemrograman Java.
- Membedakan antara *method* tanpa nilai kembalian (`void`) dan *method* dengan nilai kembalian (`return`).
- Mendefinisikan serta memanggil *method* dengan maupun tanpa parameter (*pass-by-value*).
- Menerapkan struktur *method* dan parameter ke dalam studi kasus **Sistem Pengelolaan Keuangan Mahasiswa**.

---

## 🧠 Materi Ringkas

### 1. Apa itu Function (Method) dalam Java?
Dalam pemrograman berorientasi objek (khususnya Java), fungsi dikenal dengan istilah **Method**. Method adalah blok kode terpisah di dalam sebuah kelas yang dirancang untuk menjalankan satu tugas spesifik dan hanya dieksekusi ketika dipanggil.

### 2. Manfaat Penggunaan Method
- **Reusability (Dapat Digunakan Kembali):** Kode yang sama tidak perlu ditulis berulang kali, cukup dipanggil melalui nama *method*-nya.
- **Modularity (Modular):** Memecah program kompleks menjadi bagian-bagian kecil yang lebih mudah dikelola.
- **Readability & Maintenance:** Kode menjadi jauh lebih rapi, mudah dibaca, dan mudah diperbaiki jika terjadi *bug*.

### 3. Struktur dan Jenis Method dalam Java
**Sintaks Dasar Method:**
```java
modifier tipeKembalian namaMethod(tipeParameter1 namaParameter1, tipeParameter2 namaParameter2) {
    // Badan method (blok kode yang dijalankan)
    return nilaiKembalian; // Wajib ada jika tipeKembalian bukan void
}
```

#### 3.1 Method Tanpa Nilai Kembalian (`void`)
Method yang hanya menjalankan sekumpulan perintah (seperti menampilkan informasi saldo atau status keuangan ke layar) tanpa mengembalikan data apa pun ke pemanggilnya.
```java
static void lihatSaldo() {
    System.out.println("Saldo saat ini: Rp" + saldo);
}
```

#### 3.2 Method Dengan Nilai Kembalian (`Return Value`)
Method yang memproses data transaksi dan mengembalikan hasil akhir bertipe tertentu (`int`, `double`, `String`, `boolean`, dll.) menggunakan kata kunci `return`.
```java
static double pemasukan(double jumlah) {
    if (jumlah > 0) {
        saldo = saldo + jumlah;
        System.out.println("Pemasukan berhasil!");
    } else {
        System.out.println("Jumlah tidak valid!");
    }
    return saldo;
}
```

### 4. Parameter dan Argumen (*Pass-by-Value*)
- **Parameter:** Variabel yang didefinisikan di dalam tanda kurung `()` pada deklarasi *method* sebagai penampung data masukan (contoh: `double jumlah`).
- **Argumen:** Nilai aktual yang dikirimkan saat *method* tersebut dipanggil (contoh: `masuk` atau `keluar`).
- **Pass-by-Value:** Mekanisme pengiriman data pada Java di mana salinan nilai argumen dikirim ke parameter *method*, sehingga perubahan nilai parameter bertipe primitif di dalam *method* tidak mengubah nilai variabel aslinya di luar *method*.

### 5. Method Overloading (Pengenalan Singkat)
Java mengizinkan pembuatan beberapa *method* dengan nama yang sama di dalam satu kelas, selama memiliki jumlah atau tipe parameter yang berbeda.

---

## 💻 Implementasi Program (Studi Kasus: Pengelolaan Keuangan Mahasiswa)

Program ini memisahkan setiap fitur pengelolaan keuangan ke dalam *method* masing-masing (`pemasukan`, `pengeluaran`, `lihatSaldo`, dan `cekKeuangan`) yang dipanggil melalui menu interaktif menggunakan perulangan `do-while` dan percabangan `switch-case`.

```java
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
```

### Contoh Output Program
```text
=== MENU KEUANGAN MAHASISWA ===
1. Tambah pemasukan
2. Catat pengeluaran
3. Lihat saldo
4. Cek kondisi keuangan
5. Keluar
Pilih menu: 1
Masukkan pemasukan : Rp 2000000
Pemasukan berhasil!
=== MENU KEUANGAN MAHASISWA ===
1. Tambah pemasukan
2. Catat pengeluaran
3. Lihat saldo
4. Cek kondisi keuangan
5. Keluar
Pilih menu: 2
Masukkan pengeluaran : Rp 25000
Pengeluaran berhasil!
=== MENU KEUANGAN MAHASISWA ===
1. Tambah pemasukan
2. Catat pengeluaran
3. Lihat saldo
4. Cek kondisi keuangan
5. Keluar
Pilih menu: 3
Saldo saat ini: Rp1975000.0
=== MENU KEUANGAN MAHASISWA ===
1. Tambah pemasukan
2. Catat pengeluaran
3. Lihat saldo
4. Cek kondisi keuangan
5. Keluar
Pilih menu: 4
Keuangan aman
=== MENU KEUANGAN MAHASISWA ===
1. Tambah pemasukan
2. Catat pengeluaran
3. Lihat saldo
4. Cek kondisi keuangan
5. Keluar
Pilih menu: 5
Program selesai.
```

---

## 📝 Tugas Praktikum 04
**Project — Sistem Pengelolaan Keuangan Mahasiswa (`Quiz.pertemuan_4.Task.keungan`)**
Membangun program Java modular yang memisahkan logika transaksi pemasukan (`pemasukan(double jumlah)`), pencatatan pengeluaran (`pengeluaran(double jumlah)`), pengecekan nominal saldo (`lihatSaldo()`), dan evaluasi kondisi keuangan (`cekKeuangan()`) ke dalam *method* terpisah dengan dukungan menu interaktif.

---

## 🗂️ Struktur File
```text
pertemuan_4/
 ├── laporan/
 │   └── LAPORAN 4_20250801003_MOCH GILANG PAHRIZA.pdf
 ├── Task/
 │   └── keungan.java
 ├── README.MD
 └── Week 4 - Function and Parameter.pptx
```

---

## 📚 Kesimpulan
Pada pertemuan keempat telah dipelajari cara menyusun kode program Java yang modular menggunakan **Function (Method)** dan **Parameter**, mulai dari membedakan *method* `void` dan *method* dengan *return value*, mengirimkan argumen ke dalam parameter, hingga menerapkannya pada studi kasus **Sistem Pengelolaan Keuangan Mahasiswa** yang dilengkapi validasi transaksi menggunakan percabangan `if-else`, `switch-case`, dan perulangan `do-while`.