package com.mathsolvenow.panda.ui.ask;

import com.mathsolvenow.panda.data.model.bean.MessageUiEvent;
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
import kotlinx.coroutines.flow.MutableSharedFlow;

/* JADX INFO: compiled from: SolveAskViewModel.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.ask.SolveAskViewModel$saveErrorData$1$1", f = "SolveAskViewModel.kt", i = {}, l = {614}, m = "invokeSuspend", n = {}, s = {})
public final class SolveAskViewModel$saveErrorData$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $errorMsg;
    final /* synthetic */ ProblemMessage $it;
    int label;
    final /* synthetic */ SolveAskViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SolveAskViewModel$saveErrorData$1$1(SolveAskViewModel solveAskViewModel, ProblemMessage problemMessage, String str, Continuation<? super SolveAskViewModel$saveErrorData$1$1> continuation) {
        super(2, continuation);
        this.this$0 = solveAskViewModel;
        this.$it = problemMessage;
        this.$errorMsg = str;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SolveAskViewModel$saveErrorData$1$1(this.this$0, this.$it, this.$errorMsg, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            MutableSharedFlow mutableSharedFlow = this.this$0._messageUpdateFlow;
            MessageUiEvent.StreamError streamError = new MessageUiEvent.StreamError(this.$it, this.$errorMsg);
            this.label = 1;
            if (mutableSharedFlow.emit(streamError, this) == coroutine_suspended) {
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
