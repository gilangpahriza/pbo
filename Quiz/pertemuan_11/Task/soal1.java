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

/*  JAWABAN:
Output:
 A
 C
 D
 E

Penjelasan:

Baris `"B"` **tidak ikut tercetak**. 

1. Program mencetak `"A"` terlebih dahulu di dalam blok `try`.
2. Saat mengeksekusi `System.out.println(angka[3]);`, program melempar **`ArrayIndexOutOfBoundsException`** karena array `angka` hanya memiliki 3 elemen (indeks `0` sampai `2`).
3. Alur eksekusi di dalam blok `try` langsung terhenti di baris error tersebut dan melompat ke blok `catch`, sehingga baris `System.out.println("B");` dilewati.
4. Blok `catch` menangani exception dan mencetak `"C"`.
5. Blok `finally` selalu dieksekusi baik terjadi error maupun tidak, sehingga mencetak `"D"`.
6. Baris terakhir di luar blok `try-catch-finally` dijalankan dan mencetak `"E"`*/