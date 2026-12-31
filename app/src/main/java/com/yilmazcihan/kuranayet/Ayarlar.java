package com.yilmazcihan.kuranayet;

import android.app.Activity;
import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Toast;

public class Ayarlar extends Activity {
    private int kaydirma;
    private ScrollView kaydirici;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        ciz();
    }

    private void ciz() {
        if (kaydirici != null) kaydirma = kaydirici.getScrollY();
        Tema t = Tema.al(this);
        LinearLayout ic = Ui.kaydirilan(Ui.ekran(this, "Ayarlar"));
        kaydirici = (ScrollView) ic.getParent();

        LinearLayout gorunum = bolum(t, ic, "Görünüm");
        secim(t, gorunum, "Renk teması", "tema", Tema.ADLAR, new int[]{0, 1, 2, 3}, 0);
        secim(t, gorunum, "Arapça yazı boyutu", "yazi", new String[]{"Küçük", "Orta", "Büyük"}, new int[]{24, 28, 36}, 28);

        LinearLayout widget = bolum(t, ic, "Widget");
        secim(t, widget, "Widget rengi", "wTema", new String[]{"Açık", "Koyu", "Tema"}, new int[]{0, 1, 2}, 0);
        secim(t, widget, "Arapça metin", "wArapca", new String[]{"Göster", "Gizle"}, new int[]{1, 0}, 1);
        secim(t, widget, "Ayet ne sıklıkla değişsin?", "wSaat", new String[]{"Saatte", "3 saatte", "Günde"}, new int[]{1, 3, 24}, 1);
        widget.addView(Ui.dugme(this, "Ana ekrana widget ekle", t.ana, 0xFFFFFFFF, () -> {
            AppWidgetManager y = AppWidgetManager.getInstance(this);
            if (!y.isRequestPinAppWidgetSupported()
                    || !y.requestPinAppWidget(new ComponentName(this, AyetWidget.class), null, null))
                Toast.makeText(this, "Ana ekrana basılı tutup Widget'lar bölümünden ekleyin", Toast.LENGTH_LONG).show();
        }), Ui.boy(this, 18));

        ScrollView s = kaydirici;
        s.post(() -> s.scrollTo(0, kaydirma));
    }

    private LinearLayout bolum(Tema t, LinearLayout ic, String ad) {
        ic.addView(Ui.kalin(this, ad, 14, t.vurgu), Ui.boy(this, 16));
        LinearLayout k = Ui.kutu(this, t.kart);
        ic.addView(k, Ui.boy(this, 8));
        return k;
    }

    private void secim(Tema t, LinearLayout kutu, String ad, String anahtar, String[] adlar, int[] degerler, int varsayilan) {
        kutu.addView(Ui.yazi(this, ad, 14, t.yazi), Ui.boy(this, 10));
        LinearLayout sira = new LinearLayout(this);
        int simdi = Tema.ayar(this).getInt(anahtar, varsayilan);
        for (int i = 0; i < adlar.length; i++) {
            boolean secili = degerler[i] == simdi;
            int deger = degerler[i];
            sira.addView(Ui.dugme(this, adlar[i], secili ? t.ana2 : t.zemin, secili ? 0xFFFFFFFF : t.yazi, () -> {
                Tema.ayar(this).edit().putInt(anahtar, deger).apply();
                AyetWidget.yenile(this);
                ciz();
            }), Ui.esit(this, 3));
        }
        kutu.addView(sira, Ui.boy(this, 8));
    }
}
