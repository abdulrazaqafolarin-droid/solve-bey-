package com.unity3d.ads.core.configuration;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: ForceAlternativeFlow.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0011\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0005H\u0086\u0002R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\f"}, d2 = {"Lcom/unity3d/ads/core/configuration/ForceAlternativeFlow;", "", "()V", "_forceAlternativeFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "forceAlternativeFlow", "getForceAlternativeFlow", "()Z", "invoke", "", "force", "unity-ads_defaultRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nForceAlternativeFlow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ForceAlternativeFlow.kt\ncom/unity3d/ads/core/configuration/ForceAlternativeFlow\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,15:1\n230#2,5:16\n*S KotlinDebug\n*F\n+ 1 ForceAlternativeFlow.kt\ncom/unity3d/ads/core/configuration/ForceAlternativeFlow\n*L\n13#1:16,5\n*E\n"})
public final class ForceAlternativeFlow {

    @NotNull
    private final MutableStateFlow<Boolean> _forceAlternativeFlow = StateFlowKt.MutableStateFlow(Boolean.FALSE);

    public final boolean getForceAlternativeFlow() {
        return ((Boolean) this._forceAlternativeFlow.getValue()).booleanValue();
    }

    public final void invoke(boolean force) {
        Object value;
        MutableStateFlow<Boolean> mutableStateFlow = this._forceAlternativeFlow;
        do {
            value = mutableStateFlow.getValue();
            ((Boolean) value).booleanValue();
        } while (!mutableStateFlow.compareAndSet(value, Boolean.valueOf(force)));
    }
}
