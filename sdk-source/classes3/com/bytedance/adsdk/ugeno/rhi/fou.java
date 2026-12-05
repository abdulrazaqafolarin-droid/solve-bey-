package com.bytedance.adsdk.ugeno.rhi;

import java.util.Collection;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class fou {
    public static int kq(boolean z2, int i, int i2) {
        if (i2 == 0 || !z2) {
            return i;
        }
        int i3 = i - 512;
        int iAbs = Math.abs(i3) % i2;
        return (i3 >= 0 || iAbs == 0) ? iAbs : i2 - iAbs;
    }

    public static boolean kq(int i, Collection<?> collection) {
        return i >= 0 && i < collection.size();
    }
}
