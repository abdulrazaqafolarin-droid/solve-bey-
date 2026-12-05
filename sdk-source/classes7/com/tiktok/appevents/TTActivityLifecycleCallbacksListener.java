package com.tiktok.appevents;

import androidx.annotation.NonNull;
import androidx.lifecycle.LifecycleOwner;
import com.tiktok.TikTokBusinessSdk;
import com.tiktok.iap.TTInAppPurchaseWrapper;
import com.tiktok.util.TTUtil;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
class TTActivityLifecycleCallbacksListener extends TTLifeCycleCallbacksAdapter {
    public static boolean d = false;
    public final TTAppEventLogger a;
    public long c = 0;
    public long b = System.currentTimeMillis();

    public TTActivityLifecycleCallbacksListener(TTAppEventLogger tTAppEventLogger) {
        this.a = tTAppEventLogger;
    }

    public static boolean a() {
        return d;
    }

    public final void b(@NonNull long j) {
        try {
            this.a.monitorMetric("background", TTUtil.getMetaWithTS(Long.valueOf(j)).put("latency", System.currentTimeMillis() - j), null);
        } catch (Exception unused) {
        }
    }

    public final void c(@NonNull long j) {
        try {
            this.a.monitorMetric("foreground", TTUtil.getMetaWithTS(Long.valueOf(j)).put("latency", System.currentTimeMillis() - j), null);
        } catch (Exception unused) {
        }
    }

    @Override // com.tiktok.appevents.TTLifeCycleCallbacksAdapter
    public void onDestroy(@NonNull LifecycleOwner lifecycleOwner) {
        this.a.J();
    }

    @Override // com.tiktok.appevents.TTLifeCycleCallbacksAdapter
    public void onPause(@NonNull LifecycleOwner lifecycleOwner) {
        c(this.b);
        this.c = System.currentTimeMillis();
        this.a.J();
        d = true;
        if (TikTokBusinessSdk.enableAutoIapTrack()) {
            TTInAppPurchaseWrapper.startBillingClient();
        }
    }

    @Override // com.tiktok.appevents.TTLifeCycleCallbacksAdapter
    public void onResume(@NonNull LifecycleOwner lifecycleOwner) {
        if (d) {
            b(this.c);
            this.b = System.currentTimeMillis();
            this.a.fetchGlobalConfig(0);
            this.a.H();
            this.a.j.c();
        }
        d = false;
    }

    @Override // com.tiktok.appevents.TTLifeCycleCallbacksAdapter
    public void onStop(@NonNull LifecycleOwner lifecycleOwner) {
        this.a.F();
        this.a.G();
    }
}
