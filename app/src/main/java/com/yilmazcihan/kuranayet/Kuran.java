package com.yilmazcihan.kuranayet;

import android.content.Context;
import org.json.JSONArray;
import org.json.JSONObject;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

/** Arapça metni assets klasöründen okur; örnek Türkçe karşılıkları tutar. */
final class Kuran {
    /** {sure, ayet} */
    static final int[][] SECILI = {{94, 5}, {13, 28}, {2, 152}, {94, 6}, {94, 8}};
    private static final String[] ORNEK = {
        "Demek ki zorlukla beraber bir kolaylık vardır.",
        "Bilin ki kalpler ancak Allah'ı anmakla huzur bulur.",
        "Öyleyse beni anın, ben de sizi anayım.",
        "Gerçekten, zorlukla beraber bir kolaylık vardır.",
        "Ve yalnız Rabbine yönel."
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

    /** Ayet için örnek karşılık varsa döndürür, yoksa null. */
    static String ornekMeal(int sure, int ayet) {
        for (int i = 0; i < SECILI.length; i++)
            if (SECILI[i][0] == sure && SECILI[i][1] == ayet) return ORNEK[i];
        return null;
    }

    /** Her saat listedeki sıradaki ayet. */
    static int[] saatinAyeti() {
        long saat = System.currentTimeMillis() / 3_600_000L;
        return SECILI[(int) (saat % SECILI.length)];
    }
}
