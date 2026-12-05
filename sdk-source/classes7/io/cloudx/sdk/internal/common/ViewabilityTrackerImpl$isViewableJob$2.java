package io.cloudx.sdk.internal.common;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: ViewabilityTracker.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "prevResult", "isEnoughAreaVisible"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "io.cloudx.sdk.internal.common.ViewabilityTrackerImpl$isViewableJob$2", f = "ViewabilityTracker.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class ViewabilityTrackerImpl$isViewableJob$2 extends SuspendLambda implements Function3<Boolean, Boolean, Continuation<? super Boolean>, Object> {
    /* synthetic */ boolean Z$0;
    /* synthetic */ boolean Z$1;
    int label;

    public ViewabilityTrackerImpl$isViewableJob$2(Continuation<? super ViewabilityTrackerImpl$isViewableJob$2> continuation) {
        super(3, continuation);
    }

    public final Object a(boolean z, boolean z2, Continuation<? super Boolean> continuation) {
        ViewabilityTrackerImpl$isViewableJob$2 viewabilityTrackerImpl$isViewableJob$2 = new ViewabilityTrackerImpl$isViewableJob$2(continuation);
        viewabilityTrackerImpl$isViewableJob$2.Z$0 = z;
        viewabilityTrackerImpl$isViewableJob$2.Z$1 = z2;
        return viewabilityTrackerImpl$isViewableJob$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Boolean bool2, Continuation<? super Boolean> continuation) {
        return a(bool.booleanValue(), bool2.booleanValue(), continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return Boxing.boxBoolean(this.Z$0 && this.Z$1);
    }
}
