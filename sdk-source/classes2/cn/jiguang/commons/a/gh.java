package cn.jiguang.commons.a;

import android.content.Context;
import android.location.GnssStatus;
import android.location.GpsStatus;
import android.location.Location;
import android.location.LocationManager;
import android.os.Handler;
import android.os.HandlerThread;
import com.azure.core.util.polling.implementation.PollingConstants;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class gh {
    private final AtomicReference<Location> a;
    private final AtomicReference<t> b;
    private final AtomicLong c;
    private final AtomicLong d;
    private final AtomicInteger e;
    private final AtomicBoolean f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final AtomicReference<LocationManager> f146g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private HandlerThread f147h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private volatile Handler f148i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private GnssStatus.Callback f149j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private GpsStatus.Listener f150k;

    private gh() {
        this.a = new AtomicReference<>();
        this.b = new AtomicReference<>();
        this.c = new AtomicLong(0L);
        this.d = new AtomicLong(0L);
        this.e = new AtomicInteger(0);
        this.f = new AtomicBoolean(false);
        this.f146g = new AtomicReference<>();
    }

    public static gh a() {
        return gi.a;
    }

    private synchronized void c() {
        HandlerThread handlerThread = this.f147h;
        if (handlerThread != null) {
            handlerThread.quit();
            this.f147h = null;
            this.f148i = null;
        }
    }

    private synchronized void d() {
        try {
            Handler handler = this.f148i;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
            }
            if (f() && this.f149j != null) {
                e().unregisterGnssStatusCallback(this.f149j);
                this.f149j = null;
            } else if (this.f150k != null) {
                e().removeGpsStatusListener(this.f150k);
                this.f150k = null;
            }
            this.f.set(false);
        } catch (Throwable th) {
            try {
                di.d("GpsStatusManager", "stop gps err:" + th.getMessage());
            } finally {
                this.f.set(false);
            }
        }
    }

    private LocationManager e() {
        Context contextA;
        LocationManager locationManager = this.f146g.get();
        if (locationManager != null || (contextA = gy.a()) == null) {
            return locationManager;
        }
        LocationManager locationManager2 = (LocationManager) contextA.getSystemService(PollingConstants.LOCATION_LOWER_CASE);
        this.f146g.set(locationManager2);
        return locationManager2;
    }

    private static boolean f() {
        return true;
    }

    public final void b() {
        d();
        c();
    }

    public /* synthetic */ gh(byte b) {
        this();
    }
}
