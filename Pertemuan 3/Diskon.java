import java.util.Scanner;

public class Diskon{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        Double beli, diskon, bayar;

        System.out.println("==Hitung Diskon==");
        System.out.print("Masukkan total pembelian : ");
        beli = sc.nextDouble();

        if (beli >= 1000000) {
            diskon = 0.20;
        } else if (beli >= 500000) {
            diskon = 0.10;
        } else if (beli >= 100000) {
            diskon = 0.05;
        } else {
            diskon = 0.0;
        }

        bayar = beli - (beli * diskon);

        System.out.println("Diskon yang didapat = " + (diskon * 100) + "%");
        System.out.println("Total bayar adalah = " + Math.ceil(bayar));
    }
}