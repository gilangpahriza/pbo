package quiz;

import java.util.Scanner;

public class tugas1 {

    public static void main(String[] args) {
        int a,b;

        Scanner input = new Scanner(System.in);

        System.out.print("MASUKAN BILANGAN A : ");
        a = input.nextInt();
        System.out.print("MASUKAN BILANGAN B : ");
        b = input.nextInt();

        if (a > b){
            System.out.println("NILAI " + a + " LEBIH BESAR");
        } else if( b > a) {
            System.out.println("NILAI " + b + " LEBIH BESAR");
        } else {
            System.out.println("KEDUA BILANGAN SAMA BESAR!");
        }

        input.close();
    }
    
}