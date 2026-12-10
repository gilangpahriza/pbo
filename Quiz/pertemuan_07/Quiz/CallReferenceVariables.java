package Quiz.pertemuan_07.Quiz;

public class CallReferenceVariables {

    public static void tampilkanProduk(String nama, String kategori) {
        System.out.println("Nama Produk: " + nama);
        System.out.println("Kategori: " + kategori);
    }

    public static void main(String[] args) {
        String produk = new String("Laptop");
        String jenis = new String("Elektronik");

        tampilkanProduk(produk, jenis);
    }

}
