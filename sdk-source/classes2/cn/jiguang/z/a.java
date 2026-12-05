package cn.jiguang.z;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import cn.jpush.android.service.AlarmReceiver;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class a {
    public static void a(Context context) {
        Context contextA = cn.jiguang.ar.d.a(context);
        if (Build.VERSION.SDK_INT >= 31) {
            cn.jiguang.r.f.c("AlarmHelper", "sdk is android 12, return");
            return;
        }
        try {
            ((AlarmManager) contextA.getSystemService("alarm")).cancel(PendingIntent.getBroadcast(contextA, 0, new Intent(contextA, (Class<?>) AlarmReceiver.class), 67108864));
        } catch (Throwable unused) {
            cn.jiguang.r.f.i("AlarmHelper", "Cancel heartbeat alarm failed.");
        }
    }

    public static void b(Context context) {
        String str;
        Context contextA = cn.jiguang.ar.d.a(context);
        if (Build.VERSION.SDK_INT >= 31) {
            str = "sdk is android 12, return";
        } else {
            if (cn.jiguang.ar.b.b(contextA)) {
                h.b().f();
                long jI = h.b().i() * 1000;
                long jCurrentTimeMillis = System.currentTimeMillis() + jI;
                cn.jiguang.r.f.f("AlarmHelper", "Reset heartbeat alarm, wait " + jI + "ms.");
                try {
                    ((AlarmManager) contextA.getSystemService("alarm")).setWindow(0, jCurrentTimeMillis, 0L, PendingIntent.getBroadcast(contextA, 0, new Intent(contextA, (Class<?>) AlarmReceiver.class), 67108864));
                    return;
                } catch (Throwable th) {
                    cn.jiguang.r.f.j("AlarmHelper", "can't trigger alarm cause by exception:" + th);
                    return;
                }
            }
            str = "auto wakeup is closed";
        }
        cn.jiguang.r.f.c("AlarmHelper", str);
    }
}
