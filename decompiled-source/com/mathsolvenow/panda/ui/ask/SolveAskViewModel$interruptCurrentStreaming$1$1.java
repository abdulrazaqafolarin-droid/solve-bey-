package com.mathsolvenow.panda.ui.ask;

import android.text.TextUtils;
import androidx.lifecycle.ViewModelKt;
import com.mathsolvenow.panda.data.model.bean.MessageUiEvent;
import com.mathsolvenow.panda.data.model.entity.ProblemMessage;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* JADX INFO: compiled from: SolveAskViewModel.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.ask.SolveAskViewModel$interruptCurrentStreaming$1$1", f = "SolveAskViewModel.kt", i = {0, 1}, l = {687, 696}, m = "invokeSuspend", n = {"message", "message"}, s = {"L$1", "L$1"})
public final class SolveAskViewModel$interruptCurrentStreaming$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Job $job;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ SolveAskViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SolveAskViewModel$interruptCurrentStreaming$1$1(SolveAskViewModel solveAskViewModel, Job job, Continuation<? super SolveAskViewModel$interruptCurrentStreaming$1$1> continuation) {
        super(2, continuation);
        this.this$0 = solveAskViewModel;
        this.$job = job;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SolveAskViewModel$interruptCurrentStreaming$1$1(this.this$0, this.$job, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        SolveAskViewModel solveAskViewModel;
        ProblemMessage problemMessage;
        ProblemMessage problemMessage2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ProblemMessage problemMessage3 = this.this$0.currentTargetMessage;
            if (problemMessage3 != null) {
                solveAskViewModel = this.this$0;
                if (TextUtils.isEmpty(problemMessage3.getContent())) {
                    MutableSharedFlow mutableSharedFlow = solveAskViewModel._messageUpdateFlow;
                    MessageUiEvent.StreamError streamError = new MessageUiEvent.StreamError(problemMessage3, "请求被用户中断");
                    this.L$0 = solveAskViewModel;
                    this.L$1 = problemMessage3;
                    this.label = 1;
                    if (mutableSharedFlow.emit(streamError, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    problemMessage2 = problemMessage3;
                    BuildersKt.launch$default(ViewModelKt.getViewModelScope(solveAskViewModel), (CoroutineContext) null, (CoroutineStart) null, new SolveAskViewModel$interruptCurrentStreaming$1$1$1$1(problemMessage2, solveAskViewModel, null), 3, (Object) null);
                } else {
                    MutableSharedFlow mutableSharedFlow2 = solveAskViewModel._messageUpdateFlow;
                    MessageUiEvent.StreamInterrupted streamInterrupted = new MessageUiEvent.StreamInterrupted(problemMessage3);
                    this.L$0 = solveAskViewModel;
                    this.L$1 = problemMessage3;
                    this.label = 2;
                    if (mutableSharedFlow2.emit(streamInterrupted, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    problemMessage = problemMessage3;
                    BuildersKt.launch$default(ViewModelKt.getViewModelScope(solveAskViewModel), (CoroutineContext) null, (CoroutineStart) null, new SolveAskViewModel$interruptCurrentStreaming$1$1$1$2(problemMessage, solveAskViewModel, null), 3, (Object) null);
                }
            }
        } else if (i == 1) {
            problemMessage2 = (ProblemMessage) this.L$1;
            solveAskViewModel = (SolveAskViewModel) this.L$0;
            ResultKt.throwOnFailure(obj);
            BuildersKt.launch$default(ViewModelKt.getViewModelScope(solveAskViewModel), (CoroutineContext) null, (CoroutineStart) null, new SolveAskViewModel$interruptCurrentStreaming$1$1$1$1(problemMessage2, solveAskViewModel, null), 3, (Object) null);
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            problemMessage = (ProblemMessage) this.L$1;
            solveAskViewModel = (SolveAskViewModel) this.L$0;
            ResultKt.throwOnFailure(obj);
            BuildersKt.launch$default(ViewModelKt.getViewModelScope(solveAskViewModel), (CoroutineContext) null, (CoroutineStart) null, new SolveAskViewModel$interruptCurrentStreaming$1$1$1$2(problemMessage, solveAskViewModel, null), 3, (Object) null);
        }
        Job.DefaultImpls.cancel$default(this.$job, (CancellationException) null, 1, (Object) null);
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
