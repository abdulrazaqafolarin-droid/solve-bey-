package com.bytedance.sdk.openadsdk.core.settings;

import android.util.Log;
import com.bytedance.sdk.component.utils.fax;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class rjo {
    private static final AtomicInteger kq = new AtomicInteger(1);

    public static boolean kq() {
        return kq.get() == 1;
    }

    public static void kq(int i) {
        boolean z2 = true;
        if (i == 1 || i == 2) {
            try {
                AtomicInteger atomicInteger = kq;
                if (atomicInteger.get() != i) {
                    try {
                        atomicInteger.set(i);
                    } catch (Throwable th) {
                        th = th;
                        fax.bob("SdkSwitch", th.getMessage());
                    }
                } else {
                    z2 = false;
                }
            } catch (Throwable th2) {
                th = th2;
                z2 = false;
            }
            if (z2) {
                Log.e("SdkSwitch", "switch status changed: " + kq());
                if (kq()) {
                    com.bytedance.sdk.openadsdk.fou.kq.oq.oq();
                } else {
                    com.bytedance.sdk.openadsdk.fou.kq.oq.bob();
                }
            }
        }
    }
}
