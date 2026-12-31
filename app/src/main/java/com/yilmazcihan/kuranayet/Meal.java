package com.yilmazcihan.kuranayet;

import android.content.Context;
import org.json.JSONArray;
import org.json.JSONObject;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;

/**
 * Rowwad Tercüme Merkezi Türkçe meali, QuranEnc.com'dan indirilir ve telefonda saklanır.
 * Kullanım koşulları: metin değiştirilmez, kaynak ve sürüm numarası gösterilir, güncel tutulur.
 */
final class Meal {
    private static final String API = "https://quranenc.com/api/v1/";
    private static final String KEY = "turkish_rwwad";

    private static File klasor(Context c) { return new File(c.getFilesDir(), "meal"); }

    /** İndirilmiş sürüm numarası; meal henüz tam inmediyse null. */
    static String surum(Context c) {
        try { return oku(new File(klasor(c), "surum.txt")); } catch (IOException e) { return null; }
    }

    static String kaynak(Context c) {
        return "Meal: Rowwad Tercüme Merkezi · QuranEnc.com · sürüm " + surum(c);
    }

    /** Ayetin meali (varsa dipnotuyla); indirilmediyse null. */
    static String ayet(Context c, int sure, int ayet) {
        if (surum(c) == null) return null;
        try {
            JSONObject o = new JSONObject(oku(new File(klasor(c), sure + ".json")))
                    .getJSONArray("result").getJSONObject(ayet - 1);
            String not = o.isNull("footnotes") ? "" : o.optString("footnotes");
            return o.getString("translation") + (not.isEmpty() ? "" : "\n\n" + not);
        } catch (Exception e) {
            return null;
        }
    }

    interface Ilerleme { void sure(int no); }

    /** Meal yoksa veya yeni sürüm çıktıysa indirir. Arka planda çağrılmalı. */
    static synchronized boolean guncelle(Context c, Ilerleme ilerleme) throws Exception {
        JSONArray liste = new JSONObject(indir(API + "translations/list/tr")).getJSONArray("translations");
        String yeni = null;
        for (int i = 0; i < liste.length(); i++) {
            JSONObject t = liste.getJSONObject(i);
            if (KEY.equals(t.optString("key"))) yeni = t.getString("version");
        }
        if (yeni == null) throw new IOException("Meal listede bulunamadı");
        if (yeni.equals(surum(c))) return false;

        File gecici = new File(c.getFilesDir(), "meal-yeni");
        gecici.mkdirs();
        for (int no = 1; no <= 114; no++) {
            ilerleme.sure(no);
            String metin = indir(API + "translation/sura/" + KEY + "/" + no);
            int beklenen = Kuran.sure(c, no).getJSONArray("verses").length();
            if (new JSONObject(metin).getJSONArray("result").length() != beklenen)
                throw new IOException("Eksik sure: " + no);
            yaz(new File(gecici, no + ".json"), metin);
        }
        yaz(new File(gecici, "surum.txt"), yeni);
        File asil = klasor(c);
        File[] eskiler = asil.listFiles();
        if (eskiler != null) for (File f : eskiler) f.delete();
        asil.delete();
        if (!gecici.renameTo(asil)) throw new IOException("Meal kaydedilemedi");
        return true;
    }

    private static String indir(String adres) throws IOException {
        HttpURLConnection b = (HttpURLConnection) new URL(adres).openConnection();
        b.setConnectTimeout(15000);
        b.setReadTimeout(30000);
        try {
            if (b.getResponseCode() != 200) throw new IOException("Sunucu yanıtı " + b.getResponseCode());
            try (InputStream in = b.getInputStream()) {
                ByteArrayOutputStream out = new ByteArrayOutputStream();
                byte[] tampon = new byte[16384];
                for (int n; (n = in.read(tampon)) > 0; ) out.write(tampon, 0, n);
                return new String(out.toByteArray(), StandardCharsets.UTF_8);
            }
        } finally {
            b.disconnect();
        }
    }

    private static String oku(File f) throws IOException {
        return new String(Files.readAllBytes(f.toPath()), StandardCharsets.UTF_8);
    }

    private static void yaz(File f, String s) throws IOException {
        try (FileOutputStream o = new FileOutputStream(f)) { o.write(s.getBytes(StandardCharsets.UTF_8)); }
    }
}
