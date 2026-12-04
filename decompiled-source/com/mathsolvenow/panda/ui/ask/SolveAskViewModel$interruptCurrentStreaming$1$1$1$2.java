package com.mathsolvenow.panda.ui.ask;

import com.mathsolvenow.panda.data.model.bean.AskMsgStatus;
import com.mathsolvenow.panda.data.model.entity.ProblemMessage;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: SolveAskViewModel.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.ask.SolveAskViewModel$interruptCurrentStreaming$1$1$1$2", f = "SolveAskViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class SolveAskViewModel$interruptCurrentStreaming$1$1$1$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ProblemMessage $message;
    int label;
    final /* synthetic */ SolveAskViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SolveAskViewModel$interruptCurrentStreaming$1$1$1$2(ProblemMessage problemMessage, SolveAskViewModel solveAskViewModel, Continuation<? super SolveAskViewModel$interruptCurrentStreaming$1$1$1$2> continuation) {
        super(2, continuation);
        this.$message = problemMessage;
        this.this$0 = solveAskViewModel;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SolveAskViewModel$interruptCurrentStreaming$1$1$1$2(this.$message, this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        this.$message.setLocalStatus(AskMsgStatus.Interrupted.getStatus());
        this.$message.setStatus(0);
        this.this$0.h(this.$message);
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
