package keuangan;

public class MahasiswaBeasiswa extends AkunKeuangan {

    public MahasiswaBeasiswa(String nama) {
        super(nama, 600000.0);
    }

    @Override
    public String getJalurMasuk() {
        return "Beasiswa (Diskon 50%)";
    }
}