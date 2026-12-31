package com.yilmazcihan.kuranayet;

import android.app.Activity;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.Locale;

/** 2027 Ramazan imsakiyesi (8 Şubat - 8 Mart 2027). */
public class Imsakiye extends Activity {
    @Override protected void onCreate(Bundle b) { super.onCreate(b); ciz(); }

    private void ciz() {
        Tema t = Tema.al(this);
        LinearLayout ic = Ui.kaydirilan(Ui.ekran(this, "Ramazan İmsakiyesi 2027"));
        ic.addView(Ui.dugme(this, "📍 " + Il.ad(this) + "  (değiştir)", t.kart, t.yazi, () -> Il.sec(this, this::ciz)), Ui.boy(this, 4));
        ic.addView(satir(t.ana, 0xFFFFFFFF, "Gün", "İmsak", "Güneş", "Öğle", "İkindi", "İftar", "Yatsı"), Ui.boy(this, 10));
        Calendar c = new GregorianCalendar(2027, Calendar.FEBRUARY, 8);
        Calendar simdi = Calendar.getInstance();
        SimpleDateFormat f = new SimpleDateFormat("d MMM", new Locale("tr", "TR"));
        for (int g = 1; g <= 29; g++) {
            int[] v = Hesap.vakitler(c.get(Calendar.YEAR), c.get(Calendar.MONTH) + 1, c.get(Calendar.DAY_OF_MONTH),
                    Il.enlem(this), Il.boylam(this), 3);
            boolean bugun = simdi.get(Calendar.YEAR) == 2027 && simdi.get(Calendar.DAY_OF_YEAR) == c.get(Calendar.DAY_OF_YEAR);
            ic.addView(satir(bugun ? t.ana2 : t.kart, bugun ? 0xFFFFFFFF : t.yazi, g + "\n" + f.format(c.getTime()),
                    Hesap.saat(v[0]), Hesap.saat(v[1]), Hesap.saat(v[2]), Hesap.saat(v[3]), Hesap.saat(v[4]), Hesap.saat(v[5])), Ui.boy(this, 4));
            c.add(Calendar.DAY_OF_MONTH, 1);
        }
        ic.addView(Ui.yazi(this, "İl merkezine göre hesaplanmıştır; Diyanet imsakiyesiyle birkaç dakika fark olabilir. Oruç için resmî imsakiyeyi esas alın.", 12, t.soluk), Ui.boy(this, 12));
    }

    private LinearLayout satir(int zemin, int renk, String... hucre) {
        LinearLayout s = new LinearLayout(this);
        s.setBackground(Ui.zemin(this, zemin, zemin, 10));
        s.setPadding(Ui.dp(this, 4), Ui.dp(this, 8), Ui.dp(this, 4), Ui.dp(this, 8));
        for (String h : hucre) {
            TextView y = Ui.yazi(this, h, 11, renk);
            y.setGravity(android.view.Gravity.CENTER);
            s.addView(y, new LinearLayout.LayoutParams(0, -2, 1));
        }
        return s;
    }
}
