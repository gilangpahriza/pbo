# Latihan Pertemuan 11: Exception Handling

## Soal 1 — Tebak Output (`try`, `catch`, `finally`)

### Kode Program

```java
package Quiz.pertemuan_11.Task;

public class soal1 {
    public static void main(String[] args) {
        int[] angka = {10, 20, 30};
        try {
            System.out.println("A");
            System.out.println(angka[3]);
            System.out.println("B");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("C");
        } finally {
            System.out.println("D");
        }
        System.out.println("E");
    }
}
```

### Output

```text
A
C
D
E
```

### Penjelasan

Baris `"B"` **tidak ikut tercetak**.

1. Program mencetak `"A"` terlebih dahulu di dalam blok `try`.
2. Saat mengeksekusi `System.out.println(angka[3]);`, program melempar **`ArrayIndexOutOfBoundsException`** karena array `angka` hanya memiliki 3 elemen (indeks `0` sampai `2`).
3. Alur eksekusi di dalam blok `try` langsung terhenti di baris error tersebut dan melompat ke blok `catch`, sehingga baris `System.out.println("B");` dilewati.
4. Blok `catch` menangani exception dan mencetak `"C"`.
5. Blok `finally` selalu dieksekusi baik terjadi error maupun tidak, sehingga mencetak `"D"`.
6. Baris terakhir di luar blok `try-catch-finally` dijalankan dan mencetak `"E"`.

---

## Soal 2 — Identifikasi Jenis Exception

### Potongan Kode

```java
// 1.
int hasil = 15 / 0;

// 2.
String nama = null; System.out.println(nama.length());

// 3.
int nilai = Integer.parseInt("sepuluh");

// 4.
int[] data = {1, 2}; System.out.println(data[5]);
```

### Jawaban

1. **`ArithmeticException`** -> Angka bulat tidak bisa dibagi dengan 0.
2. **`NullPointerException`** -> Variabel `nama` bernilai `null` tapi dipanggil method `length()`.
3. **`NumberFormatException`** -> Teks `"sepuluh"` bukan format angka sehingga gagal diubah ke `int`.
4. **`ArrayIndexOutOfBoundsException`** -> Indeks ke-5 tidak ada karena isi array cuma 2 data.

---

## Soal 3 — Cari dan Perbaiki Bug (*Debugging*)

### Kode Sebelumnya

```java
Scanner sc = new Scanner(System.in);
while (true) {
    try {
        System.out.print("Masukkan umur: ");
        int umur = sc.nextInt();
        System.out.println("Umur: " + umur);
        break;
    } catch (Exception e) {
        System.out.println("Terjadi error lain.");
    } catch (InputMismatchException e) {
        System.out.println("Harus berupa angka!");
    }
}
```

### Penyebab Error & Solusi

1. **Posisi `catch` terbalik:** `Exception` terlalu umum jadi menangkap semua error duluan, membuat `catch InputMismatchException` di bawahnya tidak pernah terbaca. Solusinya, taruh `InputMismatchException` di urutan paling atas sebelum `Exception`.
2. **Buffer `Scanner` tidak dibersihkan:** Input salah di `Scanner` tidak dibuang sehingga loop terus mengulang tanpa henti. Solusinya, tambahkan `sc.next();` di dalam `catch` untuk menghapus input yang salah.

### Kode Perbaikan

```java
package Quiz.pertemuan_11.Task;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Soal3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            try {
                System.out.print("Masukkan umur: ");
                int umur = sc.nextInt();
                System.out.println("Umur: " + umur);
                break;
            } catch (InputMismatchException e) {
                System.out.println("Harus berupa angka!");
                sc.next();
            } catch (Exception e) {
                System.out.println("Terjadi error lain.");
            }
        }

        sc.close();
    }
}
```

---

## Soal 4 — Penggunaan `throw` dan `throws`

### Kode Program

```java
package Quiz.pertemuan_11.Task;

public class Soal4 {
    public static void tarikSaldo(int saldo, int jumlah) throws Exception {
        if (jumlah <= 0) {
            throw new Exception("Jumlah penarikan harus lebih dari 0");
        }
        if (jumlah > saldo) {
            throw new Exception("Saldo tidak mencukupi");
        }
        System.out.println("Penarikan berhasil. Sisa saldo: " + (saldo - jumlah));
    }

    public static void main(String[] args) {
        try {
            tarikSaldo(50000, 100000);
        } catch (Exception e) {
            System.out.println("Gagal: " + e.getMessage());
        }
    }
}
```

### Output

```text
Gagal: Saldo tidak mencukupi
```

### Penjelasan

* **`throws`**: Menandai bahwa method ini bisa menghasilkan error ke pemanggilnya.
* **`throw`**: Sengaja memicu error baru ketika syarat penarikan tidak terpenuhi.
* **`getMessage()`**: Menampilkan teks alasan

---

## Soal 5 — Praktik Ngoding (Multi-catch + Loop + `finally`)

### Kode Program

```java
package Quiz.pertemuan_11.Task;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Soal5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            try {
                System.out.print("Masukkan bilangan a: ");
                int a = sc.nextInt();
                System.out.print("Masukkan bilangan b: ");
                int b = sc.nextInt();

                int hasil = a / b;
                System.out.println("Hasil pembagian: " + hasil);
                break;
            } catch (InputMismatchException e) {
                System.out.println("Input harus berupa angka!");
                sc.next();
            } catch (ArithmeticException e) {
                System.out.println("Tidak bisa membagi dengan nol!");
            } finally {
                System.out.println("--- Proses pengecekan selesai ---");
            }
        }

        sc.close();
    }
}
```

### Penjelasan

* **`InputMismatchException`** menangkap kesalahan jika user mengetik huruf atau simbol.
* **`ArithmeticException`** mencegah program crash saat pembagi (`b`) diisi angka `0`.
* **`while (true)`** dan **`break`** memastikan input terus diulang sampai pembagian sukses.
* **`finally`** akan selalu mencetak garis penutup di setiap percobaan input.

---

## Kesimpulan

*Exception Handling* di Java (`try`, `catch`, `finally`, `throw`, dan `throws`) dipakai untuk menangani error saat program dijalankan supaya program tidak langsung berhenti mendadak (*crash*) ketika terjadi kesalahan input maupun logika.