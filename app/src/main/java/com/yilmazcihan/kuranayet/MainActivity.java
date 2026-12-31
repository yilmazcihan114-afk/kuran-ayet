package com.yilmazcihan.kuranayet;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

/** Ana sayfa: anın ayeti ve bölümler. Her dönüşte yeni ayet gösterilir. */
public class MainActivity extends Activity {
    private static boolean indiriliyor;
    private static volatile String durum;
    private int[] ayet;
    private TextView durumYazisi, mealYazisi, kaynakYazisi;

    @Override
    protected void onResume() {
        super.onResume();
        ayet = Kuran.yeniAyet(this);
        ciz();
        mealiGuncelle();
        Bildirim.kur(this);
    }

    private void ciz() {
        Tema t = Tema.al(this);
        LinearLayout ic = Ui.kaydirilan(Ui.ekran(this, null));
        getWindow().setStatusBarColor(t.zemin);
        getWindow().getDecorView().setSystemUiVisibility(t.no == 1 ? 0
                : android.view.View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR | android.view.View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR);

        ic.addView(Ui.yazi(this, "Selamün aleyküm", 14, t.soluk), Ui.boy(this, 8));
        ic.addView(Ui.kalin(this, "Ayet Vakti", 28, t.yazi));

        LinearLayout buyuk = Ui.kutu(this, t.ana);
        buyuk.setBackground(Ui.zemin(this, t.ana, t.ana2, 28));
        TextView ust = Ui.kalin(this, "✦  ANIN AYETİ  ✦", 13, 0xFFF0D58C);
        ust.setGravity(Gravity.CENTER);
        ust.setLetterSpacing(0.12f);
        buyuk.addView(ust);
        buyuk.addView(Ui.arapca(this, Kuran.arapca(this, ayet[0], ayet[1]), 28, 0xFFFFFFFF), Ui.boy(this, 8));
        mealYazisi = Ui.yazi(this, "", 16, 0xFFF4F1E8);
        mealYazisi.setGravity(Gravity.CENTER);
        buyuk.addView(mealYazisi, Ui.boy(this, 10));
        kaynakYazisi = Ui.yazi(this, "", 11, 0xCCFFFFFF);
        kaynakYazisi.setGravity(Gravity.CENTER);
        buyuk.addView(kaynakYazisi, Ui.boy(this, 10));
        LinearLayout dugmeler = new LinearLayout(this);
        dugmeler.addView(Ui.dugme(this, "Surede oku", 0x2EFFFFFF, 0xFFFFFFFF, () ->
                startActivity(new Intent(this, SureActivity.class).putExtra("sure", ayet[0]).putExtra("ayet", ayet[1]))), Ui.esit(this, 4));
        dugmeler.addView(Ui.dugme(this, "Paylaş", 0x2EFFFFFF, 0xFFFFFFFF, () -> Ui.paylas(this, ayet)), Ui.esit(this, 4));
        buyuk.addView(dugmeler, Ui.boy(this, 14));
        ic.addView(buyuk, Ui.boy(this, 16));

        durumYazisi = Ui.yazi(this, "", 13, t.vurgu);
        durumYazisi.setOnClickListener(v -> mealiGuncelle());
        ic.addView(durumYazisi, Ui.boy(this, 8));
        ayetiYaz();

        Object[][] bolumler = {
            {R.drawable.ic_kitap, "Kur'an-ı Kerim", "Arapça ve meal", SureListesi.class},
            {R.drawable.ic_kissa, "Kıssalar", "Peygamber kıssaları", KissaListesi.class},
            {R.drawable.ic_vakit, "Namaz Vakitleri", "81 il", Vakitler.class},
            {R.drawable.ic_kible, "Kıble Yönü", "Pusula", Kible.class},
            {R.drawable.ic_ay, "İmsakiye", "Ramazan 2027", Imsakiye.class},
            {R.drawable.ic_gun, "Önemli Günler", "Hazır mesajlar", OnemliGunler.class},
            {R.drawable.ic_bilgi, "Dinî Bilgiler", "Farzlar ve ibadetler", DiniBilgiler.class},
            {R.drawable.ic_resim, "Duvar Kağıtları", "Fotoğraf ve çizim", DuvarKagidi.class},
            {R.drawable.ic_ayar, "Ayarlar", "Bildirim, renk, widget", Ayarlar.class}
        };
        LinearLayout satir = null;
        for (int i = 0; i < bolumler.length; i++) {
            if (i % 2 == 0) {
                satir = new LinearLayout(this);
                ic.addView(satir, Ui.boy(this, i == 0 ? 4 : 12));
            }
            Object[] x = bolumler[i];
            satir.addView(karo(t, (Integer) x[0], (String) x[1], (String) x[2], (Class<?>) x[3]), Ui.esit(this, 6));
        }
        if (bolumler.length % 2 == 1) satir.addView(new android.view.View(this), Ui.esit(this, 6));
    }

    private LinearLayout karo(Tema t, int simge, String ad, String alt, Class<?> hedef) {
        LinearLayout k = Ui.kutu(this, t.kart);
        ImageView i = new ImageView(this);
        i.setImageResource(simge);
        i.setColorFilter(t.vurgu);
        k.addView(i, new LinearLayout.LayoutParams(Ui.dp(this, 36), Ui.dp(this, 36)));
        k.addView(Ui.kalin(this, ad, 16, t.yazi), Ui.boy(this, 14));
        k.addView(Ui.yazi(this, alt, 12, t.soluk), Ui.boy(this, 2));
        Ui.dokunulur(k, () -> startActivity(new Intent(this, hedef)));
        return k;
    }

    private void ayetiYaz() {
        String meal = Meal.ayet(this, ayet[0], ayet[1]);
        mealYazisi.setText(meal == null ? "" : meal);
        kaynakYazisi.setText(Kuran.ad(this, ayet) + (meal == null ? "" : "\n" + Meal.kaynak(this)));
        durumYazisi.setText(durum == null ? "" : durum);
    }

    /** İlk açılışta meali indirir, sonraki açılışlarda yeni sürüm var mı bakar. */
    private void mealiGuncelle() {
        if (indiriliyor) { beklet(); return; }
        indiriliyor = true;
        new Thread(() -> {
            String hata = null;
            try {
                Meal.guncelle(getApplicationContext(), no -> {
                    durum = "Meal indiriliyor: " + no + " / 114";
                    runOnUiThread(this::ayetiYaz);
                });
            } catch (Exception e) {
                hata = e.getMessage();
            }
            durum = hata != null && Meal.surum(getApplicationContext()) == null
                    ? "Meal indirilemedi (" + hata + "). Tekrar denemek için dokunun." : null;
            indiriliyor = false;
            AyetWidget.yenile(getApplicationContext());
            runOnUiThread(this::ayetiYaz);
        }).start();
    }

    /** İndirme başka bir ekran örneğinde sürüyorsa bitene kadar yazıyı tazeler. */
    private void beklet() {
        durumYazisi.postDelayed(() -> {
            ayetiYaz();
            if (indiriliyor) beklet();
        }, 1000);
    }
}
