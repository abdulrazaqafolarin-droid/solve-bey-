package cn.jiguang.commons.a;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Handler;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class hw {
    public static Intent a(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, String str, Handler handler, boolean z) {
        if (Build.VERSION.SDK_INT >= 33) {
            return context.getApplicationContext().registerReceiver(broadcastReceiver, intentFilter, str, handler, z ? 2 : 4);
        }
        return context.getApplicationContext().registerReceiver(broadcastReceiver, intentFilter, str, handler);
    }
}
