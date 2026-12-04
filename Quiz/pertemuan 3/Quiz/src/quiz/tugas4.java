package quiz;

import java.util.Scanner;

public class tugas4 {
    public static void main(String[] args) {
        int code;

        Scanner input = new Scanner(System.in);

        while(true){
        System.out.print("MASUKAN ANGKA (0-6) : ");
        code = input.nextInt();

        if( code == 0){
            System.out.println("HARI MINGGU");
        }else if(code == 1){
            System.out.println("HARI SENIN ");
        }else if(code == 2){
            System.out.println("HARI SELASA"); 
        }else if(code == 3){
            System.out.println("HARI RABU "); 
        }else if(code == 4){
            System.out.println("HARI KAMIS "); 
        }else if(code == 5){
            System.out.println("HARI JUM'AT "); 
        }else if(code == 6){
            System.out.println("HARI SABTU"); 
        }else{
            System.out.println("ANGKA GA ADA BRE !");
        }
        input.close();
    }
        

    }
}
