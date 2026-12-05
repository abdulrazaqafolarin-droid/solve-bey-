package cn.jiguang.commons.a;

import android.location.Location;
import android.location.LocationListener;
import android.os.Bundle;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class hl implements LocationListener {
    final /* synthetic */ CountDownLatch a;
    final /* synthetic */ hk b;

    public hl(hk hkVar, CountDownLatch countDownLatch) {
        this.b = hkVar;
        this.a = countDownLatch;
    }

    @Override // android.location.LocationListener
    public final void onLocationChanged(Location location) {
        try {
            hk hkVar = this.b;
            r rVarA = hk.a(location);
            if (rVarA != null) {
                this.b.b(rVarA);
                di.a("LocationUtils", "loc:callback:ok:" + location.getProvider());
            }
        } catch (Throwable th) {
            try {
                di.d("LocationUtils", "loc:callback:err:" + th.getMessage());
            } finally {
                hk hkVar2 = this.b;
                hk.a(this.a);
            }
        }
    }

    @Override // android.location.LocationListener
    public final void onProviderDisabled(String str) {
        di.d("LocationUtils", "loc:provider_disabled:" + str);
        hk hkVar = this.b;
        hk.a(this.a);
    }

    @Override // android.location.LocationListener
    public final void onStatusChanged(String str, int i2, Bundle bundle) {
        if (i2 == 0) {
            di.d("LocationUtils", "loc:provider_out:" + str);
            hk hkVar = this.b;
            hk.a(this.a);
        }
    }

    @Override // android.location.LocationListener
    public final void onProviderEnabled(String str) {
    }
}
