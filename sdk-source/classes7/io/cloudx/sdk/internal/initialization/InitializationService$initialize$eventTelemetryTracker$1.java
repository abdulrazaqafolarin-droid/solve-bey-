package io.cloudx.sdk.internal.initialization;

import io.cloudx.sdk.internal.telemetry.PendingTelemetryEvent;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InitializationService.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public /* synthetic */ class InitializationService$initialize$eventTelemetryTracker$1 extends FunctionReferenceImpl implements Function1<PendingTelemetryEvent, String> {
    public static final InitializationService$initialize$eventTelemetryTracker$1 a = new InitializationService$initialize$eventTelemetryTracker$1();

    public InitializationService$initialize$eventTelemetryTracker$1() {
        super(1, PendingTelemetryEvent.class, "toJsonLine", "toJsonLine()Ljava/lang/String;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final String invoke(PendingTelemetryEvent p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return p0.toJsonLine();
    }
}
