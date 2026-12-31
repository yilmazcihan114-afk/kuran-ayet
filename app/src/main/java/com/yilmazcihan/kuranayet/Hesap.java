package com.yilmazcihan.kuranayet;

/** Namaz vakti ve kıble hesabı (Diyanet açıları: imsak 18°, yatsı 17°). Android'e bağlı değildir. */
final class Hesap {
    private static double sin(double d) { return Math.sin(Math.toRadians(d)); }
    private static double cos(double d) { return Math.cos(Math.toRadians(d)); }
    private static double tan(double d) { return Math.tan(Math.toRadians(d)); }

    /** {güneşin dik açıklığı (derece), zaman denklemi (saat)} */
    private static double[] gunes(double jd) {
        double d = jd - 2451545.0;
        double g = (357.529 + 0.98560028 * d) % 360, q = (280.459 + 0.98564736 * d) % 360;
        double l = (q + 1.915 * sin(g) + 0.020 * sin(2 * g)) % 360;
        double e = 23.439 - 0.00000036 * d;
        double ra = Math.toDegrees(Math.atan2(cos(e) * sin(l), cos(l))) / 15;
        double eqt = q / 15 - ((ra % 24 + 24) % 24);
        if (eqt > 12) eqt -= 24;
        if (eqt < -12) eqt += 24;
        return new double[]{Math.toDegrees(Math.asin(sin(e) * sin(l))), eqt};
    }

    private static double saatAcisi(double yukseklik, double enlem, double dek) {
        double c = (sin(yukseklik) - sin(enlem) * sin(dek)) / (cos(enlem) * cos(dek));
        return Math.toDegrees(Math.acos(Math.max(-1, Math.min(1, c)))) / 15;
    }

    /** Gece yarısından itibaren dakika: imsak, güneş, öğle, ikindi, akşam, yatsı. */
    static int[] vakitler(int yil, int ay, int gun, double enlem, double boylam, double dilim) {
        int y = yil, m = ay;
        if (m <= 2) { y--; m += 12; }
        int a = y / 100;
        double jd = Math.floor(365.25 * (y + 4716)) + Math.floor(30.6001 * (m + 1)) + gun + 2 - a + a / 4 - 1524.5;
        double[] tahmin = {5, 6, 12, 15, 18, 19};
        int[] temkin = {0, -7, 5, 4, 7, 0};
        int[] sonuc = new int[6];
        for (int i = 0; i < 6; i++) {
            double[] s = gunes(jd - boylam / 360 + tahmin[i] / 24);
            double ogle = 12 - s[1] + dilim - boylam / 15;
            double t = ogle;
            if (i == 0) t = ogle - saatAcisi(-18, enlem, s[0]);
            if (i == 1) t = ogle - saatAcisi(-0.833, enlem, s[0]);
            if (i == 3) t = ogle + saatAcisi(Math.toDegrees(Math.atan(1 / (1 + tan(Math.abs(enlem - s[0]))))), enlem, s[0]);
            if (i == 4) t = ogle + saatAcisi(-0.833, enlem, s[0]);
            if (i == 5) t = ogle + saatAcisi(-17, enlem, s[0]);
            sonuc[i] = (int) Math.round(t * 60) + temkin[i];
        }
        return sonuc;
    }

    /** Kıble yönü: gerçek kuzeyden saat yönünde derece. */
    static double kible(double enlem, double boylam) {
        double k = 21.4225, d = 39.8262 - boylam;
        double a = Math.toDegrees(Math.atan2(sin(d), cos(enlem) * tan(k) - sin(enlem) * cos(d)));
        return (a + 360) % 360;
    }

    static String saat(int dk) {
        return String.format(java.util.Locale.ROOT, "%02d:%02d", (dk / 60) % 24, dk % 60);
    }
}
