package com.yilmazcihan.kuranayet;

import android.content.Context;
import android.net.Uri;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;

/** Wikimedia Commons'tan indirilen açık lisanslı fotoğraflar. */
final class Foto {
    /* dosya adı, başlık, yazar ve lisans */
    static final String[][] LISTE = {
        {"The Kaaba during Hajj.jpg", "Hac'da Kâbe", "Adli Wahid · CC BY-SA 4.0"},
        {"Mosquée Masjid el Haram à la Mecque.jpg", "Mescid-i Haram", "Tab59 · CC BY-SA 2.0"},
        {"Al-Haram mosque - Flickr - Al Jazeera English.jpg", "Harem-i Şerif", "Al Jazeera English · CC BY-SA 2.0"},
        {"Beyt-i Haram.jpg", "Beytullah", "Nacizane · CC BY 2.0"},
        {"Turquoise Swirls in the Black Sea.jpg", "Uzaydan Karadeniz", "Norman Kuring / NASA · kamu malı"}
    };

    static File indir(Context c, int no, int genislik) throws IOException {
        File dosya = new File(c.getCacheDir(), "foto_" + no + "_" + genislik + ".jpg");
        if (dosya.length() > 0) return dosya;
        String adres = "https://commons.wikimedia.org/wiki/Special:FilePath/" + Uri.encode(LISTE[no][0]) + "?width=" + genislik;
        HttpURLConnection b = (HttpURLConnection) new URL(adres).openConnection();
        b.setRequestProperty("User-Agent", "AyetVakti/1.0 (https://github.com/yilmazcihan114-afk/kuran-ayet)");
        b.setConnectTimeout(20000);
        b.setReadTimeout(30000);
        File gecici = File.createTempFile("foto", ".tmp", c.getCacheDir());
        try {
            if (b.getResponseCode() != 200) throw new IOException("Sunucu yanıtı " + b.getResponseCode());
            try (InputStream in = b.getInputStream(); OutputStream out = new FileOutputStream(gecici)) {
                byte[] tampon = new byte[16384];
                int n;
                while ((n = in.read(tampon)) > 0) out.write(tampon, 0, n);
            }
            if (!gecici.renameTo(dosya)) throw new IOException("Kaydedilemedi");
        } finally {
            gecici.delete();
            b.disconnect();
        }
        return dosya;
    }
}
