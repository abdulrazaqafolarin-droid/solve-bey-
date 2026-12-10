package com.mathsolvenow.web.page;

import com.mathsolvenow.panda.analytics.FirebaseEvent;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: RenderHealthSession.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b*\n\u0002\u0010#\n\u0002\b\b\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012$\u0010\n\u001a \u0012\u0004\u0012\u00020\u0002\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\t¢\u0006\u0004\b\u0012\u0010\u000eJ1\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0018\u001a\u00020\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\t¢\u0006\u0004\b\u001b\u0010\u000eJ\r\u0010\u001c\u001a\u00020\t¢\u0006\u0004\b\u001c\u0010\u000eJ\r\u0010\u001d\u001a\u00020\t¢\u0006\u0004\b\u001d\u0010\u000eJ5\u0010!\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\u00022\b\b\u0002\u0010\u001f\u001a\u00020\u00022\u0014\b\u0002\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\b¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\u0013¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020\t¢\u0006\u0004\b%\u0010\u000eJ+\u0010'\u001a\u00020\t2\u0006\u0010&\u001a\u00020\u00022\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\bH\u0002¢\u0006\u0004\b'\u0010(R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010)R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R2\u0010\n\u001a \u0012\u0004\u0012\u00020\u0002\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\b\u0012\u0004\u0012\u00020\t0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u0010/\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010)R\u0016\u00102\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00104\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00101R\u0016\u00107\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u0010:\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010<\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u00109R\u0016\u0010>\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u00109R\u0016\u0010@\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u00109R\u001a\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00020A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u0018\u0010G\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010I\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u00106R8\u0010N\u001a&\u0012\"\u0012 \u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\b0K0J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u0018\u0010P\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010FR\u0016\u0010R\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u00109¨\u0006S"}, d2 = {"Lcom/mathsolvenow/web/page/RenderHealthSession;", "", "", "scene", "Lkotlin/Function0;", "", "activeMs", "Lkotlin/Function2;", "", "", "report", "<init>", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;)V", "enter", "()V", "value", "changeScene", "(Ljava/lang/String;)V", "documentStarted", "", "visible", "blank", "", "components", "detection", "sample", "(ZZILjava/lang/String;)V", "checkTimeout", "probeStarted", "cancelProbe", "reason", "source", "extra", "error", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "allowRecovery", "()Z", "leave", "event", "a", "(Ljava/lang/String;Ljava/util/Map;)V", "Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/jvm/functions/Function0;", "c", "Lkotlin/jvm/functions/Function2;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "sessionId", "e", "J", "startedAt", "f", "attemptAt", "g", "I", "attempt", "h", "Z", "rendered", "i", "everRendered", "j", "failed", CampaignEx.JSON_KEY_AD_K, "hasSignal", "", "l", "Ljava/util/Set;", "whiteStages", "m", "Ljava/lang/Long;", "blankAt", "n", "recoveryCount", "", "Lkotlin/Triple;", "o", "Ljava/util/List;", "pendingErrors", TtmlNode.TAG_P, "probeAt", CampaignEx.JSON_KEY_AD_Q, "probeTimedOut", "web-page_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRenderHealthSession.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RenderHealthSession.kt\ncom/mathsolvenow/web/page/RenderHealthSession\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,157:1\n1863#2,2:158\n1863#2,2:160\n*S KotlinDebug\n*F\n+ 1 RenderHealthSession.kt\ncom/mathsolvenow/web/page/RenderHealthSession\n*L\n33#1:158,2\n77#1:160,2\n*E\n"})
public final class RenderHealthSession {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public String scene;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Function0<Long> activeMs;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Function2<String, Map<String, ? extends Object>, Unit> report;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    public String sessionId;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public long startedAt;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public long attemptAt;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public int attempt;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public boolean rendered;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public boolean everRendered;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public boolean failed;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public boolean hasSignal;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Set<String> whiteStages;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @Nullable
    public Long blankAt;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public int recoveryCount;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final List<Triple<String, String, Map<String, Object>>> pendingErrors;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    @Nullable
    public Long probeAt;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public boolean probeTimedOut;

    /* JADX WARN: Multi-variable type inference failed */
    public RenderHealthSession(@NotNull String str, @NotNull Function0<Long> function0, @NotNull Function2<? super String, ? super Map<String, ? extends Object>, Unit> function2) {
        Intrinsics.checkNotNullParameter(str, "scene");
        Intrinsics.checkNotNullParameter(function0, "activeMs");
        Intrinsics.checkNotNullParameter(function2, "report");
        this.scene = str;
        this.activeMs = function0;
        this.report = function2;
        this.whiteStages = new LinkedHashSet();
        this.pendingErrors = new ArrayList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void error$default(RenderHealthSession renderHealthSession, String str, String str2, Map map, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = "android_webview";
        }
        if ((i & 4) != 0) {
            map = MapsKt.emptyMap();
        }
        renderHealthSession.error(str, str2, map);
    }

    public static /* synthetic */ void sample$default(RenderHealthSession renderHealthSession, boolean z, boolean z2, int i, String str, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 0;
        }
        if ((i2 & 8) != 0) {
            str = "visible_dom";
        }
        renderHealthSession.sample(z, z2, i, str);
    }

    public final void a(String event, Map<String, ? extends Object> extra) {
        String str = this.sessionId;
        if (str == null) {
            return;
        }
        this.report.invoke(event, MapsKt.plus(extra, MapsKt.mapOf(new Pair[]{TuplesKt.to(FirebaseEvent.PARAMS_SESSION_ID, str), TuplesKt.to("render_scene", this.scene), TuplesKt.to("render_attempt", Integer.valueOf(this.attempt)), TuplesKt.to("monitor_protocol", "web_container_monitor_v1"), TuplesKt.to("client_platform", "android"), TuplesKt.to("elapsed_since_enter_ms", Long.valueOf(RangesKt.coerceAtLeast(((Number) this.activeMs.invoke()).longValue() - this.startedAt, 0L)))})));
    }

    public final boolean allowRecovery() {
        int i = this.recoveryCount;
        if (i >= 3) {
            return false;
        }
        this.recoveryCount = i + 1;
        return true;
    }

    public final void cancelProbe() {
        this.probeAt = null;
        this.probeTimedOut = false;
    }

    public final void changeScene(@NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(this.scene, value)) {
            return;
        }
        leave();
        this.scene = value;
        enter();
    }

    public final void checkTimeout() {
        Long l = this.probeAt;
        if (this.sessionId != null && l != null && !this.probeTimedOut && ((Number) this.activeMs.invoke()).longValue() - l.longValue() >= 10000) {
            this.failed = true;
            this.hasSignal = true;
            this.rendered = false;
            this.probeTimedOut = true;
            a(FirebaseEvent.h5_no_response, MapsKt.mapOf(new Pair[]{TuplesKt.to("timeout_ms", 10000), TuplesKt.to("had_rendered", Boolean.valueOf(this.everRendered))}));
            return;
        }
        if (this.sessionId == null || this.hasSignal || ((Number) this.activeMs.invoke()).longValue() - this.attemptAt < 10000) {
            return;
        }
        this.failed = true;
        this.hasSignal = true;
        a(FirebaseEvent.h5_no_response, MapsKt.mapOf(TuplesKt.to("timeout_ms", 10000)));
    }

    public final void documentStarted() {
        this.pendingErrors.clear();
        if (this.sessionId != null) {
            this.attempt++;
        }
        this.attemptAt = ((Number) this.activeMs.invoke()).longValue();
        this.rendered = false;
        this.hasSignal = false;
        this.whiteStages.clear();
        this.blankAt = null;
        this.probeAt = null;
        this.probeTimedOut = false;
    }

    public final void enter() {
        if (this.sessionId != null) {
            return;
        }
        this.sessionId = UUID.randomUUID().toString();
        long jLongValue = ((Number) this.activeMs.invoke()).longValue();
        this.startedAt = jLongValue;
        this.attemptAt = jLongValue;
        this.attempt = 1;
        a(FirebaseEvent.solve_page_enter, MapsKt.mapOf(TuplesKt.to("data_status", "success")));
        List<Triple> list = CollectionsKt.toList(this.pendingErrors);
        this.pendingErrors.clear();
        for (Triple triple : list) {
            error((String) triple.component1(), (String) triple.component2(), (Map) triple.component3());
        }
    }

    public final void error(@NotNull String reason, @NotNull String source, @NotNull Map<String, ? extends Object> extra) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(extra, "extra");
        if (this.sessionId == null) {
            if (this.pendingErrors.size() < 8) {
                this.pendingErrors.add(new Triple<>(reason, source, extra));
            }
        } else {
            this.failed = true;
            this.hasSignal = true;
            this.probeAt = null;
            a(FirebaseEvent.render_error, MapsKt.plus(MapsKt.mapOf(new Pair[]{TuplesKt.to("component_name", "web_container"), TuplesKt.to("error_message", reason), TuplesKt.to("error_source", source), TuplesKt.to("is_critical", Boolean.TRUE), TuplesKt.to("had_rendered", Boolean.valueOf(this.everRendered))}), extra));
        }
    }

    public final void leave() {
        if (this.sessionId == null) {
            return;
        }
        a(FirebaseEvent.solve_page_leave, MapsKt.mapOf(new Pair[]{TuplesKt.to("had_rendered", Boolean.valueOf(this.everRendered)), TuplesKt.to("had_fail", Boolean.valueOf(this.failed))}));
        this.sessionId = null;
        this.everRendered = false;
        this.failed = false;
        this.rendered = false;
        this.hasSignal = false;
        this.whiteStages.clear();
        this.blankAt = null;
        this.pendingErrors.clear();
        this.probeAt = null;
        this.probeTimedOut = false;
    }

    public final void probeStarted() {
        if (this.probeAt == null) {
            this.probeAt = (Long) this.activeMs.invoke();
        }
    }

    public final void sample(boolean visible, boolean blank, int components, @NotNull String detection) {
        Intrinsics.checkNotNullParameter(detection, "detection");
        if (this.sessionId == null) {
            return;
        }
        this.probeAt = null;
        this.probeTimedOut = false;
        long jCoerceAtLeast = RangesKt.coerceAtLeast(((Number) this.activeMs.invoke()).longValue() - this.attemptAt, 0L);
        if (visible || !blank) {
            this.blankAt = null;
            this.whiteStages.clear();
        }
        if (visible && !this.rendered) {
            this.rendered = true;
            this.everRendered = true;
            this.hasSignal = true;
            a(FirebaseEvent.solve_page_rendered, MapsKt.mapOf(new Pair[]{TuplesKt.to("render_delay_ms", Long.valueOf(jCoerceAtLeast)), TuplesKt.to("component_count", Integer.valueOf(RangesKt.coerceAtLeast(components, 1)))}));
        }
        if (blank) {
            if (this.blankAt == null) {
                this.blankAt = this.rendered ? (Long) this.activeMs.invoke() : Long.valueOf(this.attemptAt);
            }
            long jLongValue = ((Number) this.activeMs.invoke()).longValue();
            Long l = this.blankAt;
            if (l == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            long jCoerceAtLeast2 = RangesKt.coerceAtLeast(jLongValue - l.longValue(), 0L);
            for (Pair pair : CollectionsKt.listOf(new Pair[]{TuplesKt.to(5000L, "early_5s"), TuplesKt.to(10000L, "late_10s")})) {
                long jLongValue2 = ((Number) pair.component1()).longValue();
                String str = (String) pair.component2();
                if (jCoerceAtLeast2 >= jLongValue2 && this.whiteStages.add(str)) {
                    this.failed = true;
                    this.hasSignal = true;
                    this.rendered = false;
                    a(FirebaseEvent.white_screen_detected, MapsKt.mapOf(new Pair[]{TuplesKt.to("elapsed_ms", Long.valueOf(jLongValue2)), TuplesKt.to("stage", str), TuplesKt.to("detection_method", detection)}));
                }
            }
        }
    }
}
