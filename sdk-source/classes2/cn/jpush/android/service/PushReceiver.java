package cn.jpush.android.service;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import cn.jiguang.api.JCoreManager;
import cn.jiguang.internal.JConstants;
import cn.jiguang.q.h;
import cn.jiguang.q.i;
import cn.jiguang.r.f;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class PushReceiver extends BroadcastReceiver {
    private static final String TAG = "PushReceiver";

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        try {
            if (h.b()) {
                f.d(TAG, "[key-step]Your sdk is disabled already, no receiver task can be handled.");
                return;
            }
            if (i.a()) {
                f.d(TAG, "[key-step]Your sdk is limited already, no receiver task can be handled.");
                return;
            }
            f.c(TAG, "onReceive:" + intent.getAction());
            if (!JConstants.isCallInit.get()) {
                f.d(TAG, "please call init");
            } else {
                JCoreManager.onEvent(context.getApplicationContext(), intent.getStringExtra("sdktype"), 31, null, null, intent);
            }
        } catch (Throwable unused) {
        }
    }
}
