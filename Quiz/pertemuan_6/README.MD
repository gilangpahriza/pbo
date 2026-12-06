# Pertemuan 06 — Encapsulation (Concept & Case Study)

<p>
  <img src="https://img.shields.io/badge/Topic-Encapsulation-9B2C66?style=flat-square" alt="Topic" />
  <img src="https://img.shields.io/badge/Case_Study-Sistem_Keuangan_Mahasiswa-E07A5F?style=flat-square" alt="Case Study" />
  <img src="https://img.shields.io/badge/Java-27_LTS-3D405B?style=flat-square" alt="Java" />
</p>

## 📖 Deskripsi

Pertemuan keenam membahas konsep **Encapsulation (Pembungkusan / Enkapsulasi)** pada mata kuliah **Pemrograman Berorientasi Objek**.

Pada pertemuan ini dipelajari mekanisme penyembunyian data (*information hiding*), penggunaan *access modifier* (`private`, `public`, `protected`, *default*), penerapan *method* **Getter (Accessor)** dan **Setter (Mutator)** beserta validasi data, pemisahan program menjadi dua kelas terpisah, serta penerapannya dalam studi kasus berkelanjutan **Sistem Pengelolaan Keuangan Mahasiswa** (`class data` dan `class Keuangan`).

## ✨ Tujuan Pembelajaran

Setelah mempelajari materi pada pertemuan ini, diharapkan mahasiswa mampu :

1. Memahami konsep dan manfaat **Encapsulation** dalam menjaga keamanan data pada suatu *class*.
2. Membedakan fungsi dan jangkauan *access modifier* (`private`, `public`, `protected`, dan *default*) di Java.
3. Membuat dan mengimplementasikan **Constructor**, **Getter**, dan **Setter** dengan validasi logika.
4. Memisahkan struktur program studi kasus **Sistem Pengelolaan Keuangan Mahasiswa** menjadi dua *class* berbasis objek (`class data` dan `class Keuangan`).

## 1. Apa itu Encapsulation (Enkapsulasi)?

**Encapsulation (Enkapsulasi)** merupakan salah satu dari empat pilar utama Pemrograman Berorientasi Objek yang membungkus **data (attribute)** dan **fungsi (method)** ke dalam satu kesatuan unit yang disebut **class**, sekaligus membatasi akses langsung dari luar kelas tersebut.

Tujuan utama dari enkapsulasi adalah **Information Hiding (Penyembunyian Informasi)** agar data penting di dalam objek—seperti `saldo`, `tagihanUKT`, dan status `uktLunas`—tidak dapat diubah secara sembarangan dari luar kelas.

```Java
+----------------------------------------------------+
|                     class data                     |
|  +----------------------------------------------+  |
|  |  private saldo, tagihanUKT, uktLunas         |  |
|  |  (Data Terkunci)                             |  |
|  +----------------------------------------------+  |
|                         ▲                          |
|                         │ (Akses Terkontrol)       |
|                         ▼                          |
|  +----------------------------------------------+  |
|  |  public Constructor, Getter, Setter & Logic  |  |
|  +----------------------------------------------+  |
+----------------------------------------------------+
```

## 2. Access Modifier pada Java

Untuk mengatur hak akses atribut maupun *method* di dalam sebuah *class*, Java menyediakan empat jenis *access modifier*:

- **private** : Hanya dapat diakses dari dalam *class* itu sendiri (digunakan pada atribut `saldo`, `tagihanUKT`, dan `uktLunas`).
- **default** *(tanpa keyword)* : Hanya dapat diakses oleh *class-class* yang berada dalam satu *package* yang sama.
- **protected** : Dapat diakses dalam satu *package* yang sama serta oleh *subclass* (kelas turunan) di *package* lain.
- **public** : Dapat diakses secara bebas dari seluruh *class* dan *package* mana pun (digunakan untuk *constructor*, *getter*, *setter*, dan *method* transaksi).

## 3. Getter (Accessor) dan Setter (Mutator)

Karena atribut dideklarasikan sebagai `private`, kelas utama (`Keuangan`) membutuhkan perantara berupa *method* `public` di dalam `class data` untuk membaca maupun mengubah nilainya:

- **Getter (Accessor)** : *Method* yang berfungsi untuk mengambil atau membaca nilai dari atribut `private` (contoh: `getSaldo()`, `getTagihanUKT()`, `isUktLunas()`).
- **Setter (Mutator)** : *Method* yang berfungsi untuk mengubah atau menetapkan nilai baru ke atribut `private` (contoh: `setSaldo()`, `setTagihanUKT()`, `setUktLunas()`).

```Java
Keuangan.java ──► setSaldo(...) ──► [ Proses Transaksi ] ──► private saldo
Keuangan.java ◄── getSaldo()    ◄─────────────────────────── private saldo
```

## 4. Implementasi Program Java (Encapsulation — Sistem Keuangan Mahasiswa)

Berikut adalah implementasi enkapsulasi dan pemisahan dua *class* pada `class data` dan program utamanya (`Keuangan.java`):

### 4.1 Class `data.java`

```Java
package Quiz.pertemuan_6.Task;

public class data {
    private double saldo;
    private double tagihanUKT;
    private boolean uktLunas;

    // Constructor
    public data() {
        this.saldo = 0;
        this.tagihanUKT = 1200000;
        this.uktLunas = false;
    }

    // Getter & Setter
    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public double getTagihanUKT() {
        return tagihanUKT;
    }

    public void setTagihanUKT(double tagihanUKT) {
        this.tagihanUKT = tagihanUKT;
    }

    public boolean isUktLunas() {
        return uktLunas;
    }

    public void setUktLunas(boolean uktLunas) {
        this.uktLunas = uktLunas;
    }

    // Fungsi Tambah pemasukan
    public void masukkan(double jumlah) {
        if (jumlah > 0) {
            setSaldo(getSaldo() + jumlah);
            System.out.println("Pemasukan berhasil.");
        } else {
            System.out.println("Jumlah tidak valid.");
        }
    }

    // Fungsi Mencatat pengeluaran
    public void pengeluaran(double jumlah) {
        if (jumlah <= 0) {
            System.out.println("Jumlah tidak valid.");
        } else if (jumlah <= getSaldo()) {
            setSaldo(getSaldo() - jumlah);
            System.out.println("Pengeluaran berhasil.");
        } else {
            System.out.println("Saldo tidak mencukupi.");
        }
    }

    // Fungsi Melihat saldo
    public void lihatSaldo() {
        System.out.println("Saldo saat ini: Rp" + getSaldo());
    }

    // Fungsi Mengecek kondisi keuangan
    public void cekuang() {
        if (getSaldo() > 500000) {
            System.out.println("Saldo aman banget.");
        } else if (getSaldo() > 0) {
            System.out.println("Keuangan menipis");
        } else {
            System.out.println("Saldo habis");
        }
    }

    // Cek status UKT
    public void cekUKT() {
        System.out.println("\n=== STATUS UKT ===");
        System.out.println("Tagihan UKT: Rp" + getTagihanUKT());

        if (isUktLunas()) {
            System.out.println("Status UKT: LUNAS");
            System.out.println("Tagihan sudah dibayar.");
        } else {
            System.out.println("Status UKT: BELUM LUNAS");
            System.out.println("Silakan lakukan pembayaran UKT.");
        }

        System.out.println("Saldo saat ini: Rp" + getSaldo());
    }

    // Bayar UKT
    public void bayarUKT() {
        if (isUktLunas()) {
            System.out.println("UKT sudah lunas.");
        } else if (getSaldo() >= getTagihanUKT()) {
            setSaldo(getSaldo() - getTagihanUKT());
            setUktLunas(true);
            System.out.println("Pembayaran UKT berhasil.");
            System.out.println("Nominal: Rp" + getTagihanUKT());
            System.out.println("Status UKT: LUNAS");
            System.out.println("Sisa saldo: Rp" + getSaldo());
        } else {
            System.out.println("Saldo tidak cukup untuk membayar UKT.");
            System.out.println("Tagihan UKT: Rp" + getTagihanUKT());
            System.out.println("Saldo saat ini: Rp" + getSaldo());
        }
    }
}
```

### 4.2 Class `Keuangan.java`

```Java
package Quiz.pertemuan_6.Task;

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
```

**Output** :

```Java
=== MENU KEUANGAN MAHASISWA ===
1. Tambah pemasukan
2. Catat pengeluaran
3. Lihat saldo
4. Cek kondisi keuangan
5. Cek status UKT
6. Bayar UKT
7. Keluar
Pilih menu: 1
Masukkan pemasukan: Rp9000000
Pemasukan berhasil.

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
Masukkan pengeluaran: Rp100000
Pengeluaran berhasil.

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
Pilih menu: 4
Saldo aman banget.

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
```

## 📝 Task & Quiz Pertemuan 06

1. **Case Study — Refactoring Sistem Pengelolaan Keuangan Mahasiswa (`class data` & `class Keuangan`)**
   Memisahkan logika program dan tampilan menu ke dalam dua *class* berbeda, serta menerapkan konsep **Encapsulation** dengan atribut `private`, *constructor* default, serta *method* **Getter** dan **Setter** untuk mengelola transaksi pemasukan, pengeluaran, pengecekan kondisi saldo, dan pembayaran UKT.

## 🗂️ Struktur File

```Java
pertemuan_6/
 ├── Laporan/
 │   └── LAPORAN 6_20250801003_moch gilang pahriza.pdf
 ├── Task/
 │   ├── data.java
 │   └── Keuangan.java
 └── README.MD
```

## 📚 Kesimpulan

Pada pertemuan keenam telah dipelajari konsep **Encapsulation (Enkapsulasi)** sebagai mekanisme untuk melindungi integritas data di dalam suatu *class* dengan menjadikan atribut bersifat `private` dan menyediakan akses terkontrol melalui *method* **Constructor**, **Getter**, dan **Setter**, yang berhasil diterapkan pada pemisahan `class data` dan `class Keuangan` untuk studi kasus **Sistem Pengelolaan Keuangan Mahasiswa**.