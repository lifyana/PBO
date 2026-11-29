import java.util.Scanner; 

public class LuasSegitiga {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); // 

        double a, t, luas;

        System.out.println("===== HITUNG LUAS SEGITIGA =====");
        System.out.print("Masukkan panjang alas: ");
        a = sc.nextDouble();
        System.out.print("Masukkan tinggi: ");
        t = sc.nextDouble();

        luas = 0.5 * a * t;

        System.out.println("Luas segitiga adalah = " + luas);
    }
}