package Animal;

public class HewanKutub extends animal {

   private String lapisanPelindung;

    public HewanKutub(String nama, String habitat, String suhuLingkungan, String lapisanPelindung) {

        super(nama, habitat, suhuLingkungan);
        this.lapisanPelindung = lapisanPelindung;
    }

    @Override
    public void caraBeradaptasi() {
        super.catatAdaptasi("Menjaga suhu tubuh");

        System.out.println(nama + " beradaptasi di lingkungan kutub.");
        System.out.println("Lapisan pelindung: " + lapisanPelindung);
    }
}