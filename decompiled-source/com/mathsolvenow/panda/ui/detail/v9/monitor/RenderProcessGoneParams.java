package com.mathsolvenow.panda.ui.detail.v9.monitor;

import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: RenderProcessGoneParams.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0002\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/monitor/RenderProcessGoneParams;", "", "<init>", "()V", "build", "", "", "didCrash", "", "hasRendered", "firstRenderedAtMs", "", "nowMs", "(ZZLjava/lang/Long;J)Ljava/util/Map;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RenderProcessGoneParams {

    @NotNull
    public static final RenderProcessGoneParams INSTANCE = new RenderProcessGoneParams();

    @NotNull
    public final Map<String, Object> build(boolean didCrash, boolean hasRendered, @Nullable Long firstRenderedAtMs, long nowMs) {
        return MapsKt.mapOf(new Pair[]{TuplesKt.to("component_name", "android_webview"), TuplesKt.to("error_message", "render_process_gone"), TuplesKt.to("is_critical", Boolean.TRUE), TuplesKt.to("error_source", "android_webview"), TuplesKt.to("did_crash", Boolean.valueOf(didCrash)), TuplesKt.to("had_rendered", Boolean.valueOf(hasRendered)), TuplesKt.to("ms_since_first_render", Long.valueOf((!hasRendered || firstRenderedAtMs == null) ? -1L : RangesKt.coerceAtLeast(nowMs - firstRenderedAtMs.longValue(), 0L)))});
    }
}
