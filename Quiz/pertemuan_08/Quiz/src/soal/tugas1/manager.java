package Quiz.pertemuan_08.Quiz.src.soal.tugas1;

//anak 1
class Manager extends Employee {
    String departemen;

    Manager(String nama, double gaji, String departemen) {
        super(nama, gaji);
        this.departemen = departemen;
    }

    void tampilkanManager() {
        tampilkanData();
        System.out.println("Departemen : " + departemen);
    }
}

