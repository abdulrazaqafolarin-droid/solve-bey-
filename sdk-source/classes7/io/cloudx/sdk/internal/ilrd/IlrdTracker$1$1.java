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

/* JADX INFO: compiled from: IlrdTracker.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "event", "Lio/cloudx/sdk/internal/ilrd/model/IlrdProviderEvent;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "io.cloudx.sdk.internal.ilrd.IlrdTracker$1$1", f = "IlrdTracker.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class IlrdTracker$1$1 extends SuspendLambda implements Function2<IlrdProviderEvent, Continuation<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ IlrdTracker this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IlrdTracker$1$1(IlrdTracker ilrdTracker, Continuation<? super IlrdTracker$1$1> continuation) {
        super(2, continuation);
        this.this$0 = ilrdTracker;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Object invoke(IlrdProviderEvent ilrdProviderEvent, Continuation<? super Unit> continuation) {
        return ((IlrdTracker$1$1) create(ilrdProviderEvent, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        IlrdTracker$1$1 ilrdTracker$1$1 = new IlrdTracker$1$1(this.this$0, continuation);
        ilrdTracker$1$1.L$0 = obj;
        return ilrdTracker$1$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        this.this$0.b((IlrdProviderEvent) this.L$0);
        return Unit.INSTANCE;
    }
}
