package com.mathsolvenow.panda.ui.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.databinding.ViewAiContractBinding;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: VipAIContrastView.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\f¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0014\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0015\u0010\u0013J\u000f\u0010\u0016\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0016\u0010\u0013J\u0017\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001cR\u0016\u0010 \u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001fR\u0018\u0010\"\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010!¨\u0006#"}, d2 = {"Lcom/mathsolvenow/panda/ui/view/VipAIContrastView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/mathsolvenow/panda/ui/view/OnLayoutOrientationChangedListener;", "listener", "", "setOnLayoutOrientationChangedListener", "(Lcom/mathsolvenow/panda/ui/view/OnLayoutOrientationChangedListener;)V", "Lcom/mathsolvenow/panda/ui/view/PriceContrastView;", "getPriceView", "()Lcom/mathsolvenow/panda/ui/view/PriceContrastView;", "hideSaveBanner", "()V", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "a", "", "dp", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(F)F", "Lcom/mathsolvenow/panda/databinding/ViewAiContractBinding;", "Lcom/mathsolvenow/panda/databinding/ViewAiContractBinding;", "binding", "", "Z", "isVerticalLayout", "Lcom/mathsolvenow/panda/ui/view/OnLayoutOrientationChangedListener;", "layoutOrientationListener", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VipAIContrastView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final ViewAiContractBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public boolean isVerticalLayout;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    public OnLayoutOrientationChangedListener layoutOrientationListener;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public VipAIContrastView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void a() {
        if (this.isVerticalLayout) {
            ViewGroup.LayoutParams layoutParams = this.binding.priceContrastView.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            layoutParams2.topMargin = 0;
            View viewFindViewById = this.binding.priceContrastView.findViewById(R.id.rightLogoLayout);
            int[] iArr = new int[2];
            viewFindViewById.getLocationOnScreen(iArr);
            int[] iArr2 = new int[2];
            getLocationOnScreen(iArr2);
            int measuredHeight = (viewFindViewById.getMeasuredHeight() - this.binding.saveBanner.getMeasuredHeight()) / 2;
            ViewGroup.LayoutParams layoutParams3 = this.binding.saveBanner.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) layoutParams3;
            layoutParams4.leftMargin = (iArr[0] - iArr2[0]) + viewFindViewById.getWidth() + ((int) b(8.0f));
            layoutParams4.topMargin = (iArr[1] - iArr2[1]) + measuredHeight;
            layoutParams4.gravity = 0;
            this.binding.priceContrastView.setLayoutParams(layoutParams2);
            this.binding.saveBanner.setLayoutParams(layoutParams4);
        } else {
            int measuredHeight2 = this.binding.saveBanner.getMeasuredHeight();
            int iB = (int) b(8.0f);
            ViewGroup.LayoutParams layoutParams5 = this.binding.priceContrastView.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams5, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) layoutParams5;
            layoutParams6.topMargin = measuredHeight2 - iB;
            ViewGroup.LayoutParams layoutParams7 = this.binding.saveBanner.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams7, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams8 = (FrameLayout.LayoutParams) layoutParams7;
            layoutParams8.topMargin = 0;
            layoutParams8.leftMargin = 0;
            layoutParams8.gravity = 8388661;
            layoutParams8.setMargins(0, 0, 0, 0);
            this.binding.priceContrastView.setLayoutParams(layoutParams6);
            this.binding.saveBanner.setLayoutParams(layoutParams8);
        }
        this.binding.priceContrastView.requestLayout();
        this.binding.saveBanner.requestLayout();
    }

    public final float b(float dp) {
        return dp * getContext().getResources().getDisplayMetrics().density;
    }

    public final void d() {
        this.binding.priceContrastView.setOnLayoutOrientationChangedListener(new VipAIContrastView$setupPriceContrastListener$1(this));
    }

    @NotNull
    public final PriceContrastView getPriceView() {
        PriceContrastView priceContrastView = this.binding.priceContrastView;
        Intrinsics.checkNotNullExpressionValue(priceContrastView, "priceContrastView");
        return priceContrastView;
    }

    public final void hideSaveBanner() {
        this.binding.saveBanner.setVisibility(8);
    }

    public final void setOnLayoutOrientationChangedListener(@NotNull OnLayoutOrientationChangedListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.layoutOrientationListener = listener;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public VipAIContrastView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ VipAIContrastView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public VipAIContrastView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        ViewAiContractBinding viewAiContractBindingInflate = ViewAiContractBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(viewAiContractBindingInflate, "inflate(...)");
        this.binding = viewAiContractBindingInflate;
        c();
        d();
    }

    public final void c() {
    }
}
