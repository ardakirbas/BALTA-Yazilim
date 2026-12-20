public class Ders {
    String ad;
    String ogretmen;
    String odev;
    int yaziliPuani;

    public Ders(String ad, String ogretmen, String odev, int yaziliPuani) {
        this.ad = ad;
        this.ogretmen = ogretmen;
        this.odev = odev;
        this.yaziliPuani = yaziliPuani;
    }

    void yazdir(String saat) {
        System.out.println("  " + saat + " | " + ad + " (" + ogretmen + ")");
        System.out.println("    Ödev: " + odev + " | Yazılı: " + yaziliPuani);
    }
}