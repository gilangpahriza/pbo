package Quiz.pertemuan_10.Task;

public class Mobil extends Kendaraan {
    @Override
    public void caraBergerak() {
        System.out.println("Mobil melaju di jalan raya dengan 4 roda.");
    }

    @Override
    public void suaraKlakson() {
        System.out.println("Mobil berbunyi: Tin... tin...");
    }
}