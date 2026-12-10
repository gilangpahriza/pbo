package Quiz.pertemuan_08.Quiz.src.soal.tugas1;

//anak 2
class Programmer extends Employee {
    String bahasaPemrograman;

    Programmer(String nama, double gaji, String bahasaPemrograman) {
        super(nama, gaji);
        this.bahasaPemrograman = bahasaPemrograman;
    }

    void tampilkanProgrammer() {
        tampilkanData();
        System.out.println("Bahasa Pemrograman : " + bahasaPemrograman);
    }
}

