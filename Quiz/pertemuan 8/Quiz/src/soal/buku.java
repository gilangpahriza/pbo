package soal;

import java.util.Scanner;

public class buku {
    String judul,penulis;
    int Tahun_terbit;

    buku(String judul,String penulis,int Tahun_terbit){
        this.judul = judul;
        this.penulis = penulis;
        this.Tahun_terbit = Tahun_terbit;
    }

        void tampilaninfo() {
            System.out.println("============ DATA BUKU ============");
            System.out.println("Judul Buku : " + judul);
            System.out.println("Penulis Buku :" + penulis);
            System.out.println("Tahun_terbit Buku : " + Tahun_terbit);
            System.out.println("===================================");
        }

    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
         String judul,penulis;
         int Tahun;
        
        System.out.println("===== Buku 1 =====");
        System.out.print("masukan judul buku : ");
        judul = input.nextLine();

        System.out.print("Masukan penulis : ");
        penulis = input.nextLine();

        System.out.print("Masukan Tahun_terbit : ");
        Tahun = input.nextInt();

        buku buku1 = new buku(judul, penulis, Tahun);

        input.nextLine();

        System.out.println("\n===== Buku 2 =====");
        System.out.print("Masukan judul buku : ");
        judul = input.nextLine();

        System.out.print("Masukan penulis : ");
        penulis = input.nextLine();
        
        System.out.print("Masukan Tahun_terbit : ");
        Tahun = input.nextInt();

        buku buku2 = new buku(judul, penulis, Tahun);

        System.out.println("\n===== Output Data Buku =====");
        System.out.println("\nBuku 1");
        buku1.tampilaninfo();
        System.out.println("\nBuku 2");
        buku2.tampilaninfo();
        
    }
}