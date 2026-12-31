package com.yilmazcihan.kuranayet;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.LinearLayout;
import android.widget.ListView;
import org.json.JSONObject;

public class SureActivity extends Activity {
    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        Tema t = Tema.al(this);
        int no = getIntent().getIntExtra("sure", 1);
        JSONObject sure = Kuran.sure(this, no);
        int sayi = sure.optJSONArray("verses").length();
        float boyut = Tema.ayar(this).getInt("yazi", 28);
        LinearLayout kok = Ui.ekran(this, sure.optString("transliteration") + " Suresi");
        kok.addView(Ui.yazi(this, Meal.surum(this) == null
                ? "Meal henüz indirilmedi. Ana sayfadan indirebilirsiniz."
                : Meal.kaynak(this) + "  ·  Paylaşmak için ayete dokunun", 11, t.soluk), kenarli());
        ListView liste = new ListView(this);
        liste.setDivider(null);
        liste.setAdapter(new BaseAdapter() {
            public int getCount() { return sayi; }
            public Object getItem(int i) { return i; }
            public long getItemId(int i) { return i; }
            public View getView(int i, View eski, ViewGroup ust) {
                LinearLayout dis = new LinearLayout(SureActivity.this);
                dis.setPadding(Ui.dp(SureActivity.this, 14), Ui.dp(SureActivity.this, 6),
                        Ui.dp(SureActivity.this, 14), Ui.dp(SureActivity.this, 6));
                LinearLayout k = Ui.kutu(SureActivity.this, t.kart);
                k.addView(Ui.kalin(SureActivity.this, no + ":" + (i + 1), 12, t.vurgu));
                k.addView(Ui.arapca(SureActivity.this, Kuran.arapca(SureActivity.this, no, i + 1), boyut, t.yazi), Ui.boy(SureActivity.this, 4));
                String meal = Meal.ayet(SureActivity.this, no, i + 1);
                if (meal != null) k.addView(Ui.yazi(SureActivity.this, meal, 16, t.yazi), Ui.boy(SureActivity.this, 10));
                Ui.dokunulur(k, () -> Ui.paylas(SureActivity.this, new int[]{no, i + 1}));
                dis.addView(k, new LinearLayout.LayoutParams(-1, -2));
                return dis;
            }
        });
        liste.setSelection(getIntent().getIntExtra("ayet", 1) - 1);
        kok.addView(liste, new LinearLayout.LayoutParams(-1, 0, 1));
    }

    private LinearLayout.LayoutParams kenarli() {
        LinearLayout.LayoutParams p = Ui.boy(this, 10);
        p.leftMargin = p.rightMargin = Ui.dp(this, 20);
        return p;
    }
}
