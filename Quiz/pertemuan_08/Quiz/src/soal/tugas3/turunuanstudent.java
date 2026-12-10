package Quiz.pertemuan_08.Quiz.src.soal.tugas3;

class StudentDetail extends Student implements Organization {
    String jurusan;

    StudentDetail(String nama, int umur, String nim, String jurusan) {
        super(nama, umur, nim);
        this.jurusan = jurusan;
    }

    public void tampilkanOrganisasi(String organisasi) {
        System.out.println("Organisasi : " + organisasi);
    }

    void tampilkanDetail() {
        tampilkanStudent();
        System.out.println("Jurusan : " + jurusan);
    }
}
