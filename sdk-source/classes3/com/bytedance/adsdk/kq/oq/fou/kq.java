package com.bytedance.adsdk.kq.oq.fou;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public enum kq implements csi {
    TRUE,
    FALSE,
    NULL;

    private static final Map<String, kq> fou = new HashMap(128);

    static {
        for (kq kqVar : values()) {
            fou.put(kqVar.name().toLowerCase(), kqVar);
        }
    }

    public static kq kq(String str) {
        return fou.get(str.toLowerCase());
    }
}
