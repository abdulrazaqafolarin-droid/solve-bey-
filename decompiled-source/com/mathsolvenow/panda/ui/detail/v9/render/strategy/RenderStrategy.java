package com.mathsolvenow.panda.ui.detail.v9.render.strategy;

import com.mathsolvenow.panda.data.model.entity.SolvedProblem;
import com.mathsolvenow.panda.ui.detail.v9.V9SolvingData;
import com.mathsolvenow.panda.ui.detail.v9.render.mapper.CompatRenderMedia;
import com.mathsolvenow.panda.ui.detail.v9.render.mapper.CompatRenderMeta;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: RenderStrategy.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J2\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bH&J0\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tH&¨\u0006\u0010"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/render/strategy/RenderStrategy;", "", "renderHistorySolvingData", "", "solvingData", "Lcom/mathsolvenow/panda/ui/detail/v9/V9SolvingData;", "feedbackState", "", "media", "Lcom/mathsolvenow/panda/ui/detail/v9/render/mapper/CompatRenderMedia;", "metaOverride", "Lcom/mathsolvenow/panda/ui/detail/v9/render/mapper/CompatRenderMeta;", "renderHistoryFallback", "streamContent", "problem", "Lcom/mathsolvenow/panda/data/model/entity/SolvedProblem;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface RenderStrategy {

    /* JADX INFO: compiled from: RenderStrategy.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void renderHistoryFallback$default(RenderStrategy renderStrategy, String str, SolvedProblem solvedProblem, String str2, CompatRenderMedia compatRenderMedia, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: renderHistoryFallback");
            }
            if ((i & 4) != 0) {
                str2 = "";
            }
            if ((i & 8) != 0) {
                compatRenderMedia = null;
            }
            renderStrategy.renderHistoryFallback(str, solvedProblem, str2, compatRenderMedia);
        }

        public static /* synthetic */ void renderHistorySolvingData$default(RenderStrategy renderStrategy, V9SolvingData v9SolvingData, String str, CompatRenderMedia compatRenderMedia, CompatRenderMeta compatRenderMeta, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: renderHistorySolvingData");
            }
            if ((i & 2) != 0) {
                str = "";
            }
            if ((i & 4) != 0) {
                compatRenderMedia = null;
            }
            if ((i & 8) != 0) {
                compatRenderMeta = null;
            }
            renderStrategy.renderHistorySolvingData(v9SolvingData, str, compatRenderMedia, compatRenderMeta);
        }
    }

    void renderHistoryFallback(@NotNull String streamContent, @Nullable SolvedProblem problem, @NotNull String feedbackState, @Nullable CompatRenderMedia media);

    void renderHistorySolvingData(@NotNull V9SolvingData solvingData, @NotNull String feedbackState, @Nullable CompatRenderMedia media, @Nullable CompatRenderMeta metaOverride);
}
