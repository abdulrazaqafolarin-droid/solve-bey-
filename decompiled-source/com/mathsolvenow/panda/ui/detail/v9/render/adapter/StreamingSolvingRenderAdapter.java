package com.mathsolvenow.panda.ui.detail.v9.render.adapter;

import com.mathsolvenow.panda.ui.detail.v9.V9SolvingData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: StreamingSolvingRenderAdapter.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001B=\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R \u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/render/adapter/StreamingSolvingRenderAdapter;", "", "Lkotlin/Function0;", "", "shouldUseCompatRenderer", "Lkotlin/Function1;", "Lcom/mathsolvenow/panda/ui/detail/v9/V9SolvingData;", "", "renderCompat", "renderLegacy", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "solvingData", "render", "(Lcom/mathsolvenow/panda/ui/detail/v9/V9SolvingData;)V", "a", "Lkotlin/jvm/functions/Function0;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/jvm/functions/Function1;", "c", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class StreamingSolvingRenderAdapter {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Function0<Boolean> shouldUseCompatRenderer;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Function1<V9SolvingData, Unit> renderCompat;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Function1<V9SolvingData, Unit> renderLegacy;

    /* JADX WARN: Multi-variable type inference failed */
    public StreamingSolvingRenderAdapter(@NotNull Function0<Boolean> function0, @NotNull Function1<? super V9SolvingData, Unit> function1, @NotNull Function1<? super V9SolvingData, Unit> function2) {
        Intrinsics.checkNotNullParameter(function0, "shouldUseCompatRenderer");
        Intrinsics.checkNotNullParameter(function1, "renderCompat");
        Intrinsics.checkNotNullParameter(function2, "renderLegacy");
        this.shouldUseCompatRenderer = function0;
        this.renderCompat = function1;
        this.renderLegacy = function2;
    }

    public final void render(@NotNull V9SolvingData solvingData) {
        Intrinsics.checkNotNullParameter(solvingData, "solvingData");
        (((Boolean) this.shouldUseCompatRenderer.invoke()).booleanValue() ? this.renderCompat : this.renderLegacy).invoke(solvingData);
    }
}
