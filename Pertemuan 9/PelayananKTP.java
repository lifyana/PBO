package kependudukan;

public class PelayananKTP extends SistemKependudukan {

    public PelayananKTP(String nama, String alamat, String nik) {
        super(nama, alamat, nik, "KTP");
    }

    public void tampilkanData() {
        super.tampilkanData();
        System.out.println("Dokumen : " + getDokumen());
        System.out.println("Status  : " + getStatusPengajuan());
    }
}
