# Pertemuan 01 — Introduction to Object Oriented Programming (OOP)

Dokumentasi catatan pembelajaran, contoh kode, dan latihan/kuis **Pertemuan 01** mengenai pengantar **Pemrograman Berorientasi Objek (Object-Oriented Programming / OOP)** menggunakan bahasa pemrograman **Java**.

## Identitas & Lingkungan Belajar

- **Penyusun:** Moch Gilang Pahriza (`@gilangpahriza`)
- **NIM:** 20250801003
- **Institusi:** Universitas Esa Unggul
- **Bahasa & Environment:** Java (JDK 27 / JDK 25), Visual Studio Code & Ubuntu (WSL)

---

## Ringkasan Materi

Pada pertemuan pertama, fokus utama pembelajaran adalah memahami pergeseran paradigma dari pemrograman prosedural menuju **Object-Oriented Programming (OOP)** serta komponen dasar penyusun program Java:

1. **Paradigma Pemrograman:** Perbedaan pendekatan prosedural (berbasis urutan instruksi dan fungsi) dengan OOP (mengorganisasi data dan perilaku ke dalam objek yang merepresentasikan entitas dunia nyata).
2. **Class dan Object:**
   - **Class:** Cetak biru (*blueprint*) atau rancangan yang mendefinisikan atribut (*fields*/*properties*) dan perilaku (*methods*).
   - **Object:** Wujud nyata (*instance*) dari sebuah class yang dialokasikan di memori saat program dijalankan.
3. **Empat Pilar Utama OOP (Gambaran Awal):**
   - **Encapsulation:** Pembungkusan data dan method dalam satu unit serta pembatasan akses langsung ke data internal.
   - **Inheritance:** Pewarisan atribut dan method dari class induk (*superclass*) ke class anak (*subclass*).
   - **Polymorphism:** Kemampuan satu antarmuka atau method untuk memiliki bentuk atau perilaku berbeda sesuai konteks/objek.
   - **Abstraction:** Penyembunyian detail implementasi yang kompleks dan hanya menampilkan fitur penting.
4. **Struktur Dasar Program Java:** Hubungan antara *source code* (`.java`), proses kompilasi ke *bytecode* (`.class`) oleh compiler (`javac`), dan eksekusi di atas JVM (`java`).

---

## Struktur Folder Pertemuan 01

`java`
pertemuan_01/
├── README.md
├── contoh/
│   └── ... (berkas contoh program pengantar OOP & class/object)
└── quiz/
    └── ... (berkas latihan soal atau kuis pertemuan 01)

## Cara Kompilasi dan Menjalankan Program
Pastikan JDK sudah terpasang dan variabel PATH mengarah ke direktori bin JDK.

## 1. Kompilasi berkas Java (contoh menggunakan `Main.java`):

```javac Main.java```

## 2. Jalankan hasil kompilasi:

```java Main```

## Catatan & Refleksi Belajar
Memahami perbedaan konseptual antara class sebagai rancangan dan object sebagai instansiasi aktif membantu merancang kode yang lebih modular dan mudah dipelihara.