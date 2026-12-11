package keuangan;

public class MahasiswaReguler extends AkunKeuangan {

    public MahasiswaReguler(String nama) {
        super(nama, 1200000.0);
    }

    @Override
    public String getJalurMasuk() {
        return "Reguler";
    }
}