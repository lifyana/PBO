package Animal;

public class HewanHutan extends animal {

    private String kemampuanMemanjat;

    public HewanHutan(String nama, String habitat, String suhuLingkungan, String kemampuanMemanjat) {

        super(nama, habitat, suhuLingkungan);
        this.kemampuanMemanjat = kemampuanMemanjat;
    }

    @Override
    public void caraBeradaptasi() {
        super.catatAdaptasi("Memanjat pohon");

        System.out.println(nama + " beradaptasi di lingkungan hutan.");
        System.out.println("Kemampuan: " + kemampuanMemanjat);
    }
}