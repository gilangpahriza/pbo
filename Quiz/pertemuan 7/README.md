# Pertemuan 07 — Memory Management

Dokumentasi catatan pembelajaran, contoh kode, dan latihan/kuis **Pertemuan 07** mengenai **Manajemen Memori (*Memory Management*)** pada Java Virtual Machine (JVM) dalam pemrograman **Java**.

## Identitas & Lingkungan Belajar

- **Penyusun:** Moch Gilang Pahriza (`@gilangpahriza`)
- **NIM:** 20250801003
- **Institusi:** Universitas Esa Unggul
- **Bahasa & Environment:** Java (JDK 27 / JDK 25), Visual Studio Code & Ubuntu (WSL)

---

## Ringkasan Materi

Pada pertemuan ketujuh, pembahasan berfokus pada bagaimana JVM mengalokasikan, mengelola, dan membersihkan memori saat program Java dijalankan:

1. **Arsitektur Memori JVM (Stack vs Heap):**
   - **Stack Memory:** Menyimpan *stack frame* pemanggilan *method*, variabel lokal primitif, dan variabel referensi (*pointer* ke objek di Heap). Bekerja dengan prinsip LIFO (*Last-In, First-Out*) dan otomatis dibersihkan saat eksekusi *method* selesai.
   - **Heap Memory:** Area memori dinamis tempat seluruh *object* (hasil instansiasi `new`) dan *String Pool* dialokasikan serta dapat diakses dari berbagai *thread*.
2. **Alokasi Referensi & Perbandingan Objek:**
   - Perbedaan penyimpanan nilai langsung pada tipe data primitif dengan penyimpanan alamat referensi pada tipe data objek.
   - Pengaruh assignment referensi (`obj2 = obj1`) di mana dua variabel menunjuk ke satu objek yang sama di *Heap*, serta perbedaan operator `==` (membandingkan alamat referensi) dan `.equals()` (membandingkan isi/nilai objek).
3. **Pass-by-Value pada Java:**
   - Java selalu menerapkan *pass-by-value*: untuk tipe primitif yang disalin adalah nilainya, sedangkan untuk objek yang disalin adalah nilai alamat referensinya sehingga perubahan atribut di dalam *method* memengaruhi objek asli di *Heap*.
4. **Garbage Collection (GC):**
   - Mekanisme otomatis JVM untuk mendeteksi dan membebaskan memori di *Heap* yang ditempati oleh objek yang sudah tidak memiliki referensi aktif (*unreachable objects*), misalnya akibat referensi diubah ke `null`, diarahkan ke objek lain, atau keluar dari *scope*.

---

## Struktur Folder Pertemuan 07
pertemuan_07/
├── README.md
├── contoh/
│   └── ... (berkas contoh alokasi Stack/Heap, referensi objek, dan Garbage Collection)
└── quiz/
    └── ... (berkas latihan soal atau kuis pertemuan 07)

### Cara Kompilasi dan Menjalankan Program
Pastikan JDK sudah terpasang dan variabel PATH mengarah ke direktori bin JDK.

## 1. Kompilasi berkas Java (contoh menggunakan LatihanPertemuan07.java):
```javac LatihanPertemuan07.java```

## 2. Jalankan hasil kompilasi:
```java LatihanPertemuan07```

## Catatan & Refleksi Belajar
Memahami pemisahan Stack dan Heap membantu menjelaskan mengapa modifikasi atribut objek lewat salinan referensi tetap mengubah data asli, sekaligus menghindari kebocoran memori (memory leak) akibat referensi objek yang masih tertahan secara tidak sengaja.