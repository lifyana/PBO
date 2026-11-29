import java.util.Scanner;

public class NilaiMahasiswa {

    public static String tentukanGrade(Double pNilai) {
        if (pNilai >= 85) return "A";
        else if (pNilai >= 70) return "B";
        else if (pNilai >= 55) return "C";
        else if (pNilai >= 40) return "D";
        else return "E";
    }

    public static void tampilHasil(String pNama, String pMatkul, Double pNilai, String pGrade, String pStatus) {
        System.out.println(" ");
        System.out.println("================================");
        System.out.println("         DATA NILAI             ");
        System.out.println("================================");
        System.out.println("Nama        : " + pNama);
        System.out.println("Mata Kuliah : " + pMatkul);
        System.out.println("Nilai       : " + pNilai);
        System.out.println("Grade       : " + pGrade);
        System.out.println("Status      : " + pStatus);
        System.out.println("================================");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String nama, matkul, grade, status;
        int pilih;
        Double nilai;

        System.out.println("================================");
        System.out.println("  Sistem Pengelolaan Nilai      ");
        System.out.println("          Mahasiswa             ");
        System.out.println("================================");

        System.out.print("Masukkan nama : ");
        nama = sc.nextLine();

        System.out.println(" ");
        System.out.println("=== Mata Kuliah ===");
        System.out.println("1. Pemrograman Berorientasi Objek");
        System.out.println("2. Struktur Data");
        System.out.println("3. Bahasa Indonesia");
        System.out.print("Pilih mata kuliah [1-3] : ");
        pilih = sc.nextInt();

        switch (pilih) {
            case 1:
                matkul = "Pemrograman Berorientasi Objek"; 
                break;
            case 2:
                matkul = "Struktur Data"; 
                break;
            case 3: 
                matkul = "Bahasa Indonesia"; 
                break;
            default: 
                matkul = "Mata kuliah tidak tersedia";
                break;
        }

        sc.nextLine(); 

        System.out.print("Masukkan nilai : ");
        nilai = sc.nextDouble();

        grade = tentukanGrade(nilai);

        if (nilai >= 55) status = "Lulus";
        else status = "Tidak Lulus";

        tampilHasil(nama, matkul, nilai, grade, status);
    }
}
