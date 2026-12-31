package com.yilmazcihan.kuranayet;

import android.content.Context;
import android.content.SharedPreferences;

/** Renk temaları ve ayarlar. */
final class Tema {
    static final String[] ADLAR = {"Zümrüt", "Gece", "Çöl", "Gül"};
    /* zemin, kart, yazı, soluk, ana, ana2, vurgu */
    private static final int[][] RENKLER = {
        {0xFFF6F3E9, 0xFFFFFFFF, 0xFF14322C, 0xFF5C6E67, 0xFF0F3B33, 0xFF1E6A58, 0xFF9A741C},
        {0xFF0C1222, 0xFF172036, 0xFFEEF1F8, 0xFF9AA6C2, 0xFF1C2A55, 0xFF3A4C8C, 0xFFE4C36A},
        {0xFFFBF4E9, 0xFFFFFFFF, 0xFF3D2617, 0xFF7D6656, 0xFF7A3E22, 0xFFB86A3B, 0xFFA0561F},
        {0xFFFBF1F2, 0xFFFFFFFF, 0xFF3F1D2B, 0xFF7E5E69, 0xFF6E2846, 0xFFA8506F, 0xFF9C3D5E}
    };
    final int zemin, kart, yazi, soluk, ana, ana2, vurgu, no;

    private Tema(int i) {
        int[] r = RENKLER[i];
        no = i; zemin = r[0]; kart = r[1]; yazi = r[2]; soluk = r[3]; ana = r[4]; ana2 = r[5]; vurgu = r[6];
    }

    static SharedPreferences ayar(Context c) {
        return c.getSharedPreferences("ayar", Context.MODE_PRIVATE);
    }

    static Tema al(Context c) {
        return new Tema(ayar(c).getInt("tema", 0));
    }
}
