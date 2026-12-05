package com.airbnb.lottie.utils;

import androidx.media3.extractor.ogg.OggPageHeader;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class GammaEvaluator {
    public static float a(float f) {
        return f <= 0.04045f ? f / 12.92f : (float) Math.pow((f + 0.055f) / 1.055f, 2.4000000953674316d);
    }

    public static float b(float f) {
        return f <= 0.0031308f ? f * 12.92f : (float) ((Math.pow(f, 0.4166666567325592d) * 1.0549999475479126d) - 0.054999999701976776d);
    }

    public static int evaluate(float f, int i2, int i3) {
        if (i2 == i3) {
            return i2;
        }
        float f2 = ((i2 >> 24) & OggPageHeader.MAX_SEGMENT_COUNT) / 255.0f;
        float f3 = ((i2 >> 16) & OggPageHeader.MAX_SEGMENT_COUNT) / 255.0f;
        float f4 = ((i2 >> 8) & OggPageHeader.MAX_SEGMENT_COUNT) / 255.0f;
        float f5 = (i2 & OggPageHeader.MAX_SEGMENT_COUNT) / 255.0f;
        float f6 = ((i3 >> 24) & OggPageHeader.MAX_SEGMENT_COUNT) / 255.0f;
        float f7 = ((i3 >> 16) & OggPageHeader.MAX_SEGMENT_COUNT) / 255.0f;
        float f8 = ((i3 >> 8) & OggPageHeader.MAX_SEGMENT_COUNT) / 255.0f;
        float f9 = (i3 & OggPageHeader.MAX_SEGMENT_COUNT) / 255.0f;
        float fA = a(f3);
        float fA2 = a(f4);
        float fA3 = a(f5);
        float fA4 = a(f7);
        float f10 = f2 + ((f6 - f2) * f);
        float fA5 = fA2 + ((a(f8) - fA2) * f);
        float fA6 = fA3 + (f * (a(f9) - fA3));
        return (Math.round(b(fA + ((fA4 - fA) * f)) * 255.0f) << 16) | (Math.round(f10 * 255.0f) << 24) | (Math.round(b(fA5) * 255.0f) << 8) | Math.round(b(fA6) * 255.0f);
    }
}
