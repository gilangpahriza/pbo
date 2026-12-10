package Quiz.pertemuan_08.Quiz.src.soal.tugas3;

//anak1

class Student extends Person {
    String nim;

    Student(String nama, int umur, String nim) {
        super(nama, umur);
        this.nim = nim;
    }

    void tampilkanStudent() {
        tampilkanPerson();
        System.out.println("NIM  : " + nim);
    }
}
