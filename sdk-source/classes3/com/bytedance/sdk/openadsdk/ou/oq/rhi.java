package com.bytedance.sdk.openadsdk.ou.oq;

import android.view.View;
import com.bytedance.sdk.openadsdk.core.xn;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class rhi {
    public static boolean kq(View view, int i) {
        return kq(view, false, i);
    }

    public static boolean kq(View view, boolean z2, int i) {
        if (view == null) {
            return false;
        }
        return xn.kq(view, z2 ? 30 : 50, i, false);
    }
}
