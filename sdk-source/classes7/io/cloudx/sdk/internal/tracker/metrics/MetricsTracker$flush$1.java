package io.cloudx.sdk.internal.tracker.metrics;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.IntCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MetricsTracker.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "io.cloudx.sdk.internal.tracker.metrics.MetricsTracker", f = "MetricsTracker.kt", i = {0}, l = {139}, m = "flush$sdk_release", n = {"events"}, s = {"L$0"})
public final class MetricsTracker$flush$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ MetricsTracker this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MetricsTracker$flush$1(MetricsTracker metricsTracker, Continuation<? super MetricsTracker$flush$1> continuation) {
        super(continuation);
        this.this$0 = metricsTracker;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= IntCompanionObject.MIN_VALUE;
        return this.this$0.flush$sdk_release(this);
    }
}
