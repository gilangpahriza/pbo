package Quiz.pertemuan_09.project;

// HIERARCHICAL INHERITANCE: Subclass kedua yang juga mewarisi kelas AkunKeuangan
public class MahasiswaBeasiswa extends AkunKeuangan {
    private String jalurMasuk = "Beasiswa (Diskon 50%)";

    // Constructor Subclass (UKT potongan beasiswa 50% menjadi Rp 600.000)
    public MahasiswaBeasiswa(String nama) {
        super(nama, 600000.0);
    }

    public String getJalurMasuk() {
        return jalurMasuk;
    }
}