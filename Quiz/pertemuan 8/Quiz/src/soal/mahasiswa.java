package soal;

import java.util.Scanner;

public class mahasiswa {
    private String nama;
    private int nim;
    private double tugas;
    private double uts;
    private double uas;

    public mahasiswa(String nama, int nim, double tugas, double uts, double uas) {
        this.nama = nama;
        this.nim = nim;
        this.tugas = tugas;
        this.uts = uts;
        this.uas = uas;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public int getNim() {
        return nim;
    }

    public void setNim(int nim) {
        this.nim = nim;
    }

    public double getTugas() {
        return tugas;
    }

    public void setTugas(double tugas) {
        this.tugas = tugas;
    }

    public double getUts() {
        return uts;
    }

    public void setUts(double uts) {
        this.uts = uts;
    }

    public double getUas() {
        return uas;
    }

    public void setUas(double uas) {
        this.uas = uas;
    }

    public void tampilkanInfo() {
        System.out.println("========== DATA MAHASISWA ==========");
        System.out.println("Nama         : " + getNama());
        System.out.println("NIM          : " + getNim());
        System.out.println("Nilai Tugas  : " + getTugas());
        System.out.println("Nilai UTS    : " + getUts());
        System.out.println("Nilai UAS    : " + getUas());
        System.out.println("====================================");
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan nama mahasiswa: ");
        String nama = input.nextLine();
        System.out.print("Masukkan NIM: ");
        int nim = input.nextInt();
        System.out.print("Masukkan nilai tugas: ");
        double tugas = input.nextDouble();
        System.out.print("Masukkan nilai UTS: ");
        double uts = input.nextDouble();
        System.out.print("Masukkan nilai UAS: ");
        double uas = input.nextDouble();

        mahasiswa dataMahasiswa = new mahasiswa(nama, nim, tugas, uts, uas);
        System.out.println();
        dataMahasiswa.tampilkanInfo();

        input.close();
    }
}