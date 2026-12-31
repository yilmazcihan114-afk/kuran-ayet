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
        ic.addView(Ui.kalin(this, "Gerçek fotoğraflar", 17, t.yazi));
        ic.addView(Ui.yazi(this, "Wikimedia Commons · internetten indirilir", 12, t.soluk));
        LinearLayout satir = null;
        for (int i = 0; i < Foto.LISTE.length; i++) {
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
            g.setContentDescription(Foto.LISTE[i][1]);
            int sira = i;
            new Thread(() -> {
                try {
                    android.graphics.Bitmap bit = android.graphics.BitmapFactory.decodeFile(
                            Foto.indir(getApplicationContext(), sira, 500).getPath());
                    runOnUiThread(() -> g.setImageBitmap(bit));
                } catch (IOException e) {
                    android.util.Log.w("DuvarKagidi", "Küçük resim indirilemedi: " + Foto.LISTE[sira][0], e);
                }
            }).start();
            k.addView(g, new LinearLayout.LayoutParams(-1, Ui.dp(this, 200)));
            k.addView(Ui.kalin(this, Foto.LISTE[i][1], 13, t.yazi), Ui.boy(this, 6));
            k.addView(Ui.yazi(this, Foto.LISTE[i][2], 10, t.soluk));
            int no = Gorsel.DOSYALAR.length + i;
            Ui.dokunulur(k, () -> startActivity(new Intent(this, Onizleme.class).putExtra("no", no)));
            satir.addView(k, Ui.esit(this, 6));
        }
        if (Foto.LISTE.length % 2 == 1) satir.addView(new android.view.View(this), Ui.esit(this, 6));
        ic.addView(Ui.kalin(this, "Çizimler", 17, t.yazi), Ui.boy(this, 20));
        satir = null;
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
