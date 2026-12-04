package com.mathsolvenow.panda.ui.detail.v9.render.strategy;

import com.mathsolvenow.panda.data.model.entity.SolvedProblem;
import com.mathsolvenow.panda.ui.detail.v9.V9SolvingData;
import com.mathsolvenow.panda.ui.detail.v9.render.mapper.CompatRenderMedia;
import com.mathsolvenow.panda.ui.detail.v9.render.mapper.CompatRenderMeta;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: HistoryRenderHost.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u001a\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH&J0\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\r\u001a\u00020\b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000fH&J\b\u0010\u0010\u001a\u00020\u0003H&J\b\u0010\u0011\u001a\u00020\u0012H&¨\u0006\u0013"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/render/strategy/HistoryRenderHost;", "", "renderLegacyStemSolvingResult", "", "solvingData", "Lcom/mathsolvenow/panda/ui/detail/v9/V9SolvingData;", "renderLegacyHistoryMarkdownOrGraphQuestion", "streamContent", "", "problem", "Lcom/mathsolvenow/panda/data/model/entity/SolvedProblem;", "renderCompatHistoryMarkdownOrGraphQuestion", "", "feedbackState", "media", "Lcom/mathsolvenow/panda/ui/detail/v9/render/mapper/CompatRenderMedia;", "ensureWebViewVisible", "getCompatRenderMeta", "Lcom/mathsolvenow/panda/ui/detail/v9/render/mapper/CompatRenderMeta;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface HistoryRenderHost {

    /* JADX INFO: compiled from: HistoryRenderHost.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ boolean renderCompatHistoryMarkdownOrGraphQuestion$default(HistoryRenderHost historyRenderHost, String str, SolvedProblem solvedProblem, String str2, CompatRenderMedia compatRenderMedia, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: renderCompatHistoryMarkdownOrGraphQuestion");
            }
            if ((i & 4) != 0) {
                str2 = "";
            }
            if ((i & 8) != 0) {
                compatRenderMedia = null;
            }
            return historyRenderHost.renderCompatHistoryMarkdownOrGraphQuestion(str, solvedProblem, str2, compatRenderMedia);
        }
    }

    void ensureWebViewVisible();

    @NotNull
    CompatRenderMeta getCompatRenderMeta();

    boolean renderCompatHistoryMarkdownOrGraphQuestion(@NotNull String streamContent, @Nullable SolvedProblem problem, @NotNull String feedbackState, @Nullable CompatRenderMedia media);

    void renderLegacyHistoryMarkdownOrGraphQuestion(@NotNull String streamContent, @Nullable SolvedProblem problem);

    void renderLegacyStemSolvingResult(@NotNull V9SolvingData solvingData);
}
