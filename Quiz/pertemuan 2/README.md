# Pertemuan 02 — Data Type, Variable, Method and Expression

Dokumentasi catatan pembelajaran, contoh kode, dan latihan/kuis **Pertemuan 02** mengenai **Tipe Data, Variabel, Method, dan Ekspresi** pada bahasa pemrograman **Java**.

## Identitas & Lingkungan Belajar

- **Penyusun:** Moch Gilang Pahriza (`@gilangpahriza`)
- **NIM:** 20250801003
- **Institusi:** Universitas Esa Unggul
- **Bahasa & Environment:** Java (JDK 27 / JDK 25), Visual Studio Code & Ubuntu (WSL)

---

## Ringkasan Materi

Pada pertemuan kedua, pembahasan berfokus pada fondasi dasar penulisan program di Java setelah pengantar OOP di pertemuan sebelumnya:

1. **Data Type (Tipe Data):**
   - **Tipe Data Primitif:** Menyimpan nilai secara langsung di memori, seperti `byte`, `short`, `int`, `long`, `float`, `double`, `char`, dan `boolean`.
   - **Tipe Data Referensi (*Reference / Non-Primitive*):** Menyimpan alamat referensi ke objek di memori, seperti `String`, *array*, dan instance dari *class*.
2. **Variable (Variabel):**
   - Wadah bernilai yang memiliki nama, tipe data, dan ruang lingkup (*scope*) tertentu.
   - Aturan penamaan (*identifiers*, *camelCase*), deklarasi, serta inisialisasi nilai (`tipeData namaVariabel = nilai;`).
3. **Method (Dasar):**
   - Blok kode terstruktur yang menjalankan tugas tertentu dan dapat dipanggil kembali.
   - Memahami struktur dasar *method* (`modifier`, tipe kembalian/`void`, nama *method*, parameter) serta peran `main(String[] args)` sebagai titik masuk eksekusi program.
4. **Expression (Ekspresi):**
   - Kombinasi variabel, literal, operator, dan pemanggilan *method* yang dievaluasi menjadi suatu nilai.
   - Mencakup operator aritmetika (`+`, `-`, `*`, `/`, `%`), penugasan (`=`, `+=`, `-=`), perbandingan/relasional, logika, serta aturan urutan evaluasi (*precedence*) dan *type casting*.

---

## Struktur Folder Pertemuan 02

pertemuan_02/
├── README.md
├── contoh/
│   └── ... (berkas contoh tipe data, variabel, method, dan ekspresi)
└── quiz/
    └── ... (berkas latihan soal atau kuis pertemuan 02)

## Cara Kompilasi dan Menjalankan Program
Pastikan JDK sudah terpasang dan variabel PATH mengarah ke direktori bin JDK.

## 1. Kompilasi berkas Java (contoh menggunakan LatihanPertemuan02.java):
```javac LatihanPertemuan02.java```

### 1. Jalankan hasil kompilasi:

```java LatihanPertemuan02```

## Catatan & Refleksi Belajar
1. Pemilihan tipe data yang tepat (misalnya double vs int, atau long untuk angka besar) penting untuk mencegah integer overflow maupun hilangnya presisi desimal.

2. Memahami expression dan operator precedence membantu menghindari bug logika saat menyusun perhitungan atau kondisi.