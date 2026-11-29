import java.util.Scanner;

public class LuasPersegiPanjang {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double p, l, luas;

        System.out.println("===== HITUNG LUAS PERSEGI PANJANG =====");
        System.out.print("Masukkan panjang: ");
        p = sc.nextDouble();
        System.out.print("Masukkan lebar: ");
        l = sc.nextDouble();

        luas = p * l;

        System.out.println("Luas persegi panjang adalah = " + luas);
    }
}
    

