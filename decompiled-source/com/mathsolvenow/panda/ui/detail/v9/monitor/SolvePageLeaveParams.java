package com.mathsolvenow.panda.ui.detail.v9.monitor;

import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: SolvePageLeaveParams.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000b¨\u0006\f"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/monitor/SolvePageLeaveParams;", "", "<init>", "()V", "build", "", "", "hasRendered", "", "hasFail", "elapsedSinceEnterMs", "", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SolvePageLeaveParams {

    @NotNull
    public static final SolvePageLeaveParams INSTANCE = new SolvePageLeaveParams();

    @NotNull
    public final Map<String, Object> build(boolean hasRendered, boolean hasFail, long elapsedSinceEnterMs) {
        return MapsKt.mapOf(new Pair[]{TuplesKt.to("had_rendered", Boolean.valueOf(hasRendered)), TuplesKt.to("had_fail", Boolean.valueOf(hasFail)), TuplesKt.to("elapsed_since_enter_ms", Long.valueOf(RangesKt.coerceAtLeast(elapsedSinceEnterMs, 0L)))});
    }
}
