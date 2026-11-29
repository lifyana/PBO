package kependudukan;

public class SistemKependudukan {

    private String nama;
    private String alamat;
    private String nik;
    private String dokumen;
    private String statusPengajuan;

    public SistemKependudukan(String nama, String alamat, String nik, String dokumen){
        setNama(nama);
        setAlamat(alamat);
        setNik(nik);
        this.dokumen = dokumen;
        this.statusPengajuan = "Diproses";
    }

    public void setNama(String nama) {
        if(!nama.isEmpty())
            this.nama = nama;
    }

    public void setAlamat(String alamat){
        if(!alamat.isEmpty())
            this.alamat = alamat;
    }

    public void setNik(String nik) {
        if (nik.matches("[0-9]{16}")) {
            this.nik = nik;
        } else {
            System.out.println("NIK harus terdiri dari 16 digit!");
        }
    }

    public String getDokumen() {
        return dokumen;
    }

    public String getStatusPengajuan() {
        return statusPengajuan;
    }

    public void tampilkanData() {
        System.out.println("\n=== DATA PENGAJUAN ===");
        System.out.println("Nama    : " + nama);
        System.out.println("Alamat  : " + alamat);
        System.out.println("NIK     : " + nik);
    }
}
