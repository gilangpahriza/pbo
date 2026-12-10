package Quiz.pertemuan_08.Quiz.src.soal.tugas3;

//anak2

class Teacher extends Person {
    String mataKuliah;

    Teacher(String nama, int umur, String mataKuliah) {
        super(nama, umur);
        this.mataKuliah = mataKuliah;
    }

    void tampilkanTeacher() {
        tampilkanPerson();
        System.out.println("Mata Kuliah : " + mataKuliah);
    }
}
