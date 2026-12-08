package Animal;

public class animal {

    public String nama;
    private String habitat;
    private String suhuLingkungan;

    public animal(String nama, String habitat, String suhuLingkungan) {
        this.nama = nama;
        this.habitat = habitat;
        this.suhuLingkungan = suhuLingkungan;
    }

    protected String getHabitat() {
        return habitat;
    }

    protected String getSuhuLingkungan() {
        return suhuLingkungan;
    }

    protected void catatAdaptasi(String adaptasi) {
        System.out.println("Adaptasi hewan: " + adaptasi);
    }

    public void info() {
        System.out.println("Nama : " + nama);
        System.out.println("Habitat : " + getHabitat());
        System.out.println("Suhu Lingkungan : " + getSuhuLingkungan());
    }

    public void caraBeradaptasi() {
        System.out.println("Setiap hewan memiliki cara adaptasi berbeda");
    }
}