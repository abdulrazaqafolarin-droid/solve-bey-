package io.cloudx.sdk.internal.telemetry;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.IntCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: EventTelemetryTracker.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "io.cloudx.sdk.internal.telemetry.EventTelemetryTracker", f = "EventTelemetryTracker.kt", i = {0, 1}, l = {Sdk.SDKError.Reason.AD_ALREADY_LOADED_VALUE, Sdk.SDKError.Reason.INVALID_JSON_BID_PAYLOAD_VALUE}, m = "sendAndPersistOnFailure", n = {"pendingEvents", "this_$iv"}, s = {"L$0", "L$0"})
public final class EventTelemetryTracker$sendAndPersistOnFailure$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ EventTelemetryTracker this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EventTelemetryTracker$sendAndPersistOnFailure$1(EventTelemetryTracker eventTelemetryTracker, Continuation<? super EventTelemetryTracker$sendAndPersistOnFailure$1> continuation) {
        super(continuation);
        this.this$0 = eventTelemetryTracker;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= IntCompanionObject.MIN_VALUE;
        return this.this$0.m(null, null, null, this);
    }
}
