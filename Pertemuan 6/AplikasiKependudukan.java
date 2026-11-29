package kependudukan;

import java.util.Scanner;

public class AplikasiKependudukan {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("=== SISTEM MANAJEMEN PELAYANAN ADMINISTRASI KEPENDUDUKAN ===");

        System.out.print("Masukkan Nama: ");
        String nama = sc.nextLine();

        System.out.print("Masukkan Alamat: ");
        String alamat = sc.nextLine();

        System.out.print("Masukkan NIK (16 digit): ");
        String nik = sc.nextLine();

        System.out.println("\nPilih Pengajuan Dokumen:");
        System.out.println("1. KTP");
        System.out.println("2. Kartu Keluarga");
        System.out.println("3. Akta Kelahiran");
        System.out.println("4. Surat Pindah");

        System.out.print("Pilihan: ");
        int pilih = sc.nextInt();

        switch (pilih) {

            case 1: {
                PelayananKTP ktp =
                    new PelayananKTP(nama, alamat, nik);

                ktp.tampilkanData();
                break;
            }

            case 2: {
                PelayananKK kk =
                    new PelayananKK(nama, alamat, nik);

                kk.tampilkanData();
                break;
            }

            case 3: {
                PelayananAkta akta =
                    new PelayananAkta(nama, alamat, nik);

                akta.tampilkanData();
                break;
            }

            case 4: {
                PelayananPindah pindah =
                    new PelayananPindah(nama, alamat, nik);

                pindah.tampilkanData();
                break;
            }

            default:
                System.out.println("Pilihan tidak tersedia!");
        }

        sc.close();
    }
}