package Animal;

public class HewanGurun extends animal {

    private String caraMenghematAir;

    public HewanGurun(String nama, String habitat, String suhuLingkungan, String caraMenghematAir) {

        super(nama, habitat, suhuLingkungan);
        this.caraMenghematAir = caraMenghematAir;
    }

    @Override
    public void caraBeradaptasi() {
        super.catatAdaptasi("Menghemat air");

        System.out.println(nama + " beradaptasi di lingkungan gurun.");
        System.out.println("Cara adaptasi: " + caraMenghematAir);
    }
}