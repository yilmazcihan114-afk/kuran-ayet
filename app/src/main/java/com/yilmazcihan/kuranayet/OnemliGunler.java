package com.yilmazcihan.kuranayet;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.LinearLayout;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class OnemliGunler extends Activity {
    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        Tema t = Tema.al(this);
        LinearLayout ic = Ui.kaydirilan(Ui.ekran(this, "Önemli Günler"));
        SimpleDateFormat oku = new SimpleDateFormat("yyyy-MM-dd", Locale.ROOT);
        SimpleDateFormat yaz = new SimpleDateFormat("d MMMM yyyy, EEEE", new Locale("tr", "TR"));
        long bugun;
        try { bugun = oku.parse(oku.format(new Date())).getTime(); } catch (Exception e) { throw new IllegalStateException(e); }
        for (int i = 0; i < Gunler.GUNLER.length; i++) {
            String[] g = Gunler.GUNLER[i];
            String alt = "Her hafta paylaşabileceğiniz mesajlar";
            if (!g[1].isEmpty()) {
                try {
                    Date d = oku.parse(g[1]);
                    long kalan = Math.round((d.getTime() - bugun) / 86400000.0);
                    if (kalan < -3) continue;
                    alt = yaz.format(d) + (kalan > 0 ? "  ·  " + kalan + " gün kaldı" : kalan == 0 ? "  ·  Bugün" : "");
                } catch (Exception e) { throw new IllegalStateException(e); }
            }
            LinearLayout k = Ui.kutu(this, t.kart);
            k.addView(Ui.kalin(this, g[0], 17, t.yazi));
            k.addView(Ui.yazi(this, alt, 13, t.vurgu), Ui.boy(this, 4));
            int no = i;
            Ui.dokunulur(k, () -> startActivity(new Intent(this, Mesajlar.class).putExtra("no", no)));
            ic.addView(k, Ui.boy(this, 10));
        }
        ic.addView(Ui.yazi(this, "Tarihler 2027 Diyanet takvimine ilişkin haberlerden alınmıştır. Kandiller, belirtilen günün akşamıdır.", 12, t.soluk), Ui.boy(this, 12));
    }
}
