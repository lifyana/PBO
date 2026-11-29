import java.util.Scanner;

public class BilanganTerbesar{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        Double a, b;

        System.out.println("==Bilangan Terbesar==");
        System.out.print("Masukkan bilangan pertama : ");
        a = sc.nextDouble();
        System.out.print("Masukkan bilangan kedua : ");
        b = sc.nextDouble();

        if (a > b) {
            System.out.println("Bilangan terbesar adalah = " + a);
        } else if (b > a) {
            System.out.println("Bilangan terbesar adalah = " + b);
        } else {
            System.out.println("Kedua bilangan sama besar");
        }
    }
}