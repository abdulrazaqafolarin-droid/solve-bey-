package com.mathsolvenow.panda.ui.detail.v9.render.adapter;

import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.data.model.entity.SolvedProblem;
import com.mathsolvenow.panda.ui.detail.v9.HistoryAttemptPayload;
import com.mathsolvenow.panda.ui.detail.v9.V9QuestionMultipleData;
import com.mathsolvenow.panda.ui.detail.v9.V9QuestionSingleData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: HistoryPayloadRenderAdapter.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u00020\u0001BÑ\u0001\u0012\u001e\u0010\u0005\u001a\u001a\b\u0001\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0002\u0012\u0014\u0010\u0007\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u00060\u0002\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0002\u0012&\u0010\r\u001a\"\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\t0\u000b\u0012\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\t0\u0002\u0012&\u0010\u0010\u001a\"\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\t0\u000b\u0012\u001a\u0010\u0013\u001a\u0016\u0012\u0004\u0012\u00020\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\t0\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\u0018\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u0012H\u0086@¢\u0006\u0004\b\u0017\u0010\u0018R,\u0010\u0005\u001a\u001a\b\u0001\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\"\u0010\u0007\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u00060\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001aR \u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001aR4\u0010\r\u001a\"\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\t0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\t0\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001aR4\u0010\u0010\u001a\"\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\t0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u001eR(\u0010\u0013\u001a\u0016\u0012\u0004\u0012\u00020\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\t0\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/render/adapter/HistoryPayloadRenderAdapter;", "", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "Lcom/mathsolvenow/panda/data/model/entity/SolvedProblem;", "loadProblem", "", "shouldUseCompatRenderer", "Lcom/mathsolvenow/panda/ui/detail/v9/V9QuestionSingleData;", "", "renderSingleLegacy", "Lkotlin/Function4;", "", "renderSingleCompat", "Lcom/mathsolvenow/panda/ui/detail/v9/V9QuestionMultipleData;", "renderMultipleLegacy", "renderMultipleCompat", "Lkotlin/Function2;", "Lcom/mathsolvenow/panda/ui/detail/v9/HistoryAttemptPayload;", "renderNormal", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;Lkotlin/jvm/functions/Function2;)V", "payload", "render", "(Lcom/mathsolvenow/panda/ui/detail/v9/HistoryAttemptPayload;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Lkotlin/jvm/functions/Function1;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lkotlin/jvm/functions/Function4;", "e", "f", "g", "Lkotlin/jvm/functions/Function2;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HistoryPayloadRenderAdapter {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Function1<Continuation<? super SolvedProblem>, Object> loadProblem;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Function1<SolvedProblem, Boolean> shouldUseCompatRenderer;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Function1<V9QuestionSingleData, Unit> renderSingleLegacy;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Function4<V9QuestionSingleData, String, SolvedProblem, String, Unit> renderSingleCompat;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Function1<V9QuestionMultipleData, Unit> renderMultipleLegacy;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Function4<V9QuestionMultipleData, String, SolvedProblem, String, Unit> renderMultipleCompat;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final Function2<HistoryAttemptPayload, SolvedProblem, Unit> renderNormal;

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.detail.v9.render.adapter.HistoryPayloadRenderAdapter$render$1, reason: invalid class name */
    /* JADX INFO: compiled from: HistoryPayloadRenderAdapter.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.v9.render.adapter.HistoryPayloadRenderAdapter", f = "HistoryPayloadRenderAdapter.kt", i = {0, 0, 0, 1, 1, 1, 2, 2}, l = {59, 73, 83}, m = "render", n = {"this", "payload", "questionSingle", "this", "payload", "questionMultiple", "this", "payload"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1"})
    public static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HistoryPayloadRenderAdapter.this.render(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public HistoryPayloadRenderAdapter(@NotNull Function1<? super Continuation<? super SolvedProblem>, ? extends Object> function1, @NotNull Function1<? super SolvedProblem, Boolean> function2, @NotNull Function1<? super V9QuestionSingleData, Unit> function3, @NotNull Function4<? super V9QuestionSingleData, ? super String, ? super SolvedProblem, ? super String, Unit> function4, @NotNull Function1<? super V9QuestionMultipleData, Unit> function5, @NotNull Function4<? super V9QuestionMultipleData, ? super String, ? super SolvedProblem, ? super String, Unit> function6, @NotNull Function2<? super HistoryAttemptPayload, ? super SolvedProblem, Unit> function7) {
        Intrinsics.checkNotNullParameter(function1, "loadProblem");
        Intrinsics.checkNotNullParameter(function2, "shouldUseCompatRenderer");
        Intrinsics.checkNotNullParameter(function3, "renderSingleLegacy");
        Intrinsics.checkNotNullParameter(function4, "renderSingleCompat");
        Intrinsics.checkNotNullParameter(function5, "renderMultipleLegacy");
        Intrinsics.checkNotNullParameter(function6, "renderMultipleCompat");
        Intrinsics.checkNotNullParameter(function7, "renderNormal");
        this.loadProblem = function1;
        this.shouldUseCompatRenderer = function2;
        this.renderSingleLegacy = function3;
        this.renderSingleCompat = function4;
        this.renderMultipleLegacy = function5;
        this.renderMultipleCompat = function6;
        this.renderNormal = function7;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:48:0x0106  */
    /* JADX WARN: Code duplicated, block: B:49:0x0114  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object render(@NotNull HistoryAttemptPayload historyAttemptPayload, @NotNull Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        HistoryAttemptPayload historyAttemptPayload2;
        V9QuestionSingleData v9QuestionSingleData;
        HistoryPayloadRenderAdapter historyPayloadRenderAdapter;
        HistoryAttemptPayload historyAttemptPayload3;
        V9QuestionMultipleData v9QuestionMultipleData;
        HistoryPayloadRenderAdapter historyPayloadRenderAdapter2;
        HistoryPayloadRenderAdapter historyPayloadRenderAdapter3;
        SolvedProblem solvedProblem;
        SolvedProblem solvedProblem2;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objInvoke = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objInvoke);
            int questionType = historyAttemptPayload.getQuestionType();
            if (questionType == 1) {
                V9QuestionSingleData questionSingleData = historyAttemptPayload.getQuestionSingleData();
                if (questionSingleData == null) {
                    LogUtils.INSTANCE.debugInfo("HistoryPayloadRenderAdapter", "文科单题历史数据解析失败，跳过渲染");
                    return Unit.INSTANCE;
                }
                Function1<Continuation<? super SolvedProblem>, Object> function1 = this.loadProblem;
                anonymousClass1.L$0 = this;
                anonymousClass1.L$1 = historyAttemptPayload;
                anonymousClass1.L$2 = questionSingleData;
                anonymousClass1.label = 1;
                Object objInvoke2 = function1.invoke(anonymousClass1);
                if (objInvoke2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                historyAttemptPayload2 = historyAttemptPayload;
                v9QuestionSingleData = questionSingleData;
                objInvoke = objInvoke2;
                historyPayloadRenderAdapter = this;
                solvedProblem = (SolvedProblem) objInvoke;
                if (((Boolean) historyPayloadRenderAdapter.shouldUseCompatRenderer.invoke(solvedProblem)).booleanValue()) {
                    historyPayloadRenderAdapter.renderSingleCompat.invoke(v9QuestionSingleData, historyAttemptPayload2.getFeedbackState(), solvedProblem, historyAttemptPayload2.getDisplayModulesJson());
                } else {
                    historyPayloadRenderAdapter.renderSingleLegacy.invoke(v9QuestionSingleData);
                }
            } else if (questionType != 2) {
                Function1<Continuation<? super SolvedProblem>, Object> function2 = this.loadProblem;
                anonymousClass1.L$0 = this;
                anonymousClass1.L$1 = historyAttemptPayload;
                anonymousClass1.label = 3;
                objInvoke = function2.invoke(anonymousClass1);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                historyPayloadRenderAdapter3 = this;
                historyPayloadRenderAdapter3.renderNormal.invoke(historyAttemptPayload, (SolvedProblem) objInvoke);
            } else {
                V9QuestionMultipleData questionMultipleData = historyAttemptPayload.getQuestionMultipleData();
                if (questionMultipleData == null) {
                    LogUtils.INSTANCE.debugInfo("HistoryPayloadRenderAdapter", "文科多题历史数据解析失败，跳过渲染");
                    return Unit.INSTANCE;
                }
                Function1<Continuation<? super SolvedProblem>, Object> function3 = this.loadProblem;
                anonymousClass1.L$0 = this;
                anonymousClass1.L$1 = historyAttemptPayload;
                anonymousClass1.L$2 = questionMultipleData;
                anonymousClass1.label = 2;
                Object objInvoke3 = function3.invoke(anonymousClass1);
                if (objInvoke3 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                historyAttemptPayload3 = historyAttemptPayload;
                v9QuestionMultipleData = questionMultipleData;
                objInvoke = objInvoke3;
                historyPayloadRenderAdapter2 = this;
                solvedProblem2 = (SolvedProblem) objInvoke;
                if (((Boolean) historyPayloadRenderAdapter2.shouldUseCompatRenderer.invoke(solvedProblem2)).booleanValue()) {
                    historyPayloadRenderAdapter2.renderMultipleCompat.invoke(v9QuestionMultipleData, historyAttemptPayload3.getFeedbackState(), solvedProblem2, historyAttemptPayload3.getDisplayModulesJson());
                } else {
                    historyPayloadRenderAdapter2.renderMultipleLegacy.invoke(v9QuestionMultipleData);
                }
            }
        } else if (i2 == 1) {
            v9QuestionSingleData = (V9QuestionSingleData) anonymousClass1.L$2;
            historyAttemptPayload2 = (HistoryAttemptPayload) anonymousClass1.L$1;
            historyPayloadRenderAdapter = (HistoryPayloadRenderAdapter) anonymousClass1.L$0;
            ResultKt.throwOnFailure(objInvoke);
            solvedProblem = (SolvedProblem) objInvoke;
            if (((Boolean) historyPayloadRenderAdapter.shouldUseCompatRenderer.invoke(solvedProblem)).booleanValue()) {
                historyPayloadRenderAdapter.renderSingleCompat.invoke(v9QuestionSingleData, historyAttemptPayload2.getFeedbackState(), solvedProblem, historyAttemptPayload2.getDisplayModulesJson());
            } else {
                historyPayloadRenderAdapter.renderSingleLegacy.invoke(v9QuestionSingleData);
            }
        } else if (i2 == 2) {
            v9QuestionMultipleData = (V9QuestionMultipleData) anonymousClass1.L$2;
            historyAttemptPayload3 = (HistoryAttemptPayload) anonymousClass1.L$1;
            historyPayloadRenderAdapter2 = (HistoryPayloadRenderAdapter) anonymousClass1.L$0;
            ResultKt.throwOnFailure(objInvoke);
            solvedProblem2 = (SolvedProblem) objInvoke;
            if (((Boolean) historyPayloadRenderAdapter2.shouldUseCompatRenderer.invoke(solvedProblem2)).booleanValue()) {
                historyPayloadRenderAdapter2.renderMultipleCompat.invoke(v9QuestionMultipleData, historyAttemptPayload3.getFeedbackState(), solvedProblem2, historyAttemptPayload3.getDisplayModulesJson());
            } else {
                historyPayloadRenderAdapter2.renderMultipleLegacy.invoke(v9QuestionMultipleData);
            }
        } else {
            if (i2 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            historyAttemptPayload = (HistoryAttemptPayload) anonymousClass1.L$1;
            historyPayloadRenderAdapter3 = (HistoryPayloadRenderAdapter) anonymousClass1.L$0;
            ResultKt.throwOnFailure(objInvoke);
            historyPayloadRenderAdapter3.renderNormal.invoke(historyAttemptPayload, (SolvedProblem) objInvoke);
        }
        return Unit.INSTANCE;
    }
}
