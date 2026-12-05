package com.bytedance.sdk.openadsdk.core;

import android.graphics.Rect;
import android.view.View;
import com.bytedance.sdk.openadsdk.utils.bss;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class xn {
    private static int bob(View view, int i) {
        if (i == 3) {
            return bss.csi(view.getContext().getApplicationContext()) / 2;
        }
        return 20;
    }

    private static boolean kq(View view, int i) {
        float fKq = kq(view);
        return fKq > 0.0f && fKq >= ((float) i) / 100.0f;
    }

    private static boolean oq(View view) {
        return view != null && view.isShown();
    }

    public static float kq(View view) {
        if (view != null) {
            try {
                if (view.getVisibility() == 0 && view.getParent() != null) {
                    Rect rect = new Rect();
                    if (!view.getGlobalVisibleRect(rect)) {
                        return -1.0f;
                    }
                    long jHeight = ((long) rect.height()) * ((long) rect.width());
                    long height = ((long) view.getHeight()) * ((long) view.getWidth());
                    if (height <= 0) {
                        return -1.0f;
                    }
                    return jHeight / height;
                }
            } catch (Throwable unused) {
            }
        }
        return -1.0f;
    }

    private static int oq(View view, int i) {
        if (i == 3) {
            return (int) (((double) bss.bob(view.getContext().getApplicationContext())) * 0.7d);
        }
        return 20;
    }

    private static int oq(View view, int i, int i2, boolean z2) throws Throwable {
        if (view.getWindowVisibility() != 0) {
            return 4;
        }
        if (!oq(view)) {
            return 1;
        }
        if (kq(view, i2, z2)) {
            return !kq(view, i) ? 3 : 0;
        }
        return 6;
    }

    private static boolean kq(View view, int i, boolean z2) {
        int iOq = oq(view, i);
        int iBob = bob(view, i);
        if (i == 1 && z2) {
            return view.getWidth() > 0 && view.getHeight() > 0;
        }
        return view.getWidth() >= iOq && view.getHeight() >= iBob;
    }

    public static boolean kq(View view, int i, int i2, boolean z2) {
        if (i2 == 1) {
            while (view != null) {
                try {
                    if (view.getVisibility() != 0) {
                        return false;
                    }
                    if ((view instanceof com.bytedance.sdk.openadsdk.core.dgq.fax) || (view instanceof com.bytedance.sdk.openadsdk.core.fou.fou)) {
                        break;
                    }
                    view = (View) view.getParent();
                } catch (Throwable unused) {
                }
            }
            if (z2) {
                i = 0;
            }
        }
        return oq(view, i, i2, z2) == 0;
    }
}
