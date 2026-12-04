package com.mathsolvenow.panda.viewmodel;

import com.mathsolvenow.panda.ui.detail.WebViewEventV2;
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

/* JADX INFO: compiled from: AppResolveDetailViewModelV2.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.viewmodel.AppResolveDetailViewModelV2$emitEvent$2", f = "AppResolveDetailViewModelV2.kt", i = {}, l = {255, 257}, m = "invokeSuspend", n = {}, s = {})
public final class AppResolveDetailViewModelV2$emitEvent$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ WebViewEventV2 $event;
    int label;
    final /* synthetic */ AppResolveDetailViewModelV2 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppResolveDetailViewModelV2$emitEvent$2(AppResolveDetailViewModelV2 appResolveDetailViewModelV2, WebViewEventV2 webViewEventV2, Continuation<? super AppResolveDetailViewModelV2$emitEvent$2> continuation) {
        super(2, continuation);
        this.this$0 = appResolveDetailViewModelV2;
        this.$event = webViewEventV2;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AppResolveDetailViewModelV2$emitEvent$2(this.this$0, this.$event, continuation);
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
        AppResolveDetailViewModelV2 appResolveDetailViewModelV2 = this.this$0;
        this.label = 1;
        if (appResolveDetailViewModelV2.p(this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        MutableSharedFlow mutableSharedFlow = this.this$0._webViewEventV2;
        WebViewEventV2 webViewEventV2 = this.$event;
        this.label = 2;
        if (mutableSharedFlow.emit(webViewEventV2, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
