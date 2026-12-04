package com.mathsolvenow.panda.ui.main.aitutor;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.Call;

/* JADX INFO: compiled from: AiTutorViewModel.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.main.aitutor.AiTutorViewModel$startStreamChatData$1", f = "AiTutorViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class AiTutorViewModel$startStreamChatData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Call $newCall;
    int label;
    final /* synthetic */ AiTutorViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiTutorViewModel$startStreamChatData$1(AiTutorViewModel aiTutorViewModel, Call call, Continuation<? super AiTutorViewModel$startStreamChatData$1> continuation) {
        super(2, continuation);
        this.this$0 = aiTutorViewModel;
        this.$newCall = call;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AiTutorViewModel$startStreamChatData$1(this.this$0, this.$newCall, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        Call call = this.this$0.currentCall;
        if (call != null) {
            call.cancel();
        }
        this.this$0.currentCall = this.$newCall;
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
