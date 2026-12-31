package com.yilmazcihan.kuranayet;

/** Diyanet takvimine göre 2027 günleri ve paylaşım mesajları. */
final class Gunler {
    static final String[][] GUNLER = {
        {"Cuma Mesajları", "", "cuma"},
        {"Miraç Kandili", "2027-01-04", "mirac"},
        {"Berat Kandili", "2027-01-22", "berat"},
        {"Ramazan'ın ilk günü", "2027-02-08", "ramazan"},
        {"Kadir Gecesi", "2027-03-05", "kadir"},
        {"Ramazan Bayramı (9-11 Mart)", "2027-03-09", "rbayram"},
        {"Arefe (Kurban)", "2027-05-15", "arefe"},
        {"Kurban Bayramı (16-19 Mayıs)", "2027-05-16", "kbayram"},
        {"Hicrî Yılbaşı", "2027-06-06", "hicri"},
        {"Aşure Günü", "2027-06-15", "asure"},
        {"Mevlid Kandili", "2027-08-13", "mevlid"},
        {"Üç Ayların Başlangıcı", "2027-11-29", "ucaylar"},
        {"Regaip Kandili", "2027-12-02", "regaip"},
        {"Miraç Kandili", "2027-12-24", "mirac"}
    };

    static String[] mesajlar(String tur) {
        switch (tur) {
            case "cuma": return new String[]{"Hayırlı cumalar. Rabbim gönlünüze huzur, evinize bereket versin.", "Cumanız mübarek olsun. Dualarınız kabul, yüzünüz hep güleç olsun.", "Bu mübarek günde kalbiniz ferah, işiniz kolay, sofranız bereketli olsun. Hayırlı cumalar."};
            case "mirac": return new String[]{"Miraç Kandiliniz mübarek olsun. Dualarınız semaya, huzur gönlünüze insin.", "Bu gece edilen duaların kabulünü, gönüllerin ferahlamasını dilerim. Hayırlı kandiller.", "Namazın hediye edildiği bu mübarek gecede Rabbim bizi secdeden ayırmasın. Miraç Kandiliniz mübarek olsun."};
            case "berat": return new String[]{"Berat Kandiliniz mübarek olsun. Rabbim hepimizi affına ve rahmetine eriştirsin.", "Kırgınlıkların unutulduğu, gönüllerin arındığı bir gece dilerim. Hayırlı kandiller.", "Bu gece defterimize iyilik, ömrümüze bereket yazılsın. Berat Kandiliniz mübarek olsun."};
            case "ramazan": return new String[]{"Hayırlı Ramazanlar. Oruçlarınız ve dualarınız kabul olsun.", "On bir ayın sultanı evinize huzur, sofranıza bereket getirsin. Ramazanınız mübarek olsun.", "Sabrın ve paylaşmanın ayı gönlümüzü güzelleştirsin. Hayırlı Ramazanlar."};
            case "kadir": return new String[]{"Kadir Geceniz mübarek olsun. Bin aydan hayırlı bu gecede dualarınız kabul olsun.", "Kur'an'ın indirildiği bu gecede Rabbim kalplerimizi onun nuruyla aydınlatsın. Hayırlı kandiller.", "Bu gece sevdikleriniz için ettiğiniz her dua karşılık bulsun. Kadir Geceniz mübarek olsun."};
            case "rbayram": return new String[]{"Ramazan Bayramınız mübarek olsun. Sevdiklerinizle nice bayramlara.", "Tuttuğunuz oruçlar kabul, bayramınız neşeli, gönlünüz huzurlu olsun. İyi bayramlar.", "Küslüklerin bittiği, kapıların açık olduğu güzel bir bayram dilerim."};
            case "arefe": return new String[]{"Hayırlı arefeler. Yarının bayram sevinci şimdiden evinize dolsun.", "Arefe gününün bereketi üzerinizde olsun, dualarınız kabul olsun.", "Geçmişlerimizi rahmetle andığımız bu günde hayırlı arefeler dilerim."};
            case "kbayram": return new String[]{"Kurban Bayramınız mübarek olsun. Kurbanlarınız kabul olsun.", "Paylaşmanın güzelliğini yaşadığımız bu bayramda sağlık ve huzur dilerim.", "Sevdiklerinizle bir arada, bereketli ve neşeli nice bayramlara."};
            case "hicri": return new String[]{"Hicrî yeni yılınız mübarek olsun. Yeni yıl ümmete barış ve huzur getirsin.", "Yeni bir hicrî yıla iyilik niyetiyle başlamayı Rabbim nasip etsin. Hayırlı yıllar.", "Hicretin hatırasıyla, her yeni başlangıcınız hayırlı olsun."};
            case "asure": return new String[]{"Aşure Gününüz mübarek olsun. Sofralarınız bereketli, komşuluğunuz daim olsun.", "Paylaştıkça çoğalan bir bereket dilerim. Hayırlı Muharrem.", "Bir kâse aşure gibi birlik ve tatlılık içinde kalalım. Aşure Gününüz kutlu olsun."};
            case "mevlid": return new String[]{"Mevlid Kandiliniz mübarek olsun. Peygamberimizin güzel ahlakı yolumuzu aydınlatsın.", "Âlemlere rahmet olarak gönderilen Peygamberimize salât ve selam olsun. Hayırlı kandiller.", "Merhametin ve güzel ahlakın çoğaldığı bir gece dilerim. Kandiliniz mübarek olsun."};
            case "ucaylar": return new String[]{"Üç aylarınız mübarek olsun. Recep, Şaban ve Ramazan huzur getirsin.", "Rabbim bizi sağlıkla Ramazan'a ulaştırsın. Hayırlı üç aylar.", "Rahmet mevsimi başladı; kalbiniz umutla, eviniz bereketle dolsun."};
            case "regaip": return new String[]{"Regaip Kandiliniz mübarek olsun. Gönlünüzden geçen hayırlı dilekler kabul olsun.", "Üç ayların ilk kandilinde dualarda buluşmak dileğiyle. Hayırlı kandiller.", "Rahmet kapılarının açık olduğu bu gecede Rabbim huzurunuzu artırsın."};
            default: return new String[0];
        }
    }
}
