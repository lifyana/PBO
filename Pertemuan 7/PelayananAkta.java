package kependudukan;

public class PelayananAkta extends SistemKependudukan {

    public PelayananAkta(String nama, String alamat, String nik) {

        super(nama, alamat, nik, "Akta Kelahiran");
    }

    public void tampilkanData() {
        super.tampilkanData();
        System.out.println("Dokumen : " + getDokumen());
        System.out.println("Status  : " + getStatusPengajuan());
    }
}
