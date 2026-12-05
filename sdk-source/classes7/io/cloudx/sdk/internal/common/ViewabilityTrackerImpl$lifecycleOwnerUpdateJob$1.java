package io.cloudx.sdk.internal.common;

import androidx.lifecycle.ViewTreeLifecycleOwner;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: ViewabilityTracker.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "io.cloudx.sdk.internal.common.ViewabilityTrackerImpl$lifecycleOwnerUpdateJob$1", f = "ViewabilityTracker.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class ViewabilityTrackerImpl$lifecycleOwnerUpdateJob$1 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ ViewabilityTrackerImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewabilityTrackerImpl$lifecycleOwnerUpdateJob$1(ViewabilityTrackerImpl viewabilityTrackerImpl, Continuation<? super ViewabilityTrackerImpl$lifecycleOwnerUpdateJob$1> continuation) {
        super(2, continuation);
        this.this$0 = viewabilityTrackerImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ViewabilityTrackerImpl$lifecycleOwnerUpdateJob$1 viewabilityTrackerImpl$lifecycleOwnerUpdateJob$1 = new ViewabilityTrackerImpl$lifecycleOwnerUpdateJob$1(this.this$0, continuation);
        viewabilityTrackerImpl$lifecycleOwnerUpdateJob$1.Z$0 = ((Boolean) obj).booleanValue();
        return viewabilityTrackerImpl$lifecycleOwnerUpdateJob$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
        return invoke(bool.booleanValue(), continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        boolean z = this.Z$0;
        ViewabilityTrackerImpl viewabilityTrackerImpl = this.this$0;
        viewabilityTrackerImpl.o(z ? ViewTreeLifecycleOwner.get(viewabilityTrackerImpl.view) : null);
        return Unit.INSTANCE;
    }

    public final Object invoke(boolean z, Continuation<? super Unit> continuation) {
        return ((ViewabilityTrackerImpl$lifecycleOwnerUpdateJob$1) create(Boolean.valueOf(z), continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
