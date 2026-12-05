package cn.jiguang.commons.a;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import androidx.media3.exoplayer.DefaultRenderersFactory;
import com.applovin.sdk.AppLovinEventTypes;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class gt {
    private static volatile o a;
    private static volatile long b;

    public static o a() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (a != null && jCurrentTimeMillis - b < DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS) {
            return a;
        }
        o oVarB = b();
        a = oVarB;
        b = jCurrentTimeMillis;
        return oVarB;
    }

    private static o b() {
        int i2;
        o oVar = new o();
        try {
            Context contextA = gy.a();
            if (contextA == null) {
                di.d("BatteryUtils", "Context null, cannot get battery info");
                return oVar;
            }
            IntentFilter intentFilter = new IntentFilter("android.intent.action.BATTERY_CHANGED");
            Intent intentRegisterReceiver = Build.VERSION.SDK_INT >= 33 ? contextA.getApplicationContext().registerReceiver(null, intentFilter, 4) : contextA.getApplicationContext().registerReceiver(null, intentFilter);
            if (intentRegisterReceiver == null) {
                di.d("BatteryUtils", "Failed to get battery status intent");
                return oVar;
            }
            int intExtra = intentRegisterReceiver.getIntExtra(AppLovinEventTypes.USER_COMPLETED_LEVEL, -1);
            int intExtra2 = intentRegisterReceiver.getIntExtra("scale", -1);
            if (intExtra == -1 || intExtra2 == -1 || intExtra2 <= 0) {
                oVar.a = -1;
            } else {
                oVar.a = Math.round((intExtra * 100.0f) / intExtra2);
            }
            oVar.b = intExtra2;
            int intExtra3 = intentRegisterReceiver.getIntExtra("status", -1);
            if (intExtra3 == 1) {
                i2 = 0;
            } else if (intExtra3 != 2) {
                i2 = 3;
                if (intExtra3 == 3 || intExtra3 == 4) {
                    i2 = 1;
                } else if (intExtra3 != 5) {
                    i2 = -1;
                }
            } else {
                i2 = 2;
            }
            oVar.c = i2;
            int intExtra4 = intentRegisterReceiver.getIntExtra("temperature", -1);
            if (intExtra4 == -1) {
                intExtra4 = -1;
            }
            oVar.d = intExtra4;
            int intExtra5 = intentRegisterReceiver.getIntExtra("voltage", -1);
            if (intExtra5 == -1) {
                intExtra5 = -1;
            }
            oVar.e = intExtra5;
            oVar.f = intExtra3 == 2 || intExtra3 == 5;
            int intExtra6 = intentRegisterReceiver.getIntExtra("plugged", -1);
            oVar.f182g = intExtra6 == 1 || intExtra6 == 2 || intExtra6 == 4;
            oVar.f183h = intExtra6;
            return oVar;
        } catch (Throwable th) {
            di.e("BatteryUtils", "Error fetching battery info: " + th.getMessage());
        }
    }
}
