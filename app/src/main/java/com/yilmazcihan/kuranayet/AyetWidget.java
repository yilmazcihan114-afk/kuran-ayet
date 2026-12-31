package com.yilmazcihan.kuranayet;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.Context;
import android.content.Intent;
import android.widget.RemoteViews;

public class AyetWidget extends AppWidgetProvider {
    @Override
    public void onUpdate(Context c, AppWidgetManager yonetici, int[] idler) {
        int[] a = Kuran.saatinAyeti();
        RemoteViews v = new RemoteViews(c.getPackageName(), R.layout.widget_ayet);
        v.setTextViewText(R.id.kaynak, Kuran.sure(c, a[0]).optString("transliteration") + " " + a[0] + ":" + a[1]);
        v.setTextViewText(R.id.arapca, Kuran.arapca(c, a[0], a[1]));
        v.setTextViewText(R.id.meal, Kuran.ornekMeal(a[0], a[1]));
        Intent ac = new Intent(c, SureActivity.class).putExtra("sure", a[0]).putExtra("ayet", a[1]);
        v.setOnClickPendingIntent(R.id.kok, PendingIntent.getActivity(c, 0, ac,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE));
        yonetici.updateAppWidget(idler, v);
    }
}
