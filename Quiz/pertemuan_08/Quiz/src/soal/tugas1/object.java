package Quiz.pertemuan_08.Quiz.src.soal.tugas1;

//main
import java.util.Scanner;

public class object {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("=== INPUT DATA MANAGER ===");

        System.out.print("Nama Manager : ");
        String namaManager = input.nextLine();

        System.out.print("Gaji Manager : ");
        double gajiManager = input.nextDouble();
        input.nextLine();

        System.out.print("Departemen : ");
        String departemen = input.nextLine();

        Manager manager = new Manager(
            namaManager, gajiManager, departemen
        );

        System.out.println("\n=== INPUT DATA PROGRAMMER ===");

        System.out.print("Nama Programmer : ");
        String namaProgrammer = input.nextLine();

        System.out.print("Gaji Programmer : ");
        double gajiProgrammer = input.nextDouble();
        input.nextLine();

        System.out.print("Bahasa Pemrograman : ");
        String bahasa = input.nextLine();

        Programmer programmer = new Programmer(
            namaProgrammer, gajiProgrammer, bahasa
        );

        System.out.println("\n=== DATA MANAGER ===");
        manager.tampilkanManager();

        System.out.println("\n=== DATA PROGRAMMER ===");
        programmer.tampilkanProgrammer();

        input.close();
    }
}

