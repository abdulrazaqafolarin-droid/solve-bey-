package com.mathsolvenow.panda.ui.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.ColorInt;
import androidx.annotation.RequiresApi;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.blankj.utilcode.util.BarUtils;
import com.mathsolvenow.panda.R;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: StatusBarHolderLinearLayout.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\b\b\u0001\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\rJ\r\u0010\u0010\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u000b¢\u0006\u0004\b\u0012\u0010\u0011R*\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00068\u0006@FX\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\rR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/mathsolvenow/panda/ui/view/StatusBarHolderLinearLayout;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "colorInt", "", "setStatusBarColor", "(I)V", "visibility", "setStatusBarVisibility", "hideStatusBar", "()V", "showStatusBar", "value", "a", "I", "getHolderViewBackgroundColor", "()I", "setHolderViewBackgroundColor", "holderViewBackgroundColor", "Landroid/view/View;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroid/view/View;", "holderView", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class StatusBarHolderLinearLayout extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @ColorInt
    @RequiresApi(api = 23)
    public int holderViewBackgroundColor;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    public View holderView;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public StatusBarHolderLinearLayout(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final WindowInsetsCompat b(StatusBarHolderLinearLayout statusBarHolderLinearLayout, View view, WindowInsetsCompat windowInsetsCompat) {
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(view, "<unused var>");
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "insets");
        int i = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.statusBars()).top;
        View view2 = statusBarHolderLinearLayout.holderView;
        if (view2 != null) {
            if (view2 == null || (layoutParams = view2.getLayoutParams()) == null) {
                layoutParams = null;
            } else {
                layoutParams.height = RangesKt.coerceAtLeast(i, 0);
            }
            view2.setLayoutParams(layoutParams);
        }
        View view3 = statusBarHolderLinearLayout.holderView;
        if (view3 != null) {
            view3.requestLayout();
        }
        return windowInsetsCompat;
    }

    public final int getHolderViewBackgroundColor() {
        return this.holderViewBackgroundColor;
    }

    public final void hideStatusBar() {
        View view = this.holderView;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    public final void setHolderViewBackgroundColor(int i) {
        this.holderViewBackgroundColor = i;
        View view = this.holderView;
        if (view != null) {
            view.setBackgroundColor(i);
        }
    }

    public final void setStatusBarColor(@ColorInt int colorInt) {
        setHolderViewBackgroundColor(colorInt);
    }

    public final void setStatusBarVisibility(int visibility) {
        View view = this.holderView;
        if (view != null) {
            view.setVisibility(visibility);
        }
    }

    public final void showStatusBar() {
        View view = this.holderView;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public StatusBarHolderLinearLayout(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ StatusBarHolderLinearLayout(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public StatusBarHolderLinearLayout(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.StatusBarHolderLinearLayout);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        int color = typedArrayObtainStyledAttributes.getColor(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        setOrientation(1);
        View view = new View(context);
        this.holderView = view;
        view.setBackgroundColor(color);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, BarUtils.getStatusBarHeight());
        View view2 = this.holderView;
        if (view2 != null) {
            view2.setLayoutParams(layoutParams);
        }
        addView(this.holderView, 0);
        ViewCompat.setOnApplyWindowInsetsListener(this, new OnApplyWindowInsetsListener() { // from class: com.mathsolvenow.panda.ui.view.r2
            public final WindowInsetsCompat onApplyWindowInsets(View view3, WindowInsetsCompat windowInsetsCompat) {
                return StatusBarHolderLinearLayout.b(this.a, view3, windowInsetsCompat);
            }
        });
        ViewCompat.requestApplyInsets(this);
    }
}
