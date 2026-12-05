package com.applovin.impl;

import android.hardware.Sensor;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Handler;
import android.os.HandlerThread;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class f0 {
    private final SensorManager a = (SensorManager) com.applovin.impl.sdk.k.o().getSystemService("sensor");
    private Handler b;

    public f0() {
        HandlerThread handlerThread = new HandlerThread("AppLovinSdk:background_sensor_manager");
        handlerThread.start();
        this.b = new Handler(handlerThread.getLooper());
    }

    public Sensor a(int i2) {
        return this.a.getDefaultSensor(i2);
    }

    public void b(final SensorEventListener sensorEventListener, final Sensor sensor, final int i2, final com.applovin.impl.sdk.o oVar) {
        this.b.post(new Runnable() { // from class: com.applovin.impl.ea
            @Override // java.lang.Runnable
            public final void run() {
                this.a.a(sensorEventListener, sensor, i2, oVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(SensorEventListener sensorEventListener, Sensor sensor, int i2, com.applovin.impl.sdk.o oVar) {
        try {
            this.a.registerListener(sensorEventListener, sensor, i2, this.b);
        } catch (Throwable th) {
            if (com.applovin.impl.sdk.o.a()) {
                oVar.a("BackgroundSensorManager", "Unable to register sensor listener", th);
            }
        }
    }

    public void b(final SensorEventListener sensorEventListener) {
        this.b.post(new Runnable() { // from class: com.applovin.impl.da
            @Override // java.lang.Runnable
            public final void run() {
                this.a.a(sensorEventListener);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(SensorEventListener sensorEventListener) {
        this.a.unregisterListener(sensorEventListener);
    }
}
