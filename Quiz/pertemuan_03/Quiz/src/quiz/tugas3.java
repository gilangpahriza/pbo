package quiz;

import java.util.Scanner;

public class tugas3 {
    public static void main(String[] args) {
         //membuat variabel belanja dan scaner
        int Belanjaan,Diskon,dibayar;
        
        Scanner input = new Scanner(System.in);

        System.out.print("TOTAL BELANJAAN : ");
        Belanjaan = input.nextInt();

            if(Belanjaan >= 500000){
                Diskon = 50000;
            System.out.println("SELAMAT ANDA MENDAPATKAN DISKON : " + Diskon); 
            }else if(Belanjaan >= 100000){
                Diskon = 10000;
            System.out.println("SELAMAT ANDA MENDAPATKAN DISKON : " + Diskon); 
            }else{
                Diskon = 0;
            System.out.println(" ANDA TIDA MENDAPATKAN DISKON!"); 
            }

        dibayar = Belanjaan - Diskon;

        System.out.println("TOTAL YANG HARUS DIBAYAR : " + dibayar);
        
        input.close();
    }
}
