package com.mathsolvenow.panda.ui.detail.v9.render.strategy;

import com.mathsolvenow.panda.data.model.entity.SolvedProblem;
import com.mathsolvenow.panda.ui.detail.v9.V9SolvingData;
import com.mathsolvenow.panda.ui.detail.v9.render.mapper.CompatRenderMedia;
import com.mathsolvenow.panda.ui.detail.v9.render.mapper.CompatRenderMeta;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: LegacyRenderStrategy.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J3\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J3\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/render/strategy/LegacyRenderStrategy;", "Lcom/mathsolvenow/panda/ui/detail/v9/render/strategy/RenderStrategy;", "Lcom/mathsolvenow/panda/ui/detail/v9/render/strategy/HistoryRenderHost;", "host", "<init>", "(Lcom/mathsolvenow/panda/ui/detail/v9/render/strategy/HistoryRenderHost;)V", "Lcom/mathsolvenow/panda/ui/detail/v9/V9SolvingData;", "solvingData", "", "feedbackState", "Lcom/mathsolvenow/panda/ui/detail/v9/render/mapper/CompatRenderMedia;", "media", "Lcom/mathsolvenow/panda/ui/detail/v9/render/mapper/CompatRenderMeta;", "metaOverride", "", "renderHistorySolvingData", "(Lcom/mathsolvenow/panda/ui/detail/v9/V9SolvingData;Ljava/lang/String;Lcom/mathsolvenow/panda/ui/detail/v9/render/mapper/CompatRenderMedia;Lcom/mathsolvenow/panda/ui/detail/v9/render/mapper/CompatRenderMeta;)V", "streamContent", "Lcom/mathsolvenow/panda/data/model/entity/SolvedProblem;", "problem", "renderHistoryFallback", "(Ljava/lang/String;Lcom/mathsolvenow/panda/data/model/entity/SolvedProblem;Ljava/lang/String;Lcom/mathsolvenow/panda/ui/detail/v9/render/mapper/CompatRenderMedia;)V", "a", "Lcom/mathsolvenow/panda/ui/detail/v9/render/strategy/HistoryRenderHost;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LegacyRenderStrategy implements RenderStrategy {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final HistoryRenderHost host;

    public LegacyRenderStrategy(@NotNull HistoryRenderHost historyRenderHost) {
        Intrinsics.checkNotNullParameter(historyRenderHost, "host");
        this.host = historyRenderHost;
    }

    @Override // com.mathsolvenow.panda.ui.detail.v9.render.strategy.RenderStrategy
    public void renderHistoryFallback(@NotNull String streamContent, @Nullable SolvedProblem problem, @NotNull String feedbackState, @Nullable CompatRenderMedia media) {
        Intrinsics.checkNotNullParameter(streamContent, "streamContent");
        Intrinsics.checkNotNullParameter(feedbackState, "feedbackState");
        this.host.renderLegacyHistoryMarkdownOrGraphQuestion(streamContent, problem);
    }

    @Override // com.mathsolvenow.panda.ui.detail.v9.render.strategy.RenderStrategy
    public void renderHistorySolvingData(@NotNull V9SolvingData solvingData, @NotNull String feedbackState, @Nullable CompatRenderMedia media, @Nullable CompatRenderMeta metaOverride) {
        Intrinsics.checkNotNullParameter(solvingData, "solvingData");
        Intrinsics.checkNotNullParameter(feedbackState, "feedbackState");
        this.host.renderLegacyStemSolvingResult(solvingData);
    }
}
