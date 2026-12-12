public class Main {
    public static void main(String[] args) {
        System.out.println("BPR217 Odev 2 | Ramazan Faruk Turkeli | 250053436");
        System.out.println();

        Gonderi[] gonderiler = new Gonderi[8];
        gonderiler[0] = new StandartGonderi("KG240112", "Emre Sahin", "Mert Yildirim", 3.5);
        gonderiler[1] = new StandartGonderi("KG240118", "Selin Kaya", "Buse Demir", 9.0);
        gonderiler[2] = new EkspresGonderi("KG240125", "Kaan Arslan", "Deniz Celik", 2.5, true);
        gonderiler[3] = new EkspresGonderi("KG240131", "Zeynep Kurt", "Onur Aydin", 5.0, false);
        gonderiler[4] = new SogukZincirGonderi("KG240144", "Oba Eczanesi", "Alanya Tip Merkezi", 4.0, -4);
        gonderiler[5] = new SogukZincirGonderi("KG240152", "Akdeniz Sut", "Kleopatra Otel", 7.5, 5);
        gonderiler[6] = new UluslararasiGonderi("KG240160", "Antalya Tekstil", "Hans Weber", 6.0, "Almanya", 120.0);
        gonderiler[7] = new UluslararasiGonderi("KG240165", "Alanya Hediyelik", "John Smith", 2.0, "Ingiltere", 0.0);

        for (int i = 0; i < gonderiler.length; i++) {
            gonderiler[i].etiketYazdir();
        }

        double toplamCiro = 0;
        double enYuksekUcret = gonderiler[0].ucretHesapla();
        String enPahaliTakipNo = gonderiler[0].getTakipNo();
        int toplamTeslimGunu = 0;

        for (int i = 0; i < gonderiler.length; i++) {
            double ucret = gonderiler[i].ucretHesapla();
            toplamCiro += ucret;

            if (ucret > enYuksekUcret) {
                enYuksekUcret = ucret;
                enPahaliTakipNo = gonderiler[i].getTakipNo();
            }

            toplamTeslimGunu += gonderiler[i].teslimGunu();
        }

        double ortalamaTeslimGunu = (double) toplamTeslimGunu / gonderiler.length;

        System.out.println();
        System.out.println("Toplam Ciro: " + toplamCiro + " TL");
        System.out.println("En Pahali Gonderi: " + enPahaliTakipNo + " (" + enYuksekUcret + " TL)");
        System.out.println("Ortalama Teslim Gunu: " + Math.round(ortalamaTeslimGunu * 100.0) / 100.0 + " gun");

        int ayniGunSayisi = 0;
        for (int i = 0; i < gonderiler.length; i++) {
            if (gonderiler[i] instanceof EkspresGonderi) {
                EkspresGonderi ekspres = (EkspresGonderi) gonderiler[i];
                if (ekspres.isAyniGun()) {
                    ayniGunSayisi++;
                }
            }
        }
        System.out.println("Ayni Gun Ekspres Sayisi: " + ayniGunSayisi);

        double indirimliUcret = Math.round(gonderiler[2].ucretHesapla(15) * 100.0) / 100.0;
        System.out.println(gonderiler[2].getTakipNo() + " %15 Indirimli Ucret: " + indirimliUcret + " TL");

        // Gonderi test = new Gonderi("KG000001", "Ali Kaya", "Ayse Demir", 2.0);
    }
}