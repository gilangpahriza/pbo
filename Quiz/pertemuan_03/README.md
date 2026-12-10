# Pertemuan 03 — Control Statement

Dokumentasi catatan pembelajaran, contoh kode, dan latihan/kuis **Pertemuan 03** mengenai **Struktur Kontrol Alur Eksekusi (*Control Statement*)** pada bahasa pemrograman **Java**.

## Identitas & Lingkungan Belajar

- **Penyusun:** Moch Gilang Pahriza (`@gilangpahriza`)
- **NIM:** 20250801003
- **Institusi:** Universitas Esa Unggul
- **Bahasa & Environment:** Java (JDK 27 / JDK 25), Visual Studio Code & Ubuntu (WSL)

---

## Ringkasan Materi

Pada pertemuan ketiga, pembahasan berfokus pada pengaturan alur eksekusi program sehingga kode tidak hanya berjalan berurutan dari atas ke bawah, melainkan dapat mengambil keputusan dan melakukan perulangan:

1. **Decision-Making / Percabangan (*Selection Statements*):**
   - `if` dan `if-else`: Mengevaluasi ekspresi boolean untuk menjalankan blok kode tertentu jika kondisi bernilai `true` atau alternatif lain jika `false`.
   - `else-if`: Memeriksa beberapa kondisi secara berurutan.
   - `switch`: Memilih cabang eksekusi berdasarkan nilai ekspresi tertentu (seperti `int`, `char`, `String`, atau *enum*), lengkap dengan `case`, `break`, dan `default`.
2. **Looping / Perulangan (*Iteration Statements*):**
   - `for`: Perulangan terukur dengan inisialisasi, kondisi, dan pembaruan counter di satu baris.
   - `while`: Mengecek kondisi terlebih dahulu sebelum menjalankan blok perulangan.
   - `do-while`: Menjalankan blok perulangan minimal satu kali sebelum mengecek kondisi.
   - *Enhanced `for` (`for-each`)*: Mempermudah iterasi elemen pada array atau koleksi.
3. **Branching / Lompatan Alur (*Jump Statements*):**
   - `break`: Menghentikan perulangan atau keluar dari blok `switch` lebih awal.
   - `continue`: Melewati sisa iterasi saat ini dan langsung melanjutkan ke iterasi berikutnya.
   - `return`: Keluar dari *method* dan mengembalikan nilai (jika bertipe non-`void`).

---

## Struktur Folder Pertemuan 03

pertemuan_03/
├── README.md
├── contoh/
│   └── ... (berkas contoh percabangan, perulangan, dan jump statement)
└── quiz/
    └── ... (berkas latihan soal atau kuis pertemuan 03)

    
### Cara Kompilasi dan Menjalankan Program
Pastikan JDK sudah terpasang dan variabel PATH mengarah ke direktori bin JDK.

## 1. Kompilasi berkas Java (contoh menggunakan LatihanPertemuan03.java):
```javac LatihanPertemuan03.java```

## 2. Jalankan hasil kompilasi:
```java LatihanPertemuan03```

### Catatan & Refleksi Belajar
1. Memahami perbedaan while dan do-while membantu menentukan kapan sebuah blok harus dieksekusi minimal satu kali sebelum validasi kondisi.

2. Penggunaan break dan continue yang terukur membuat logika perulangan lebih ringkas, namun tetap perlu dijaga agar alur program mudah dibaca.