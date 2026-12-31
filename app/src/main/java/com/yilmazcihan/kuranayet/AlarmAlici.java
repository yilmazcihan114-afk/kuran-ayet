package com.yilmazcihan.kuranayet;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/** Vakit alarmı, telefonun yeniden açılması ve saat değişikliklerini karşılar. */
public class AlarmAlici extends BroadcastReceiver {
    @Override
    public void onReceive(Context c, Intent i) {
        if ("vakit".equals(i.getAction())) Bildirim.goster(c, i.getIntExtra("vakit", 0));
        Bildirim.kur(c);
    }
}
