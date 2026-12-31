package com.yilmazcihan.kuranayet;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.LinearLayout;

public class KissaListesi extends Activity {
    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        Tema t = Tema.al(this);
        LinearLayout ic = Ui.kaydirilan(Ui.ekran(this, "Kıssalar"));
        for (int i = 0; i < Kissa.HEPSI.length; i++) {
            Kissa k = Kissa.HEPSI[i];
            LinearLayout kart = Ui.kutu(this, t.ana);
            kart.setBackground(Ui.zemin(this, t.ana, t.ana2, 22));
            kart.addView(Ui.kalin(this, k.ad, 19, 0xFFFFFFFF));
            kart.addView(Ui.yazi(this, k.yer, 13, 0xFFF0D58C), Ui.boy(this, 4));
            int no = i;
            Ui.dokunulur(kart, () -> startActivity(new Intent(this, KissaActivity.class).putExtra("no", no)));
            ic.addView(kart, Ui.boy(this, 12));
        }
    }
}
