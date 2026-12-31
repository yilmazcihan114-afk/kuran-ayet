package com.yilmazcihan.kuranayet;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.content.res.ColorStateList;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

/** Ekranlarda ortak kullanılan görünüm parçaları. */
final class Ui {
    private static Typeface kuranYazi;

    static int dp(Context c, float d) {
        return Math.round(d * c.getResources().getDisplayMetrics().density);
    }

    static Typeface kuranYazi(Context c) {
        if (kuranYazi == null) kuranYazi = Typeface.createFromAsset(c.getAssets(), "font/AmiriQuran-Regular.ttf");
        return kuranYazi;
    }

    static TextView yazi(Context c, CharSequence s, float boyut, int renk) {
        TextView t = new TextView(c);
        t.setText(s);
        t.setTextSize(boyut);
        t.setTextColor(renk);
        t.setLineSpacing(0, 1.2f);
        return t;
    }

    static TextView kalin(Context c, CharSequence s, float boyut, int renk) {
        TextView t = yazi(c, s, boyut, renk);
        t.setTypeface(Typeface.create("sans-serif-medium", Typeface.NORMAL));
        return t;
    }

    static TextView arapca(Context c, String s, float boyut, int renk) {
        TextView t = yazi(c, s, boyut, renk);
        t.setTypeface(kuranYazi(c));
        t.setTextDirection(View.TEXT_DIRECTION_RTL);
        t.setLineSpacing(0, 1.0f);
        t.setGravity(Gravity.CENTER);
        return t;
    }

    static GradientDrawable zemin(Context c, int r1, int r2, float yaricap) {
        GradientDrawable g = new GradientDrawable(GradientDrawable.Orientation.TL_BR, new int[]{r1, r2});
        g.setCornerRadius(dp(c, yaricap));
        return g;
    }

    static void dokunulur(View v, Runnable is) {
        v.setForeground(new RippleDrawable(ColorStateList.valueOf(0x33888888), null,
                zemin(v.getContext(), 0xFFFFFFFF, 0xFFFFFFFF, 22)));
        v.setOnClickListener(x -> is.run());
    }

    static LinearLayout kutu(Context c, int renk) {
        LinearLayout k = new LinearLayout(c);
        k.setOrientation(LinearLayout.VERTICAL);
        k.setBackground(zemin(c, renk, renk, 22));
        k.setPadding(dp(c, 20), dp(c, 18), dp(c, 20), dp(c, 18));
        k.setElevation(dp(c, 2));
        return k;
    }

    static TextView dugme(Context c, String s, int zeminRengi, int yaziRengi, Runnable is) {
        TextView t = kalin(c, s, 14, yaziRengi);
        t.setGravity(Gravity.CENTER);
        t.setMinHeight(dp(c, 48));
        t.setPadding(dp(c, 16), dp(c, 8), dp(c, 16), dp(c, 8));
        t.setBackground(zemin(c, zeminRengi, zeminRengi, 24));
        dokunulur(t, is);
        return t;
    }

    static LinearLayout.LayoutParams boy(Context c, int ust) {
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT);
        p.topMargin = dp(c, ust);
        return p;
    }

    static LinearLayout.LayoutParams esit(Context c, int bosluk) {
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.MATCH_PARENT, 1);
        p.setMargins(dp(c, bosluk), 0, dp(c, bosluk), 0);
        return p;
    }

    /** Başlıklı ekran kökü; içerik dönen kutuya eklenir. */
    static LinearLayout ekran(Activity a, String baslik) {
        Tema t = Tema.al(a);
        a.getWindow().setStatusBarColor(t.ana);
        a.getWindow().setNavigationBarColor(t.zemin);
        a.getWindow().getDecorView().setSystemUiVisibility(t.no == 1 ? 0 : View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR);
        LinearLayout kok = new LinearLayout(a);
        kok.setOrientation(LinearLayout.VERTICAL);
        kok.setBackgroundColor(t.zemin);
        if (baslik != null) {
            LinearLayout ust = new LinearLayout(a);
            ust.setGravity(Gravity.CENTER_VERTICAL);
            ust.setBackgroundColor(t.ana);
            TextView geri = yazi(a, "‹", 34, 0xFFFFFFFF);
            geri.setGravity(Gravity.CENTER);
            geri.setContentDescription("Geri");
            geri.setOnClickListener(v -> a.finish());
            ust.addView(geri, new LinearLayout.LayoutParams(dp(a, 56), dp(a, 60)));
            ust.addView(kalin(a, baslik, 20, 0xFFFFFFFF));
            kok.addView(ust);
        }
        View tepe = kok.getChildCount() > 0 ? kok.getChildAt(0) : null;
        kok.setOnApplyWindowInsetsListener((v, i) -> {
            if (tepe != null) {
                tepe.setPadding(i.getSystemWindowInsetLeft(), i.getSystemWindowInsetTop(), i.getSystemWindowInsetRight(), 0);
                v.setPadding(0, 0, 0, i.getSystemWindowInsetBottom());
            } else {
                v.setPadding(i.getSystemWindowInsetLeft(), i.getSystemWindowInsetTop(),
                        i.getSystemWindowInsetRight(), i.getSystemWindowInsetBottom());
            }
            return i.consumeSystemWindowInsets();
        });
        a.setContentView(kok);
        return kok;
    }

    static LinearLayout kaydirilan(LinearLayout kok) {
        Context c = kok.getContext();
        ScrollView s = new ScrollView(c);
        LinearLayout ic = new LinearLayout(c);
        ic.setOrientation(LinearLayout.VERTICAL);
        ic.setPadding(dp(c, 16), dp(c, 12), dp(c, 16), dp(c, 28));
        s.addView(ic);
        kok.addView(s, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 0, 1));
        return ic;
    }

    static void paylas(Context c, int[] a) {
        String meal = Meal.ayet(c, a[0], a[1]);
        String metin = Kuran.arapca(c, a[0], a[1]) + (meal == null ? "" : "\n\n" + meal)
                + "\n\n" + Kuran.ad(c, a) + (meal == null ? "" : "\n" + Meal.kaynak(c));
        c.startActivity(Intent.createChooser(new Intent(Intent.ACTION_SEND).setType("text/plain")
                .putExtra(Intent.EXTRA_TEXT, metin), "Ayeti paylaş"));
    }
}
