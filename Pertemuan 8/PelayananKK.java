package kependudukan;

public class PelayananKK extends SistemKependudukan {

    public PelayananKK(String nama, String alamat, String nik) {
        super(nama, alamat, nik, "Kartu Keluarga");
    }

    public void tampilkanData() {
        super.tampilkanData();

        System.out.println("Dokumen : " + getDokumen());
        System.out.println("Status  : " + getStatusPengajuan());
    }
}
