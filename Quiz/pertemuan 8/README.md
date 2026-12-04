# Pertemuan 08 — Inheritance (Basic)

Dokumentasi catatan pembelajaran, contoh kode, dan latihan/kuis **Pertemuan 08** mengenai konsep dasar **Pewarisan (*Inheritance*)** dalam Pemrograman Berorientasi Objek (OOP) menggunakan bahasa pemrograman **Java**.

## Identitas & Lingkungan Belajar

- **Penyusun:** Moch Gilang Pahriza (`@gilangpahriza`)
- **NIM:** 20250801003
- **Institusi:** Universitas Esa Unggul
- **Bahasa & Environment:** Java (JDK 27 / JDK 25), Visual Studio Code & Ubuntu (WSL)
- **Referensi Materi:** [illhammf/belajar-java](https://github.com/illhammf/belajar-java)

---

## Ringkasan Materi

Pada pertemuan kedelapan, pembahasan berfokus pada salah satu pilar utama OOP, yaitu **Inheritance (Pewarisan)**, yang memungkinkan sebuah class mewarisi atribut dan perilaku dari class lain untuk mendukung penggunaan ulang kode (*code reusability*):

1. **Konsep Dasar Inheritance (Relasi *IS-A*):**
   - **Superclass (Parent / Base Class):** Class induk yang menyediakan atribut dan method umum.
   - **Subclass (Child / Derived Class):** Class turunan yang mewarisi anggota non-`private` dari superclass serta dapat menambahkan atribut maupun method spesifiknya sendiri.
   - Implementasi di Java menggunakan kata kunci `extends` (`class Subclass extends Superclass`).
2. **Hak Akses & Pewarisan:**
   - Anggota dengan modifier `public` dan `protected` dapat diakses langsung oleh subclass, sedangkan anggota `private` tidak diwariskan secara langsung dan diakses melalui *getter*/*setter* atau konstruktor superclass.
   - Java menerapkan *single inheritance* untuk class (satu subclass hanya memiliki satu superclass langsung) serta mendukung pewarisan bertingkat (*multilevel inheritance*).
3. **Kata Kunci `super`:**
   - `super(...)` digunakan di dalam konstruktor subclass untuk memanggil konstruktor superclass (harus berada di baris pertama konstruktor).
   - `super.namaMethod()` atau `super.namaAtribut` digunakan untuk merujuk anggota milik superclass jika terjadi penamaan yang sama di subclass.
4. **Pengenalan Method Overriding:**
   - Kemampuan subclass untuk mendefinisikan ulang implementasi method yang sudah ada di superclass dengan nama, parameter, dan tipe kembalian yang sama (umumnya ditandai dengan anotasi `@Override`).

---

## Struktur Folder Pertemuan 08

pertemuan_08/
├── README.md
├── contoh/
│   └── ... (berkas contoh superclass, subclass, penggunaan extends, super, dan @Override)
└── quiz/
    └── ... (berkas latihan soal atau kuis pertemuan 08)

## Cara Kompilasi dan Menjalankan Program
Pastikan JDK sudah terpasang dan variabel PATH mengarah ke direktori bin JDK.

### 1. Kompilasi seluruh berkas Java pada folder proyek/pertemuan (atau berkas utama):
```javac *.java```

### 2. Jalankan kelas utama hasil kompilasi (contoh Main):
```java Main```

## Catatan & Refleksi Belajar
Pewarisan sebaiknya digunakan ketika hubungan antar-class benar-benar memenuhi relasi logis "is-a" (misalnya Dosen extends CivitasAkademika), sehingga struktur hierarki class tetap bersih dan tidak memaksakan kode yang tidak relevan.