package com.mathsolvenow.panda.ui.detail.v9.render.strategy;

import com.mathsolvenow.panda.analytics.FirebaseEvent;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.analytics.MetaAppDataContract;
import com.mathsolvenow.panda.data.model.entity.SolvedProblem;
import com.mathsolvenow.panda.ui.detail.v9.V9SolvingData;
import com.mathsolvenow.panda.ui.detail.v9.render.bridge.TexBridgeAdapter;
import com.mathsolvenow.panda.ui.detail.v9.render.mapper.CompatRenderMedia;
import com.mathsolvenow.panda.ui.detail.v9.render.mapper.CompatRenderMeta;
import com.mathsolvenow.panda.ui.detail.v9.render.mapper.CompatSolveContentMapper;
import com.mathsolvenow.panda.ui.dialog.ReAnswerDialog;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CompatRenderStrategy.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ3\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J3\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/render/strategy/CompatRenderStrategy;", "Lcom/mathsolvenow/panda/ui/detail/v9/render/strategy/RenderStrategy;", "Lcom/mathsolvenow/panda/ui/detail/v9/render/strategy/HistoryRenderHost;", "host", "Lcom/mathsolvenow/panda/ui/detail/v9/render/bridge/TexBridgeAdapter;", "texBridgeAdapter", "Lcom/mathsolvenow/panda/ui/detail/v9/render/mapper/CompatSolveContentMapper;", "solveContentMapper", "<init>", "(Lcom/mathsolvenow/panda/ui/detail/v9/render/strategy/HistoryRenderHost;Lcom/mathsolvenow/panda/ui/detail/v9/render/bridge/TexBridgeAdapter;Lcom/mathsolvenow/panda/ui/detail/v9/render/mapper/CompatSolveContentMapper;)V", "Lcom/mathsolvenow/panda/ui/detail/v9/V9SolvingData;", "solvingData", "", "feedbackState", "Lcom/mathsolvenow/panda/ui/detail/v9/render/mapper/CompatRenderMedia;", "media", "Lcom/mathsolvenow/panda/ui/detail/v9/render/mapper/CompatRenderMeta;", "metaOverride", "", "renderHistorySolvingData", "(Lcom/mathsolvenow/panda/ui/detail/v9/V9SolvingData;Ljava/lang/String;Lcom/mathsolvenow/panda/ui/detail/v9/render/mapper/CompatRenderMedia;Lcom/mathsolvenow/panda/ui/detail/v9/render/mapper/CompatRenderMeta;)V", "streamContent", "Lcom/mathsolvenow/panda/data/model/entity/SolvedProblem;", "problem", "renderHistoryFallback", "(Ljava/lang/String;Lcom/mathsolvenow/panda/data/model/entity/SolvedProblem;Ljava/lang/String;Lcom/mathsolvenow/panda/ui/detail/v9/render/mapper/CompatRenderMedia;)V", "a", "Lcom/mathsolvenow/panda/ui/detail/v9/render/strategy/HistoryRenderHost;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/mathsolvenow/panda/ui/detail/v9/render/bridge/TexBridgeAdapter;", "c", "Lcom/mathsolvenow/panda/ui/detail/v9/render/mapper/CompatSolveContentMapper;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CompatRenderStrategy implements RenderStrategy {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final HistoryRenderHost host;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final TexBridgeAdapter texBridgeAdapter;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final CompatSolveContentMapper solveContentMapper;

    public CompatRenderStrategy(@NotNull HistoryRenderHost historyRenderHost, @NotNull TexBridgeAdapter texBridgeAdapter, @NotNull CompatSolveContentMapper compatSolveContentMapper) {
        Intrinsics.checkNotNullParameter(historyRenderHost, "host");
        Intrinsics.checkNotNullParameter(texBridgeAdapter, "texBridgeAdapter");
        Intrinsics.checkNotNullParameter(compatSolveContentMapper, "solveContentMapper");
        this.host = historyRenderHost;
        this.texBridgeAdapter = texBridgeAdapter;
        this.solveContentMapper = compatSolveContentMapper;
    }

    @Override // com.mathsolvenow.panda.ui.detail.v9.render.strategy.RenderStrategy
    public void renderHistoryFallback(@NotNull String streamContent, @Nullable SolvedProblem problem, @NotNull String feedbackState, @Nullable CompatRenderMedia media) {
        Intrinsics.checkNotNullParameter(streamContent, "streamContent");
        Intrinsics.checkNotNullParameter(feedbackState, "feedbackState");
        if (this.host.renderCompatHistoryMarkdownOrGraphQuestion(streamContent, problem, feedbackState, media)) {
            return;
        }
        FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
        String questionId = problem != null ? problem.getQuestionId() : null;
        if (questionId == null) {
            questionId = "";
        }
        Pair pair = TuplesKt.to(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, questionId);
        String questionRenderProtocol = problem != null ? problem.getQuestionRenderProtocol() : null;
        firebaseLogger.logEvent(FirebaseEvent.Solve_Compat_Render_Fallback, MapsKt.mapOf(new Pair[]{pair, TuplesKt.to("renderProtocol", questionRenderProtocol != null ? questionRenderProtocol : ""), TuplesKt.to("source", "history_fallback")}));
        this.host.renderLegacyHistoryMarkdownOrGraphQuestion(streamContent, problem);
    }

    @Override // com.mathsolvenow.panda.ui.detail.v9.render.strategy.RenderStrategy
    public void renderHistorySolvingData(@NotNull V9SolvingData solvingData, @NotNull String feedbackState, @Nullable CompatRenderMedia media, @Nullable CompatRenderMeta metaOverride) {
        Intrinsics.checkNotNullParameter(solvingData, "solvingData");
        Intrinsics.checkNotNullParameter(feedbackState, "feedbackState");
        this.host.ensureWebViewVisible();
        this.texBridgeAdapter.ensureCompatPageLoaded();
        CompatSolveContentMapper compatSolveContentMapper = this.solveContentMapper;
        CompatRenderMeta compatRenderMeta = metaOverride == null ? this.host.getCompatRenderMeta() : metaOverride;
        this.texBridgeAdapter.renderCompatHistorySolveContent(compatSolveContentMapper.fromSolvingData(solvingData, compatRenderMeta.copy((130559 & 1) != 0 ? compatRenderMeta.darkMode : false, (130559 & 2) != 0 ? compatRenderMeta.language : null, (130559 & 4) != 0 ? compatRenderMeta.uiLanguage : null, (130559 & 8) != 0 ? compatRenderMeta.containerWidth : 0, (130559 & 16) != 0 ? compatRenderMeta.isStreamDone : false, (130559 & 32) != 0 ? compatRenderMeta.experimentTags : null, (130559 & 64) != 0 ? compatRenderMeta.isVisualAnnotation : false, (130559 & 128) != 0 ? compatRenderMeta.isMultiModel : false, (130559 & 256) != 0 ? compatRenderMeta.hasThinking : null, (130559 & 512) != 0 ? compatRenderMeta.feedbackState : feedbackState, (130559 & 1024) != 0 ? compatRenderMeta.showFollowUpHistory : false, (130559 & MetaAppDataContract.PROPERTY_MAX_LENGTH) != 0 ? compatRenderMeta.renderProtocol : null, (130559 & 4096) != 0 ? compatRenderMeta.legacyCompatMode : false, (130559 & 8192) != 0 ? compatRenderMeta.componentTabsInH5 : false, (130559 & 16384) != 0 ? compatRenderMeta.isAITutorV2EnterEnable : false, (130559 & 32768) != 0 ? compatRenderMeta.aitutorEntryDismissed : false, (130559 & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0 ? compatRenderMeta.showUpgradeVip : false), media));
    }
}
