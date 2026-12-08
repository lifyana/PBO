package Animal;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("=== SISTEM INFORMASI ADAPTASI HEWAN ===");
        System.out.println("1. Hewan Gurun");
        System.out.println("2. Hewan Kutub");
        System.out.println("3. Hewan Hutan");

        System.out.print("Pilih jenis hewan: ");
        int pilihan = input.nextInt();
        input.nextLine();

        System.out.print("Masukkan nama hewan: ");
        String nama = input.nextLine();

        System.out.print("Masukkan habitat: ");
        String habitat = input.nextLine();

        System.out.print("Masukkan suhu lingkungan: ");
        String suhu = input.nextLine();

        animal hewan = null;

        switch (pilihan) {

            case 1:
                System.out.print("Masukkan cara menghemat air: ");
                String air = input.nextLine();

                hewan = new HewanGurun(
                    nama, habitat, suhu, air
                );
                break;

            case 2:
                System.out.print("Masukkan lapisan pelindung: ");
                String pelindung = input.nextLine();

                hewan = new HewanKutub(
                    nama, habitat, suhu, pelindung
                );
                break;

            case 3:
                System.out.print("Masukkan kemampuan memanjat: ");
                String memanjat = input.nextLine();

                hewan = new HewanHutan(
                    nama, habitat, suhu, memanjat
                );
                break;

            default:
                System.out.println("Pilihan tidak tersedia.");
                break;
        }

        if (hewan != null) {
            System.out.println("\n=== INFORMASI HEWAN ===");
            hewan.info();
            hewan.caraBeradaptasi();
        }

        input.close();
    }
}