public class Gun {
    String gunAdi;
    String[] saatler;
    Ders[] dersler;

    public Gun(String gunAdi, String[] saatler, Ders[] dersler) {
        this.gunAdi = gunAdi;
        this.saatler = saatler;
        this.dersler = dersler;
    }

    void yazdir() {
        System.out.println("=== " + gunAdi + " ===");
        for (int i = 0; i < dersler.length; i++) {
            dersler[i].yazdir(saatler[i]);
        }
    }
}