import java.util.ArrayList;
import java.util.Scanner;
void main() {
Scanner input=new Scanner(System.in);
ArrayList<account> liste=new ArrayList<>();
ArrayList<String> hesap=new ArrayList<>();
while(true){
    System.out.println("1. Hesap Oluştur");
    System.out.println(("2. Hesapları Listele"));
    System.out.println("3. Para Yatır");
    System.out.println("4. Para Çek");
    System.out.println("5. Para Transferi");
    System.out.println("6. Hesap Ara");
    System.out.println("7. İşlem Geçmişi");
    System.out.println("0. Çıkış");
    System.out.println("Seçiminiz?");
    int secim= input.nextInt();
    input.nextLine();
    boolean bulundu=false;
    switch(secim){
      case 0:
        return;
      case 1:
        System.out.println("Adın ve Soyadın:");
        String adsoyad=input.nextLine();
        System.out.println("Hesap numaran:");
        int numara=input.nextInt();
        bulundu=false;
        for (account hesapbilgi:liste) {
            if (hesapbilgi.number==numara) {
                bulundu=true;
                break;
            }
        }
        if (bulundu==true) {
            System.out.println("Bu hesap numarası zaten kullanılıyor.");
        }
        else {
            System.out.println("Başlangıç bakiyen:");
            double bakiye=input.nextDouble();
            input.nextLine();
            if (bakiye>0) {
                liste.add(new account(adsoyad, numara, bakiye));
                System.out.println("Hesap oluşturuldu.");
            }
            else {
                System.out.println("Başlangıç bakiyesi pozitif olmalıdır.");
            }
        }
        break;
      case 2:
        if (liste.isEmpty()) {
  System.out.println("Hesap bulunmuyor");
}
        else {
  for (account hesapbilgi:liste) {
  hesapbilgi.displayrow();
}
}
        break;
      case 3:
        System.out.println("Hesap numarası:");
        int ynumara=input.nextInt();
        System.out.println("Yatırılacak miktar:");
        double miktar=input.nextDouble();
        bulundu=false;
        for (account hesapbilgi : liste) {
            if (hesapbilgi.number == ynumara) {
                double eskiBakiye=hesapbilgi.money;
                hesapbilgi.deposit(miktar);
                if (hesapbilgi.money>eskiBakiye) {
                    hesap.add("Para yatırma | Hesap: "+ynumara+" | Miktar: "+miktar+" | Bakiye: "+hesapbilgi.money);
                }
                bulundu=true;
                break;
            }
        }
        if (bulundu==false) {
            System.out.println("Hesap bulunamadı.");
        }
        break;
      case 4:
        System.out.println("Hesap numarası:");
        int cnumara=input.nextInt();
        System.out.println("Çekilecek miktar:");
        double cekilen=input.nextDouble();
        bulundu=false;
        for (account hesapbilgi : liste) {
            if (hesapbilgi.number == cnumara) {
                double eskiBakiye=hesapbilgi.money;
                hesapbilgi.withdraw(cekilen);
                if (hesapbilgi.money<eskiBakiye) {
                    hesap.add("Para çekme | Hesap: "+cnumara+" | Miktar: "+cekilen+" | Bakiye: "+hesapbilgi.money);
                }
                bulundu=true;
                break;
            }
        }
        if (bulundu==false) {
            System.out.println("Hesap bulunamadı.");
        }
        break;
      case 5:
        System.out.println("Gönderen hesap numarası:");
        int gnumara=input.nextInt();
        System.out.println("Alıcı hesap numarası:");
        int anumara=input.nextInt();
        System.out.println("Gönderilecek miktar:");
        double gonderilen=input.nextDouble();
        account gonderen=null;
        account alici=null;
        for (account hesapbilgi : liste) {
            if (hesapbilgi.number == gnumara) {
                gonderen=hesapbilgi;
            }
            if (hesapbilgi.number == anumara) {
                alici=hesapbilgi;
            }
        }
        if (gonderen==null || alici==null) {
            System.out.println("Hesap bulunamadı.");
        }
        else if (gonderen==alici) {
            System.out.println("Aynı hesaba para gönderilemez.");
        }
        else if (gonderen.isactive==false || alici.isactive==false) {
            System.out.println("Hesaplardan biri aktif değil.");
        }
        else if (gonderilen<=0 || gonderen.money<gonderilen) {
            System.out.println("İşlem gerçekleştirilemedi.");
        }
        else {
            gonderen.money=gonderen.money-gonderilen;
            alici.money=alici.money+gonderilen;
            System.out.println("Para transferi gerçekleştirildi.");
            hesap.add("Para transferi | Gönderen: "+gnumara+" | Alıcı: "+anumara+" | Miktar: "+gonderilen+" | Kalan bakiye: "+gonderen.money);
        }
        break;
      case 6:
        System.out.println("Aranacak hesap numarası:");
        int aranannumara=input.nextInt();
        bulundu=false;
        for (account hesapbilgi:liste) {
            if (hesapbilgi.number==aranannumara) {
                hesapbilgi.displayinfo();
                bulundu=true;
                break;
            }
        }
        if (bulundu==false) {
            System.out.println("Hesap bulunamadı.");
        }
        break;
      case 7:
        if (hesap.isEmpty()) {
            System.out.println("Henüz işlem yapılmamış.");
        }
        else {
            for (String kayit:hesap) {
                System.out.println(kayit);
            }
        }
        break;
    }
}
}
