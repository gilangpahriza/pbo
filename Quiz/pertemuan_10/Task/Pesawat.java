package Quiz.pertemuan_10.Task;

public class Pesawat extends Kendaraan {
    @Override
    public void caraBergerak() {
        System.out.println("Pesawat terbang tinggi di udara menggunakan sayap.");
    }

    @Override
    public void suaraKlakson() {
        System.out.println("Pesawat berbunyi: Wussshhh (suara mesin jet).");
    }
}