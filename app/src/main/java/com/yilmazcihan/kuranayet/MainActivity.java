package com.yilmazcihan.kuranayet;

import android.app.Activity;
import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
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
        basligiYaz(baslik);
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
        baslik.setOnClickListener(v -> mealiGuncelle(baslik));
        mealiGuncelle(baslik);
    }

    private boolean indiriliyor;

    private void basligiYaz(TextView baslik) {
        int[] a = Kuran.saatinAyeti();
        String meal = Meal.ayet(this, a[0], a[1]);
        baslik.setText("Saatin ayeti · " + Kuran.sure(this, a[0]).optString("transliteration") + " " + a[0] + ":" + a[1]
                + "\n\n" + Kuran.arapca(this, a[0], a[1])
                + (meal == null ? "" : "\n\n" + meal + "\n\n" + Meal.kaynak(this)));
    }

    /** İlk açılışta meali indirir, sonraki açılışlarda yeni sürüm var mı bakar. */
    private void mealiGuncelle(TextView baslik) {
        if (indiriliyor) return;
        indiriliyor = true;
        new Thread(() -> {
            String hata = null;
            try {
                Meal.guncelle(getApplicationContext(), no -> runOnUiThread(() -> {
                    basligiYaz(baslik);
                    baslik.append("\n\nMeal indiriliyor: " + no + " / 114");
                }));
            } catch (Exception e) {
                hata = e.getMessage();
            }
            String sonHata = hata;
            runOnUiThread(() -> {
                indiriliyor = false;
                basligiYaz(baslik);
                if (sonHata != null && Meal.surum(this) == null)
                    baslik.append("\n\nMeal indirilemedi: " + sonHata + "\nTekrar denemek için buraya dokunun.");
                AppWidgetManager y = AppWidgetManager.getInstance(this);
                new AyetWidget().onUpdate(this, y, y.getAppWidgetIds(new ComponentName(this, AyetWidget.class)));
            });
        }).start();
    }
}
