package com.yilmazcihan.kuranayet;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Intent;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.Toast;

public class Mesajlar extends Activity {
    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        Tema t = Tema.al(this);
        String[] g = Gunler.GUNLER[getIntent().getIntExtra("no", 0)];
        LinearLayout ic = Ui.kaydirilan(Ui.ekran(this, g[0]));
        for (String m : Gunler.mesajlar(g[2])) {
            LinearLayout k = Ui.kutu(this, t.kart);
            k.addView(Ui.yazi(this, m, 17, t.yazi));
            LinearLayout d = new LinearLayout(this);
            d.addView(Ui.dugme(this, "Kopyala", t.zemin, t.yazi, () -> {
                ((ClipboardManager) getSystemService(CLIPBOARD_SERVICE)).setPrimaryClip(ClipData.newPlainText("mesaj", m));
                Toast.makeText(this, "Kopyalandı", Toast.LENGTH_SHORT).show();
            }), Ui.esit(this, 4));
            d.addView(Ui.dugme(this, "Paylaş", t.ana, 0xFFFFFFFF, () -> startActivity(Intent.createChooser(
                    new Intent(Intent.ACTION_SEND).setType("text/plain").putExtra(Intent.EXTRA_TEXT, m), "Mesajı paylaş"))), Ui.esit(this, 4));
            k.addView(d, Ui.boy(this, 12));
            ic.addView(k, Ui.boy(this, 12));
        }
    }
}
