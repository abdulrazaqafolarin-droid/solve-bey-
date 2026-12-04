package com.mathsolvenow.panda.ui.detail.v9.render.adapter;

import com.mathsolvenow.panda.ui.detail.v9.SolveDetailV9Event;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: SolvingEventRenderAdapter.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B%\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0001\u0012\u0006\u0010\u0006\u001a\u00020\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0006\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/render/adapter/SolvingEventRenderAdapter;", "Lcom/mathsolvenow/panda/ui/detail/v9/render/adapter/SolvingEventRenderer;", "Lkotlin/Function0;", "", "shouldUseCompatRenderer", "legacyRenderer", "compatRenderer", "<init>", "(Lkotlin/jvm/functions/Function0;Lcom/mathsolvenow/panda/ui/detail/v9/render/adapter/SolvingEventRenderer;Lcom/mathsolvenow/panda/ui/detail/v9/render/adapter/SolvingEventRenderer;)V", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event$SolvingEvent;", "event", "", "render", "(Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event$SolvingEvent;)V", "a", "Lkotlin/jvm/functions/Function0;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/mathsolvenow/panda/ui/detail/v9/render/adapter/SolvingEventRenderer;", "c", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SolvingEventRenderAdapter implements SolvingEventRenderer {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Function0<Boolean> shouldUseCompatRenderer;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final SolvingEventRenderer legacyRenderer;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final SolvingEventRenderer compatRenderer;

    public SolvingEventRenderAdapter(@NotNull Function0<Boolean> function0, @NotNull SolvingEventRenderer solvingEventRenderer, @NotNull SolvingEventRenderer solvingEventRenderer2) {
        Intrinsics.checkNotNullParameter(function0, "shouldUseCompatRenderer");
        Intrinsics.checkNotNullParameter(solvingEventRenderer, "legacyRenderer");
        Intrinsics.checkNotNullParameter(solvingEventRenderer2, "compatRenderer");
        this.shouldUseCompatRenderer = function0;
        this.legacyRenderer = solvingEventRenderer;
        this.compatRenderer = solvingEventRenderer2;
    }

    @Override // com.mathsolvenow.panda.ui.detail.v9.render.adapter.SolvingEventRenderer
    public void render(@NotNull SolveDetailV9Event.SolvingEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        (((Boolean) this.shouldUseCompatRenderer.invoke()).booleanValue() ? this.compatRenderer : this.legacyRenderer).render(event);
    }
}
