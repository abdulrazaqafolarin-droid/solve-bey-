package io.cloudx.sdk.internal.ilrd;

import io.cloudx.sdk.internal.ilrd.model.IlrdProviderEvent;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* JADX INFO: compiled from: IlrdService.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "event", "Lio/cloudx/sdk/internal/ilrd/model/IlrdProviderEvent;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "io.cloudx.sdk.internal.ilrd.IlrdService$subscribe$1$1$1", f = "IlrdService.kt", i = {}, l = {54}, m = "invokeSuspend", n = {}, s = {})
public final class IlrdService$subscribe$1$1$1 extends SuspendLambda implements Function2<IlrdProviderEvent, Continuation<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ IlrdService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IlrdService$subscribe$1$1$1(IlrdService ilrdService, Continuation<? super IlrdService$subscribe$1$1$1> continuation) {
        super(2, continuation);
        this.this$0 = ilrdService;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Object invoke(IlrdProviderEvent ilrdProviderEvent, Continuation<? super Unit> continuation) {
        return ((IlrdService$subscribe$1$1$1) create(ilrdProviderEvent, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        IlrdService$subscribe$1$1$1 ilrdService$subscribe$1$1$1 = new IlrdService$subscribe$1$1$1(this.this$0, continuation);
        ilrdService$subscribe$1$1$1.L$0 = obj;
        return ilrdService$subscribe$1$1$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            IlrdProviderEvent ilrdProviderEvent = (IlrdProviderEvent) this.L$0;
            MutableSharedFlow mutableSharedFlow = this.this$0._events;
            this.label = 1;
            if (mutableSharedFlow.emit(ilrdProviderEvent, this) == coroutine_suspended) {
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
}
