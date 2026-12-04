package com.mathsolvenow.libbase.ext.view;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import com.mathsolvenow.libbase.R;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ViewExt.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000R\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0003\u001a\u00020\u0001*\u00020\u0002\u001a\u0012\u0010\u0004\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006\u001a\u0012\u0010\u0007\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006\u001a\n\u0010\b\u001a\u00020\u0001*\u00020\u0002\u001a\"\u0010\t\u001a\u0004\u0018\u00010\n*\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000eH\u0007\u001a(\u0010\u000f\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0011\u001a7\u0010\u0014\u001a\u00020\u0001*\u00020\u00022\b\b\u0002\u0010\u0015\u001a\u00020\u00162!\u0010\u0017\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\u00010\u0018\u001a7\u0010'\u001a\u00020\u0001*\u00020\u00022\b\b\u0002\u0010\u0015\u001a\u00020\u00162!\u0010\u0017\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\u00010\u0018\u001a=\u0010(\u001a\u00020\u0001*\u0004\u0018\u00010)2!\u0010*\u001a\u001d\u0012\u0013\u0012\u00110)¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\u00010\u00182\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00010,\"(\u0010\u001d\u001a\u00020\u0016*\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u00168B@BX\u0082\u000e¢\u0006\f\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!\"\u001a\u0010\"\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&¨\u0006-"}, d2 = {"visible", "", "Landroid/view/View;", "invisible", "visibleOrGone", "flag", "", "visibleOrInvisible", "gone", "toBitmap", "Landroid/graphics/Bitmap;", "scale", "", "config", "Landroid/graphics/Bitmap$Config;", "createBitmapSafely", "width", "", "height", "retryCount", "clickNoRepeat", "interval", "", "action", "Lkotlin/Function1;", "Lkotlin/ParameterName;", RewardPlus.NAME, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "value", "lastClickTime", "getLastClickTime", "(Landroid/view/View;)J", "setLastClickTime", "(Landroid/view/View;J)V", "globalLastClickTime", "getGlobalLastClickTime", "()J", "setGlobalLastClickTime", "(J)V", "clickNoRepeatGlobal", "notNull", "", "notNullAction", "nullAction1", "Lkotlin/Function0;", "libbase_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ViewExtKt {
    private static long globalLastClickTime;

    public static final void clickNoRepeat(@NotNull final View view, final long j, @NotNull final Function1<? super View, Unit> function1) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(function1, "action");
        view.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.libbase.ext.view.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewExtKt.clickNoRepeat$lambda$1(view, j, function1, view2);
            }
        });
    }

    public static /* synthetic */ void clickNoRepeat$default(View view, long j, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 500;
        }
        clickNoRepeat(view, j, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void clickNoRepeat$lambda$1(View view, long j, Function1 function1, View view2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long lastClickTime = getLastClickTime(view);
        if (lastClickTime == 0 || jCurrentTimeMillis - lastClickTime >= j) {
            setLastClickTime(view, jCurrentTimeMillis);
            Intrinsics.checkNotNull(view2);
            function1.invoke(view2);
        }
    }

    public static final void clickNoRepeatGlobal(@NotNull View view, final long j, @NotNull final Function1<? super View, Unit> function1) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(function1, "action");
        view.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.libbase.ext.view.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewExtKt.clickNoRepeatGlobal$lambda$2(j, function1, view2);
            }
        });
    }

    public static /* synthetic */ void clickNoRepeatGlobal$default(View view, long j, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 500;
        }
        clickNoRepeatGlobal(view, j, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void clickNoRepeatGlobal$lambda$2(long j, Function1 function1, View view) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j2 = globalLastClickTime;
        if (j2 == 0 || jCurrentTimeMillis - j2 >= j) {
            globalLastClickTime = jCurrentTimeMillis;
            Intrinsics.checkNotNull(view);
            function1.invoke(view);
        }
    }

    @Nullable
    public static final Bitmap createBitmapSafely(int i, int i2, @NotNull Bitmap.Config config, int i3) {
        Intrinsics.checkNotNullParameter(config, "config");
        try {
            return Bitmap.createBitmap(i, i2, config);
        } catch (OutOfMemoryError e) {
            e.printStackTrace();
            if (i3 <= 0) {
                return null;
            }
            System.gc();
            return createBitmapSafely(i, i2, config, i3 - 1);
        }
    }

    public static final long getGlobalLastClickTime() {
        return globalLastClickTime;
    }

    private static final long getLastClickTime(View view) {
        Object tag = view.getTag(R.id.view_last_click_time);
        Long l = tag instanceof Long ? (Long) tag : null;
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }

    public static final void gone(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setVisibility(8);
    }

    public static final void invisible(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setVisibility(4);
    }

    public static final void notNull(@Nullable Object obj, @NotNull Function1<Object, Unit> function1, @NotNull Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function1, "notNullAction");
        Intrinsics.checkNotNullParameter(function0, "nullAction1");
        if (obj != null) {
            function1.invoke(obj);
        } else {
            function0.invoke();
        }
    }

    public static final void setGlobalLastClickTime(long j) {
        globalLastClickTime = j;
    }

    private static final void setLastClickTime(View view, long j) {
        view.setTag(R.id.view_last_click_time, Long.valueOf(j));
    }

    @Deprecated(message = "use View.drawToBitmap()")
    @Nullable
    public static final Bitmap toBitmap(@NotNull View view, float f, @NotNull Bitmap.Config config) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(config, "config");
        if (view instanceof ImageView) {
            ImageView imageView = (ImageView) view;
            if (imageView.getDrawable() instanceof BitmapDrawable) {
                Drawable drawable = imageView.getDrawable();
                Intrinsics.checkNotNull(drawable, "null cannot be cast to non-null type android.graphics.drawable.BitmapDrawable");
                return ((BitmapDrawable) drawable).getBitmap();
            }
        }
        view.clearFocus();
        Bitmap bitmapCreateBitmapSafely = createBitmapSafely((int) (view.getWidth() * f), (int) (view.getHeight() * f), config, 1);
        if (bitmapCreateBitmapSafely != null) {
            Canvas canvas = new Canvas();
            canvas.setBitmap(bitmapCreateBitmapSafely);
            canvas.save();
            canvas.drawColor(-1);
            canvas.scale(f, f);
            view.draw(canvas);
            canvas.restore();
            canvas.setBitmap(null);
        }
        return bitmapCreateBitmapSafely;
    }

    public static /* synthetic */ Bitmap toBitmap$default(View view, float f, Bitmap.Config config, int i, Object obj) {
        if ((i & 1) != 0) {
            f = 1.0f;
        }
        if ((i & 2) != 0) {
            config = Bitmap.Config.ARGB_8888;
        }
        return toBitmap(view, f, config);
    }

    public static final void visible(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setVisibility(0);
    }

    public static final void visibleOrGone(@NotNull View view, boolean z) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setVisibility(z ? 0 : 8);
    }

    public static final void visibleOrInvisible(@NotNull View view, boolean z) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setVisibility(z ? 0 : 4);
    }
}
