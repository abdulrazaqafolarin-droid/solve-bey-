package com.bytedance.adsdk.oq.rhi;

import android.graphics.Path;
import android.graphics.PointF;
import com.bytedance.adsdk.oq.bob.oq.suf;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class csi {
    private static final PointF kq = new PointF();

    public static boolean bob(float f, float f2, float f3) {
        return f >= f2 && f <= f3;
    }

    public static float kq(float f, float f2, float f3) {
        return f + (f3 * (f2 - f));
    }

    private static int oq(int i, int i2) {
        int i3 = i / i2;
        return (((i ^ i2) >= 0) || i % i2 == 0) ? i3 : i3 - 1;
    }

    public static int kq(int i, int i2, float f) {
        return (int) (i + (f * (i2 - i)));
    }

    public static PointF kq(PointF pointF, PointF pointF2) {
        return new PointF(pointF.x + pointF2.x, pointF.y + pointF2.y);
    }

    public static float oq(float f, float f2, float f3) {
        return Math.max(f2, Math.min(f3, f));
    }

    public static void kq(suf sufVar, Path path) {
        path.reset();
        PointF pointFKq = sufVar.kq();
        path.moveTo(pointFKq.x, pointFKq.y);
        kq.set(pointFKq.x, pointFKq.y);
        for (int i = 0; i < sufVar.bob().size(); i++) {
            com.bytedance.adsdk.oq.bob.kq kqVar = sufVar.bob().get(i);
            PointF pointFKq2 = kqVar.kq();
            PointF pointFOq = kqVar.oq();
            PointF pointFBob = kqVar.bob();
            PointF pointF = kq;
            if (pointFKq2.equals(pointF) && pointFOq.equals(pointFBob)) {
                path.lineTo(pointFBob.x, pointFBob.y);
            } else {
                path.cubicTo(pointFKq2.x, pointFKq2.y, pointFOq.x, pointFOq.y, pointFBob.x, pointFBob.y);
            }
            pointF.set(pointFBob.x, pointFBob.y);
        }
        if (sufVar.oq()) {
            path.close();
        }
    }

    public static int kq(float f, float f2) {
        return kq((int) f, (int) f2);
    }

    private static int kq(int i, int i2) {
        return i - (i2 * oq(i, i2));
    }

    public static int kq(int i, int i2, int i3) {
        return Math.max(i2, Math.min(i3, i));
    }
}
