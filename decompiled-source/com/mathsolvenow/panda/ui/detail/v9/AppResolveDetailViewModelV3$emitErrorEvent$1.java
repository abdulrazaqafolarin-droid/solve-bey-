package com.mathsolvenow.panda.ui.detail.v9;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: AppResolveDetailViewModelV3.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.v9.AppResolveDetailViewModelV3$emitErrorEvent$1", f = "AppResolveDetailViewModelV3.kt", i = {}, l = {1311}, m = "invokeSuspend", n = {}, s = {})
public final class AppResolveDetailViewModelV3$emitErrorEvent$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ SolveDetailV9Event.ErrorEvent.ErrorType $errorType;
    final /* synthetic */ String $questionId;
    final /* synthetic */ Throwable $throwable;
    int label;
    final /* synthetic */ AppResolveDetailViewModelV3 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppResolveDetailViewModelV3$emitErrorEvent$1(AppResolveDetailViewModelV3 appResolveDetailViewModelV3, String str, Throwable th, SolveDetailV9Event.ErrorEvent.ErrorType errorType, Continuation<? super AppResolveDetailViewModelV3$emitErrorEvent$1> continuation) {
        super(2, continuation);
        this.this$0 = appResolveDetailViewModelV3;
        this.$questionId = str;
        this.$throwable = th;
        this.$errorType = errorType;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AppResolveDetailViewModelV3$emitErrorEvent$1(this.this$0, this.$questionId, this.$throwable, this.$errorType, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            String str = this.this$0.currentAnswerId;
            if (str == null) {
                return Unit.INSTANCE;
            }
            AppResolveDetailViewModelV3 appResolveDetailViewModelV3 = this.this$0;
            String str2 = this.$questionId;
            Throwable th = this.$throwable;
            SolveDetailV9Event.ErrorEvent errorEvent = new SolveDetailV9Event.ErrorEvent(th, th.getMessage(), this.$errorType, null, null, null, 56, null);
            this.label = 1;
            if (appResolveDetailViewModelV3.n(str2, str, errorEvent, this) == coroutine_suspended) {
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
