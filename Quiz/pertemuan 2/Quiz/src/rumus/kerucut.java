package rumus;

import java.util.Scanner;

public class kerucut{
    public static void main(String[] args) {
        Double r,t,s;
        Double Volume,Luaspermukaan;

        Scanner input = new Scanner (System.in);

        System.out.print("Masukan jari jari : ");
        r = input.nextDouble();

        System.out.print("Masuka tinggi : ");
        t = input.nextDouble();

        s = Math.sqrt((r * r)) + ((t * t));

        Volume = (1.0 / 3.0) * Math.PI * Math.pow(r,2) * t;

        Luaspermukaan = Math.PI * r *  (r + s);

        System.out.println("===============================");
        System.out.println("             HASIL             ");
        System.out.println("===============================");

        System.out.println(" Garis pelukis  : " + s);
        System.out.println(" Hasil volume   : " + Volume);
        System.out.println(" Hasil luas     : " + Luaspermukaan);


        
        System.out.println("===============================");
        System.out.println("           HASIL BULAT         ");
        System.out.println("===============================");

        System.out.println(" Garis pelukis  : " + Math.round(s));
        System.out.println(" Hasil volume   : " + Math.round(Volume));
        System.out.println(" Hasil luas     : " + Math.round(Luaspermukaan));


input.close();

    }
}