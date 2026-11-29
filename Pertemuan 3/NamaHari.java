import java.util.Scanner;

public class NamaHari{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int kode;

        System.out.println("==Nama Hari==");
        System.out.println("0=Minggu, 1=Senin, 2=Selasa, 3=Rabu, 4=Kamis, 5=Jumat, 6=Sabtu");
        System.out.print("Masukkan kode hari : ");
        kode = sc.nextInt();

        if (kode == 0) {
            System.out.println("Hari = Minggu");
        } else if (kode == 1) {
            System.out.println("Hari = Senin");
        } else if (kode == 2) {
            System.out.println("Hari = Selasa");
        } else if (kode == 3) {
            System.out.println("Hari = Rabu");
        } else if (kode == 4) {
            System.out.println("Hari = Kamis");
        } else if (kode == 5) {
            System.out.println("Hari = Jumat");
        } else if (kode == 6) {
            System.out.println("Hari = Sabtu");
        } else {
            System.out.println("Kode tidak valid");
        }
    }
}