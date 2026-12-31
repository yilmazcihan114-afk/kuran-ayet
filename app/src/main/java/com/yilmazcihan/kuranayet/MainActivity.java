package com.yilmazcihan.kuranayet;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TextView;
import org.json.JSONObject;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle durum) {
        super.onCreate(durum);
        List<String> adlar = new ArrayList<>();
        for (int i = 1; i <= Kuran.sureler(this).length(); i++) {
            JSONObject s = Kuran.sure(this, i);
            adlar.add(i + ". " + s.optString("transliteration") + "   " + s.optString("name"));
        }
        ListView liste = new ListView(this);
        TextView baslik = new TextView(this);
        int[] a = Kuran.saatinAyeti();
        baslik.setText("Saatin ayeti · " + a[0] + ":" + a[1] + "\n\n" + Kuran.arapca(this, a[0], a[1])
                + "\n\n" + Kuran.ornekMeal(a[0], a[1]) + "\n(örnek çeviri)");
        baslik.setTextSize(18);
        baslik.setPadding(40, 40, 40, 40);
        baslik.setBackgroundColor(0xFFF7F4EA);
        baslik.setTextColor(0xFF14322C);
        liste.addHeaderView(baslik, null, false);
        liste.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, adlar));
        liste.setOnItemClickListener((p, v, konum, id) ->
                startActivity(new Intent(this, SureActivity.class).putExtra("sure", (int) id + 1)));
        liste.setFitsSystemWindows(true);
        setContentView(liste);
    }
}
