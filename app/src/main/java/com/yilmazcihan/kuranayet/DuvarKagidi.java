package com.yilmazcihan.kuranayet;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.LinearLayout;
import java.io.IOException;

public class DuvarKagidi extends Activity {
    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        Tema t = Tema.al(this);
        LinearLayout ic = Ui.kaydirilan(Ui.ekran(this, "Duvar Kağıtları"));
        LinearLayout satir = null;
        for (int i = 0; i < Gorsel.DOSYALAR.length; i++) {
            if (i % 2 == 0) {
                satir = new LinearLayout(this);
                ic.addView(satir, Ui.boy(this, 12));
            }
            LinearLayout k = new LinearLayout(this);
            k.setOrientation(LinearLayout.VERTICAL);
            ImageView g = new ImageView(this);
            g.setScaleType(ImageView.ScaleType.CENTER_CROP);
            g.setBackground(Ui.zemin(this, t.kart, t.kart, 20));
            g.setClipToOutline(true);
            g.setContentDescription(Gorsel.ADLAR[i]);
            try {
                g.setImageBitmap(Gorsel.yukle(this, i, 4));
            } catch (IOException e) {
                throw new IllegalStateException(e);
            }
            k.addView(g, new LinearLayout.LayoutParams(-1, Ui.dp(this, 270)));
            k.addView(Ui.kalin(this, Gorsel.ADLAR[i], 13, t.yazi), Ui.boy(this, 6));
            int no = i;
            Ui.dokunulur(k, () -> startActivity(new Intent(this, Onizleme.class).putExtra("no", no)));
            satir.addView(k, Ui.esit(this, 6));
        }
    }
}
