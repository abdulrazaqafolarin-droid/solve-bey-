package com.mathsolvenow.panda.ui.multiphoto;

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

/* JADX INFO: compiled from: MultiPhotoViewModel.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.multiphoto.MultiPhotoViewModel$handleSolveEvent$1", f = "MultiPhotoViewModel.kt", i = {}, l = {457}, m = "invokeSuspend", n = {}, s = {})
public final class MultiPhotoViewModel$handleSolveEvent$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $answerId;
    final /* synthetic */ String $cropPath;
    final /* synthetic */ String $questionId;
    int label;
    final /* synthetic */ MultiPhotoViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiPhotoViewModel$handleSolveEvent$1(MultiPhotoViewModel multiPhotoViewModel, String str, String str2, String str3, Continuation<? super MultiPhotoViewModel$handleSolveEvent$1> continuation) {
        super(2, continuation);
        this.this$0 = multiPhotoViewModel;
        this.$questionId = str;
        this.$answerId = str2;
        this.$cropPath = str3;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MultiPhotoViewModel$handleSolveEvent$1(this.this$0, this.$questionId, this.$answerId, this.$cropPath, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            MutableSharedFlow mutableSharedFlow = this.this$0._uiEvent;
            MultiPhotoViewModel.UiEvent.NavigateToDetail navigateToDetail = new MultiPhotoViewModel.UiEvent.NavigateToDetail(this.$questionId, this.$answerId, this.$cropPath, this.this$0.getFromScan(), this.this$0.getIsMultipleMode());
            this.label = 1;
            if (mutableSharedFlow.emit(navigateToDetail, this) == coroutine_suspended) {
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
