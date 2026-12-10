# Praktikum 9: Penerapan Konsep Inheritance (Hierarchical Inheritance)
**Studi Kasus:** Sistem Pengelolaan Keuangan Mahasiswa (`package Quiz.pertemuan_09.project`)

Pada pembaruan tahap ini, program dikembangkan menggunakan prinsip **Inheritance (Pewarisan)** dalam Pemrograman Berorientasi Objek (OOP). Melalui mekanisme ini, kelas-kelas baru (*subclass*) dapat dibuat dengan mewarisi properti serta perilaku dari kelas induk yang sudah ada (*superclass*), sehingga struktur program lebih efisien tanpa perlu menulis ulang kode yang sama (*code reusability*).

---

## 1. Struktur Hierarchical Inheritance (`extends`)
Arsitektur pewarisan yang digunakan pada proyek ini adalah **Hierarchical Inheritance**, di mana satu kelas induk (`AkunKeuangan`) diturunkan ke dua kelas anak sekaligus dalam berkas terpisah:

* **Kelas Induk (*Superclass*):**
  * `AkunKeuangan` — bertindak sebagai kerangka utama yang menyimpan seluruh data dasar akun keuangan serta operasi transaksi mahasiswa.
* **Kelas Anak (*Subclass*):**
  * `MahasiswaReguler extends AkunKeuangan` — mewakili akun mahasiswa dengan status jalur Reguler.
  * `MahasiswaBeasiswa extends AkunKeuangan` — mewakili akun mahasiswa penerima Beasiswa.

---

## 2. Efisiensi Kode & Inisialisasi Konstruktor (`super(...)`)
Dengan melakukan pewarisan dari `AkunKeuangan`, kedua kelas anak secara otomatis memiliki kemampuan yang sama dengan kelas induknya tanpa deklarasi ulang:

* **Atribut yang Diwarisi (`protected`):** `nama`, `saldo`, `tagihanUKT`, dan `uktLunas`.
* **Method yang Diwarisi:** `getNama()`, `getSaldo()`, `setSaldo()`, `getTagihanUKT()`, `getUktLunas()`, `setUktLunas()`, `masukkan()`, `pengeluaran()`, `lihatSaldo()`, `cekuang()`, `cekUKT()`, dan `bayarUKT()`.
* **Penerusan Nilai via `super(...)`:** Setiap konstruktor pada kelas turunan memanggil konstruktor kelas induk menggunakan kata kunci `super(...)` untuk menginisialisasi nama mahasiswa beserta nominal tagihan UKT spesifik tiap jalur:
  * `MahasiswaReguler` meneruskan `(nama, 1200000.0)` dengan atribut khusus `jalurMasuk = "Reguler"`.
  * `MahasiswaBeasiswa` meneruskan `(nama, 600000.0)` dengan atribut khusus `jalurMasuk = "Beasiswa (Diskon 50%)"` (potongan 50% dari tarif normal).

---

## 3. Penggunaan Objek Subclass di Kelas Utama (`Mhs.java`)
Pada kelas eksekusi utama `Mhs`, program langsung membuat instansiasi objek dari masing-masing kelas turunan (`new MahasiswaReguler("Budi")` dan `new MahasiswaBeasiswa("Siti")`). Saat pengguna memilih salah satu akun mahasiswa pada menu awal, objek turunan tersebut langsung mengeksekusi seluruh method warisan kelas induk—seperti `masukkan()`, `pengeluaran()`, `cekUKT()`, hingga `bayarUKT()`—sekaligus mencatat riwayatnya ke dalam array objek `Transaksi[]`.