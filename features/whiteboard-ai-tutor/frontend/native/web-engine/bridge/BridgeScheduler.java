package com.mathsolvenow.web.bridge;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: BridgeRuntime.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H&¨\u0006\t"}, d2 = {"Lcom/mathsolvenow/web/bridge/BridgeScheduler;", "", "schedule", "Lcom/mathsolvenow/web/bridge/BridgeCancellation;", "delayMs", "", "action", "Lkotlin/Function0;", "", "web-bridge_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface BridgeScheduler {
    @NotNull
    BridgeCancellation schedule(long delayMs, @NotNull Function0<Unit> action);
}
