package com.yilmazcihan.kuranayet;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TextView;
import org.json.JSONArray;
import org.json.JSONObject;
import java.util.ArrayList;
import java.util.List;

public class SureActivity extends Activity {
    @Override
    protected void onCreate(Bundle durum) {
        super.onCreate(durum);
        int no = getIntent().getIntExtra("sure", 1);
        JSONObject sure = Kuran.sure(this, no);
        setTitle(sure.optString("transliteration"));
        JSONArray ayetler = sure.optJSONArray("verses");
        List<String> satirlar = new ArrayList<>();
        for (int i = 0; i < ayetler.length(); i++) {
            String meal = Kuran.ornekMeal(no, i + 1);
            satirlar.add(ayetler.optJSONObject(i).optString("text") + "  (" + (i + 1) + ")"
                    + (meal == null ? "" : "\n\n" + meal + " (örnek çeviri)"));
        }
        ListView liste = new ListView(this);
        liste.setAdapter(new ArrayAdapter<String>(this, android.R.layout.simple_list_item_1, satirlar) {
            @Override
            public View getView(int konum, View eski, ViewGroup ust) {
                TextView t = (TextView) super.getView(konum, eski, ust);
                t.setTextSize(22);
                t.setLineSpacing(0, 1.3f);
                t.setPadding(40, 30, 40, 30);
                return t;
            }
        });
        liste.setSelection(getIntent().getIntExtra("ayet", 1) - 1);
        liste.setFitsSystemWindows(true);
        setContentView(liste);
    }
}
