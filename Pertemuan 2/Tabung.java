import java.util.Scanner;

public class Tabung{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        Double r, t, luas;

        System.out.println("==Hitung Tabung==");
        System.out.print("Masukkan jari jari : ");
        r = sc.nextDouble();
        System.out.print("Masukkan tinggi : ");
        t = sc.nextDouble();
        
        luas = 2 * Math.PI * t * (r+t);

        System.out.println("Luas tabung adalah = " + Math.ceil(luas));
    }
}