package com.mathsolvenow.panda.ui.detail;

import android.widget.ImageView;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SolveyStreamDetailActivityV2.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ2\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\rR$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010\u000f\"\u0004\b%\u0010&¨\u0006'"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/StepTitleData;", "", "Lcom/mathsolvenow/panda/ui/detail/WebViewEventV2$SolveAppendStepTitleV2;", "titleEvent", "Landroid/widget/ImageView;", "askView", "Lcom/mathsolvenow/panda/ui/detail/WebViewEventV2$SolveUpdateStepTitleV2;", "updateTitleEvent", "<init>", "(Lcom/mathsolvenow/panda/ui/detail/WebViewEventV2$SolveAppendStepTitleV2;Landroid/widget/ImageView;Lcom/mathsolvenow/panda/ui/detail/WebViewEventV2$SolveUpdateStepTitleV2;)V", "component1", "()Lcom/mathsolvenow/panda/ui/detail/WebViewEventV2$SolveAppendStepTitleV2;", "component2", "()Landroid/widget/ImageView;", "component3", "()Lcom/mathsolvenow/panda/ui/detail/WebViewEventV2$SolveUpdateStepTitleV2;", "copy", "(Lcom/mathsolvenow/panda/ui/detail/WebViewEventV2$SolveAppendStepTitleV2;Landroid/widget/ImageView;Lcom/mathsolvenow/panda/ui/detail/WebViewEventV2$SolveUpdateStepTitleV2;)Lcom/mathsolvenow/panda/ui/detail/StepTitleData;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/mathsolvenow/panda/ui/detail/WebViewEventV2$SolveAppendStepTitleV2;", "getTitleEvent", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroid/widget/ImageView;", "getAskView", "c", "Lcom/mathsolvenow/panda/ui/detail/WebViewEventV2$SolveUpdateStepTitleV2;", "getUpdateTitleEvent", "setUpdateTitleEvent", "(Lcom/mathsolvenow/panda/ui/detail/WebViewEventV2$SolveUpdateStepTitleV2;)V", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class StepTitleData {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @Nullable
    public final WebViewEventV2.SolveAppendStepTitleV2 titleEvent;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final ImageView askView;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @Nullable
    public WebViewEventV2.SolveUpdateStepTitleV2 updateTitleEvent;

    public StepTitleData(@Nullable WebViewEventV2.SolveAppendStepTitleV2 solveAppendStepTitleV2, @NotNull ImageView imageView, @Nullable WebViewEventV2.SolveUpdateStepTitleV2 solveUpdateStepTitleV2) {
        Intrinsics.checkNotNullParameter(imageView, "askView");
        this.titleEvent = solveAppendStepTitleV2;
        this.askView = imageView;
        this.updateTitleEvent = solveUpdateStepTitleV2;
    }

    public static /* synthetic */ StepTitleData copy$default(StepTitleData stepTitleData, WebViewEventV2.SolveAppendStepTitleV2 solveAppendStepTitleV2, ImageView imageView, WebViewEventV2.SolveUpdateStepTitleV2 solveUpdateStepTitleV2, int i, Object obj) {
        if ((i & 1) != 0) {
            solveAppendStepTitleV2 = stepTitleData.titleEvent;
        }
        if ((i & 2) != 0) {
            imageView = stepTitleData.askView;
        }
        if ((i & 4) != 0) {
            solveUpdateStepTitleV2 = stepTitleData.updateTitleEvent;
        }
        return stepTitleData.copy(solveAppendStepTitleV2, imageView, solveUpdateStepTitleV2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final WebViewEventV2.SolveAppendStepTitleV2 getTitleEvent() {
        return this.titleEvent;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ImageView getAskView() {
        return this.askView;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final WebViewEventV2.SolveUpdateStepTitleV2 getUpdateTitleEvent() {
        return this.updateTitleEvent;
    }

    @NotNull
    public final StepTitleData copy(@Nullable WebViewEventV2.SolveAppendStepTitleV2 titleEvent, @NotNull ImageView askView, @Nullable WebViewEventV2.SolveUpdateStepTitleV2 updateTitleEvent) {
        Intrinsics.checkNotNullParameter(askView, "askView");
        return new StepTitleData(titleEvent, askView, updateTitleEvent);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StepTitleData)) {
            return false;
        }
        StepTitleData stepTitleData = (StepTitleData) other;
        return Intrinsics.areEqual(this.titleEvent, stepTitleData.titleEvent) && Intrinsics.areEqual(this.askView, stepTitleData.askView) && Intrinsics.areEqual(this.updateTitleEvent, stepTitleData.updateTitleEvent);
    }

    @NotNull
    public final ImageView getAskView() {
        return this.askView;
    }

    @Nullable
    public final WebViewEventV2.SolveAppendStepTitleV2 getTitleEvent() {
        return this.titleEvent;
    }

    @Nullable
    public final WebViewEventV2.SolveUpdateStepTitleV2 getUpdateTitleEvent() {
        return this.updateTitleEvent;
    }

    public int hashCode() {
        WebViewEventV2.SolveAppendStepTitleV2 solveAppendStepTitleV2 = this.titleEvent;
        int iHashCode = (((solveAppendStepTitleV2 == null ? 0 : solveAppendStepTitleV2.hashCode()) * 31) + this.askView.hashCode()) * 31;
        WebViewEventV2.SolveUpdateStepTitleV2 solveUpdateStepTitleV2 = this.updateTitleEvent;
        return iHashCode + (solveUpdateStepTitleV2 != null ? solveUpdateStepTitleV2.hashCode() : 0);
    }

    public final void setUpdateTitleEvent(@Nullable WebViewEventV2.SolveUpdateStepTitleV2 solveUpdateStepTitleV2) {
        this.updateTitleEvent = solveUpdateStepTitleV2;
    }

    @NotNull
    public String toString() {
        return "StepTitleData(titleEvent=" + this.titleEvent + ", askView=" + this.askView + ", updateTitleEvent=" + this.updateTitleEvent + ")";
    }

    public /* synthetic */ StepTitleData(WebViewEventV2.SolveAppendStepTitleV2 solveAppendStepTitleV2, ImageView imageView, WebViewEventV2.SolveUpdateStepTitleV2 solveUpdateStepTitleV2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(solveAppendStepTitleV2, imageView, (i & 4) != 0 ? null : solveUpdateStepTitleV2);
    }
}
