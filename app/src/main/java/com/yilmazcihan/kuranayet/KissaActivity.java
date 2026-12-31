package com.yilmazcihan.kuranayet;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.LinearLayout;

public class KissaActivity extends Activity {
    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        Tema t = Tema.al(this);
        Kissa k = Kissa.HEPSI[getIntent().getIntExtra("no", 0)];
        LinearLayout ic = Ui.kaydirilan(Ui.ekran(this, k.ad));
        LinearLayout kart = Ui.kutu(this, t.kart);
        kart.addView(Ui.kalin(this, k.yer, 13, t.vurgu));
        kart.addView(Ui.yazi(this, k.metin, 17, t.yazi), Ui.boy(this, 12));
        ic.addView(kart);
        ic.addView(Ui.yazi(this, "Bu metin bir özettir; asıl anlatım için ayetleri okuyun.", 12, t.soluk), Ui.boy(this, 12));
        ic.addView(Ui.dugme(this, "Ayetleri oku", t.ana, 0xFFFFFFFF, () -> startActivity(
                new Intent(this, SureActivity.class).putExtra("sure", k.sure).putExtra("ayet", k.ayet))), Ui.boy(this, 16));
    }
}
