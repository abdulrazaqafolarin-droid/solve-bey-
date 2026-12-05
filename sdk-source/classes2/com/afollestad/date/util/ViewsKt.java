package com.afollestad.date.util;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.LayoutRes;
import androidx.media3.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: Views.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\f\u0010\u0003\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\u0016\u0010\u0004\u001a\u00020\u0002*\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u0007H\u0000\u001a\f\u0010\b\u001a\u00020\t*\u00020\u0002H\u0000\u001a2\u0010\n\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\u000e\u001a\u00020\u0007H\u0000\u001a\f\u0010\u000f\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\u0014\u0010\u0010\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u000f\u001a\u00020\tH\u0000\u001a\u0014\u0010\u0011\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u000f\u001a\u00020\tH\u0000\u001a4\u0010\u0012\u001a\u00020\u0001*\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\u0013\u001a\u00020\u00072\b\b\u0002\u0010\u0014\u001a\u00020\u0007H\u0000¨\u0006\u0015"}, d2 = {"conceal", "", "Landroid/view/View;", "hide", "inflate", "Landroid/view/ViewGroup;", "res", "", "isVisible", "", "placeAt", "top", TtmlNode.LEFT, "rightOffset", "bottomOffset", "show", "showOrConceal", "showOrHide", "updatePadding", TtmlNode.RIGHT, "bottom", "com.afollestad.date-picker"}, k = 2, mv = {1, 1, 15})
public final class ViewsKt {
    public static final void conceal(@NotNull View view) {
        Intrinsics.checkParameterIsNotNull(view, "$this$conceal");
        if (view.getVisibility() == 4) {
            return;
        }
        view.setVisibility(4);
    }

    public static final void hide(@NotNull View view) {
        Intrinsics.checkParameterIsNotNull(view, "$this$hide");
        if (view.getVisibility() == 8) {
            return;
        }
        view.setVisibility(8);
    }

    @NotNull
    public static final View inflate(@NotNull ViewGroup viewGroup, @LayoutRes int i2) {
        Intrinsics.checkParameterIsNotNull(viewGroup, "$this$inflate");
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(i2, viewGroup, false);
        Intrinsics.checkExpressionValueIsNotNull(viewInflate, "LayoutInflater.from(cont…inflate(res, this, false)");
        return viewInflate;
    }

    public static final boolean isVisible(@NotNull View view) {
        Intrinsics.checkParameterIsNotNull(view, "$this$isVisible");
        return view.getVisibility() == 0;
    }

    public static final void placeAt(@NotNull View view, int i2, int i3, int i4, int i5) {
        Intrinsics.checkParameterIsNotNull(view, "$this$placeAt");
        view.layout(i3, i2, i4 + i3, i5 + i2);
    }

    public static /* synthetic */ void placeAt$default(View view, int i2, int i3, int i4, int i5, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            i3 = 0;
        }
        if ((i6 & 4) != 0) {
            i4 = view.getMeasuredWidth();
        }
        if ((i6 & 8) != 0) {
            i5 = view.getMeasuredHeight();
        }
        placeAt(view, i2, i3, i4, i5);
    }

    public static final void show(@NotNull View view) {
        Intrinsics.checkParameterIsNotNull(view, "$this$show");
        if (view.getVisibility() == 0) {
            return;
        }
        view.setVisibility(0);
    }

    public static final void showOrConceal(@NotNull View view, boolean z) {
        Intrinsics.checkParameterIsNotNull(view, "$this$showOrConceal");
        if (z) {
            show(view);
        } else {
            conceal(view);
        }
    }

    public static final void showOrHide(@NotNull View view, boolean z) {
        Intrinsics.checkParameterIsNotNull(view, "$this$showOrHide");
        if (z) {
            show(view);
        } else {
            hide(view);
        }
    }

    public static final void updatePadding(@NotNull View view, int i2, int i3, int i4, int i5) {
        Intrinsics.checkParameterIsNotNull(view, "$this$updatePadding");
        view.setPadding(i2, i3, i4, i5);
    }

    public static /* synthetic */ void updatePadding$default(View view, int i2, int i3, int i4, int i5, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            i2 = view.getPaddingLeft();
        }
        if ((i6 & 2) != 0) {
            i3 = view.getPaddingTop();
        }
        if ((i6 & 4) != 0) {
            i4 = view.getPaddingRight();
        }
        if ((i6 & 8) != 0) {
            i5 = view.getPaddingBottom();
        }
        updatePadding(view, i2, i3, i4, i5);
    }
}
