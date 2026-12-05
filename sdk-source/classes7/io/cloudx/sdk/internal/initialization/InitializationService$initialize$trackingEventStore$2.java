package io.cloudx.sdk.internal.initialization;

import io.cloudx.sdk.internal.tracker.bulk.EventAM;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InitializationService.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public /* synthetic */ class InitializationService$initialize$trackingEventStore$2 extends FunctionReferenceImpl implements Function1<String, EventAM> {
    public InitializationService$initialize$trackingEventStore$2(Object obj) {
        super(1, obj, EventAM.Companion.class, "fromJsonLine", "fromJsonLine(Ljava/lang/String;)Lio/cloudx/sdk/internal/tracker/bulk/EventAM;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final EventAM invoke(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return ((EventAM.Companion) this.receiver).fromJsonLine(p0);
    }
}
