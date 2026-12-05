package cn.jpush.android.service;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import cn.jiguang.p.f;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class DaemonService extends Service {
    private static final String TAG = "DaemonService";

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        f.a(getApplicationContext(), intent != null ? intent.getExtras() : null, 2);
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        cn.jiguang.r.f.c(TAG, "action onCreate");
    }

    @Override // android.app.Service
    public void onDestroy() {
        cn.jiguang.r.f.c(TAG, "action onDestroy");
        super.onDestroy();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i2, int i3) {
        f.a(getApplicationContext(), intent != null ? intent.getExtras() : null, 1);
        return 2;
    }
}
