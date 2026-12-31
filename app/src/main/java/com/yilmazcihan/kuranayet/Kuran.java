package com.yilmazcihan.kuranayet;

import android.content.Context;
import org.json.JSONArray;
import org.json.JSONObject;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.Random;

/** Arapça metni assets klasöründen okur, öne çıkan ayetleri seçer. */
final class Kuran {
    /** {sure, ayet} — tek başına okunduğunda anlamı açık olan ayetler. */
    static final int[][] SECILI = {
        {94, 5}, {13, 28}, {2, 152}, {94, 6}, {2, 153}, {2, 186}, {2, 286}, {3, 139},
        {3, 173}, {14, 7}, {16, 97}, {20, 46}, {29, 69}, {39, 53}, {40, 60}, {49, 13},
        {50, 16}, {57, 4}, {65, 3}, {93, 3}, {93, 5}, {55, 19}, {55, 13}, {94, 8}
    };
    private static JSONArray veri;

    static synchronized JSONArray sureler(Context c) {
        if (veri == null) {
            try (InputStream in = c.getAssets().open("quran.json")) {
                ByteArrayOutputStream out = new ByteArrayOutputStream();
                byte[] tampon = new byte[16384];
                for (int n; (n = in.read(tampon)) > 0; ) out.write(tampon, 0, n);
                veri = new JSONArray(new String(out.toByteArray(), StandardCharsets.UTF_8));
            } catch (Exception e) {
                throw new IllegalStateException("Kur'an metni okunamadı", e);
            }
        }
        return veri;
    }

    static JSONObject sure(Context c, int no) {
        return sureler(c).optJSONObject(no - 1);
    }

    static String arapca(Context c, int sure, int ayet) {
        return sure(c, sure).optJSONArray("verses").optJSONObject(ayet - 1).optString("text");
    }

    static String ad(Context c, int[] a) {
        return sure(c, a[0]).optString("transliteration") + " " + a[0] + ":" + a[1];
    }

    /** Widget için: ayarlanan süre boyunca aynı kalan ayet. */
    static int[] widgetAyeti(Context c) {
        long dilim = System.currentTimeMillis() / (3_600_000L * Tema.ayar(c).getInt("wSaat", 1));
        return SECILI[(int) (dilim % SECILI.length)];
    }

    /** Her çağrıda bir öncekinden farklı bir ayet. */
    static int[] yeniAyet(Context c) {
        int son = Tema.ayar(c).getInt("sonAyet", -1);
        int i = new Random().nextInt(SECILI.length);
        if (i == son) i = (i + 1) % SECILI.length;
        Tema.ayar(c).edit().putInt("sonAyet", i).apply();
        return SECILI[i];
    }
}
