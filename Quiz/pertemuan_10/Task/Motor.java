package Quiz.pertemuan_10.Task;

public class Motor extends Kendaraan {
    @Override
    public void caraBergerak() {
        System.out.println("Motor melaju lincah dengan 2 roda.");
    }

    @Override
    public void suaraKlakson() {
        System.out.println("Motor berbunyi: Tot... tot...");
    }
}