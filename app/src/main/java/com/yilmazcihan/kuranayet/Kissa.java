package com.yilmazcihan.kuranayet;

/** Kur'an'daki anlatıma dayanan kısa özetler. Yayından önce bilen birine kontrol ettirilmeli. */
final class Kissa {
    final String ad, yer, metin;
    final int sure, ayet;

    private Kissa(String ad, String yer, int sure, int ayet, String metin) {
        this.ad = ad; this.yer = yer; this.sure = sure; this.ayet = ayet; this.metin = metin;
    }

    static final Kissa[] HEPSI = {
        new Kissa("Hz. Yusuf", "Yûsuf suresi 4-101", 12, 4,
            "Yusuf, rüyasında on bir yıldızın, güneşin ve ayın kendisine secde ettiğini gördü. Babası Yakup, rüyayı kardeşlerine anlatmamasını söyledi.\n\n"
            + "Onu kıskanan kardeşleri bir kuyuya bıraktılar. Geçen bir kafile Yusuf'u buldu ve Mısır'a götürdü. Orada iftiraya uğradı ve zindana girdi. Zindanda da insanları Allah'a çağırmayı sürdürdü.\n\n"
            + "Hükümdarın yedi semiz ve yedi zayıf inek rüyasını yorumladı; gelecek bolluk ve kıtlık yıllarına hazırlanılmasını anlattı. Ardından ülkenin hazinelerinden sorumlu oldu.\n\n"
            + "Kıtlıkta erzak almaya gelen kardeşlerine kim olduğunu açıkladı ve onları kınamayıp bağışladı. Sonunda ailesine kavuştu."),
        new Kissa("Hz. Nuh ve gemi", "Hûd suresi 25-49", 11, 25,
            "Nuh, kavmini yıllarca yalnız Allah'a kulluk etmeye çağırdı. Pek azı ona inandı; çoğu alay etti.\n\n"
            + "Allah ona bir gemi yapmasını vahyetti. Yanından geçenler alay ederken o işine devam etti. Tufan başlayınca inananlar ve her türden birer çift gemiye bindi.\n\n"
            + "Nuh, oğluna da gemiye binmesi için seslendi. Oğlu bir dağa sığınacağını söyledi ve dalgalar arasında kaldı. Sular çekildiğinde gemi Cûdî'ye oturdu."),
        new Kissa("Ashâb-ı Kehf", "Kehf suresi 9-26", 18, 9,
            "İnançları yüzünden baskı gören birkaç genç bir mağaraya sığındı ve Rablerinden rahmet ve doğru yol dilediler.\n\n"
            + "Allah onları uzun yıllar uyuttu. Uyandıklarında bir gün veya günün bir kısmı kadar uyuduklarını sandılar. İçlerinden biri gümüş parayla yiyecek almaya şehre gitti ve durumları anlaşıldı.\n\n"
            + "Kıssa, Allah'ın kudretini ve vaadinin gerçek olduğunu hatırlatır. Sayıları konusunda tartışmak yerine, bilginin Allah'a ait olduğu vurgulanır."),
        new Kissa("Hz. Musa ve bilge kul", "Kehf suresi 60-82", 18, 60,
            "Musa, Allah'ın kendisine ilim verdiği bir kulla yolculuk etmek istedi. Bu kul, hadislerde Hızır adıyla anılır. Gördüklerine sabredip açıklanmadan soru sormaması şartıyla yola çıktılar.\n\n"
            + "Bilge kul bir gemiyi deldi, bir çocuğun canını aldı ve kendilerini ağırlamayan bir beldede yıkılmak üzere olan bir duvarı düzeltti. Musa her seferinde itiraz etti.\n\n"
            + "Sonunda hikmetleri açıklandı: Gemi, zorba bir kralın el koymasından korunmuştu; çocuk, mümin anne babasını azgınlığa sürükleyecekti; duvarın altında iki yetimin hazinesi vardı. Bilge kul bunları kendi isteğiyle yapmadığını söyledi."),
        new Kissa("Hz. Yunus", "Sâffât suresi 139-148", 37, 139,
            "Yunus, kavmine gönderilmiş bir peygamberdi. Onlardan ayrılıp dolu bir gemiye bindi. Çekilen kura ona çıktı ve denize atıldı; büyük bir balık onu yuttu.\n\n"
            + "Karanlıklar içinde Rabbine yöneldi, O'nu tesbih etti ve hatasını itiraf etti (Enbiyâ 87).\n\n"
            + "Allah onu kurtardı. Bitkin halde sahile bırakıldı ve üzerinde geniş yapraklı bir bitki bitirildi. Sonra yüz bin veya daha fazla kişiye gönderildi; onlar da inandılar.")
    };
}
