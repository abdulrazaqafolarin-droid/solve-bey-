package com.mathsolvenow.panda.ui.detail.v9;

import com.mathsolvenow.panda.data.model.bean.QuestionStatusFieldMapper;
import com.mathsolvenow.panda.data.model.entity.SolvedProblem;
import com.mathsolvenow.panda.data.repository.local.SolveyRepository;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: AnswerAttemptV9ViewModel.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.v9.AnswerAttemptV9ViewModel$updateQuestionVideoGeneratingStatus$2", f = "AnswerAttemptV9ViewModel.kt", i = {}, l = {195, 198}, m = "invokeSuspend", n = {}, s = {})
public final class AnswerAttemptV9ViewModel$updateQuestionVideoGeneratingStatus$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $questionId;
    int label;
    final /* synthetic */ AnswerAttemptV9ViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnswerAttemptV9ViewModel$updateQuestionVideoGeneratingStatus$2(AnswerAttemptV9ViewModel answerAttemptV9ViewModel, String str, Continuation<? super AnswerAttemptV9ViewModel$updateQuestionVideoGeneratingStatus$2> continuation) {
        super(2, continuation);
        this.this$0 = answerAttemptV9ViewModel;
        this.$questionId = str;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AnswerAttemptV9ViewModel$updateQuestionVideoGeneratingStatus$2(this.this$0, this.$questionId, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        SolveyRepository solveyRepository = this.this$0.repository;
        String str = this.$questionId;
        this.label = 1;
        obj = solveyRepository.getByQuestionId(str, this);
        if (obj == coroutine_suspended) {
            return coroutine_suspended;
        }
        SolvedProblem solvedProblem = (SolvedProblem) obj;
        if (solvedProblem == null) {
            return Unit.INSTANCE;
        }
        if (!Intrinsics.areEqual(solvedProblem.getHtmlVideoStatus(), QuestionStatusFieldMapper.VIDEO_STATUS_GENERATING)) {
            solvedProblem.setHtmlVideoStatus(QuestionStatusFieldMapper.VIDEO_STATUS_GENERATING);
            SolveyRepository solveyRepository2 = this.this$0.repository;
            this.label = 2;
            if (solveyRepository2.update(solvedProblem, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
