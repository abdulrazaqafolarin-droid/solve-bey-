package com.mathsolvenow.panda.ui.detail.v9;

import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.databinding.LayoutAnswerAttemptPlaceholderV9Binding;
import com.mathsolvenow.panda.ui.detail.v9.render.adapter.HistoryPayloadRenderAdapter;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: AnswerAttemptFragmentV9.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.v9.AnswerAttemptFragmentV9$renderHistoryByQuestionType$4", f = "AnswerAttemptFragmentV9.kt", i = {}, l = {2807}, m = "invokeSuspend", n = {}, s = {})
public final class AnswerAttemptFragmentV9$renderHistoryByQuestionType$4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ HistoryAttemptPayload $historyPayload;
    int label;
    final /* synthetic */ AnswerAttemptFragmentV9 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnswerAttemptFragmentV9$renderHistoryByQuestionType$4(AnswerAttemptFragmentV9 answerAttemptFragmentV9, HistoryAttemptPayload historyAttemptPayload, Continuation<? super AnswerAttemptFragmentV9$renderHistoryByQuestionType$4> continuation) {
        super(2, continuation);
        this.this$0 = answerAttemptFragmentV9;
        this.$historyPayload = historyAttemptPayload;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AnswerAttemptFragmentV9$renderHistoryByQuestionType$4(this.this$0, this.$historyPayload, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (!this.this$0.isActive()) {
                    return Unit.INSTANCE;
                }
                HistoryPayloadRenderAdapter historyPayloadRenderAdapterF0 = this.this$0.F0();
                HistoryAttemptPayload historyAttemptPayload = this.$historyPayload;
                this.label = 1;
                if (historyPayloadRenderAdapterF0.render(historyAttemptPayload, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (!this.this$0.isActive()) {
                return Unit.INSTANCE;
            }
            ((LayoutAnswerAttemptPlaceholderV9Binding) this.this$0.getMDatabind()).animationLayout.setVisibility(8);
            this.this$0.y1();
            return Unit.INSTANCE;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            LogUtils.INSTANCE.debugInfo(this.this$0.TAG, "渲染历史数据失败: questionType=" + this.$historyPayload.getQuestionType() + ", " + e2.getMessage());
            if (!this.this$0.isActive()) {
                return Unit.INSTANCE;
            }
            this.this$0.t0();
            ((LayoutAnswerAttemptPlaceholderV9Binding) this.this$0.getMDatabind()).animationLayout.setVisibility(8);
            ((LayoutAnswerAttemptPlaceholderV9Binding) this.this$0.getMDatabind()).errorView.setVisibility(0);
        }
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
