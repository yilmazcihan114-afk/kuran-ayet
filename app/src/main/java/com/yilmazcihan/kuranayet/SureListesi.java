package com.yilmazcihan.kuranayet;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.Gravity;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.json.JSONObject;
import java.util.Locale;

public class SureListesi extends Activity {
    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        Tema t = Tema.al(this);
        LinearLayout kok = Ui.ekran(this, "Kur'an-ı Kerim");
        EditText ara = new EditText(this);
        ara.setHint("Sure ara");
        ara.setSingleLine();
        ara.setTextColor(t.yazi);
        ara.setHintTextColor(t.soluk);
        ara.setBackground(Ui.zemin(this, t.kart, t.kart, 22));
        ara.setPadding(Ui.dp(this, 20), Ui.dp(this, 12), Ui.dp(this, 20), Ui.dp(this, 12));
        LinearLayout.LayoutParams p = Ui.boy(this, 12);
        p.leftMargin = p.rightMargin = Ui.dp(this, 16);
        kok.addView(ara, p);
        LinearLayout ic = Ui.kaydirilan(kok);
        doldur(t, ic, "");
        ara.addTextChangedListener(new TextWatcher() {
            public void beforeTextChanged(CharSequence s, int a, int c, int d) { }
            public void onTextChanged(CharSequence s, int a, int c, int d) { doldur(t, ic, s.toString()); }
            public void afterTextChanged(Editable s) { }
        });
    }

    private static String sade(String s) {
        return s.toLowerCase(new Locale("tr")).replace('â', 'a').replace('î', 'i').replace('û', 'u').replace("'", "");
    }

    private void doldur(Tema t, LinearLayout ic, String aranan) {
        ic.removeAllViews();
        for (int i = 1; i <= 114; i++) {
            JSONObject s = Kuran.sure(this, i);
            String ad = s.optString("transliteration");
            if (!sade(ad).contains(sade(aranan.trim())) && !String.valueOf(i).equals(aranan.trim())) continue;
            LinearLayout satir = Ui.kutu(this, t.kart);
            satir.setOrientation(LinearLayout.HORIZONTAL);
            satir.setGravity(Gravity.CENTER_VERTICAL);
            TextView no = Ui.kalin(this, String.valueOf(i), 14, 0xFFFFFFFF);
            no.setGravity(Gravity.CENTER);
            no.setBackground(Ui.zemin(this, t.ana, t.ana2, 14));
            satir.addView(no, new LinearLayout.LayoutParams(Ui.dp(this, 40), Ui.dp(this, 40)));
            LinearLayout orta = new LinearLayout(this);
            orta.setOrientation(LinearLayout.VERTICAL);
            orta.setPadding(Ui.dp(this, 14), 0, 0, 0);
            orta.addView(Ui.kalin(this, ad, 16, t.yazi));
            orta.addView(Ui.yazi(this, s.optInt("total_verses") + " ayet", 12, t.soluk));
            satir.addView(orta, new LinearLayout.LayoutParams(0, -2, 1));
            satir.addView(Ui.arapca(this, s.optString("name"), 20, t.vurgu));
            int no2 = i;
            Ui.dokunulur(satir, () -> startActivity(new Intent(this, SureActivity.class).putExtra("sure", no2)));
            ic.addView(satir, Ui.boy(this, 8));
        }
    }
}
