package com.bytedance.adsdk.oq.rhi;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class oq {
    private static float kq(float f) {
        return f <= 0.0031308f ? f * 12.92f : (float) ((Math.pow(f, 0.4166666567325592d) * 1.0549999475479126d) - 0.054999999701976776d);
    }

    private static float oq(float f) {
        return f <= 0.04045f ? f / 12.92f : (float) Math.pow((f + 0.055f) / 1.055f, 2.4000000953674316d);
    }

    public static int kq(float f, int i, int i2) {
        if (i == i2) {
            return i;
        }
        float f2 = ((i >> 24) & 255) / 255.0f;
        float fOq = oq(((i >> 16) & 255) / 255.0f);
        float fOq2 = oq(((i >> 8) & 255) / 255.0f);
        float fOq3 = oq((i & 255) / 255.0f);
        float fOq4 = oq(((i2 >> 16) & 255) / 255.0f);
        float f3 = f2 + (((((i2 >> 24) & 255) / 255.0f) - f2) * f);
        float fOq5 = fOq2 + ((oq(((i2 >> 8) & 255) / 255.0f) - fOq2) * f);
        float fOq6 = fOq3 + (f * (oq((i2 & 255) / 255.0f) - fOq3));
        return (Math.round(kq(fOq + ((fOq4 - fOq) * f)) * 255.0f) << 16) | (Math.round(f3 * 255.0f) << 24) | (Math.round(kq(fOq5) * 255.0f) << 8) | Math.round(kq(fOq6) * 255.0f);
    }
}
