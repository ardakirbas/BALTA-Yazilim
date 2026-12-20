void main() {
    Ders beden = new Ders("Beden Eğitimi ve Spor", "Yılmaz Yavuz", "10 barfiks", 95);
    Ders ingilizce = new Ders("İngilizce SL", "Fatma Kaplan", "Sayfa 14", 88);
    Ders yazma = new Ders("İngilizce RW", "Ertan Yıldız", "Kısa paragraf", 91);
    Ders almanca = new Ders("Almanca", "Şeyda Köse", "5 kelime", 86);
    Ders anaIngilizce = new Ders("İngilizce Main Course", "Erman Çekinmez", "Workbook", 94);
    Ders bilisim = new Ders("Bilişim Teknolojileri ve Yazılım", "Özgür Demir", "Class örneği", 100);
    Ders nativeIngilizce = new Ders("Native İngilizce", "Fatma Kaplan", "Dinleme ödevi", 89);
    Ders muzik = new Ders("Müzik", "Aysel Çalışkan", "Halk ozanı araştırma", 92);
    Ders rehberlik = new Ders("Rehberlik ve Yönlendirme", "Erman Çekinmez", "Yok", 97);
    Ders matematik = new Ders("Matematik", "Harun Yavuz", "10 soru", 87);
    Ders edebiyat = new Ders("Hazırlık Sınıfı Türk Dili ve Edebiyatı", "Mustafa Tekin", "Özet yazma", 93);

    Gun[] hafta = {
        new Gun("Pazartesi",
                new String[]{"08:30-09:10", "09:20-10:00", "10:10-10:50", "11:00-11:40", "11:50-12:30", "13:15-13:55", "14:05-14:45", "14:55-15:35"},
                new Ders[]{beden, beden, ingilizce, ingilizce, yazma, yazma, almanca, almanca}),
        new Gun("Salı",
                new String[]{"08:30-09:10", "09:20-10:00", "10:10-10:50", "11:00-11:40", "11:50-12:30", "13:15-13:55", "14:05-14:45", "14:55-15:35"},
                new Ders[]{anaIngilizce, anaIngilizce, almanca, almanca, bilisim, bilisim, nativeIngilizce, nativeIngilizce}),
        new Gun("Çarşamba",
                new String[]{"08:30-09:10", "09:20-10:00", "10:10-10:50", "11:00-11:40", "11:50-12:30", "13:15-13:55", "14:05-14:45", "14:55-15:35"},
                new Ders[]{ingilizce, ingilizce, muzik, muzik, rehberlik, anaIngilizce, anaIngilizce, anaIngilizce}),
        new Gun("Perşembe",
                new String[]{"08:30-09:10", "09:20-10:00", "10:10-10:50", "11:00-11:40", "11:50-12:30", "13:15-13:55", "14:05-14:45", "14:55-15:35"},
                new Ders[]{bilisim, bilisim, matematik, anaIngilizce, anaIngilizce, anaIngilizce, edebiyat, edebiyat}),
        new Gun("Cuma",
                new String[]{"08:30-09:10", "09:20-10:00", "10:05-10:45", "10:50-11:30", "11:35-12:15", "12:20-13:00", "14:05-14:45", "14:55-15:35"},
                new Ders[]{edebiyat, edebiyat, yazma, yazma, anaIngilizce, anaIngilizce, matematik, matematik})
    };

    for (Gun gun : hafta) {
        gun.yazdir();
    }
}
