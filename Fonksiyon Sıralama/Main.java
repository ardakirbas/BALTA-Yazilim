import java.util.Random;
void sirala(int[] sayilar) {
    for (int x = 0; x < sayilar.length; x++) {
        for (int y = 0; y < sayilar.length - 1; y++) {
            if (sayilar[y] > sayilar[y + 1]) {
                int gecici = sayilar[y];
                sayilar[y] = sayilar[y + 1];
                sayilar[y + 1] = gecici;
            }
        }
    }
}
void main() {
    Random sayi = new Random();
    int[] sayilar = new int[10];
    for (int x = 0; x < sayilar.length; x++) {
        sayilar[x] = sayi.nextInt(100);
    }
    sirala(sayilar);
    for (int x = 0; x < sayilar.length; x++) {
        System.out.print(sayilar[x] + " ");
    }
}
