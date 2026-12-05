package com.bytedance.sdk.openadsdk.component.reward;

import android.content.Context;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class fax {
    private static final Map<Integer, kq<?, ?>> kq = new ConcurrentHashMap();

    public static kq<?, ?> kq(Context context, int i) {
        kq<?, ?> kqVarOq;
        Map<Integer, kq<?, ?>> map = kq;
        kq<?, ?> kqVar = map.get(Integer.valueOf(i));
        if (kqVar != null) {
            return kqVar;
        }
        synchronized (fax.class) {
            try {
                kq<?, ?> kqVar2 = map.get(Integer.valueOf(i));
                if (kqVar2 == null) {
                    kqVarOq = oq(context, i);
                    map.put(Integer.valueOf(i), kqVarOq);
                } else {
                    kqVarOq = kqVar2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return kqVarOq;
    }

    private static kq<?, ?> oq(Context context, int i) {
        if (i == 7) {
            return new sns(context);
        }
        if (i == 8) {
            return new rjo(context);
        }
        throw new IllegalArgumentException("Unsupported ad type: ".concat(String.valueOf(i)));
    }
}
