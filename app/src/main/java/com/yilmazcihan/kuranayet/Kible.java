package com.yilmazcihan.kuranayet;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.hardware.GeomagneticField;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

/** Pusula ile kıble yönü. */
public class Kible extends Activity implements SensorEventListener {
    private SensorManager sensorler;
    private Sensor sensor;
    private Pusula pusula;
    private TextView bilgi;
    private float kible, sapma;

    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        sensorler = (SensorManager) getSystemService(Context.SENSOR_SERVICE);
        sensor = sensorler.getDefaultSensor(Sensor.TYPE_ROTATION_VECTOR);
        ciz();
    }

    private void ciz() {
        Tema t = Tema.al(this);
        LinearLayout ic = Ui.kaydirilan(Ui.ekran(this, "Kıble Yönü"));
        double en = Il.enlem(this), boy = Il.boylam(this);
        kible = (float) Hesap.kible(en, boy);
        sapma = new GeomagneticField((float) en, (float) boy, 0, System.currentTimeMillis()).getDeclination();
        ic.addView(Ui.dugme(this, "📍 " + Il.ad(this) + "  (değiştir)", t.kart, t.yazi, () -> Il.sec(this, this::ciz)), Ui.boy(this, 4));
        pusula = new Pusula(this, t);
        ic.addView(pusula, new LinearLayout.LayoutParams(-1, Ui.dp(this, 320)));
        bilgi = Ui.kalin(this, "", 18, t.yazi);
        bilgi.setGravity(Gravity.CENTER);
        ic.addView(bilgi, Ui.boy(this, 4));
        String aci = "Kıble, kuzeyden saat yönünde " + Math.round(kible) + "°.";
        bilgi.setText(sensor == null ? "Bu telefonda pusula sensörü yok.\n" + aci : aci);
        ic.addView(Ui.yazi(this, "Telefonu yere paralel tutun; metal ve mıknatıslardan uzak durun. Yön kayıyorsa telefonu havada 8 çizerek ayarlayın.", 13, t.soluk), Ui.boy(this, 14));
    }

    @Override protected void onResume() {
        super.onResume();
        if (sensor != null) sensorler.registerListener(this, sensor, SensorManager.SENSOR_DELAY_UI);
    }

    @Override protected void onPause() { super.onPause(); sensorler.unregisterListener(this); }

    @Override public void onSensorChanged(SensorEvent e) {
        float[] m = new float[9], y = new float[3];
        SensorManager.getRotationMatrixFromVector(m, e.values);
        SensorManager.getOrientation(m, y);
        float bas = ((float) Math.toDegrees(y[0]) + sapma + 360) % 360;
        float fark = ((kible - bas + 540) % 360) - 180;
        pusula.bas = bas;
        pusula.fark = fark;
        pusula.invalidate();
        bilgi.setText(Math.abs(fark) < 4 ? "✓ Kıbleye dönüksünüz"
                : (fark > 0 ? "Sağa " : "Sola ") + Math.round(Math.abs(fark)) + "° dönün");
    }

    @Override public void onAccuracyChanged(Sensor s, int a) { }

    private static final class Pusula extends View {
        float bas, fark = 90;
        private final Paint p = new Paint(Paint.ANTI_ALIAS_FLAG);
        private final Tema t;

        Pusula(Context c, Tema t) { super(c); this.t = t; }

        @Override protected void onDraw(Canvas c) {
            float x = getWidth() / 2f, y = getHeight() / 2f, r = Math.min(x, y) * 0.88f;
            boolean tamam = Math.abs(fark) < 4;
            p.setStyle(Paint.Style.FILL);
            p.setColor(t.kart);
            c.drawCircle(x, y, r, p);
            p.setStyle(Paint.Style.STROKE);
            p.setStrokeWidth(r * 0.03f);
            p.setColor(tamam ? 0xFF2E9E5B : t.vurgu);
            c.drawCircle(x, y, r, p);
            p.setStyle(Paint.Style.FILL);
            p.setTextAlign(Paint.Align.CENTER);
            p.setTextSize(r * 0.13f);
            p.setColor(t.soluk);
            String[] yon = {"K", "D", "G", "B"};
            for (int i = 0; i < 4; i++) {
                double a = Math.toRadians(i * 90 - bas);
                c.drawText(yon[i], x + (float) Math.sin(a) * r * 0.82f, y - (float) Math.cos(a) * r * 0.82f + r * 0.045f, p);
            }
            c.save();
            c.rotate(fark, x, y);
            Path ok = new Path();
            ok.moveTo(x, y - r * 0.55f);
            ok.lineTo(x + r * 0.14f, y + r * 0.1f);
            ok.lineTo(x, y);
            ok.lineTo(x - r * 0.14f, y + r * 0.1f);
            ok.close();
            p.setColor(tamam ? 0xFF2E9E5B : t.vurgu);
            c.drawPath(ok, p);
            p.setTextSize(r * 0.2f);
            c.drawText("🕋", x, y - r * 0.6f, p);
            c.restore();
        }
    }
}
