package com.yilmazcihan.kuranayet;

import android.content.Context;
import org.json.JSONArray;
import org.json.JSONObject;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

/** Arapça metni assets klasöründen okur; widget ayetlerini seçer. */
final class Kuran {
    /** {sure, ayet} */
    static final int[][] SECILI = {{94, 5}, {13, 28}, {2, 152}, {94, 6}, {94, 8}};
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

    /** Her saat listedeki sıradaki ayet. */
    static int[] saatinAyeti() {
        long saat = System.currentTimeMillis() / 3_600_000L;
        return SECILI[(int) (saat % SECILI.length)];
    }
}
