package com.yilmazcihan.kuranayet;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

public class DiniBilgiler extends Activity {
    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        Tema t = Tema.al(this);
        LinearLayout ic = Ui.kaydirilan(Ui.ekran(this, "Temel Dinî Bilgiler"));
        for (String[] k : Bilgiler.KONULAR) {
            LinearLayout kutu = Ui.kutu(this, t.kart);
            TextView metin = Ui.yazi(this, k[1], 15, t.yazi);
            metin.setVisibility(View.GONE);
            kutu.addView(Ui.kalin(this, k[0], 16, t.vurgu));
            kutu.addView(metin, Ui.boy(this, 10));
            Ui.dokunulur(kutu, () -> metin.setVisibility(metin.getVisibility() == View.GONE ? View.VISIBLE : View.GONE));
            ic.addView(kutu, Ui.boy(this, 10));
        }
        ic.addView(Ui.yazi(this, "Hanefî mezhebine göre kısa özetlerdir. Ayrıntı ve özel durumlar için bir din görevlisine veya Diyanet İlmihali'ne başvurun.", 12, t.soluk), Ui.boy(this, 12));
    }
}
