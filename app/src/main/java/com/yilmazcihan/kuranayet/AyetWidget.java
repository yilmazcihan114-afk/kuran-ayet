package com.yilmazcihan.kuranayet;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.RemoteViews;

public class AyetWidget extends AppWidgetProvider {
    private static final int[] TEMA_ZEMIN = {R.drawable.widget_t0, R.drawable.widget_t1, R.drawable.widget_t2, R.drawable.widget_t3};

    static void yenile(Context c) {
        AppWidgetManager y = AppWidgetManager.getInstance(c);
        new AyetWidget().onUpdate(c, y, y.getAppWidgetIds(new ComponentName(c, AyetWidget.class)));
    }

    @Override
    public void onUpdate(Context c, AppWidgetManager yonetici, int[] idler) {
        if (idler.length == 0) return;
        int[] a = Kuran.widgetAyeti(c);
        int tur = Tema.ayar(c).getInt("wTema", 0);
        boolean acik = tur == 0;
        RemoteViews v = new RemoteViews(c.getPackageName(), R.layout.widget_ayet);
        v.setInt(R.id.kok, "setBackgroundResource", acik ? R.drawable.widget_bg
                : tur == 1 ? R.drawable.widget_koyu : TEMA_ZEMIN[Tema.al(c).no]);
        int yazi = acik ? 0xFF14322C : 0xFFFFFFFF;
        v.setTextColor(R.id.arapca, yazi);
        v.setTextColor(R.id.meal, yazi);
        v.setTextColor(R.id.kaynak, acik ? 0xFF7A5A14 : 0xFFF0D58C);
        v.setTextColor(R.id.atif, acik ? 0xFF55665F : 0xCCFFFFFF);
        v.setTextViewText(R.id.kaynak, Kuran.ad(c, a));
        v.setTextViewText(R.id.arapca, Kuran.arapca(c, a[0], a[1]));
        v.setViewVisibility(R.id.arapca, Tema.ayar(c).getInt("wArapca", 1) == 1 ? View.VISIBLE : View.GONE);
        String meal = Meal.ayet(c, a[0], a[1]);
        v.setTextViewText(R.id.meal, meal == null ? "Meal için uygulamayı açın" : meal);
        v.setTextViewText(R.id.atif, meal == null ? "" : "Rowwad · QuranEnc.com · " + Meal.surum(c));
        Intent ac = new Intent(c, SureActivity.class).putExtra("sure", a[0]).putExtra("ayet", a[1]);
        v.setOnClickPendingIntent(R.id.kok, PendingIntent.getActivity(c, 0, ac,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE));
        yonetici.updateAppWidget(idler, v);
    }
}
