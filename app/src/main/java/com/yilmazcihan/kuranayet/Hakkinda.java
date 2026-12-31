package com.yilmazcihan.kuranayet;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.LinearLayout;

public class Hakkinda extends Activity {
    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        Tema t = Tema.al(this);
        LinearLayout ic = Ui.kaydirilan(Ui.ekran(this, "Hakkında"));
        String[][] bolumler = {
            {"Meal", "Rowwad Tercüme Merkezi, QuranEnc.com. Metin değiştirilmeden gösterilir."},
            {"Arapça metin ve yazı tipi", "quran-json (Risan Bagja Pradana, CC BY 4.0). Amiri Quran yazı tipi (SIL OFL 1.1)."},
            {"Fotoğraflar", "Wikimedia Commons. Yazar ve lisans her fotoğrafın altında yazılıdır."},
            {"Gizlilik", "Uygulama hesap istemez, reklam ve takip içermez, kişisel veri toplamaz. Ayarlar yalnızca telefonunuzda saklanır. Meal QuranEnc.com'dan, fotoğraflar Wikimedia Commons'tan indirilir; bu siteler her internet bağlantısında olduğu gibi IP adresinizi görür."}
        };
        for (String[] x : bolumler) {
            LinearLayout k = Ui.kutu(this, t.kart);
            k.addView(Ui.kalin(this, x[0], 15, t.vurgu));
            k.addView(Ui.yazi(this, x[1], 14, t.yazi), Ui.boy(this, 6));
            ic.addView(k, Ui.boy(this, 10));
        }
        ic.addView(Ui.dugme(this, "Gizlilik politikasını aç", t.ana, 0xFFFFFFFF, () -> startActivity(new Intent(Intent.ACTION_VIEW,
                Uri.parse("https://github.com/yilmazcihan114-afk/kuran-ayet/blob/main/docs/gizlilik.md")))), Ui.boy(this, 16));
    }
}
