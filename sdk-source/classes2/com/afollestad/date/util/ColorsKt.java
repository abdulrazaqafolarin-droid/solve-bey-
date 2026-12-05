package com.afollestad.date.util;

import android.graphics.Color;
import androidx.annotation.ColorInt;
import androidx.media3.extractor.ogg.OggPageHeader;
import kotlin.Metadata;

/* JADX INFO: compiled from: Colors.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\u001a\u0016\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\b\u0002\u0010\u0003\u001a\u00020\u0004H\u0000\u001a\u0014\u0010\u0005\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\b"}, d2 = {"isColorDark", "", "", "threshold", "", "withAlpha", "alpha", "", "com.afollestad.date-picker"}, k = 2, mv = {1, 1, 15})
public final class ColorsKt {
    public static final boolean isColorDark(int i2, double d) {
        return i2 != 0 && ((double) 1) - ((((((double) Color.red(i2)) * 0.299d) + (((double) Color.green(i2)) * 0.587d)) + (((double) Color.blue(i2)) * 0.114d)) / ((double) OggPageHeader.MAX_SEGMENT_COUNT)) >= d;
    }

    public static /* synthetic */ boolean isColorDark$default(int i2, double d, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            d = 0.5d;
        }
        return isColorDark(i2, d);
    }

    @ColorInt
    public static final int withAlpha(int i2, float f) {
        return Color.argb((int) (OggPageHeader.MAX_SEGMENT_COUNT * f), Color.red(i2), Color.green(i2), Color.blue(i2));
    }
}
