package com.mathsolvenow.panda.ui.ask;

import com.mathsolvenow.panda.data.model.entity.ProblemMsgType;
import com.mathsolvenow.panda.data.repository.local.SolveAskRepository;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: SolveAskViewModel.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.ask.SolveAskViewModel$createNonStepConversationFirstTime$1", f = "SolveAskViewModel.kt", i = {1}, l = {161, 165, 169}, m = "invokeSuspend", n = {"conversationId"}, s = {"J$0"})
public final class SolveAskViewModel$createNonStepConversationFirstTime$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $askMsg;
    long J$0;
    int label;
    final /* synthetic */ SolveAskViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SolveAskViewModel$createNonStepConversationFirstTime$1(SolveAskViewModel solveAskViewModel, String str, Continuation<? super SolveAskViewModel$createNonStepConversationFirstTime$1> continuation) {
        super(2, continuation);
        this.this$0 = solveAskViewModel;
        this.$askMsg = str;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SolveAskViewModel$createNonStepConversationFirstTime$1(this.this$0, this.$askMsg, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00d7 A[RETURN] */
    public final Object invokeSuspend(Object obj) {
        Object objCreateNewConversation;
        long j;
        SolveAskRepository repository;
        String questionId;
        String answerId;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                    objCreateNewConversation = obj;
                } else if (i == 2) {
                    long j2 = this.J$0;
                    ResultKt.throwOnFailure(obj);
                    j = j2;
                    repository = this.this$0.getRepository();
                    questionId = this.this$0.getAskData().getQuestionId();
                    answerId = this.this$0.getAskData().getAnswerId();
                    this.label = 3;
                    if (repository.addAssistantMessagePending(j, (38 & 2) != 0 ? ProblemMsgType.ServerMsg.getValue() : 0, (38 & 4) != 0 ? "" : null, questionId, (38 & 16) != 0 ? null : answerId, (38 & 32) != 0 ? -1 : null, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                SolveAskViewModel.getMsgData$default(this.this$0, null, 1, null);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            SolveAskRepository repository2 = this.this$0.getRepository();
            String questionId2 = this.this$0.getAskData().getQuestionId();
            String answerId2 = this.this$0.getAskData().getAnswerId();
            this.label = 1;
            objCreateNewConversation = repository2.createNewConversation(questionId2, (124 & 2) != 0 ? null : answerId2, (124 & 4) != 0 ? null : null, (124 & 8) != 0 ? null : null, (124 & 16) != 0 ? null : null, (124 & 32) != 0 ? null : null, (124 & 64) != 0 ? null : null, this);
            if (objCreateNewConversation == coroutine_suspended) {
                return coroutine_suspended;
            }
            long jLongValue = ((Number) objCreateNewConversation).longValue();
            this.this$0.setCurrentConversationId(Boxing.boxLong(jLongValue));
            SolveAskRepository repository3 = this.this$0.getRepository();
            String str = this.$askMsg;
            int value = ProblemMsgType.InputMsg.getValue();
            String questionId3 = this.this$0.getAskData().getQuestionId();
            String answerId3 = this.this$0.getAskData().getAnswerId();
            this.J$0 = jLongValue;
            this.label = 2;
            if (repository3.addUserMessage(jLongValue, str, value, (72 & 8) != 0 ? null : null, questionId3, (72 & 32) != 0 ? null : answerId3, (72 & 64) != 0 ? -1 : null, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            j = jLongValue;
            repository = this.this$0.getRepository();
            questionId = this.this$0.getAskData().getQuestionId();
            answerId = this.this$0.getAskData().getAnswerId();
            this.label = 3;
            if (repository.addAssistantMessagePending(j, (38 & 2) != 0 ? ProblemMsgType.ServerMsg.getValue() : 0, (38 & 4) != 0 ? "" : null, questionId, (38 & 16) != 0 ? null : answerId, (38 & 32) != 0 ? -1 : null, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            SolveAskViewModel.getMsgData$default(this.this$0, null, 1, null);
            return Unit.INSTANCE;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
