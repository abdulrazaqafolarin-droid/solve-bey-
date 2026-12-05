package io.cloudx.sdk.internal.telemetry;

import android.content.Context;
import android.content.SharedPreferences;
import com.unity3d.services.core.di.ServiceProvider;
import io.cloudx.sdk.CloudXError;
import io.cloudx.sdk.CloudXLogger;
import io.cloudx.sdk.internal.CXLogger;
import io.cloudx.sdk.internal.time.TrustedClock;
import io.cloudx.sdk.internal.util.CXResult;
import io.cloudx.sdk.internal.util.ThreadUtils;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: CrashTelemetryTracker.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 )2\u00020\u0001:\u0001)BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0004¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0013¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001bR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010(\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006*"}, d2 = {"Lio/cloudx/sdk/internal/telemetry/CrashTelemetryTracker;", "", "Lio/cloudx/sdk/internal/telemetry/TelemetrySdkContext;", "context", "", "configTelemetryPayload", "endpointUrl", "Lio/cloudx/sdk/internal/telemetry/CrashTelemetryApi;", "api", "Landroid/content/SharedPreferences;", "prefs", "Lio/cloudx/sdk/internal/time/TrustedClock;", "trustedClock", "Lkotlinx/coroutines/CoroutineScope;", "scope", "<init>", "(Lio/cloudx/sdk/internal/telemetry/TelemetrySdkContext;Ljava/lang/String;Ljava/lang/String;Lio/cloudx/sdk/internal/telemetry/CrashTelemetryApi;Landroid/content/SharedPreferences;Lio/cloudx/sdk/internal/time/TrustedClock;Lkotlinx/coroutines/CoroutineScope;)V", "message", "stackTrace", "", "cacheCrash", "(Ljava/lang/String;Ljava/lang/String;)V", "sendPendingCrash", "()V", "a", "Lio/cloudx/sdk/internal/telemetry/TelemetrySdkContext;", "b", "Ljava/lang/String;", "c", "d", "Lio/cloudx/sdk/internal/telemetry/CrashTelemetryApi;", "e", "Landroid/content/SharedPreferences;", "f", "Lio/cloudx/sdk/internal/time/TrustedClock;", "g", "Lkotlinx/coroutines/CoroutineScope;", "Lio/cloudx/sdk/CloudXLogger;", "h", "Lio/cloudx/sdk/CloudXLogger;", "logger", "Companion", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CrashTelemetryTracker {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final TelemetrySdkContext context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String configTelemetryPayload;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    public final String endpointUrl;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final CrashTelemetryApi api;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final SharedPreferences prefs;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final TrustedClock trustedClock;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final CoroutineScope scope;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final CloudXLogger logger;

    /* JADX INFO: compiled from: CrashTelemetryTracker.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J8\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lio/cloudx/sdk/internal/telemetry/CrashTelemetryTracker$Companion;", "", "<init>", "()V", "PREFS_NAME", "", "KEY_PENDING_CRASH", "create", "Lio/cloudx/sdk/internal/telemetry/CrashTelemetryTracker;", "context", "Landroid/content/Context;", "telemetrySdkContext", "Lio/cloudx/sdk/internal/telemetry/TelemetrySdkContext;", "configTelemetryPayload", "endpointUrl", "api", "Lio/cloudx/sdk/internal/telemetry/CrashTelemetryApi;", "trustedClock", "Lio/cloudx/sdk/internal/time/TrustedClock;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final CrashTelemetryTracker create(@NotNull Context context, @NotNull TelemetrySdkContext telemetrySdkContext, @NotNull String configTelemetryPayload, @Nullable String endpointUrl, @NotNull CrashTelemetryApi api, @NotNull TrustedClock trustedClock) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(telemetrySdkContext, "telemetrySdkContext");
            Intrinsics.checkNotNullParameter(configTelemetryPayload, "configTelemetryPayload");
            Intrinsics.checkNotNullParameter(api, "api");
            Intrinsics.checkNotNullParameter(trustedClock, "trustedClock");
            SharedPreferences sharedPreferences = context.getSharedPreferences("cloudx_crash_telemetry_store", 0);
            Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
            return new CrashTelemetryTracker(telemetrySdkContext, configTelemetryPayload, endpointUrl, api, sharedPreferences, trustedClock, null, 64, null);
        }

        public Companion() {
        }
    }

    /* JADX INFO: renamed from: io.cloudx.sdk.internal.telemetry.CrashTelemetryTracker$sendPendingCrash$1, reason: invalid class name */
    /* JADX INFO: compiled from: CrashTelemetryTracker.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.cloudx.sdk.internal.telemetry.CrashTelemetryTracker$sendPendingCrash$1", f = "CrashTelemetryTracker.kt", i = {}, l = {58}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nCrashTelemetryTracker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CrashTelemetryTracker.kt\nio/cloudx/sdk/internal/telemetry/CrashTelemetryTracker$sendPendingCrash$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 CXResult.kt\nio/cloudx/sdk/internal/util/CXResult\n*L\n1#1,85:1\n1#2:86\n35#3,4:87\n46#3,4:91\n*S KotlinDebug\n*F\n+ 1 CrashTelemetryTracker.kt\nio/cloudx/sdk/internal/telemetry/CrashTelemetryTracker$sendPendingCrash$1\n*L\n59#1:87,4\n60#1:91,4\n*E\n"})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $payloadJson;
        final /* synthetic */ String $url;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, String str2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$url = str;
            this.$payloadJson = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = CrashTelemetryTracker.this.new AnonymousClass1(this.$url, this.$payloadJson, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM282constructorimpl;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                String str = this.$payloadJson;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    objM282constructorimpl = Result.m282constructorimpl(new JSONObject(str));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM282constructorimpl = Result.m282constructorimpl(ResultKt.createFailure(th));
                }
                if (Result.m287isFailureimpl(objM282constructorimpl)) {
                    objM282constructorimpl = null;
                }
                JSONObject jSONObject = (JSONObject) objM282constructorimpl;
                if (jSONObject == null) {
                    CloudXLogger.DefaultImpls.w$default(CrashTelemetryTracker.this.logger, "Discarding corrupt pending crash payload", null, 2, null);
                    return Unit.INSTANCE;
                }
                CrashTelemetryApi crashTelemetryApi = CrashTelemetryTracker.this.api;
                String str2 = this.$url;
                this.label = 1;
                obj = crashTelemetryApi.post(str2, jSONObject, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            CXResult cXResult = (CXResult) obj;
            CrashTelemetryTracker crashTelemetryTracker = CrashTelemetryTracker.this;
            if (cXResult instanceof CXResult.Success) {
                CloudXLogger.DefaultImpls.d$default(crashTelemetryTracker.logger, "Crash telemetry sent successfully", null, 2, null);
            }
            CrashTelemetryTracker crashTelemetryTracker2 = CrashTelemetryTracker.this;
            if (cXResult instanceof CXResult.Failure) {
                CloudXError error = ((CXResult.Failure) cXResult).getError();
                CloudXLogger.DefaultImpls.w$default(crashTelemetryTracker2.logger, "Crash telemetry send failed: " + error.getFormattedMessage(), null, 2, null);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public CrashTelemetryTracker(@NotNull TelemetrySdkContext context, @NotNull String configTelemetryPayload, @Nullable String str, @NotNull CrashTelemetryApi api, @NotNull SharedPreferences prefs, @NotNull TrustedClock trustedClock, @NotNull CoroutineScope scope) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(configTelemetryPayload, "configTelemetryPayload");
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(prefs, "prefs");
        Intrinsics.checkNotNullParameter(trustedClock, "trustedClock");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.context = context;
        this.configTelemetryPayload = configTelemetryPayload;
        this.endpointUrl = str;
        this.api = api;
        this.prefs = prefs;
        this.trustedClock = trustedClock;
        this.scope = scope;
        this.logger = CXLogger.INSTANCE.forComponent("CrashTelemetryTracker");
    }

    public final void cacheCrash(@NotNull String message, @NotNull String stackTrace) throws JSONException {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(stackTrace, "stackTrace");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("header", TelemetryUtilsKt.newTelemetryHeader$default(null, 0L, this.trustedClock.now(), 3, null));
        jSONObject.put(ServiceProvider.NAMED_SDK, this.context.toJson());
        if (this.configTelemetryPayload.length() > 0) {
            jSONObject.put("configTelemetryPayload", this.configTelemetryPayload);
        }
        jSONObject.put("message", message);
        jSONObject.put("stackTrace", stackTrace);
        this.prefs.edit().putString("pending_crash", jSONObject.toString()).commit();
        CloudXLogger.DefaultImpls.d$default(this.logger, "Crash cached for next launch: " + message, null, 2, null);
    }

    public final void sendPendingCrash() {
        String string;
        String str = this.endpointUrl;
        if (str == null || (string = this.prefs.getString("pending_crash", null)) == null) {
            return;
        }
        this.prefs.edit().remove("pending_crash").apply();
        CloudXLogger.DefaultImpls.d$default(this.logger, "Found pending crash, sending telemetry", null, 2, null);
        BuildersKt.launch$default(this.scope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(str, string, null), 3, (Object) null);
    }

    public /* synthetic */ CrashTelemetryTracker(TelemetrySdkContext telemetrySdkContext, String str, String str2, CrashTelemetryApi crashTelemetryApi, SharedPreferences sharedPreferences, TrustedClock trustedClock, CoroutineScope coroutineScope, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(telemetrySdkContext, str, str2, crashTelemetryApi, sharedPreferences, trustedClock, (i & 64) != 0 ? ThreadUtils.INSTANCE.createIOScope("CrashTelemetryTracker") : coroutineScope);
    }
}
