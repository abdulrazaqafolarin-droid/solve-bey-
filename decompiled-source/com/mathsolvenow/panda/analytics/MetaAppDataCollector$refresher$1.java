package com.mathsolvenow.panda.analytics;

import com.adjust.sdk.AdjustAttribution;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: MetaAppDataCollector.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public /* synthetic */ class MetaAppDataCollector$refresher$1 extends FunctionReferenceImpl implements Function1<AdjustAttribution, MetaAppDataContract.Signals> {
    public MetaAppDataCollector$refresher$1(Object obj) {
        super(1, obj, MetaAppDataCollector.class, "collect", "collect(Lcom/adjust/sdk/AdjustAttribution;)Lcom/mathsolvenow/panda/analytics/MetaAppDataContract$Signals;", 0);
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final MetaAppDataContract.Signals invoke(AdjustAttribution adjustAttribution) {
        return ((MetaAppDataCollector) ((CallableReference) this).receiver).f(adjustAttribution);
    }
}
