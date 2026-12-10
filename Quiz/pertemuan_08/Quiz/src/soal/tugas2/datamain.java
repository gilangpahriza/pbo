package Quiz.pertemuan_08.Quiz.src.soal.tugas2;


import java.util.Scanner;

public class datamain {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        FruitData buah = new FruitData();

        System.out.println("=== INPUT DATA BUAH ===");

        System.out.print("Nama Buah : ");
        String nama = input.nextLine();

        System.out.print("Warna Buah : ");
        String warna = input.nextLine();

        System.out.print("Vitamin : ");
        String vitamin = input.nextLine();

        System.out.println("\n=== HASIL DATA BUAH ===");

        buah.namaBuah(nama);
        buah.warna(warna);
        buah.vitamin(vitamin);

        input.close();
    }
}

