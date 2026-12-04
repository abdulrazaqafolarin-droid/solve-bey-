package com.mathsolvenow.panda.ui.detail;

import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.app.App;
import com.mathsolvenow.panda.databinding.LayoutAnswerAttemptPlaceholderBinding;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.YieldKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: AnswerAttemptFragment.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.AnswerAttemptFragment$startStreamingBinding$1", f = "AnswerAttemptFragment.kt", i = {}, l = {629}, m = "invokeSuspend", n = {}, s = {})
public final class AnswerAttemptFragment$startStreamingBinding$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ AnswerAttemptFragment this$0;

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.detail.AnswerAttemptFragment$startStreamingBinding$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: AnswerAttemptFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.AnswerAttemptFragment$startStreamingBinding$1$1", f = "AnswerAttemptFragment.kt", i = {}, l = {519}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ AnswerAttemptFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(AnswerAttemptFragment answerAttemptFragment, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = answerAttemptFragment;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow<WebViewEventV2> webViewEventsV2 = App.INSTANCE.getAppResolveDetailViewModelV2().getWebViewEventsV2();
                final AnswerAttemptFragment answerAttemptFragment = this.this$0;
                FlowCollector flowCollector = new FlowCollector() { // from class: com.mathsolvenow.panda.ui.detail.AnswerAttemptFragment.startStreamingBinding.1.1.1
                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final Object emit(WebViewEventV2 webViewEventV2, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
                        LogUtils.INSTANCE.debugInfo(answerAttemptFragment.TAG, "收到事件，hash:" + answerAttemptFragment.hashCode() + " " + webViewEventV2.getClass().getSimpleName() + ", 当前curAddType: " + answerAttemptFragment.curAddType + ", 事件详情: " + webViewEventV2);
                        if (!answerAttemptFragment.isActive()) {
                            return Unit.INSTANCE;
                        }
                        if (!Intrinsics.areEqual(answerAttemptFragment.J0(), App.INSTANCE.getAppResolveDetailViewModelV2().getAnswerId())) {
                            return Unit.INSTANCE;
                        }
                        if (!answerAttemptFragment.isSetHeightWrap.get()) {
                            answerAttemptFragment.isSetHeightWrap.set(true);
                            SolveDetailHelper solveDetailHelperM0 = answerAttemptFragment.M0();
                            if (solveDetailHelperM0 != null) {
                                solveDetailHelperM0.setPagerHeightWrap(answerAttemptFragment.F0(), answerAttemptFragment.D0());
                            }
                        }
                        if (answerAttemptFragment.O0() && !(webViewEventV2 instanceof WebViewEventV2.MoreQuestionSolveAllDataV2) && !(webViewEventV2 instanceof WebViewEventV2.ArtSingleFinishDataV2) && !(webViewEventV2 instanceof WebViewEventV2.ArtSingleJudgeFinishDataV2) && !(webViewEventV2 instanceof WebViewEventV2.ArtMoreFinishDataV2)) {
                            answerAttemptFragment.P0(webViewEventV2);
                            return Unit.INSTANCE;
                        }
                        if (webViewEventV2 instanceof WebViewEventV2.SolveGraphTypeV2) {
                            answerAttemptFragment.eventQueue.addLast(webViewEventV2);
                            answerAttemptFragment.j1();
                        } else if (webViewEventV2 instanceof WebViewEventV2.SolveRenderTypeV2) {
                            answerAttemptFragment.mCurType = (WebViewEventV2.SolveRenderTypeV2) webViewEventV2;
                            answerAttemptFragment.eventQueue.addLast(webViewEventV2);
                            answerAttemptFragment.j1();
                        } else if (webViewEventV2 instanceof WebViewEventV2.SolveEmitFinalAnswerV2) {
                            answerAttemptFragment.eventQueue.addLast(webViewEventV2);
                            answerAttemptFragment.j1();
                            answerAttemptFragment.mPageShowFinalTime = Boxing.boxLong(System.currentTimeMillis());
                        } else if (webViewEventV2 instanceof WebViewEventV2.SolveAppendStepTitleV2) {
                            answerAttemptFragment.eventQueue.addLast(webViewEventV2);
                            answerAttemptFragment.j1();
                            answerAttemptFragment.O1();
                        } else if (webViewEventV2 instanceof WebViewEventV2.SolveUpdateStepTitleV2) {
                            answerAttemptFragment.eventQueue.addLast(webViewEventV2);
                            answerAttemptFragment.j1();
                        } else if (webViewEventV2 instanceof WebViewEventV2.SolveCreateWebViewV2) {
                            answerAttemptFragment.eventQueue.addLast(webViewEventV2);
                            answerAttemptFragment.j1();
                            answerAttemptFragment.O1();
                        } else if ((webViewEventV2 instanceof WebViewEventV2.SolveAppendContentV2) || (webViewEventV2 instanceof WebViewEventV2.SolveAppendQuestionV2) || (webViewEventV2 instanceof WebViewEventV2.SolveDoneV2)) {
                            answerAttemptFragment.eventQueue.addLast(webViewEventV2);
                            answerAttemptFragment.j1();
                        } else if (webViewEventV2 instanceof WebViewEventV2.SolveErrorV2) {
                            ((LayoutAnswerAttemptPlaceholderBinding) answerAttemptFragment.getMDatabind()).animationLayout.setVisibility(8);
                            ((LayoutAnswerAttemptPlaceholderBinding) answerAttemptFragment.getMDatabind()).lySteps.setVisibility(8);
                            LiveEventBus.get(SolveyStreamDetailActivityV2.EVENT_HIDE_RE_ANSWER, Boolean.TYPE).post(Boxing.boxBoolean(true));
                            answerAttemptFragment.r1(((WebViewEventV2.SolveErrorV2) webViewEventV2).getError());
                        } else if (webViewEventV2 instanceof WebViewEventV2.MoreQuestionSolveAllDataV2) {
                            FragmentActivity activity = answerAttemptFragment.getActivity();
                            if (activity != null) {
                                AnswerAttemptFragment answerAttemptFragment2 = answerAttemptFragment;
                                LinearLayout linearLayout = ((LayoutAnswerAttemptPlaceholderBinding) answerAttemptFragment2.getMDatabind()).lySteps;
                                Intrinsics.checkNotNullExpressionValue(linearLayout, "lySteps");
                                answerAttemptFragment2.k0(activity, linearLayout, ((WebViewEventV2.MoreQuestionSolveAllDataV2) webViewEventV2).getAnswerData());
                            }
                        } else {
                            if (!(webViewEventV2 instanceof WebViewEventV2.ArtSingleJudgeFinishDataV2) && !(webViewEventV2 instanceof WebViewEventV2.ArtMoreFinishDataV2) && !(webViewEventV2 instanceof WebViewEventV2.ArtSingleFinishDataV2)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            answerAttemptFragment.eventQueue.addLast(webViewEventV2);
                            answerAttemptFragment.j1();
                        }
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (webViewEventsV2.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnswerAttemptFragment$startStreamingBinding$1(AnswerAttemptFragment answerAttemptFragment, Continuation<? super AnswerAttemptFragment$startStreamingBinding$1> continuation) {
        super(2, continuation);
        this.this$0 = answerAttemptFragment;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AnswerAttemptFragment$startStreamingBinding$1 answerAttemptFragment$startStreamingBinding$1 = new AnswerAttemptFragment$startStreamingBinding$1(this.this$0, continuation);
        answerAttemptFragment$startStreamingBinding$1.L$0 = obj;
        return answerAttemptFragment$startStreamingBinding$1;
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            LogUtils.INSTANCE.debugInfo("流式", "startStreamingBinding 调用，hash:" + App.INSTANCE.getAppResolveDetailViewModelV2().getWebViewEventsV2().hashCode());
            BuildersKt.launch$default(coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(this.this$0, null), 3, (Object) null);
            this.label = 1;
            if (YieldKt.yield(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        App.INSTANCE.getAppResolveDetailViewModelV2().startProcessingEvents();
        SolveDetailHelper solveDetailHelperM0 = this.this$0.M0();
        if (solveDetailHelperM0 != null) {
            solveDetailHelperM0.disableBottomAsk();
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
