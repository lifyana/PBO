import java.util.Scanner;

public class Lingkaran {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double r, keliling;

        System.out.println("===== HITUNG KELILING LINGKARAN =====");
        System.out.print("Masukkan jari-jari: ");
        r = sc.nextDouble();

        keliling = 2 * 3.14 * r;

        System.out.println("Keliling lingkaran adalah = " + keliling);
    }
}