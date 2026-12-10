package Quiz.pertemuan_09.project;

// HIERARCHICAL INHERITANCE: Subclass pertama yang mewarisi kelas AkunKeuangan
public class MahasiswaReguler extends AkunKeuangan {
    private String jalurMasuk = "Reguler";

    // Constructor Subclass (UKT penuh Rp 1.200.000)
    public MahasiswaReguler(String nama) {
        super(nama, 1200000.0);
    }

    public String getJalurMasuk() {
        return jalurMasuk;
    }
}