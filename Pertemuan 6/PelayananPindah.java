package kependudukan;

public class PelayananPindah extends SistemKependudukan {

    public PelayananPindah(String nama, String alamat, String nik) {

        super(nama, alamat, nik, "Surat Pindah");
    }

    public void tampilkanData() {
        super.tampilkanData();

        System.out.println("Dokumen : " + getDokumen());
        System.out.println("Status  : " + getStatusPengajuan());
    }
}
