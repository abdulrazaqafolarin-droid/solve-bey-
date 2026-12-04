package com.mathsolvenow.panda.ui.ocr.v9;

import com.mathsolvenow.panda.ui.detail.v9.SolveDetailV9Event;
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

/* JADX INFO: compiled from: OcrActivityV9ViewModel.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.ocr.v9.OcrActivityV9ViewModel$handleSolveEvent$2", f = "OcrActivityV9ViewModel.kt", i = {}, l = {314, 315}, m = "invokeSuspend", n = {}, s = {})
public final class OcrActivityV9ViewModel$handleSolveEvent$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ SolveDetailV9Event $event;
    int label;
    final /* synthetic */ OcrActivityV9ViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OcrActivityV9ViewModel$handleSolveEvent$2(OcrActivityV9ViewModel ocrActivityV9ViewModel, SolveDetailV9Event solveDetailV9Event, Continuation<? super OcrActivityV9ViewModel$handleSolveEvent$2> continuation) {
        super(2, continuation);
        this.this$0 = ocrActivityV9ViewModel;
        this.$event = solveDetailV9Event;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OcrActivityV9ViewModel$handleSolveEvent$2(this.this$0, this.$event, continuation);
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
        MutableSharedFlow mutableSharedFlow = this.this$0._uiEvent;
        OcrActivityV9ViewModel.UiEvent.OcrError ocrError = new OcrActivityV9ViewModel.UiEvent.OcrError(((SolveDetailV9Event.ErrorEvent) this.$event).getError());
        this.label = 1;
        if (mutableSharedFlow.emit(ocrError, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        MutableSharedFlow mutableSharedFlow2 = this.this$0._uiEvent;
        OcrActivityV9ViewModel.UiEvent.ShowNetworkErrorDialog showNetworkErrorDialog = OcrActivityV9ViewModel.UiEvent.ShowNetworkErrorDialog.INSTANCE;
        this.label = 2;
        if (mutableSharedFlow2.emit(showNetworkErrorDialog, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
