void main() {
    int[] sayilar = {3,8,6,1,4,0,2,9,5,10};
    for (int x = 0; x < sayilar.length; x++) {
        for (int y = 0; y < sayilar.length - 1; y++) {
            if (sayilar[y] > sayilar[y + 1]) {
                int gecici = sayilar[y];
                sayilar[y] = sayilar[y + 1];
                sayilar[y + 1] = gecici;
            }
        }
    }
    for (int x = 0; x < sayilar.length; x++) {
        System.out.print(sayilar[x] + " ");
    }
}
