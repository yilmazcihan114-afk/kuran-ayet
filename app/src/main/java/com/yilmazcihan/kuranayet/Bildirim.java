package com.yilmazcihan.kuranayet;

import android.app.AlarmManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import java.util.Calendar;
import java.util.TimeZone;

/** Namaz vakitlerinde ayet bildirimi. Her seferinde yalnızca sıradaki vakit için alarm kurulur. */
final class Bildirim {
    /** Vakit sıraları (Güneş vaktinde bildirim yok). */
    static final int[] VAKITLER = {0, 2, 3, 4, 5};
    private static final String KANAL = "vakit";

    static boolean acik(Context c, int vakit) {
        return Tema.ayar(c).getBoolean("bildirim" + vakit, false);
    }

    static boolean tamZamanli(Context c) {
        return Build.VERSION.SDK_INT < 31 || c.getSystemService(AlarmManager.class).canScheduleExactAlarms();
    }

    private static PendingIntent alarm(Context c, int vakit) {
        return PendingIntent.getBroadcast(c, 0, new Intent(c, AlarmAlici.class).setAction("vakit").putExtra("vakit", vakit),
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
    }

    static void kur(Context c) {
        AlarmManager am = c.getSystemService(AlarmManager.class);
        am.cancel(alarm(c, 0));
        long simdi = System.currentTimeMillis();
        for (int gun = 0; gun < 2; gun++) {
            Calendar t = Calendar.getInstance(TimeZone.getTimeZone("Europe/Istanbul"));
            t.add(Calendar.DAY_OF_MONTH, gun);
            int[] v = Hesap.vakitler(t.get(Calendar.YEAR), t.get(Calendar.MONTH) + 1, t.get(Calendar.DAY_OF_MONTH),
                    Il.enlem(c), Il.boylam(c), 3);
            for (int i : VAKITLER) {
                if (!acik(c, i)) continue;
                t.set(Calendar.HOUR_OF_DAY, v[i] / 60);
                t.set(Calendar.MINUTE, v[i] % 60);
                t.set(Calendar.SECOND, 0);
                t.set(Calendar.MILLISECOND, 0);
                if (t.getTimeInMillis() <= simdi + 30000) continue;
                if (tamZamanli(c)) am.setExactAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, t.getTimeInMillis(), alarm(c, i));
                else am.setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, t.getTimeInMillis(), alarm(c, i));
                return;
            }
        }
    }

    static void goster(Context c, int vakit) {
        NotificationManager y = c.getSystemService(NotificationManager.class);
        y.createNotificationChannel(new NotificationChannel(KANAL, "Vakit ayetleri", NotificationManager.IMPORTANCE_DEFAULT));
        int[] a = Kuran.yeniAyet(c);
        String meal = Meal.ayet(c, a[0], a[1]);
        String metin = (meal == null ? Kuran.arapca(c, a[0], a[1]) : meal) + "\n\n" + Kuran.ad(c, a)
                + (meal == null ? "" : " · Rowwad · QuranEnc.com · " + Meal.surum(c));
        PendingIntent ac = PendingIntent.getActivity(c, 1,
                new Intent(c, SureActivity.class).putExtra("sure", a[0]).putExtra("ayet", a[1]),
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
        y.notify(1, new Notification.Builder(c, KANAL)
                .setSmallIcon(R.drawable.ic_ay)
                .setContentTitle(Vakitler.ADLAR[vakit] + " vakti · " + Il.ad(c))
                .setContentText(metin)
                .setStyle(new Notification.BigTextStyle().bigText(metin))
                .setContentIntent(ac)
                .setAutoCancel(true)
                .build());
    }
}
