package com.mathsolvenow.panda.app.web;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: PackagedH5Insets.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\u0000¨\u0006\u0005"}, d2 = {"packagedH5TopInsetCssPixels", "", "pixels", "density", "", "Solvely-v3.0.6-11.27.00.41_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPackagedH5Insets.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PackagedH5Insets.kt\ncom/mathsolvenow/panda/app/web/PackagedH5InsetsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,69:1\n1#2:70\n*E\n"})
public final class PackagedH5InsetsKt {
    public static final int packagedH5TopInsetCssPixels(int i, float f) {
        double dCoerceAtLeast = RangesKt.coerceAtLeast(i, 0);
        Float fValueOf = Float.valueOf(f);
        float fFloatValue = fValueOf.floatValue();
        if (Math.abs(fFloatValue) > Float.MAX_VALUE || fFloatValue <= 0.0f) {
            fValueOf = null;
        }
        return (int) Math.ceil(dCoerceAtLeast / ((double) (fValueOf != null ? fValueOf.floatValue() : 1.0f)));
    }
}
