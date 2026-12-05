package com.afollestad.date.util;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import androidx.annotation.CheckResult;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.core.content.ContextCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: Util.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000e\u001a\u00020\r2\b\b\u0001\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ+\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0010\u001a\u00020\u00062\b\b\u0001\u0010\u0011\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0014\u001a\u00020\r2\b\b\u0001\u0010\u0011\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u000f¨\u0006\u0015"}, d2 = {"Lcom/afollestad/date/util/Util;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "selectedColor", "", "overColoredBackground", "Landroid/content/res/ColorStateList;", "createTextSelector", "(Landroid/content/Context;IZ)Landroid/content/res/ColorStateList;", "Landroid/graphics/drawable/Drawable;", "createCircularSelector", "(I)Landroid/graphics/drawable/Drawable;", "shapeRes", TtmlNode.ATTR_TTS_COLOR, "coloredDrawable", "(Landroid/content/Context;II)Landroid/graphics/drawable/Drawable;", CmcdData.Factory.OBJECT_TYPE_AUDIO_ONLY, "com.afollestad.date-picker"}, k = 1, mv = {1, 4, 0})
public final class Util {
    public static final Util INSTANCE = new Util();

    public static /* synthetic */ ColorStateList createTextSelector$default(Util util, Context context, int i2, boolean z, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            z = true;
        }
        return util.createTextSelector(context, i2, z);
    }

    public final Drawable a(@ColorInt int color) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColors(new int[]{color, color});
        return gradientDrawable;
    }

    @CheckResult
    @NotNull
    public final Drawable coloredDrawable(@NotNull Context context, @DrawableRes int shapeRes, @ColorInt int color) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Drawable drawable = ContextCompat.getDrawable(context, shapeRes);
        if (drawable == null) {
            Intrinsics.throwNpe();
        }
        drawable.setColorFilter(color, PorterDuff.Mode.SRC_IN);
        drawable.setAlpha(Color.alpha(color));
        Intrinsics.checkExpressionValueIsNotNull(drawable, "ContextCompat.getDrawabl… Color.alpha(color)\n    }");
        return drawable;
    }

    @CheckResult
    @NotNull
    public final Drawable createCircularSelector(@ColorInt int selectedColor) {
        Drawable drawableA = a(selectedColor);
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(selectedColor);
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_selected}, drawableA);
        return new RippleDrawable(colorStateListValueOf, stateListDrawable, drawableA);
    }

    @CheckResult
    @NotNull
    public final ColorStateList createTextSelector(@NotNull Context context, @ColorInt int selectedColor, boolean overColoredBackground) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        int[][] iArr = {new int[]{-16842910}, new int[]{R.attr.state_enabled, -16842913}, new int[]{R.attr.state_enabled, R.attr.state_selected}};
        int iResolveColor$default = ContextsKt.resolveColor$default(context, R.attr.textColorPrimaryDisableOnly, null, 2, null);
        int iResolveColor$default2 = ContextsKt.resolveColor$default(context, R.attr.textColorPrimary, null, 2, null);
        if (overColoredBackground) {
            selectedColor = ColorsKt.isColorDark$default(selectedColor, 0.0d, 1, null) ? -1 : -16777216;
        }
        return new ColorStateList(iArr, new int[]{iResolveColor$default, iResolveColor$default2, selectedColor});
    }
}
