package com.yilmazcihan.kuranayet;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;

public class Vakitler extends Activity {
    static final String[] ADLAR = {"İmsak", "Güneş", "Öğle", "İkindi", "Akşam", "Yatsı"};
    private final Handler saat = new Handler(Looper.getMainLooper());
    private final Runnable yenile = () -> ciz();

    @Override protected void onResume() { super.onResume(); ciz(); }
    @Override protected void onPause() { super.onPause(); saat.removeCallbacks(yenile); }

    private void ciz() {
        saat.removeCallbacks(yenile);
        Tema t = Tema.al(this);
        LinearLayout ic = Ui.kaydirilan(Ui.ekran(this, "Namaz Vakitleri"));
        Calendar c = Calendar.getInstance(TimeZone.getTimeZone("Europe/Istanbul"));
        int[] v = bugun(c);
        int simdi = c.get(Calendar.HOUR_OF_DAY) * 60 + c.get(Calendar.MINUTE);
        int sira = -1;
        for (int i = 0; i < 6; i++) if (v[i] > simdi) { sira = i; break; }
        int kalan;
        if (sira >= 0) kalan = v[sira] - simdi;
        else {
            Calendar yarin = (Calendar) c.clone();
            yarin.add(Calendar.DAY_OF_MONTH, 1);
            kalan = 1440 - simdi + bugun(yarin)[0];
        }
        ic.addView(Ui.dugme(this, "📍 " + Il.ad(this) + "  (değiştir)", t.kart, t.yazi, () -> Il.sec(this, this::ciz)), Ui.boy(this, 4));
        LinearLayout ust = Ui.kutu(this, t.ana);
        ust.setBackground(Ui.zemin(this, t.ana, t.ana2, 28));
        ust.setGravity(Gravity.CENTER_HORIZONTAL);
        SimpleDateFormat f = new SimpleDateFormat("d MMMM yyyy, EEEE", new Locale("tr", "TR"));
        f.setTimeZone(c.getTimeZone());
        ust.addView(Ui.yazi(this, f.format(c.getTime()), 13, 0xCCFFFFFF));
        ust.addView(Ui.kalin(this, ADLAR[sira < 0 ? 0 : sira] + " vaktine", 16, 0xFFF0D58C));
        ust.addView(Ui.kalin(this, (kalan / 60 > 0 ? kalan / 60 + " sa " : "") + kalan % 60 + " dk", 36, 0xFFFFFFFF));
        ic.addView(ust, Ui.boy(this, 12));
        for (int i = 0; i < 6; i++) {
            LinearLayout s = Ui.kutu(this, i == sira ? t.ana2 : t.kart);
            s.setOrientation(LinearLayout.HORIZONTAL);
            int renk = i == sira ? 0xFFFFFFFF : t.yazi;
            s.addView(Ui.kalin(this, ADLAR[i], 17, renk), new LinearLayout.LayoutParams(0, -2, 1));
            s.addView(Ui.kalin(this, Hesap.saat(v[i]), 17, renk));
            ic.addView(s, Ui.boy(this, 8));
        }
        ic.addView(Ui.dugme(this, "Vakitlerde ayet bildirimi ayarla", t.ana, 0xFFFFFFFF,
                () -> startActivity(new android.content.Intent(this, Ayarlar.class))), Ui.boy(this, 14));
        TextView not = Ui.yazi(this, "Vakitler il merkezi için telefonda hesaplanır; Diyanet takvimiyle birkaç dakika fark olabilir. İbadet için resmî takvimi esas alın.", 12, t.soluk);
        ic.addView(not, Ui.boy(this, 12));
        saat.postDelayed(yenile, 30000);
    }

    private int[] bugun(Calendar c) {
        return Hesap.vakitler(c.get(Calendar.YEAR), c.get(Calendar.MONTH) + 1, c.get(Calendar.DAY_OF_MONTH),
                Il.enlem(this), Il.boylam(this), 3);
    }
}
