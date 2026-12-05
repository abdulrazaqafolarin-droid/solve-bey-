package cn.jpush.android.b;

import android.annotation.SuppressLint;
import android.content.Context;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.text.TextUtils;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import androidx.work.PeriodicWorkRequest;
import androidx.work.WorkRequest;
import cn.jpush.android.ad.n;
import cn.jpush.android.helper.JCoreHelper;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.n.e;
import com.azure.core.util.polling.implementation.PollingConstants;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class a extends c {
    private long b;
    private LocationManager c;
    private Handler d;
    private long e;
    private long f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f345g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f346h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @SuppressLint({"MissingPermission"})
    private LocationListener f347i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final AtomicBoolean f348j;

    public a(Context context) {
        super(context);
        this.e = PeriodicWorkRequest.MIN_PERIODIC_INTERVAL_MILLIS;
        this.f = WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS;
        this.f346h = false;
        this.f347i = new LocationListener() { // from class: cn.jpush.android.b.a.1
            @Override // android.location.LocationListener
            public void onLocationChanged(Location location) {
                a.this.c.removeUpdates(this);
                a.this.f348j.set(false);
                a.this.a(location);
            }

            @Override // android.location.LocationListener
            public void onProviderDisabled(String str) {
            }

            @Override // android.location.LocationListener
            public void onProviderEnabled(String str) {
            }

            @Override // android.location.LocationListener
            public void onStatusChanged(String str, int i2, Bundle bundle) {
            }
        };
        this.f348j = new AtomicBoolean();
        this.c = (LocationManager) context.getSystemService(PollingConstants.LOCATION_LOWER_CASE);
        this.e = cn.jpush.android.cache.a.c(context, PeriodicWorkRequest.MIN_PERIODIC_INTERVAL_MILLIS);
        this.b = cn.jpush.android.cache.a.c(context, -1L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"MissingPermission"})
    public void d() {
        String str;
        try {
            LocationListener locationListener = this.f347i;
            if (locationListener != null) {
                LocationManager locationManager = this.c;
                if (locationManager != null) {
                    locationManager.removeUpdates(locationListener);
                } else {
                    str = "locationManager is null , do nothing!";
                }
            }
            str = "Location listener is null , do nothing!";
            Logger.w("CustomGeofenAction", str);
        } catch (Throwable th) {
            Logger.w("CustomGeofenAction", "remove location listener failed  e:" + th.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        Logger.d("CustomGeofenAction", "try locate...");
        if (!cn.jpush.android.n.c.a(this.a, this.c)) {
            Logger.dd("CustomGeofenAction", "No enabled provider");
            return;
        }
        Logger.d("CustomGeofenAction", "sdk int:" + Build.VERSION.SDK_INT + ",targetSdkVersion:" + this.a.getApplicationInfo().targetSdkVersion);
        if (e.a().c() <= 0) {
            a();
        } else if (this.f348j.get()) {
            Logger.d("CustomGeofenAction", "isLocating...");
        } else {
            f();
        }
    }

    private void c() {
        try {
            HandlerThread handlerThread = new HandlerThread("jg_cgf_thread") { // from class: cn.jpush.android.b.a.2
                @Override // android.os.HandlerThread, java.lang.Thread, java.lang.Runnable
                public void run() {
                    try {
                        super.run();
                    } catch (RuntimeException e) {
                        Logger.e("CustomGeofenAction", "handler thread run e:" + e + "  t=" + Thread.currentThread().getName() + "_" + Thread.currentThread().getId());
                    }
                }
            };
            handlerThread.start();
            this.d = new Handler(handlerThread.getLooper()) { // from class: cn.jpush.android.b.a.3
                @Override // android.os.Handler
                @SuppressLint({"MissingPermission"})
                public void handleMessage(Message message) {
                    String str;
                    switch (message.what) {
                        case 1000:
                            Logger.d("CustomGeofenAction", "period task tid " + Thread.currentThread().getId());
                            a aVar = a.this;
                            aVar.b(aVar.e);
                            break;
                        case 1001:
                            a.this.d();
                            try {
                                if (a.this.f345g == null || !a.this.f345g.equals("gps")) {
                                    str = "Network provider time out!";
                                } else {
                                    Logger.dd("CustomGeofenAction", "GPS provider time out!");
                                    a.this.f345g = "network";
                                    if (a.this.c.isProviderEnabled(a.this.f345g)) {
                                        a.this.c.requestLocationUpdates(a.this.f345g, ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS, 0.0f, a.this.f347i);
                                        a.this.d.sendEmptyMessageDelayed(1001, a.this.f / 2);
                                        return;
                                    }
                                    str = "Network provider is disabled";
                                }
                                Logger.dd("CustomGeofenAction", str);
                            } catch (Throwable th) {
                                Logger.dd("CustomGeofenAction", "request location error#" + th);
                            }
                            a.this.f348j.set(false);
                            return;
                        case AnalyticsListener.EVENT_LOAD_CANCELED /* 1002 */:
                            break;
                        default:
                            return;
                    }
                    a.this.e();
                }
            };
        } catch (Throwable th) {
            Logger.ww("CustomGeofenAction", "init geofence handler failed:" + th);
        }
    }

    @SuppressLint({"MissingPermission"})
    private void f() {
        String str;
        try {
            LocationManager locationManager = this.c;
            if (locationManager == null) {
                Logger.ww("CustomGeofenAction", "locationManager is null");
                return;
            }
            Location locationA = cn.jpush.android.n.c.a(this.a, locationManager, true);
            if (System.currentTimeMillis() - (locationA != null ? locationA.getTime() : 0L) < WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS) {
                StringBuilder sb = new StringBuilder();
                sb.append("need not restart gpslocation,the time with last:");
                sb.append(System.currentTimeMillis() - (locationA != null ? locationA.getTime() : 0L));
                Logger.dd("CustomGeofenAction", sb.toString());
                a(locationA);
                return;
            }
            this.f345g = null;
            if (this.c.isProviderEnabled("gps")) {
                this.f345g = "gps";
            } else if (this.c.isProviderEnabled("network")) {
                this.f345g = "network";
            }
            Logger.d("CustomGeofenAction", "provider " + this.f345g);
            if (TextUtils.isEmpty(this.f345g)) {
                Logger.dd("CustomGeofenAction", "not gps nor network provider,stop scan geofence");
                return;
            }
            this.f348j.set(true);
            this.c.requestLocationUpdates(this.f345g, ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS, 0.0f, this.f347i);
            this.d.sendEmptyMessageDelayed(1001, this.f);
        } catch (SecurityException unused) {
            str = "No suitable permission when get last known location!";
            Logger.ww("CustomGeofenAction", str);
        } catch (Throwable th) {
            str = "The provider is illegal argument!" + th;
            Logger.ww("CustomGeofenAction", str);
        }
    }

    @Override // cn.jpush.android.b.c
    public synchronized void b() {
        boolean zGeoEnable = JCoreHelper.geoEnable(this.a);
        Logger.dd("CustomGeofenAction", "start listen geofence lbsEnable=" + zGeoEnable);
        if (!zGeoEnable) {
            Logger.ww("CustomGeofenAction", "lbs is disable!");
            return;
        }
        if (this.f346h) {
            Logger.ii("CustomGeofenAction", "geofence is running!");
            return;
        }
        if (e.a().c() == 0) {
            Logger.dd("CustomGeofenAction", "No geofence,not need listen");
            return;
        }
        if (this.d == null) {
            c();
        }
        b(0L);
        this.f346h = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(long j2) {
        Logger.dd("CustomGeofenAction", "Scan geofence after " + j2 + "ms");
        Handler handler = this.d;
        if (handler == null) {
            return;
        }
        if (handler.hasMessages(1000)) {
            this.d.removeMessages(1000);
        }
        this.d.sendEmptyMessageDelayed(1000, j2);
    }

    private void c(b bVar) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        bVar.o = jCurrentTimeMillis;
        Date date = new Date(jCurrentTimeMillis);
        String str = n.a("yyyy-DDD").format(date);
        if (str.equals(bVar.r)) {
            bVar.s++;
        } else {
            bVar.r = str;
            bVar.s = 1;
        }
        String str2 = n.a("yyyy-ww").format(date);
        if (str2.equals(bVar.p)) {
            bVar.q++;
        } else {
            bVar.p = str2;
            bVar.q = 1;
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0059  */
    /* JADX WARN: Code duplicated, block: B:33:0x009e  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c2  */
    private boolean d(b bVar) {
        StringBuilder sb;
        int i2;
        String string;
        if (bVar.o <= 0) {
            return true;
        }
        if (bVar.d) {
            if (bVar.n <= 0 && bVar.c.equals("inside")) {
                bVar.n = 3600;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            int i3 = bVar.n;
            if (i3 > 0) {
                long j2 = bVar.o;
                if (j2 <= 0 || jCurrentTimeMillis >= j2 + ((long) (i3 * 1000))) {
                    if (bVar.m > 0 || TextUtils.isEmpty(bVar.r)) {
                        if (bVar.l > 0 && !TextUtils.isEmpty(bVar.p)) {
                            if (bVar.p.equals(n.a("yyyy-ww").format(new Date(jCurrentTimeMillis))) && bVar.q >= bVar.l) {
                                sb = new StringBuilder();
                                sb.append("this week already repeat enough:");
                                sb.append(bVar.q);
                                sb.append("/");
                                i2 = bVar.l;
                            }
                        }
                        return true;
                    }
                    if (!bVar.r.equals(n.a("yyyy-DDD").format(new Date(jCurrentTimeMillis))) || bVar.s < bVar.m) {
                        if (bVar.l > 0) {
                            if (bVar.p.equals(n.a("yyyy-ww").format(new Date(jCurrentTimeMillis)))) {
                                sb = new StringBuilder();
                                sb.append("this week already repeat enough:");
                                sb.append(bVar.q);
                                sb.append("/");
                                i2 = bVar.l;
                            }
                        }
                        return true;
                    }
                    sb = new StringBuilder();
                    sb.append("today already repeat enough:");
                    sb.append(bVar.s);
                    sb.append("/");
                    i2 = bVar.m;
                    sb.append(i2);
                } else {
                    sb = new StringBuilder();
                    sb.append("in ");
                    sb.append(bVar.n);
                    sb.append("s, can't repeat geofence");
                }
            } else {
                if (bVar.m > 0) {
                    if (bVar.l > 0) {
                        if (bVar.p.equals(n.a("yyyy-ww").format(new Date(jCurrentTimeMillis)))) {
                            sb = new StringBuilder();
                            sb.append("this week already repeat enough:");
                            sb.append(bVar.q);
                            sb.append("/");
                            i2 = bVar.l;
                        }
                    }
                    return true;
                }
                if (bVar.l > 0) {
                    if (bVar.p.equals(n.a("yyyy-ww").format(new Date(jCurrentTimeMillis)))) {
                        sb = new StringBuilder();
                        sb.append("this week already repeat enough:");
                        sb.append(bVar.q);
                        sb.append("/");
                        i2 = bVar.l;
                    }
                }
                return true;
                sb.append(i2);
            }
            string = sb.toString();
        } else {
            string = "can't repeat geofence";
        }
        Logger.dd("CustomGeofenAction", string);
        return false;
    }

    @Override // cn.jpush.android.b.c
    public synchronized void a() {
        try {
            Logger.dd("CustomGeofenAction", "geofence size:" + e.a().c());
            Logger.dd("CustomGeofenAction", "stop listen geofence");
            if (this.f346h) {
                Handler handler = this.d;
                if (handler != null) {
                    handler.removeMessages(1000);
                }
                this.f346h = false;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // cn.jpush.android.b.c
    public void a(long j2) {
        Logger.dd("CustomGeofenAction", "Set geofence interval " + j2);
        this.e = j2;
        this.b = j2;
        cn.jpush.android.cache.a.b(this.a, j2);
    }

    @Override // cn.jpush.android.b.c
    public void b(b bVar) {
        Logger.dd("CustomGeofenAction", "Geofence delete success, id=" + bVar.a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Location location) {
        boolean z;
        Logger.dd("CustomGeofenAction", "current location:" + location);
        Handler handler = this.d;
        if (handler != null && handler.hasMessages(1001)) {
            this.d.removeMessages(1001);
        }
        if (location != null && e.a().c() > 0) {
            double longitude = location.getLongitude();
            double latitude = location.getLatitude();
            Iterator<Map.Entry<String, b>> it = e.a().b().entrySet().iterator();
            boolean z2 = false;
            while (it.hasNext()) {
                b value = it.next().getValue();
                if (value.e * 1000 <= System.currentTimeMillis()) {
                    Logger.dd("CustomGeofenAction", "Out of date geofence " + value.a);
                    it.remove();
                    e.a().a(value);
                } else {
                    Iterator<Map.Entry<String, b>> it2 = it;
                    double dA = n.a(longitude, latitude, value.f, value.f349g);
                    Logger.dd("CustomGeofenAction", value.a + " distance to center:" + dA);
                    long j2 = value.b;
                    String str = dA <= ((double) j2) ? "in" : "out";
                    if (Math.abs(dA - j2) < 1000.0d) {
                        z2 = true;
                    }
                    Logger.d("CustomGeofenAction", "lastStatus:" + value.f350h + ",currentStatus:" + str);
                    Logger.d("CustomGeofenAction", "geofence status :" + value.f350h + ",currentStatus:" + str + ",geoStatus:" + str);
                    if ((value.c.equals("inside") || !str.equals(value.f350h)) && !(value.c.equals("inside") && str == "out")) {
                        if ((value.c.equals("inside") || (value.f350h != null && str.equals(value.c))) && d(value)) {
                            c(value);
                            a(value, location);
                            cn.jpush.android.n.a.a(this.a, value.a().toString(), latitude, longitude);
                            if (!value.d) {
                                Logger.dd("CustomGeofenAction", "No repeat geofence " + value.a);
                                it2.remove();
                                e.a().a(value);
                            }
                        }
                        value.f350h = str;
                        z = false;
                        e.a().a(value.a, value.a(), false);
                    } else {
                        z = false;
                    }
                    it = it2;
                }
            }
            if (this.b == -1) {
                long j3 = z2 ? 180000 : 900000;
                if (this.e != j3) {
                    this.e = j3;
                    Logger.dd("CustomGeofenAction", "need update scan peroid to:" + this.e);
                    b(j3);
                }
            }
        }
    }

    @Override // cn.jpush.android.b.c
    public void a(b bVar) {
        Handler handler;
        Logger.dd("CustomGeofenAction", "Geofence create success, id=" + bVar.a);
        if (!this.f346h || (handler = this.d) == null) {
            return;
        }
        handler.sendEmptyMessage(AnalyticsListener.EVENT_LOAD_CANCELED);
    }

    @Override // cn.jpush.android.b.c
    public void a(b bVar, b bVar2) {
        Handler handler;
        if (bVar != null) {
            Logger.dd("CustomGeofenAction", "Geofence update success, id=" + bVar.a);
        }
        if (!this.f346h || (handler = this.d) == null) {
            return;
        }
        handler.sendEmptyMessage(AnalyticsListener.EVENT_LOAD_CANCELED);
    }
}
