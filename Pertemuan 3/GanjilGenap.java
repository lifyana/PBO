import java.util.Scanner;

public class GanjilGenap{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int n;

        System.out.println("==Ganjil atau Genap==");
        System.out.print("Masukkan bilangan : ");
        n = sc.nextInt();

        if (n % 2 == 0) {
            System.out.println(n + " adalah bilangan genap");
        } else {
            System.out.println(n + " adalah bilangan ganjil");
        }
    }
}