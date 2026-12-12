public class UluslararasiGonderi extends Gonderi {
    private String ulke;
    private double gumrukBedeli;

    public UluslararasiGonderi(String takipNo, String gonderen, String alici, double agirlikKg, String ulke, double gumrukBedeli) {
        super(takipNo, gonderen, alici, agirlikKg);
        if (ulke == null || ulke.isBlank()) {
            throw new IllegalArgumentException("Ulke bilgisi bos olamaz.");
        }
        if (gumrukBedeli < 0) {
            throw new IllegalArgumentException("Gumruk bedeli negatif olamaz.");
        }
        this.ulke = ulke;
        this.gumrukBedeli = gumrukBedeli;
    }

    public String getUlke() {
        return ulke;
    }

    public double getGumrukBedeli() {
        return gumrukBedeli;
    }

    @Override
    public double ucretHesapla() {
        return 150 + agirlikUcreti(25) + gumrukBedeli;
    }

    @Override
    public int teslimGunu() {
        return 7;
    }

    @Override
    public String toString() {
        return super.toString() + " | Tur: Uluslararasi | Ulke: " + ulke + " | Gumruk: " + gumrukBedeli + " TL";
    }
}