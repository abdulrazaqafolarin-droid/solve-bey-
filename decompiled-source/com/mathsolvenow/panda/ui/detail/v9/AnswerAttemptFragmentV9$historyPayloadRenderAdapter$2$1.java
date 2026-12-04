package com.mathsolvenow.panda.ui.detail.v9;

import com.mathsolvenow.panda.data.model.entity.SolvedProblem;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: AnswerAttemptFragmentV9.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n"}, d2 = {"<anonymous>", "Lcom/mathsolvenow/panda/data/model/entity/SolvedProblem;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.v9.AnswerAttemptFragmentV9$historyPayloadRenderAdapter$2$1", f = "AnswerAttemptFragmentV9.kt", i = {}, l = {265}, m = "invokeSuspend", n = {}, s = {})
public final class AnswerAttemptFragmentV9$historyPayloadRenderAdapter$2$1 extends SuspendLambda implements Function1<Continuation<? super SolvedProblem>, Object> {
    int label;
    final /* synthetic */ AnswerAttemptFragmentV9 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnswerAttemptFragmentV9$historyPayloadRenderAdapter$2$1(AnswerAttemptFragmentV9 answerAttemptFragmentV9, Continuation<? super AnswerAttemptFragmentV9$historyPayloadRenderAdapter$2$1> continuation) {
        super(1, continuation);
        this.this$0 = answerAttemptFragmentV9;
    }

    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new AnswerAttemptFragmentV9$historyPayloadRenderAdapter$2$1(this.this$0, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            AnswerAttemptV9ViewModel answerAttemptV9ViewModel = (AnswerAttemptV9ViewModel) this.this$0.getMViewModel();
            String strH0 = this.this$0.H0();
            this.label = 1;
            obj = answerAttemptV9ViewModel.getProblem(strH0, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }

    public final Object invoke(Continuation<? super SolvedProblem> continuation) {
        return create(continuation).invokeSuspend(Unit.INSTANCE);
    }
}
