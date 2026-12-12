public class SogukZincirGonderi extends Gonderi {
    private int minSicaklik;

    public SogukZincirGonderi(String takipNo, String gonderen, String alici, double agirlikKg, int minSicaklik) {
        super(takipNo, gonderen, alici, agirlikKg);
        if (minSicaklik < -25 || minSicaklik > 8) {
            throw new IllegalArgumentException("Minimum sicaklik -25 ile 8 derece arasinda olmali.");
        }
        this.minSicaklik = minSicaklik;
    }

    public int getMinSicaklik() {
        return minSicaklik;
    }

    @Override
    public double ucretHesapla() {
        double ucret = 60 + agirlikUcreti(10);
        if (minSicaklik < 0) {
            ucret += 80;
        } else {
            ucret += 40;
        }
        return ucret;
    }

    @Override
    public int teslimGunu() {
        return 2;
    }

    @Override
    public String toString() {
        return super.toString() + " | Tur: Soguk Zincir | Min Sicaklik: " + minSicaklik + " C";
    }
}
