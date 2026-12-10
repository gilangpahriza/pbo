# Implementasi Polymorphism & Hierarchical Inheritance (Pertemuan 10)

Program ini mengimplementasikan konsep **Polymorphism** ("banyak bentuk") dan **Hierarchical Inheritance** dalam pemrograman berorientasi objek (OOP) berbasis Java pada package `Quiz.pertemuan_10.Task`. Polymorphism memungkinkan satu nama method yang sama (`caraBergerak()` dan `suaraKlakson()`) dijalankan dengan perilaku berbeda sesuai tipe objek aslinya saat *runtime* (pengikatan dinamis).

## Konsep Utama yang Diterapkan

* **Hierarchical Inheritance:** Satu superclass (`Kendaraan`) mewarisi perilaku umum ke beberapa subclass (`Mobil`, `Motor`, `Pesawat`) menggunakan kata kunci `extends`, sehingga kode lebih terstruktur dan mudah digunakan kembali.
* **Method Overriding:** Setiap subclass menulis ulang method `caraBergerak()` dan `suaraKlakson()` menggunakan anotasi `@Override` sesuai cara bergerak dan bunyi spesifik tiap jenis kendaraan.
* **Access Modifier:** Menggunakan `public` pada deklarasi class dan method utama agar dapat diakses secara terbuka oleh kelas turunan maupun kelas utama saat program dijalankan.
* **Referensi bertipe `Kendaraan`:** Di `MainKendaraan`, objek turunan disimpan menggunakan tipe referensi superclass `Kendaraan` (`Kendaraan mobilSaya = new Mobil();`) sehingga pemanggilan `caraBergerak()` dan `suaraKlakson()` akan menyesuaikan bentuk objek sebenarnya saat program berjalan.

## Struktur File (`Quiz.pertemuan_10.Task`)

* **`Kendaraan.java`** — Superclass yang memuat method dasar `caraBergerak()` dan `suaraKlakson()` sebagai perilaku standar kendaraan.
* **`Mobil.java`** — Subclass untuk kendaraan roda empat yang melakukan override `caraBergerak()` dan `suaraKlakson()` khusus mobil.
* **`Motor.java`** — Subclass untuk kendaraan roda dua yang melakukan override `caraBergerak()` dan `suaraKlakson()` khusus motor.
* **`Pesawat.java`** — Subclass untuk kendaraan udara yang melakukan override `caraBergerak()` dan `suaraKlakson()` khusus pesawat terbang.
* **`MainKendaraan.java`** — Class utama untuk menjalankan demonstrasi objek dan method polymorphism pada tiap class.

## 📁 Struktur Folder

```text
Quiz/
└── pertemuan_10/
    └── Task/
        ├── Kendaraan.java
        ├── Mobil.java
        ├── Motor.java
        ├── Pesawat.java
        └── MainKendaraan.java