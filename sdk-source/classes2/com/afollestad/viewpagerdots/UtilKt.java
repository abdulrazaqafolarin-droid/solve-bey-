package com.afollestad.viewpagerdots;

import android.graphics.drawable.Drawable;
import androidx.annotation.ColorInt;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.media3.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: Util.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
@Metadata(bv = {1, 0, 2}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u001a\u0016\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\b\b\u0001\u0010\u0002\u001a\u00020\u0003H\u0000¨\u0006\u0004"}, d2 = {"tint", "Landroid/graphics/drawable/Drawable;", TtmlNode.ATTR_TTS_COLOR, "", BuildConfig.APPLICATION_ID}, k = 2, mv = {1, 1, 11})
public final class UtilKt {
    @NotNull
    public static final Drawable tint(@NotNull Drawable drawable, @ColorInt int i2) {
        Intrinsics.checkParameterIsNotNull(drawable, "$receiver");
        Drawable drawableWrap = DrawableCompat.wrap(drawable);
        DrawableCompat.setTint(drawableWrap, i2);
        Intrinsics.checkExpressionValueIsNotNull(drawableWrap, "wrapped");
        return drawableWrap;
    }
}
