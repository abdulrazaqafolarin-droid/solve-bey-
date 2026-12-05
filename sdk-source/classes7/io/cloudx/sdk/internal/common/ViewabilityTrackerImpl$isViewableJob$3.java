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
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ViewabilityTracker.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001H\n"}, d2 = {"<anonymous>", "", "prevResult", "isLifecycleResumed"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "io.cloudx.sdk.internal.common.ViewabilityTrackerImpl$isViewableJob$3", f = "ViewabilityTracker.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class ViewabilityTrackerImpl$isViewableJob$3 extends SuspendLambda implements Function3<Boolean, Boolean, Continuation<? super Boolean>, Object> {
    /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    int label;

    public ViewabilityTrackerImpl$isViewableJob$3(Continuation<? super ViewabilityTrackerImpl$isViewableJob$3> continuation) {
        super(3, continuation);
    }

    public final Object a(boolean z, Boolean bool, Continuation<? super Boolean> continuation) {
        ViewabilityTrackerImpl$isViewableJob$3 viewabilityTrackerImpl$isViewableJob$3 = new ViewabilityTrackerImpl$isViewableJob$3(continuation);
        viewabilityTrackerImpl$isViewableJob$3.Z$0 = z;
        viewabilityTrackerImpl$isViewableJob$3.L$0 = bool;
        return viewabilityTrackerImpl$isViewableJob$3.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Boolean bool2, Continuation<? super Boolean> continuation) {
        return a(bool.booleanValue(), bool2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        boolean z = this.Z$0;
        Boolean bool = (Boolean) this.L$0;
        boolean z2 = false;
        if (z && !Intrinsics.areEqual(bool, Boxing.boxBoolean(false))) {
            z2 = true;
        }
        return Boxing.boxBoolean(z2);
    }
}
