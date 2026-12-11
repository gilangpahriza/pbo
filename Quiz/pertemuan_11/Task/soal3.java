package Quiz.pertemuan_11.Task;


import java.util.InputMismatchException;
import java.util.Scanner;

public class soal3 {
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
                sc.next(); // membersihkan token input yang salah dari buffer
            } catch (Exception e) {
                System.out.println("Terjadi error lain.");
            }
        }
        sc.close();
    }
}

// JAWABAN:
// Penyebab Error:
// 1. Posisi catch terbalik. Exception terlalu umum jadi menangkap semua error duluan,
//    membuat catch InputMismatchException di bawahnya tidak pernah terbaca.
// 2. Input salah di Scanner tidak dibuang, sehingga loop terus mengulang tanpa henti.
//
// Solusi:
// - Taruh InputMismatchException di urutan paling atas sebelum Exception.
// - Tambahkan sc.next() di dalam catch untuk menghapus input yang salah.
