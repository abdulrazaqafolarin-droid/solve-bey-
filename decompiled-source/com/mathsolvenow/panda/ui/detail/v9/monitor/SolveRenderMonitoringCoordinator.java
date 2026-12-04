package com.mathsolvenow.panda.ui.detail.v9.monitor;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import androidx.lifecycle.ViewModel;
import com.inmobi.media.core.config.models.CrashConfig;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.analytics.ActiveDurationTracker;
import com.mathsolvenow.panda.analytics.FirebaseEvent;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.analytics.MetaAppDataContract;
import com.mathsolvenow.panda.app.service.SolvedProblemStatus;
import com.mathsolvenow.panda.ui.detail.v9.render.route.RenderProtocol;
import com.mathsolvenow.panda.ui.dialog.ReAnswerDialog;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: compiled from: SolveRenderMonitoringCoordinator.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0006\u0018\u0000 ;2\u00020\u0001:\u0003<=;B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JC\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u000b¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u000f¢\u0006\u0004\b\u0019\u0010\u0003J\u000f\u0010\u001a\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u001a\u0010\u0003J\u0017\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001f\u0010\u001eJ\u0017\u0010 \u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b \u0010\u001eJ!\u0010\"\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u001b2\b\b\u0002\u0010!\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\"\u0010#J7\u0010(\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001b2\u0016\b\u0002\u0010'\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010&0%H\u0002¢\u0006\u0004\b(\u0010)J\u001b\u0010+\u001a\u0004\u0018\u00010*2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b+\u0010,J%\u0010.\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020&\u0018\u00010%2\u0006\u0010-\u001a\u00020\u0012H\u0002¢\u0006\u0004\b.\u0010/J%\u00100\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020&\u0018\u00010%2\u0006\u0010-\u001a\u00020\u0012H\u0002¢\u0006\u0004\b0\u0010/J%\u00101\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020&\u0018\u00010%2\u0006\u0010-\u001a\u00020\u0012H\u0002¢\u0006\u0004\b1\u0010/J\u0017\u00103\u001a\u00020\u00042\u0006\u00102\u001a\u00020\u0004H\u0002¢\u0006\u0004\b3\u00104R\u0014\u00106\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R \u00109\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u001b088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:¨\u0006>"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/monitor/SolveRenderMonitoringCoordinator;", "Landroidx/lifecycle/ViewModel;", "<init>", "()V", "", ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, "answerId", "", "status", "renderProtocol", "answerModel", "", "isMultipleQuestion", "activateSession", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Z", "", "onRealPayloadDispatched", "(Ljava/lang/String;)V", "Lorg/json/JSONObject;", "payload", "onH5Analytics", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "didCrash", "onWebViewRenderProcessGone", "(Ljava/lang/String;Z)V", "closeAllSessions", "onCleared", "Lcom/mathsolvenow/panda/ui/detail/v9/monitor/SolveRenderMonitoringCoordinator$RenderSession;", "session", "f", "(Lcom/mathsolvenow/panda/ui/detail/v9/monitor/SolveRenderMonitoringCoordinator$RenderSession;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "i", "markTargetSignal", "c", "(Lcom/mathsolvenow/panda/ui/detail/v9/monitor/SolveRenderMonitoringCoordinator$RenderSession;Z)V", "eventName", "", "", "extraParams", "e", "(Ljava/lang/String;Lcom/mathsolvenow/panda/ui/detail/v9/monitor/SolveRenderMonitoringCoordinator$RenderSession;Ljava/util/Map;)V", "Lcom/mathsolvenow/panda/ui/detail/v9/monitor/SolveRenderMonitoringCoordinator$EnterMapping;", "g", "(Ljava/lang/Integer;)Lcom/mathsolvenow/panda/ui/detail/v9/monitor/SolveRenderMonitoringCoordinator$EnterMapping;", "params", "l", "(Lorg/json/JSONObject;)Ljava/util/Map;", "m", CampaignEx.JSON_KEY_AD_K, "message", "h", "(Ljava/lang/String;)Ljava/lang/String;", "Landroid/os/Handler;", "mainHandler", "Landroid/os/Handler;", "", "sessions", "Ljava/util/Map;", "Companion", "EnterMapping", "RenderSession", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSolveRenderMonitoringCoordinator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SolveRenderMonitoringCoordinator.kt\ncom/mathsolvenow/panda/ui/detail/v9/monitor/SolveRenderMonitoringCoordinator\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,349:1\n1#2:350\n1869#3,2:351\n216#4,2:353\n*S KotlinDebug\n*F\n+ 1 SolveRenderMonitoringCoordinator.kt\ncom/mathsolvenow/panda/ui/detail/v9/monitor/SolveRenderMonitoringCoordinator\n*L\n171#1:351,2\n240#1:353,2\n*E\n"})
public final class SolveRenderMonitoringCoordinator extends ViewModel {

    @NotNull
    private static final Set<String> H5_TARGET_EVENTS = SetsKt.setOf(new String[]{FirebaseEvent.solve_page_rendered, FirebaseEvent.white_screen_detected, FirebaseEvent.render_error});

    @NotNull
    private static final String MONITOR_PROTOCOL = "solve_render_monitor_v1";
    private static final long NO_RESPONSE_TIMEOUT_MS = 10000;

    @NotNull
    private static final String PARAM_MONITOR_PROTOCOL = "monitor_protocol";

    @NotNull
    private static final String TAG = "SolveRenderMonitor";

    @NotNull
    private final Handler mainHandler = new Handler(Looper.getMainLooper());

    @NotNull
    private final Map<String, RenderSession> sessions = new LinkedHashMap();

    /* JADX INFO: compiled from: SolveRenderMonitoringCoordinator.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0082\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0014\u001a\u0004\b\u0015\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0017\u0010\fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0019\u0010\f¨\u0006\u001a"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/monitor/SolveRenderMonitoringCoordinator$EnterMapping;", "", "", "renderMethod", "dataStatus", "errorType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "a", "()Ljava/util/Map;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getRenderMethod", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getDataStatus", "c", "getErrorType", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class EnterMapping {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String renderMethod;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String dataStatus;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        @Nullable
        public final String errorType;

        public EnterMapping(@NotNull String str, @NotNull String str2, @Nullable String str3) {
            Intrinsics.checkNotNullParameter(str, "renderMethod");
            Intrinsics.checkNotNullParameter(str2, "dataStatus");
            this.renderMethod = str;
            this.dataStatus = str2;
            this.errorType = str3;
        }

        @NotNull
        public final Map<String, Object> a() {
            return MapsKt.mapOf(new Pair[]{TuplesKt.to("render_method", this.renderMethod), TuplesKt.to("data_status", this.dataStatus), TuplesKt.to("error_type", this.errorType)});
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EnterMapping)) {
                return false;
            }
            EnterMapping enterMapping = (EnterMapping) other;
            return Intrinsics.areEqual(this.renderMethod, enterMapping.renderMethod) && Intrinsics.areEqual(this.dataStatus, enterMapping.dataStatus) && Intrinsics.areEqual(this.errorType, enterMapping.errorType);
        }

        public int hashCode() {
            int iHashCode = ((this.renderMethod.hashCode() * 31) + this.dataStatus.hashCode()) * 31;
            String str = this.errorType;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "EnterMapping(renderMethod=" + this.renderMethod + ", dataStatus=" + this.dataStatus + ", errorType=" + this.errorType + ")";
        }
    }

    public static /* synthetic */ void d(SolveRenderMonitoringCoordinator solveRenderMonitoringCoordinator, RenderSession renderSession, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        solveRenderMonitoringCoordinator.c(renderSession, z);
    }

    public static final void j(RenderSession renderSession, SolveRenderMonitoringCoordinator solveRenderMonitoringCoordinator) {
        if (renderSession.getNoResponseLogged() || renderSession.getHasTargetSignal()) {
            return;
        }
        renderSession.u(true);
        renderSession.s(true);
        solveRenderMonitoringCoordinator.e(FirebaseEvent.h5_no_response, renderSession, MapsKt.mapOf(TuplesKt.to("timeout_ms", Long.valueOf(NO_RESPONSE_TIMEOUT_MS))));
    }

    public final boolean activateSession(@NotNull String questionId, @NotNull String answerId, @Nullable Integer status, @NotNull String renderProtocol, @Nullable String answerModel, @Nullable Boolean isMultipleQuestion) {
        Intrinsics.checkNotNullParameter(questionId, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
        Intrinsics.checkNotNullParameter(answerId, "answerId");
        Intrinsics.checkNotNullParameter(renderProtocol, "renderProtocol");
        if (StringsKt.isBlank(questionId) || StringsKt.isBlank(answerId) || !Intrinsics.areEqual(renderProtocol, RenderProtocol.COMPAT_V1)) {
            return false;
        }
        if (this.sessions.get(answerId) != null) {
            return true;
        }
        EnterMapping enterMappingG = g(status);
        if (enterMappingG == null) {
            LogUtils.INSTANCE.debugInfo(TAG, "ignore unknown status for render monitor: answerId=" + answerId + ", status=" + status);
            return false;
        }
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        RenderSession renderSession = new RenderSession(questionId, answerId, string, answerModel == null ? "" : answerModel, isMultipleQuestion, 0L, null, 0, false, false, false, false, null, null, null, null, 65504, null);
        this.sessions.put(answerId, renderSession);
        ActiveDurationTracker.INSTANCE.start(renderSession.getDurationTrackerKey());
        e(FirebaseEvent.solve_page_enter, renderSession, enterMappingG.a());
        return true;
    }

    public final void b(RenderSession session) {
        if (session.getAttemptArmed()) {
            return;
        }
        session.w(session.getRenderAttempt() + 1);
        session.q(true);
    }

    public final void c(RenderSession session, boolean markTargetSignal) {
        Runnable noResponseRunnable = session.getNoResponseRunnable();
        if (noResponseRunnable != null) {
            this.mainHandler.removeCallbacks(noResponseRunnable);
        }
        session.v(null);
        if (markTargetSignal) {
            session.t(true);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void closeAllSessions() {
        for (RenderSession renderSession : this.sessions.values()) {
            boolean z = false;
            c(renderSession, false);
            SolvePageLeaveParams solvePageLeaveParams = SolvePageLeaveParams.INSTANCE;
            boolean z2 = !renderSession.m().isEmpty();
            if (renderSession.getHasFailSignal() || renderSession.getNoResponseLogged()) {
                z = true;
            }
            e(FirebaseEvent.solve_page_leave, renderSession, solvePageLeaveParams.build(z2, z, ActiveDurationTracker.INSTANCE.stop(renderSession.getDurationTrackerKey())));
        }
        this.sessions.clear();
    }

    public final void e(String eventName, RenderSession session, Map<String, ? extends Object> extraParams) {
        FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
        Map<String, ? extends Object> mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to(FirebaseEvent.PARAMS_SESSION_ID, session.getSessionId()), TuplesKt.to("question_id", session.getQuestionId()), TuplesKt.to("answer_id", session.getAnswerId()), TuplesKt.to("client_platform", "android"), TuplesKt.to("render_attempt", Integer.valueOf(session.getRenderAttempt())), TuplesKt.to("answer_model", session.getAnswerModel()), TuplesKt.to("android_sdk", Integer.valueOf(Build.VERSION.SDK_INT)), TuplesKt.to("elapsed_since_enter_ms", Long.valueOf(SystemClock.elapsedRealtime() - session.getEnterAtMs()))});
        Boolean isMultipleQuestion = session.getIsMultipleQuestion();
        if (isMultipleQuestion != null) {
            mapMutableMapOf.put("is_multiple_question", isMultipleQuestion);
        }
        for (Map.Entry<String, ? extends Object> entry : extraParams.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (value != 0) {
                mapMutableMapOf.put(key, value);
            }
        }
        Unit unit = Unit.INSTANCE;
        firebaseLogger.logEvent(eventName, mapMutableMapOf);
    }

    public final void f(RenderSession session) {
        if (StringsKt.isBlank(session.getQuestionId())) {
            return;
        }
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.video_card_expose, MapsKt.mapOf(TuplesKt.to(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, session.getQuestionId())));
    }

    public final EnterMapping g(Integer status) {
        EnterMapping enterMapping;
        int value = SolvedProblemStatus.SUCCESS.getValue();
        if (status != null && status.intValue() == value) {
            enterMapping = new EnterMapping("history", "success", null);
        } else {
            int value2 = SolvedProblemStatus.ANALYZING.getValue();
            if ((status == null || status.intValue() != value2) && status != null) {
                if (status.intValue() == SolvedProblemStatus.RECOGNIZE_FAIL.getValue()) {
                    return new EnterMapping("stream", "error", "recognize_fail");
                }
                if (status.intValue() == SolvedProblemStatus.FAIL.getValue()) {
                    return new EnterMapping("stream", "error", "solve_fail");
                }
                if (status.intValue() == SolvedProblemStatus.REFUND.getValue()) {
                    return new EnterMapping("stream", "error", "refunded");
                }
                return null;
            }
            enterMapping = new EnterMapping("stream", "success", null);
        }
        return enterMapping;
    }

    public final String h(String message) {
        return StringsKt.take(StringsKt.trim(new Regex("\\s+").replace(new Regex("[\\r\\n]+").replace(new Regex("https?://\\S+").replace(message, "[url]"), " "), " ")).toString(), CrashConfig.DEFAULT_MAX_NO_OF_LINES);
    }

    public final void i(final RenderSession session) {
        c(session, false);
        Runnable runnable = new Runnable() { // from class: com.mathsolvenow.panda.ui.detail.v9.monitor.a
            @Override // java.lang.Runnable
            public final void run() {
                SolveRenderMonitoringCoordinator.j(session, this);
            }
        };
        session.v(runnable);
        this.mainHandler.postDelayed(runnable, NO_RESPONSE_TIMEOUT_MS);
    }

    public final Map<String, Object> k(JSONObject params) {
        String strOptString = params.optString("component_name");
        Intrinsics.checkNotNull(strOptString);
        if (StringsKt.isBlank(strOptString)) {
            strOptString = null;
        }
        if (strOptString == null) {
            return null;
        }
        String strOptString2 = params.optString("error_message", "unknown_render_error");
        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
        String strH = h(strOptString2);
        String strOptString3 = params.optString("error_source");
        if (StringsKt.isBlank(strOptString3)) {
            strOptString3 = "h5_react";
        }
        if (SetsKt.setOf(new String[]{"h5_react", "android_webview", "ios_webview"}).contains(strOptString3)) {
            return MapsKt.mapOf(new Pair[]{TuplesKt.to("component_name", StringsKt.take(strOptString, 80)), TuplesKt.to("error_message", strH), TuplesKt.to("is_critical", Boolean.valueOf(params.optBoolean("is_critical", false))), TuplesKt.to("error_source", strOptString3)});
        }
        return null;
    }

    public final Map<String, Object> l(JSONObject params) {
        long jOptLong = params.optLong("render_delay_ms", -1L);
        int iOptInt = params.optInt("component_count", -1);
        if (jOptLong < 0 || iOptInt < 1) {
            return null;
        }
        return MapsKt.mapOf(new Pair[]{TuplesKt.to("render_delay_ms", Long.valueOf(jOptLong)), TuplesKt.to("component_count", Integer.valueOf(iOptInt))});
    }

    public final Map<String, Object> m(JSONObject params) {
        int iOptInt = params.optInt("elapsed_ms", -1);
        String strOptString = params.optString("stage");
        boolean zOptBoolean = params.optBoolean("triggered_after_real_content", false);
        if (((iOptInt == 5000 && Intrinsics.areEqual(strOptString, "early_5s")) || (iOptInt == 10000 && Intrinsics.areEqual(strOptString, "late_10s"))) && zOptBoolean) {
            return MapsKt.mapOf(new Pair[]{TuplesKt.to("elapsed_ms", Integer.valueOf(iOptInt)), TuplesKt.to("stage", strOptString), TuplesKt.to("triggered_after_real_content", Boolean.TRUE)});
        }
        return null;
    }

    public void onCleared() {
        closeAllSessions();
        super.onCleared();
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00b1  */
    public final void onH5Analytics(@NotNull String answerId, @NotNull JSONObject payload) {
        Map<String, ? extends Object> mapM;
        Intrinsics.checkNotNullParameter(answerId, "answerId");
        Intrinsics.checkNotNullParameter(payload, "payload");
        RenderSession renderSession = this.sessions.get(answerId);
        if (renderSession == null) {
            return;
        }
        String strOptString = payload.optString("event");
        JSONObject jSONObjectOptJSONObject = payload.optJSONObject("params");
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
        }
        if (Intrinsics.areEqual(strOptString, FirebaseEvent.video_card_expose)) {
            f(renderSession);
            return;
        }
        if (H5_TARGET_EVENTS.contains(strOptString)) {
            if (!Intrinsics.areEqual(jSONObjectOptJSONObject.optString(PARAM_MONITOR_PROTOCOL), MONITOR_PROTOCOL)) {
                LogUtils.INSTANCE.debugInfo(TAG, "ignore h5 analytics without monitor protocol: answerId=" + answerId + ", event=" + strOptString);
                return;
            }
            if (strOptString == null) {
                mapM = null;
            } else {
                int iHashCode = strOptString.hashCode();
                if (iHashCode != -647368481) {
                    if (iHashCode != 1071541791) {
                        if (iHashCode == 1494622309 && strOptString.equals(FirebaseEvent.solve_page_rendered)) {
                            mapM = l(jSONObjectOptJSONObject);
                        } else {
                            mapM = null;
                        }
                    } else if (strOptString.equals(FirebaseEvent.render_error)) {
                        mapM = k(jSONObjectOptJSONObject);
                    } else {
                        mapM = null;
                    }
                } else if (strOptString.equals(FirebaseEvent.white_screen_detected)) {
                    mapM = m(jSONObjectOptJSONObject);
                } else {
                    mapM = null;
                }
            }
            if (mapM == null) {
                LogUtils.INSTANCE.debugInfo(TAG, "ignore invalid h5 analytics: answerId=" + answerId + ", payload=" + payload);
                return;
            }
            if (!renderSession.getAttemptArmed()) {
                if (!Intrinsics.areEqual(strOptString, FirebaseEvent.solve_page_rendered)) {
                    LogUtils.INSTANCE.debugInfo(TAG, "ignore h5 analytics before real payload: answerId=" + answerId + ", event=" + strOptString);
                    return;
                }
                b(renderSession);
            }
            if (Intrinsics.areEqual(strOptString, FirebaseEvent.solve_page_rendered)) {
                if (!renderSession.m().add(Integer.valueOf(renderSession.getRenderAttempt()))) {
                    return;
                }
                if (renderSession.getFirstRenderedAtMs() == null) {
                    renderSession.r(Long.valueOf(SystemClock.elapsedRealtime()));
                }
            }
            if (Intrinsics.areEqual(strOptString, FirebaseEvent.white_screen_detected)) {
                Object obj = mapM.get("stage");
                String string = obj != null ? obj.toString() : null;
                if (string == null) {
                    string = "";
                }
                if (!renderSession.o().add(renderSession.getRenderAttempt() + ":" + string)) {
                    return;
                }
            }
            if (Intrinsics.areEqual(strOptString, FirebaseEvent.white_screen_detected) || Intrinsics.areEqual(strOptString, FirebaseEvent.render_error)) {
                renderSession.s(true);
            }
            d(this, renderSession, false, 2, null);
            Intrinsics.checkNotNull(strOptString);
            e(strOptString, renderSession, mapM);
        }
    }

    public final void onRealPayloadDispatched(@NotNull String answerId) {
        Intrinsics.checkNotNullParameter(answerId, "answerId");
        RenderSession renderSession = this.sessions.get(answerId);
        if (renderSession == null) {
            return;
        }
        b(renderSession);
        if (renderSession.getHasTargetSignal() || renderSession.getNoResponseLogged() || renderSession.getNoResponseRunnable() != null) {
            return;
        }
        i(renderSession);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void onWebViewRenderProcessGone(@NotNull String answerId, boolean didCrash) {
        Intrinsics.checkNotNullParameter(answerId, "answerId");
        RenderSession renderSession = this.sessions.get(answerId);
        if (renderSession == null) {
            return;
        }
        if (renderSession.getRenderAttempt() == 0) {
            renderSession.w(1);
        }
        d(this, renderSession, false, 2, null);
        e(FirebaseEvent.render_error, renderSession, RenderProcessGoneParams.INSTANCE.build(didCrash, !renderSession.m().isEmpty(), renderSession.getFirstRenderedAtMs(), SystemClock.elapsedRealtime()));
        renderSession.s(true);
        renderSession.q(false);
    }

    /* JADX INFO: compiled from: SolveRenderMonitoringCoordinator.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\b5\b\u0082\b\u0018\u00002\u00020\u0001B¯\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0007\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\t\u0012\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\f0\u0015\u0012\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00020\u0015¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010\u001f\u001a\u00020\u00072\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010\u001bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010\"\u001a\u0004\b!\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010\"\u001a\u0004\b&\u0010\u001bR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b'\u0010\"\u001a\u0004\b$\u0010\u001bR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b(\u0010.R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b/\u0010\"\u001a\u0004\b'\u0010\u001bR\"\u0010\r\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u0010\u001d\"\u0004\b3\u00104R\"\u0010\u000e\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b%\u00107\"\u0004\b8\u00109R\"\u0010\u000f\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b:\u00106\u001a\u0004\b0\u00107\"\u0004\b;\u00109R\"\u0010\u0010\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u00106\u001a\u0004\b/\u00107\"\u0004\b<\u00109R\"\u0010\u0011\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u00106\u001a\u0004\b5\u00107\"\u0004\b=\u00109R$\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b:\u0010@\"\u0004\bA\u0010BR$\u0010\u0014\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010C\u001a\u0004\b,\u0010D\"\u0004\bE\u0010FR\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\f0\u00158\u0006¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\b>\u0010IR\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00020\u00158\u0006¢\u0006\f\n\u0004\b*\u0010H\u001a\u0004\bG\u0010I¨\u0006J"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/monitor/SolveRenderMonitoringCoordinator$RenderSession;", "", "", ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, "answerId", "sessionId", "answerModel", "", "isMultipleQuestion", "", "enterAtMs", "durationTrackerKey", "", "renderAttempt", "attemptArmed", "hasTargetSignal", "hasFailSignal", "noResponseLogged", "Ljava/lang/Runnable;", "noResponseRunnable", "firstRenderedAtMs", "", "renderedAttempts", "whiteStages", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;JLjava/lang/String;IZZZZLjava/lang/Runnable;Ljava/lang/Long;Ljava/util/Set;Ljava/util/Set;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", CampaignEx.JSON_KEY_AD_K, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "n", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "e", "Ljava/lang/Boolean;", TtmlNode.TAG_P, "()Ljava/lang/Boolean;", "f", "J", "()J", "g", "h", "I", "l", "w", "(I)V", "i", "Z", "()Z", CampaignEx.JSON_KEY_AD_Q, "(Z)V", "j", "t", "s", "u", "m", "Ljava/lang/Runnable;", "()Ljava/lang/Runnable;", "v", "(Ljava/lang/Runnable;)V", "Ljava/lang/Long;", "()Ljava/lang/Long;", CampaignEx.JSON_KEY_AD_R, "(Ljava/lang/Long;)V", "o", "Ljava/util/Set;", "()Ljava/util/Set;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class RenderSession {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String questionId;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String answerId;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String sessionId;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final String answerModel;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        @Nullable
        public final Boolean isMultipleQuestion;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        public final long enterAtMs;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
        @NotNull
        public final String durationTrackerKey;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
        public int renderAttempt;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        public boolean attemptArmed;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
        public boolean hasTargetSignal;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
        public boolean hasFailSignal;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
        public boolean noResponseLogged;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
        @Nullable
        public Runnable noResponseRunnable;

        /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
        @Nullable
        public Long firstRenderedAtMs;

        /* JADX INFO: renamed from: o, reason: from kotlin metadata and from toString */
        @NotNull
        public final Set<Integer> renderedAttempts;

        /* JADX INFO: renamed from: p, reason: from kotlin metadata and from toString */
        @NotNull
        public final Set<String> whiteStages;

        public RenderSession(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @Nullable Boolean bool, long j, @NotNull String str5, int i, boolean z, boolean z2, boolean z3, boolean z4, @Nullable Runnable runnable, @Nullable Long l, @NotNull Set<Integer> set, @NotNull Set<String> set2) {
            Intrinsics.checkNotNullParameter(str, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
            Intrinsics.checkNotNullParameter(str2, "answerId");
            Intrinsics.checkNotNullParameter(str3, "sessionId");
            Intrinsics.checkNotNullParameter(str4, "answerModel");
            Intrinsics.checkNotNullParameter(str5, "durationTrackerKey");
            Intrinsics.checkNotNullParameter(set, "renderedAttempts");
            Intrinsics.checkNotNullParameter(set2, "whiteStages");
            this.questionId = str;
            this.answerId = str2;
            this.sessionId = str3;
            this.answerModel = str4;
            this.isMultipleQuestion = bool;
            this.enterAtMs = j;
            this.durationTrackerKey = str5;
            this.renderAttempt = i;
            this.attemptArmed = z;
            this.hasTargetSignal = z2;
            this.hasFailSignal = z3;
            this.noResponseLogged = z4;
            this.noResponseRunnable = runnable;
            this.firstRenderedAtMs = l;
            this.renderedAttempts = set;
            this.whiteStages = set2;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getAnswerId() {
            return this.answerId;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getAnswerModel() {
            return this.answerModel;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getAttemptArmed() {
            return this.attemptArmed;
        }

        @NotNull
        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getDurationTrackerKey() {
            return this.durationTrackerKey;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final long getEnterAtMs() {
            return this.enterAtMs;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RenderSession)) {
                return false;
            }
            RenderSession renderSession = (RenderSession) other;
            return Intrinsics.areEqual(this.questionId, renderSession.questionId) && Intrinsics.areEqual(this.answerId, renderSession.answerId) && Intrinsics.areEqual(this.sessionId, renderSession.sessionId) && Intrinsics.areEqual(this.answerModel, renderSession.answerModel) && Intrinsics.areEqual(this.isMultipleQuestion, renderSession.isMultipleQuestion) && this.enterAtMs == renderSession.enterAtMs && Intrinsics.areEqual(this.durationTrackerKey, renderSession.durationTrackerKey) && this.renderAttempt == renderSession.renderAttempt && this.attemptArmed == renderSession.attemptArmed && this.hasTargetSignal == renderSession.hasTargetSignal && this.hasFailSignal == renderSession.hasFailSignal && this.noResponseLogged == renderSession.noResponseLogged && Intrinsics.areEqual(this.noResponseRunnable, renderSession.noResponseRunnable) && Intrinsics.areEqual(this.firstRenderedAtMs, renderSession.firstRenderedAtMs) && Intrinsics.areEqual(this.renderedAttempts, renderSession.renderedAttempts) && Intrinsics.areEqual(this.whiteStages, renderSession.whiteStages);
        }

        @Nullable
        /* JADX INFO: renamed from: f, reason: from getter */
        public final Long getFirstRenderedAtMs() {
            return this.firstRenderedAtMs;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final boolean getHasFailSignal() {
            return this.hasFailSignal;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final boolean getHasTargetSignal() {
            return this.hasTargetSignal;
        }

        public int hashCode() {
            int iHashCode = ((((((this.questionId.hashCode() * 31) + this.answerId.hashCode()) * 31) + this.sessionId.hashCode()) * 31) + this.answerModel.hashCode()) * 31;
            Boolean bool = this.isMultipleQuestion;
            int iHashCode2 = (((((((((((((((iHashCode + (bool == null ? 0 : bool.hashCode())) * 31) + Long.hashCode(this.enterAtMs)) * 31) + this.durationTrackerKey.hashCode()) * 31) + Integer.hashCode(this.renderAttempt)) * 31) + Boolean.hashCode(this.attemptArmed)) * 31) + Boolean.hashCode(this.hasTargetSignal)) * 31) + Boolean.hashCode(this.hasFailSignal)) * 31) + Boolean.hashCode(this.noResponseLogged)) * 31;
            Runnable runnable = this.noResponseRunnable;
            int iHashCode3 = (iHashCode2 + (runnable == null ? 0 : runnable.hashCode())) * 31;
            Long l = this.firstRenderedAtMs;
            return ((((iHashCode3 + (l != null ? l.hashCode() : 0)) * 31) + this.renderedAttempts.hashCode()) * 31) + this.whiteStages.hashCode();
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final boolean getNoResponseLogged() {
            return this.noResponseLogged;
        }

        @Nullable
        /* JADX INFO: renamed from: j, reason: from getter */
        public final Runnable getNoResponseRunnable() {
            return this.noResponseRunnable;
        }

        @NotNull
        /* JADX INFO: renamed from: k, reason: from getter */
        public final String getQuestionId() {
            return this.questionId;
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public final int getRenderAttempt() {
            return this.renderAttempt;
        }

        @NotNull
        public final Set<Integer> m() {
            return this.renderedAttempts;
        }

        @NotNull
        /* JADX INFO: renamed from: n, reason: from getter */
        public final String getSessionId() {
            return this.sessionId;
        }

        @NotNull
        public final Set<String> o() {
            return this.whiteStages;
        }

        @Nullable
        /* JADX INFO: renamed from: p, reason: from getter */
        public final Boolean getIsMultipleQuestion() {
            return this.isMultipleQuestion;
        }

        public final void q(boolean z) {
            this.attemptArmed = z;
        }

        public final void r(@Nullable Long l) {
            this.firstRenderedAtMs = l;
        }

        public final void s(boolean z) {
            this.hasFailSignal = z;
        }

        public final void t(boolean z) {
            this.hasTargetSignal = z;
        }

        @NotNull
        public String toString() {
            return "RenderSession(questionId=" + this.questionId + ", answerId=" + this.answerId + ", sessionId=" + this.sessionId + ", answerModel=" + this.answerModel + ", isMultipleQuestion=" + this.isMultipleQuestion + ", enterAtMs=" + this.enterAtMs + ", durationTrackerKey=" + this.durationTrackerKey + ", renderAttempt=" + this.renderAttempt + ", attemptArmed=" + this.attemptArmed + ", hasTargetSignal=" + this.hasTargetSignal + ", hasFailSignal=" + this.hasFailSignal + ", noResponseLogged=" + this.noResponseLogged + ", noResponseRunnable=" + this.noResponseRunnable + ", firstRenderedAtMs=" + this.firstRenderedAtMs + ", renderedAttempts=" + this.renderedAttempts + ", whiteStages=" + this.whiteStages + ")";
        }

        public final void u(boolean z) {
            this.noResponseLogged = z;
        }

        public final void v(@Nullable Runnable runnable) {
            this.noResponseRunnable = runnable;
        }

        public final void w(int i) {
            this.renderAttempt = i;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ RenderSession(String str, String str2, String str3, String str4, Boolean bool, long j, String str5, int i, boolean z, boolean z2, boolean z3, boolean z4, Runnable runnable, Long l, Set set, Set set2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            String str6;
            long jElapsedRealtime = (i2 & 32) != 0 ? SystemClock.elapsedRealtime() : j;
            if ((i2 & 64) != 0) {
                str6 = "solve_render:" + str3;
            } else {
                str6 = str5;
            }
            this(str, str2, str3, str4, bool, jElapsedRealtime, str6, (i2 & 128) != 0 ? 0 : i, (i2 & 256) != 0 ? false : z, (i2 & 512) != 0 ? false : z2, (i2 & 1024) != 0 ? false : z3, (i2 & MetaAppDataContract.PROPERTY_MAX_LENGTH) != 0 ? false : z4, (i2 & 4096) != 0 ? null : runnable, (i2 & 8192) != 0 ? null : l, (i2 & 16384) != 0 ? new LinkedHashSet() : set, (i2 & 32768) != 0 ? new LinkedHashSet() : set2);
        }
    }
}
