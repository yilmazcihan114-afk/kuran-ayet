package com.yilmazcihan.kuranayet;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.WallpaperManager;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

/** Seçilen görseli önizler ve duvar kağıdı yapar. */
public class Onizleme extends Activity {
    private int no, en, boy, sonIstek;
    private boolean ayetli = true;
    private int[] ayet;
    private ImageView resim;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        Tema t = Tema.al(this);
        no = getIntent().getIntExtra("no", 0);
        ayet = Kuran.yeniAyet(this);
        DisplayMetrics m = new DisplayMetrics();
        getWindowManager().getDefaultDisplay().getRealMetrics(m);
        en = Math.min(m.widthPixels, m.heightPixels);
        boy = Math.max(m.widthPixels, m.heightPixels);
        LinearLayout kok = Ui.ekran(this, Gorsel.ad(no));
        resim = new ImageView(this);
        resim.setContentDescription("Duvar kağıdı önizlemesi");
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(-1, 0, 1);
        p.topMargin = Ui.dp(this, 10);
        kok.addView(resim, p);
        LinearLayout alt = new LinearLayout(this);
        alt.setPadding(Ui.dp(this, 8), Ui.dp(this, 10), Ui.dp(this, 8), Ui.dp(this, 10));
        TextView ac = Ui.dugme(this, "Ayeti gizle", t.kart, t.yazi, () -> { });
        ac.setOnClickListener(v -> {
            ayetli = !ayetli;
            ac.setText(ayetli ? "Ayeti gizle" : "Ayet ekle");
            ciz();
        });
        alt.addView(ac, Ui.esit(this, 4));
        alt.addView(Ui.dugme(this, "Başka ayet", t.kart, t.yazi, () -> {
            ayet = Kuran.yeniAyet(this);
            ayetli = true;
            ac.setText("Ayeti gizle");
            ciz();
        }), Ui.esit(this, 4));
        alt.addView(Ui.dugme(this, "Uygula", t.ana, 0xFFFFFFFF, this::sor), Ui.esit(this, 4));
        kok.addView(alt);
        ciz();
    }

    private void ciz() {
        int istek = ++sonIstek;
        int[] secilen = ayetli ? ayet : null;
        if (no >= Gorsel.DOSYALAR.length) Toast.makeText(this, "Fotoğraf yükleniyor…", Toast.LENGTH_SHORT).show();
        new Thread(() -> {
            try {
                Bitmap bit = Gorsel.hazirla(getApplicationContext(), no, en / 2, boy / 2, secilen);
                runOnUiThread(() -> { if (istek == sonIstek) resim.setImageBitmap(bit); });
            } catch (Exception e) {
                runOnUiThread(() -> Toast.makeText(this, "Görsel açılamadı. İnternet bağlantınızı kontrol edin.", Toast.LENGTH_LONG).show());
            }
        }).start();
    }

    private void sor() {
        String[] secenek = {"Ana ekran", "Kilit ekranı", "İkisi de"};
        new AlertDialog.Builder(this).setTitle("Nereye uygulansın?")
                .setItems(secenek, (d, i) -> uygula(i == 0 ? WallpaperManager.FLAG_SYSTEM
                        : i == 1 ? WallpaperManager.FLAG_LOCK
                        : WallpaperManager.FLAG_SYSTEM | WallpaperManager.FLAG_LOCK))
                .show();
    }

    private void uygula(int hedef) {
        int[] secilen = ayetli ? ayet : null;
        new Thread(() -> {
            String sonuc = "Duvar kağıdı ayarlandı";
            try {
                Bitmap bit = Gorsel.hazirla(getApplicationContext(), no, en, boy, secilen);
                WallpaperManager.getInstance(getApplicationContext()).setBitmap(bit, null, true, hedef);
            } catch (Exception e) {
                sonuc = "Ayarlanamadı: " + e.getMessage();
            }
            String mesaj = sonuc;
            runOnUiThread(() -> Toast.makeText(this, mesaj, Toast.LENGTH_LONG).show());
        }).start();
    }
}
