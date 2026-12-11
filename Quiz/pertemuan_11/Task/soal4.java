package Quiz.pertemuan_11.Task;


public class soal4 {
    public static void tarikSaldo(int saldo, int jumlah) throws Exception {
        if (jumlah <= 0) {
            throw new Exception("Jumlah penarikan harus lebih dari 0");
        }
        if (jumlah > saldo) {
            throw new Exception("Saldo tidak mencukupi");
        }
        System.out.println("Penarikan berhasil. Sisa saldo: " + (saldo - jumlah));
    }

    public static void main(String[] args) {
        try {
            tarikSaldo(50000, 100000);
        } catch (Exception e) {
            System.out.println("Gagal: " + e.getMessage());
        }
    }
}

// JAWABAN:
// - throws: Menandai bahwa method ini bisa menghasilkan error ke pemanggilnya.
// - throw: Sengaja memicu error baru ketika syarat penarikan tidak terpenuhi.
// - getMessage(): Menampilkan teks alasan error yang sudah dibuat di dalam throw.
//
// Output:
// Gagal: Saldo tidak mencukupi
