package Quiz.pertemuan_08.Quiz.src.soal.tugas3;


import java.util.Scanner;

public class datamain {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("=== INPUT DATA MAHASISWA ===");

        System.out.print("Nama       : ");
        String nama = input.nextLine();

        System.out.print("Umur       : ");
        int umur = input.nextInt();
        input.nextLine();

        System.out.print("NIM        : ");
        String nim = input.nextLine();

        System.out.print("Jurusan    : ");
        String jurusan = input.nextLine();

        System.out.print("Organisasi : ");
        String organisasi = input.nextLine();

        StudentDetail mahasiswa =
            new StudentDetail(nama, umur, nim, jurusan);

        System.out.println("\n=== DATA MAHASISWA ===");
        mahasiswa.tampilkanDetail();
        mahasiswa.tampilkanOrganisasi(organisasi);

        System.out.println("\n=== DATA DOSEN ===");

        Teacher dosen = new Teacher(
            "Pak Budi", 35, "Pemrograman Java"
        );

        dosen.tampilkanTeacher();

        input.close();
    }
}
