package quiz;

import java.util.Scanner;

public class tugas2 {
    public static void main(String[] args) {
        int angka;

        Scanner input = new Scanner(System.in);

        System.out.print("masukan bilangan : ");
        angka = input.nextInt();

        if(angka  % 2 == 0){
            System.out.println(angka + " BILANGAN GENAP ");
        }else {
            System.out.println(angka + " BILANGAN GANJIL");
        }

        input.close();

    }
    
}
