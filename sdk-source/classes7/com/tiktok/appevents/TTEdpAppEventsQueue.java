package com.tiktok.appevents;

import com.tiktok.TikTokBusinessSdk;
import com.tiktok.util.TTUtil;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
class TTEdpAppEventsQueue {
    public static String a = "com.tiktok.appevents.TTEdpAppEventsQueue";
    public static List<TTAppEvent> b = new ArrayList();

    public static synchronized void a(TTAppEvent tTAppEvent) {
        TTUtil.checkThread(a);
        b.add(tTAppEvent);
        d();
    }

    public static synchronized void b() {
        try {
            TTUtil.checkThread(a);
            b = new ArrayList();
            d();
        } catch (Throwable unused) {
        }
    }

    public static synchronized List<TTAppEvent> c() {
        List<TTAppEvent> list;
        list = b;
        b = new ArrayList();
        d();
        return list;
    }

    public static void d() {
        TikTokBusinessSdk.MemoryListener memoryListener = TikTokBusinessSdk.memoryListener;
        if (memoryListener != null) {
            memoryListener.onMemoryChange(b.size());
        }
        if (TikTokBusinessSdk.nextTimeFlushListener != null) {
            TikTokBusinessSdk.nextTimeFlushListener.thresholdLeft(100, Math.max(100 - e(), 0));
        }
    }

    public static synchronized int e() {
        return b.size();
    }
}
