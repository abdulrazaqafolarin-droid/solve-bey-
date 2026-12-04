package com.mathsolvenow.libbaseimpl.util;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.preference.PreferenceManager;
import android.view.View;
import android.widget.ProgressBar;
import androidx.core.content.ContextCompat;
import com.kingja.loadsir.core.LoadService;
import com.kingja.loadsir.core.Transport;
import com.mathsolvenow.libbaseimpl.R;
import com.mathsolvenow.libbaseimpl.util.SettingUtil;
import com.mathsolvenow.libbaseimpl.weight.loadCallBack.LoadingCallback;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: SettingUtil.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0005J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u0005J\u0016\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u0005J\u001e\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\u001e\u0010\u0013\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0005J\u000e\u0010\u0016\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0005J\u001c\u0010\u0017\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00052\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00010\u0019¨\u0006\u001a"}, d2 = {"Lcom/mathsolvenow/libbaseimpl/util/SettingUtil;", "", "<init>", "()V", "getColor", "", "context", "Landroid/content/Context;", "setColor", "", TtmlNode.ATTR_TTS_COLOR, "getOneColorStateList", "Landroid/content/res/ColorStateList;", "setShapColor", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Landroid/view/View;", "", "orientation", "Landroid/graphics/drawable/GradientDrawable$Orientation;", "setSelectorColor", "yesColor", "noColor", "translucentColor", "setLoadingColor", "loadsir", "Lcom/kingja/loadsir/core/LoadService;", "libbaseimpl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SettingUtil {

    @NotNull
    public static final SettingUtil INSTANCE = new SettingUtil();

    private SettingUtil() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setLoadingColor$lambda$0(int i, Context context, View view) {
        int i2 = R.id.loading_progress;
        ((ProgressBar) view.findViewById(i2)).setIndeterminateTintMode(PorterDuff.Mode.SRC_ATOP);
        ((ProgressBar) view.findViewById(i2)).setIndeterminateTintList(INSTANCE.getOneColorStateList(i));
    }

    public final int getColor(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
        int color = ContextCompat.getColor(context, R.color.colorPrimary);
        int i = defaultSharedPreferences.getInt(TtmlNode.ATTR_TTS_COLOR, color);
        return (i == 0 || Color.alpha(i) == 255) ? i : color;
    }

    @NotNull
    public final ColorStateList getOneColorStateList(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new ColorStateList(new int[][]{new int[0]}, new int[]{getColor(context)});
    }

    public final void setColor(@NotNull Context context, int color) {
        Intrinsics.checkNotNullParameter(context, "context");
        PreferenceManager.getDefaultSharedPreferences(context).edit().putInt(TtmlNode.ATTR_TTS_COLOR, color).apply();
    }

    public final void setLoadingColor(final int color, @NotNull LoadService<Object> loadsir) {
        Intrinsics.checkNotNullParameter(loadsir, "loadsir");
        loadsir.setCallBack(LoadingCallback.class, new Transport() { // from class: t0.a
            @Override // com.kingja.loadsir.core.Transport
            public final void order(Context context, View view) {
                SettingUtil.setLoadingColor$lambda$0(color, context, view);
            }
        });
    }

    public final void setSelectorColor(@NotNull View view, int yesColor, int noColor) {
        Intrinsics.checkNotNullParameter(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        Drawable background = view.getBackground();
        Intrinsics.checkNotNull(background, "null cannot be cast to non-null type android.graphics.drawable.StateListDrawable");
        StateListDrawable stateListDrawable = (StateListDrawable) background;
        try {
            Method declaredMethod = StateListDrawable.class.getDeclaredMethod("getStateCount", null);
            Class cls = Integer.TYPE;
            Method declaredMethod2 = StateListDrawable.class.getDeclaredMethod("getStateSet", cls);
            Method declaredMethod3 = StateListDrawable.class.getDeclaredMethod("getStateDrawable", cls);
            Object objInvoke = declaredMethod.invoke(stateListDrawable, null);
            Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = ((Integer) objInvoke).intValue();
            for (int i = 0; i < iIntValue; i++) {
                Object objInvoke2 = declaredMethod2.invoke(stateListDrawable, Integer.valueOf(i));
                Intrinsics.checkNotNull(objInvoke2, "null cannot be cast to non-null type kotlin.IntArray");
                int[] iArr = (int[]) objInvoke2;
                if (iArr.length == 0) {
                    Object objInvoke3 = declaredMethod3.invoke(stateListDrawable, Integer.valueOf(i));
                    Intrinsics.checkNotNull(objInvoke3, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
                    ((GradientDrawable) objInvoke3).setColor(yesColor);
                } else {
                    int length = iArr.length;
                    for (int i2 = 0; i2 < length; i2++) {
                        Object objInvoke4 = declaredMethod3.invoke(stateListDrawable, Integer.valueOf(i));
                        Intrinsics.checkNotNull(objInvoke4, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
                        ((GradientDrawable) objInvoke4).setColor(noColor);
                    }
                }
            }
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        } catch (NoSuchMethodException e2) {
            e2.printStackTrace();
        } catch (InvocationTargetException e3) {
            e3.printStackTrace();
        }
    }

    public final void setShapColor(@NotNull View view, int color) {
        Intrinsics.checkNotNullParameter(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        Drawable background = view.getBackground();
        Intrinsics.checkNotNull(background, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
        ((GradientDrawable) background).setColor(color);
    }

    public final int translucentColor(int color) {
        return Color.argb(MathKt.roundToInt(Color.alpha(color) * 0.5f), Color.red(color), Color.green(color), Color.blue(color));
    }

    public final void setShapColor(@NotNull View view, @NotNull int[] color, @NotNull GradientDrawable.Orientation orientation) {
        Intrinsics.checkNotNullParameter(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        Intrinsics.checkNotNullParameter(color, TtmlNode.ATTR_TTS_COLOR);
        Intrinsics.checkNotNullParameter(orientation, "orientation");
        Drawable background = view.getBackground();
        Intrinsics.checkNotNull(background, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
        GradientDrawable gradientDrawable = (GradientDrawable) background;
        gradientDrawable.setOrientation(orientation);
        gradientDrawable.setColors(color);
    }

    @NotNull
    public final ColorStateList getOneColorStateList(int color) {
        return new ColorStateList(new int[][]{new int[0]}, new int[]{color});
    }
}
