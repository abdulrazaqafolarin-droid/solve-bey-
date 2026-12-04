package com.mathsolvenow.panda.ui.main.aitutor;

import com.mathsolvenow.panda.data.model.entity.AiTutor;
import com.mathsolvenow.panda.data.repository.local.AiTutorRepository;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: AiTutorViewModel.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.main.aitutor.AiTutorViewModel$updateMsgFail$1", f = "AiTutorViewModel.kt", i = {}, l = {420}, m = "invokeSuspend", n = {}, s = {})
public final class AiTutorViewModel$updateMsgFail$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ AiTutor $sendAiTutor;
    int label;
    final /* synthetic */ AiTutorViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiTutorViewModel$updateMsgFail$1(AiTutorViewModel aiTutorViewModel, AiTutor aiTutor, Continuation<? super AiTutorViewModel$updateMsgFail$1> continuation) {
        super(2, continuation);
        this.this$0 = aiTutorViewModel;
        this.$sendAiTutor = aiTutor;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AiTutorViewModel$updateMsgFail$1(this.this$0, this.$sendAiTutor, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object objFindAiTutor;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            AiTutorRepository repository = this.this$0.getRepository();
            long askTime = this.$sendAiTutor.getAskTime();
            this.label = 1;
            objFindAiTutor = repository.findAiTutor(askTime, 2, this);
            if (objFindAiTutor == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objFindAiTutor = obj;
        }
        AiTutor aiTutor = (AiTutor) objFindAiTutor;
        if (aiTutor != null) {
            this.this$0.updateMessage(new AiTutor(aiTutor.getMessageType(), aiTutor.getAskTime(), aiTutor.getRequestStatus(), 2, aiTutor.getTitle(), aiTutor.getDialogueText(), aiTutor.getAnswer(), aiTutor.getEmoji(), aiTutor.getResponseTime(), aiTutor.getRequestTime()));
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
