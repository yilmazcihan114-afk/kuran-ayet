package com.yilmazcihan.kuranayet;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import java.io.IOException;
import java.io.InputStream;

/** Duvar kağıdı görselleri ve üzerine ayet yazma. */
final class Gorsel {
    static final String[] DOSYALAR = {"iki_deniz", "daglar", "yildizli_gece", "medine", "mekke", "col", "desen", "ufuk"};
    static final String[] ADLAR = {"İki deniz", "Dağlar", "Yıldızlı gece", "Medine", "Kâbe", "Çöl kervanı", "İslami desen", "Deniz ufku"};

    static String ad(int no) {
        return no < DOSYALAR.length ? ADLAR[no] : Foto.LISTE[no - DOSYALAR.length][1];
    }

    static Bitmap yukle(Context c, int no, int ornekleme) throws IOException {
        BitmapFactory.Options o = new BitmapFactory.Options();
        o.inSampleSize = ornekleme;
        if (no >= DOSYALAR.length) {
            Bitmap b = BitmapFactory.decodeFile(Foto.indir(c, no - DOSYALAR.length, 3840).getPath(), o);
            if (b == null) throw new IOException("Fotoğraf okunamadı");
            return b;
        }
        try (InputStream in = c.getAssets().open("dk/" + DOSYALAR[no] + ".jpg")) {
            return BitmapFactory.decodeStream(in, null, o);
        }
    }

    /** Görseli ekran oranına göre ortadan kırpar; ayet verilirse üzerine yazar. */
    static Bitmap hazirla(Context c, int no, int en, int boy, int[] ayet) throws IOException {
        Bitmap kaynak = yukle(c, no, 1);
        Bitmap sonuc = Bitmap.createBitmap(en, boy, Bitmap.Config.ARGB_8888);
        Canvas tuval = new Canvas(sonuc);
        float olcek = Math.max(en / (float) kaynak.getWidth(), boy / (float) kaynak.getHeight());
        float w = kaynak.getWidth() * olcek, h = kaynak.getHeight() * olcek;
        tuval.drawBitmap(kaynak, null, new RectF((en - w) / 2, (boy - h) / 2, (en + w) / 2, (boy + h) / 2),
                new Paint(Paint.FILTER_BITMAP_FLAG));
        if (ayet != null) ayetYaz(c, tuval, en, boy, ayet);
        if (no >= DOSYALAR.length) {
            Paint p = new Paint(Paint.ANTI_ALIAS_FLAG);
            p.setColor(0xCCFFFFFF);
            p.setShadowLayer(4, 0, 0, 0xFF000000);
            p.setTextSize(en * 0.022f);
            p.setTextAlign(Paint.Align.CENTER);
            tuval.drawText(Foto.LISTE[no - DOSYALAR.length][2] + " · Wikimedia Commons", en / 2f, boy * 0.93f, p);
        }
        return sonuc;
    }

    private static StaticLayout yerlesim(CharSequence s, TextPaint p, int en) {
        return StaticLayout.Builder.obtain(s, 0, s.length(), p, en).setAlignment(Layout.Alignment.ALIGN_CENTER).build();
    }

    private static void ayetYaz(Context c, Canvas tuval, int en, int boy, int[] ayet) {
        String meal = Meal.ayet(c, ayet[0], ayet[1]);
        String kaynak = Kuran.ad(c, ayet) + (meal == null ? "" : "\nRowwad Tercüme Merkezi · QuranEnc.com · " + Meal.surum(c));
        int ic = (int) (en * 0.76f);
        float olcek = 1f;
        StaticLayout a, m, k;
        int toplam;
        do {
            TextPaint ap = new TextPaint(Paint.ANTI_ALIAS_FLAG);
            ap.setTypeface(Ui.kuranYazi(c));
            ap.setColor(0xFFFFFFFF);
            ap.setTextSize(en * 0.062f * olcek);
            TextPaint mp = new TextPaint(Paint.ANTI_ALIAS_FLAG);
            mp.setColor(0xFFF6F1E4);
            mp.setTextSize(en * 0.039f * olcek);
            TextPaint kp = new TextPaint(Paint.ANTI_ALIAS_FLAG);
            kp.setColor(0xFFF0D58C);
            kp.setTextSize(en * 0.025f);
            a = yerlesim(Kuran.arapca(c, ayet[0], ayet[1]), ap, ic);
            m = yerlesim(meal == null ? "" : meal, mp, ic);
            k = yerlesim(kaynak, kp, ic);
            toplam = a.getHeight() + m.getHeight() + k.getHeight() + (int) (en * 0.08f);
            olcek *= 0.9f;
        } while (toplam > boy * 0.45f && olcek > 0.3f);
        float ust = boy * 0.52f - toplam / 2f;
        Paint arka = new Paint(Paint.ANTI_ALIAS_FLAG);
        arka.setColor(0x99000000);
        tuval.drawRoundRect(en * 0.07f, ust - en * 0.05f, en * 0.93f, ust + toplam + en * 0.05f, en * 0.05f, en * 0.05f, arka);
        tuval.save();
        tuval.translate((en - ic) / 2f, ust);
        a.draw(tuval);
        tuval.translate(0, a.getHeight() + en * 0.04f);
        m.draw(tuval);
        tuval.translate(0, m.getHeight() + en * 0.04f);
        k.draw(tuval);
        tuval.restore();
    }
}
