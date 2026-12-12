public class EkspresGonderi extends Gonderi {
    private boolean ayniGun;

    public EkspresGonderi(String takipNo, String gonderen, String alici, double agirlikKg, boolean ayniGun) {
        super(takipNo, gonderen, alici, agirlikKg);
        this.ayniGun = ayniGun;
    }

    public boolean isAyniGun() {
        return ayniGun;
    }

    @Override
    public double ucretHesapla() {
        double ucret = 70 + agirlikUcreti(12);
        if (ayniGun) {
            ucret += 50;
        }
        return ucret;
    }

    @Override
    public int teslimGunu() {
        if (ayniGun) {
            return 0;
        }
        return 1;
    }

    @Override
    public String toString() {
        return super.toString() + " | Tur: Ekspres | Ayni Gun: " + (ayniGun ? "Evet" : "Hayir");
    }
}
