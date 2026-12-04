package com.mathsolvenow.panda.ui.detail.v9.render.adapter;

import com.mathsolvenow.panda.ui.detail.v9.SolveDetailV9Event;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: CompatSolvingEventRenderAdapter.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001Bk\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0015R \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0015R \u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0015R \u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0015¨\u0006\u001a"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/render/adapter/CompatSolvingEventRenderAdapter;", "Lcom/mathsolvenow/panda/ui/detail/v9/render/adapter/SolvingEventRenderer;", "Lkotlin/Function1;", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event$SolvingEvent$SolvingQuestionSingleEvent;", "", "onCompatQuestionSingle", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event$SolvingEvent$SolvingQuestionMultipleEvent;", "onCompatQuestionMultiple", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event$SolvingEvent$SolvingMarkdownEvent;", "onCompatMarkdown", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event$SolvingEvent$SolvingGraphEvent;", "onCompatGraph", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event$SolvingEvent$SolvingChartStepsEvent;", "onCompatChartSteps", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event$SolvingEvent;", "event", "render", "(Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event$SolvingEvent;)V", "a", "Lkotlin/jvm/functions/Function1;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "e", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CompatSolvingEventRenderAdapter implements SolvingEventRenderer {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Function1<SolveDetailV9Event.SolvingEvent.SolvingQuestionSingleEvent, Unit> onCompatQuestionSingle;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Function1<SolveDetailV9Event.SolvingEvent.SolvingQuestionMultipleEvent, Unit> onCompatQuestionMultiple;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Function1<SolveDetailV9Event.SolvingEvent.SolvingMarkdownEvent, Unit> onCompatMarkdown;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Function1<SolveDetailV9Event.SolvingEvent.SolvingGraphEvent, Unit> onCompatGraph;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Function1<SolveDetailV9Event.SolvingEvent.SolvingChartStepsEvent, Unit> onCompatChartSteps;

    /* JADX WARN: Multi-variable type inference failed */
    public CompatSolvingEventRenderAdapter(@NotNull Function1<? super SolveDetailV9Event.SolvingEvent.SolvingQuestionSingleEvent, Unit> function1, @NotNull Function1<? super SolveDetailV9Event.SolvingEvent.SolvingQuestionMultipleEvent, Unit> function2, @NotNull Function1<? super SolveDetailV9Event.SolvingEvent.SolvingMarkdownEvent, Unit> function3, @NotNull Function1<? super SolveDetailV9Event.SolvingEvent.SolvingGraphEvent, Unit> function4, @NotNull Function1<? super SolveDetailV9Event.SolvingEvent.SolvingChartStepsEvent, Unit> function5) {
        Intrinsics.checkNotNullParameter(function1, "onCompatQuestionSingle");
        Intrinsics.checkNotNullParameter(function2, "onCompatQuestionMultiple");
        Intrinsics.checkNotNullParameter(function3, "onCompatMarkdown");
        Intrinsics.checkNotNullParameter(function4, "onCompatGraph");
        Intrinsics.checkNotNullParameter(function5, "onCompatChartSteps");
        this.onCompatQuestionSingle = function1;
        this.onCompatQuestionMultiple = function2;
        this.onCompatMarkdown = function3;
        this.onCompatGraph = function4;
        this.onCompatChartSteps = function5;
    }

    @Override // com.mathsolvenow.panda.ui.detail.v9.render.adapter.SolvingEventRenderer
    public void render(@NotNull SolveDetailV9Event.SolvingEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof SolveDetailV9Event.SolvingEvent.SolvingQuestionSingleEvent) {
            this.onCompatQuestionSingle.invoke(event);
            return;
        }
        if (event instanceof SolveDetailV9Event.SolvingEvent.SolvingQuestionMultipleEvent) {
            this.onCompatQuestionMultiple.invoke(event);
            return;
        }
        if (event instanceof SolveDetailV9Event.SolvingEvent.SolvingMarkdownEvent) {
            this.onCompatMarkdown.invoke(event);
        } else if (event instanceof SolveDetailV9Event.SolvingEvent.SolvingGraphEvent) {
            this.onCompatGraph.invoke(event);
        } else if (event instanceof SolveDetailV9Event.SolvingEvent.SolvingChartStepsEvent) {
            this.onCompatChartSteps.invoke(event);
        }
    }
}
