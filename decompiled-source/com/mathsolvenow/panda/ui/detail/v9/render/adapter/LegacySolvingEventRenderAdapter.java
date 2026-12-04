package com.mathsolvenow.panda.ui.detail.v9.render.adapter;

import com.mathsolvenow.panda.ui.detail.v9.SolveDetailV9Event;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: LegacySolvingEventRenderAdapter.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001BW\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0013R \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0013R \u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0013¨\u0006\u0017"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/render/adapter/LegacySolvingEventRenderAdapter;", "Lcom/mathsolvenow/panda/ui/detail/v9/render/adapter/SolvingEventRenderer;", "Lkotlin/Function1;", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event$SolvingEvent$SolvingQuestionSingleEvent;", "", "onQuestionSingle", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event$SolvingEvent$SolvingQuestionMultipleEvent;", "onQuestionMultiple", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event$SolvingEvent$SolvingGraphEvent;", "onGraph", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event$SolvingEvent$SolvingMarkdownEvent;", "onMarkdown", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event$SolvingEvent;", "event", "render", "(Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event$SolvingEvent;)V", "a", "Lkotlin/jvm/functions/Function1;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LegacySolvingEventRenderAdapter implements SolvingEventRenderer {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Function1<SolveDetailV9Event.SolvingEvent.SolvingQuestionSingleEvent, Unit> onQuestionSingle;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Function1<SolveDetailV9Event.SolvingEvent.SolvingQuestionMultipleEvent, Unit> onQuestionMultiple;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Function1<SolveDetailV9Event.SolvingEvent.SolvingGraphEvent, Unit> onGraph;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Function1<SolveDetailV9Event.SolvingEvent.SolvingMarkdownEvent, Unit> onMarkdown;

    /* JADX WARN: Multi-variable type inference failed */
    public LegacySolvingEventRenderAdapter(@NotNull Function1<? super SolveDetailV9Event.SolvingEvent.SolvingQuestionSingleEvent, Unit> function1, @NotNull Function1<? super SolveDetailV9Event.SolvingEvent.SolvingQuestionMultipleEvent, Unit> function2, @NotNull Function1<? super SolveDetailV9Event.SolvingEvent.SolvingGraphEvent, Unit> function3, @NotNull Function1<? super SolveDetailV9Event.SolvingEvent.SolvingMarkdownEvent, Unit> function4) {
        Intrinsics.checkNotNullParameter(function1, "onQuestionSingle");
        Intrinsics.checkNotNullParameter(function2, "onQuestionMultiple");
        Intrinsics.checkNotNullParameter(function3, "onGraph");
        Intrinsics.checkNotNullParameter(function4, "onMarkdown");
        this.onQuestionSingle = function1;
        this.onQuestionMultiple = function2;
        this.onGraph = function3;
        this.onMarkdown = function4;
    }

    @Override // com.mathsolvenow.panda.ui.detail.v9.render.adapter.SolvingEventRenderer
    public void render(@NotNull SolveDetailV9Event.SolvingEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof SolveDetailV9Event.SolvingEvent.SolvingQuestionSingleEvent) {
            this.onQuestionSingle.invoke(event);
            return;
        }
        if (event instanceof SolveDetailV9Event.SolvingEvent.SolvingQuestionMultipleEvent) {
            this.onQuestionMultiple.invoke(event);
        } else if (event instanceof SolveDetailV9Event.SolvingEvent.SolvingGraphEvent) {
            this.onGraph.invoke(event);
        } else if (event instanceof SolveDetailV9Event.SolvingEvent.SolvingMarkdownEvent) {
            this.onMarkdown.invoke(event);
        }
    }
}
