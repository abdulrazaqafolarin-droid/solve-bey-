package io.cloudx.sdk.internal.ilrd.provider;

import android.os.Bundle;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import io.cloudx.sdk.internal.ilrd.model.IlrdProviderEvent;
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
import kotlinx.coroutines.flow.MutableSharedFlow;

/* JADX INFO: compiled from: ApplovinIlrd.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "io.cloudx.sdk.internal.ilrd.provider.ApplovinIlrd$createCallback$1$onMessageReceived$1", f = "ApplovinIlrd.kt", i = {}, l = {120}, m = "invokeSuspend", n = {}, s = {})
public final class ApplovinIlrd$createCallback$1$onMessageReceived$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ AppLovinCommunicatorMessage $message;
    int label;
    final /* synthetic */ ApplovinIlrd this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ApplovinIlrd$createCallback$1$onMessageReceived$1(ApplovinIlrd applovinIlrd, AppLovinCommunicatorMessage appLovinCommunicatorMessage, Continuation<? super ApplovinIlrd$createCallback$1$onMessageReceived$1> continuation) {
        super(2, continuation);
        this.this$0 = applovinIlrd;
        this.$message = appLovinCommunicatorMessage;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ApplovinIlrd$createCallback$1$onMessageReceived$1(this.this$0, this.$message, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ApplovinIlrd applovinIlrd = this.this$0;
            Bundle messageData = this.$message.getMessageData();
            Intrinsics.checkNotNullExpressionValue(messageData, "getMessageData(...)");
            IlrdProviderEvent ilrdProviderEventG = applovinIlrd.g(messageData);
            MutableSharedFlow mutableSharedFlow = this.this$0._events;
            this.label = 1;
            if (mutableSharedFlow.emit(ilrdProviderEventG, this) == coroutine_suspended) {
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

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ApplovinIlrd$createCallback$1$onMessageReceived$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
