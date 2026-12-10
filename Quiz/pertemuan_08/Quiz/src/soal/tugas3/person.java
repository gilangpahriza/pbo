package Quiz.pertemuan_08.Quiz.src.soal.tugas3;

//induk

class Person {
    String nama;
    int umur;

    Person(String nama, int umur) {
        this.nama = nama;
        this.umur = umur;
    }

    void tampilkanPerson() {
        System.out.println("Nama : " + nama);
        System.out.println("Umur : " + umur + " tahun");
    }
}
