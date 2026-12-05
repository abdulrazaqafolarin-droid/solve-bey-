package com.bytedance.sdk.openadsdk.utils;

import java.lang.ref.SoftReference;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class oq {
    private static Boolean bob;
    public static SoftReference<com.bytedance.sdk.openadsdk.core.model.uml> kq;
    private static Boolean oq;

    public static com.bytedance.sdk.openadsdk.core.model.uml bob() {
        SoftReference<com.bytedance.sdk.openadsdk.core.model.uml> softReference = kq;
        if (softReference != null) {
            return softReference.get();
        }
        return null;
    }

    public static boolean kq() {
        try {
            if (oq == null) {
                boolean z2 = true;
                if (com.bytedance.sdk.openadsdk.jhe.kq.kq("enable_get_ad_new", 0) != 1) {
                    z2 = false;
                }
                oq = Boolean.valueOf(z2);
            }
            return oq.booleanValue();
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean oq() {
        try {
            if (bob == null) {
                boolean z2 = true;
                if (com.bytedance.sdk.openadsdk.jhe.kq.kq("iv_rv_load_show_new", 0) != 1) {
                    z2 = false;
                }
                bob = Boolean.valueOf(z2);
            }
            return bob.booleanValue();
        } catch (Throwable unused) {
            return false;
        }
    }

    public static void kq(com.bytedance.sdk.openadsdk.core.model.uml umlVar) {
        if (umlVar == null) {
            return;
        }
        kq = new SoftReference<>(umlVar);
    }
}
