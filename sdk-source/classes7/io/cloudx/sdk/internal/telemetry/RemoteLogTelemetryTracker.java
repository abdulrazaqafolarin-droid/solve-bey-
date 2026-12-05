package io.cloudx.sdk.internal.telemetry;

import com.unity3d.services.core.di.ServiceProvider;
import io.cloudx.sdk.CloudXError;
import io.cloudx.sdk.CloudXLogger;
import io.cloudx.sdk.internal.CXLogger;
import io.cloudx.sdk.internal.time.TrustedClock;
import io.cloudx.sdk.internal.util.CXResult;
import io.cloudx.sdk.internal.util.ThreadUtils;
import io.cloudx.sdk.internal.util.UtilsKt;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: RemoteLogTelemetryTracker.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J1\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00162\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u0011¢\u0006\u0004\b\u001b\u0010\u0013J\u0010\u0010\u001e\u001a\u00020\u0011H\u0080@¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\"R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010/\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u001a\u00104\u001a\b\u0012\u0004\u0012\u000201008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00108\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107¨\u00069"}, d2 = {"Lio/cloudx/sdk/internal/telemetry/RemoteLogTelemetryTracker;", "", "Lio/cloudx/sdk/internal/telemetry/TelemetrySdkContext;", "context", "", "configTelemetryPayload", "endpointUrl", "Lio/cloudx/sdk/internal/telemetry/RemoteLogTelemetryApi;", "api", "Lio/cloudx/sdk/internal/telemetry/TelemetryLogsConfig;", "config", "Lio/cloudx/sdk/internal/time/TrustedClock;", "trustedClock", "Lkotlinx/coroutines/CoroutineScope;", "scope", "<init>", "(Lio/cloudx/sdk/internal/telemetry/TelemetrySdkContext;Ljava/lang/String;Ljava/lang/String;Lio/cloudx/sdk/internal/telemetry/RemoteLogTelemetryApi;Lio/cloudx/sdk/internal/telemetry/TelemetryLogsConfig;Lio/cloudx/sdk/internal/time/TrustedClock;Lkotlinx/coroutines/CoroutineScope;)V", "", "start", "()V", "level", "message", "", "timestamp", "throwable", "trackLogEntry", "(Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;)V", "stop", "flush$sdk_release", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "flush", "a", "Lio/cloudx/sdk/internal/telemetry/TelemetrySdkContext;", "b", "Ljava/lang/String;", "c", "d", "Lio/cloudx/sdk/internal/telemetry/RemoteLogTelemetryApi;", "e", "Lio/cloudx/sdk/internal/telemetry/TelemetryLogsConfig;", "f", "Lio/cloudx/sdk/internal/time/TrustedClock;", "g", "Lkotlinx/coroutines/CoroutineScope;", "Lio/cloudx/sdk/CloudXLogger;", "h", "Lio/cloudx/sdk/CloudXLogger;", "logger", "Lkotlin/collections/ArrayDeque;", "Lorg/json/JSONObject;", "i", "Lkotlin/collections/ArrayDeque;", "queue", "Lkotlinx/coroutines/Job;", "j", "Lkotlinx/coroutines/Job;", "sendJob", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRemoteLogTelemetryTracker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RemoteLogTelemetryTracker.kt\nio/cloudx/sdk/internal/telemetry/RemoteLogTelemetryTracker\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 CXResult.kt\nio/cloudx/sdk/internal/util/CXResult\n*L\n1#1,104:1\n1#2:105\n1869#3,2:106\n35#4,4:108\n46#4,4:112\n*S KotlinDebug\n*F\n+ 1 RemoteLogTelemetryTracker.kt\nio/cloudx/sdk/internal/telemetry/RemoteLogTelemetryTracker\n*L\n94#1:106,2\n100#1:108,4\n101#1:112,4\n*E\n"})
public final class RemoteLogTelemetryTracker {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final TelemetrySdkContext context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String configTelemetryPayload;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final String endpointUrl;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final RemoteLogTelemetryApi api;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final TelemetryLogsConfig config;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final TrustedClock trustedClock;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final CoroutineScope scope;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final CloudXLogger logger;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final ArrayDeque<JSONObject> queue;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @Nullable
    public volatile Job sendJob;

    /* JADX INFO: renamed from: io.cloudx.sdk.internal.telemetry.RemoteLogTelemetryTracker$start$1, reason: invalid class name */
    /* JADX INFO: compiled from: RemoteLogTelemetryTracker.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.cloudx.sdk.internal.telemetry.RemoteLogTelemetryTracker$start$1", f = "RemoteLogTelemetryTracker.kt", i = {0, 1}, l = {45, 46}, m = "invokeSuspend", n = {"$this$launch", "$this$launch"}, s = {"L$0", "L$0"})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = RemoteLogTelemetryTracker.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        /* JADX WARN: Code duplicated, block: B:14:0x0034  */
        /* JADX WARN: Code duplicated, block: B:16:0x0050 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:17:0x0051  */
        /* JADX WARN: Code duplicated, block: B:20:0x005e A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x005c -> B:7:0x0015). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r6.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L27
                if (r1 == r3) goto L1f
                if (r1 != r2) goto L17
                java.lang.Object r1 = r6.L$0
                kotlinx.coroutines.CoroutineScope r1 = (kotlinx.coroutines.CoroutineScope) r1
                kotlin.ResultKt.throwOnFailure(r7)
            L15:
                r7 = r1
                goto L2e
            L17:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L1f:
                java.lang.Object r1 = r6.L$0
                kotlinx.coroutines.CoroutineScope r1 = (kotlinx.coroutines.CoroutineScope) r1
                kotlin.ResultKt.throwOnFailure(r7)
                goto L52
            L27:
                kotlin.ResultKt.throwOnFailure(r7)
                java.lang.Object r7 = r6.L$0
                kotlinx.coroutines.CoroutineScope r7 = (kotlinx.coroutines.CoroutineScope) r7
            L2e:
                boolean r1 = kotlinx.coroutines.CoroutineScopeKt.isActive(r7)
                if (r1 == 0) goto L5f
                kotlin.time.Duration$Companion r1 = kotlin.time.Duration.Companion
                io.cloudx.sdk.internal.telemetry.RemoteLogTelemetryTracker r1 = io.cloudx.sdk.internal.telemetry.RemoteLogTelemetryTracker.this
                io.cloudx.sdk.internal.telemetry.TelemetryLogsConfig r1 = io.cloudx.sdk.internal.telemetry.RemoteLogTelemetryTracker.access$getConfig$p(r1)
                long r4 = r1.getFlushIntervalSeconds()
                kotlin.time.DurationUnit r1 = kotlin.time.DurationUnit.SECONDS
                long r4 = kotlin.time.DurationKt.toDuration(r4, r1)
                r6.L$0 = r7
                r6.label = r3
                java.lang.Object r1 = kotlinx.coroutines.DelayKt.delay-VtjQ1oo(r4, r6)
                if (r1 != r0) goto L51
                return r0
            L51:
                r1 = r7
            L52:
                io.cloudx.sdk.internal.telemetry.RemoteLogTelemetryTracker r7 = io.cloudx.sdk.internal.telemetry.RemoteLogTelemetryTracker.this
                r6.L$0 = r1
                r6.label = r2
                java.lang.Object r7 = r7.flush$sdk_release(r6)
                if (r7 != r0) goto L15
                return r0
            L5f:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: io.cloudx.sdk.internal.telemetry.RemoteLogTelemetryTracker.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public RemoteLogTelemetryTracker(@NotNull TelemetrySdkContext context, @NotNull String configTelemetryPayload, @NotNull String endpointUrl, @NotNull RemoteLogTelemetryApi api, @NotNull TelemetryLogsConfig config, @NotNull TrustedClock trustedClock, @NotNull CoroutineScope scope) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(configTelemetryPayload, "configTelemetryPayload");
        Intrinsics.checkNotNullParameter(endpointUrl, "endpointUrl");
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(trustedClock, "trustedClock");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.context = context;
        this.configTelemetryPayload = configTelemetryPayload;
        this.endpointUrl = endpointUrl;
        this.api = api;
        this.config = config;
        this.trustedClock = trustedClock;
        this.scope = scope;
        this.logger = CXLogger.INSTANCE.forComponent("RemoteLogTelemetryTracker");
        this.queue = new ArrayDeque<>();
    }

    public static /* synthetic */ void trackLogEntry$default(RemoteLogTelemetryTracker remoteLogTelemetryTracker, String str, String str2, long j, String str3, int i, Object obj) throws JSONException {
        if ((i & 8) != 0) {
            str3 = null;
        }
        remoteLogTelemetryTracker.trackLogEntry(str, str2, j, str3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object flush$sdk_release(@NotNull Continuation<? super Unit> continuation) throws JSONException {
        RemoteLogTelemetryTracker$flush$1 remoteLogTelemetryTracker$flush$1;
        List list;
        List list2;
        if (continuation instanceof RemoteLogTelemetryTracker$flush$1) {
            remoteLogTelemetryTracker$flush$1 = (RemoteLogTelemetryTracker$flush$1) continuation;
            int i = remoteLogTelemetryTracker$flush$1.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                remoteLogTelemetryTracker$flush$1.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                remoteLogTelemetryTracker$flush$1 = new RemoteLogTelemetryTracker$flush$1(this, continuation);
            }
        } else {
            remoteLogTelemetryTracker$flush$1 = new RemoteLogTelemetryTracker$flush$1(this, continuation);
        }
        Object obj = remoteLogTelemetryTracker$flush$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = remoteLogTelemetryTracker$flush$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            synchronized (this) {
                list = CollectionsKt.toList(this.queue);
                this.queue.clear();
            }
            if (list.isEmpty()) {
                return Unit.INSTANCE;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(ServiceProvider.NAMED_SDK, this.context.toJson());
            if (this.configTelemetryPayload.length() > 0) {
                jSONObject.put("configTelemetryPayload", this.configTelemetryPayload);
            }
            JSONArray jSONArray = new JSONArray();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                jSONArray.put((JSONObject) it.next());
            }
            Unit unit = Unit.INSTANCE;
            jSONObject.put("logs", jSONArray);
            CloudXLogger.DefaultImpls.d$default(this.logger, "Flushing " + list.size() + " remote log entries", null, 2, null);
            RemoteLogTelemetryApi remoteLogTelemetryApi = this.api;
            String str = this.endpointUrl;
            remoteLogTelemetryTracker$flush$1.L$0 = list;
            remoteLogTelemetryTracker$flush$1.label = 1;
            Object objPost = remoteLogTelemetryApi.post(str, jSONObject, remoteLogTelemetryTracker$flush$1);
            if (objPost == coroutine_suspended) {
                return coroutine_suspended;
            }
            list2 = list;
            obj = objPost;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list2 = (List) remoteLogTelemetryTracker$flush$1.L$0;
            ResultKt.throwOnFailure(obj);
        }
        CXResult cXResult = (CXResult) obj;
        if (cXResult instanceof CXResult.Success) {
            CloudXLogger.DefaultImpls.d$default(this.logger, "Successfully sent " + list2.size() + " log entries", null, 2, null);
        }
        if (cXResult instanceof CXResult.Failure) {
            CloudXError error = ((CXResult.Failure) cXResult).getError();
            CloudXLogger.DefaultImpls.w$default(this.logger, "Remote log send failed: " + error.getFormattedMessage(), null, 2, null);
        }
        return Unit.INSTANCE;
    }

    public final void start() {
        if (this.sendJob != null) {
            return;
        }
        CloudXLogger.DefaultImpls.d$default(this.logger, "Starting remote log tracker (interval=" + this.config.getFlushIntervalSeconds() + "s, maxQueue=" + this.config.getMaxBufferSize() + ')', null, 2, null);
        this.sendJob = BuildersKt.launch$default(this.scope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(null), 3, (Object) null);
    }

    public final void stop() {
        Job job = this.sendJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.sendJob = null;
    }

    public final void trackLogEntry(@NotNull String level, @NotNull String message, long timestamp, @Nullable String throwable) throws JSONException {
        Intrinsics.checkNotNullParameter(level, "level");
        Intrinsics.checkNotNullParameter(message, "message");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("header", TelemetryUtilsKt.newTelemetryHeader(UtilsKt.randomUUID(), timestamp, this.trustedClock.now()));
        jSONObject.put("level", level);
        jSONObject.put("message", message);
        if (throwable != null) {
            jSONObject.put("throwable", throwable);
        }
        synchronized (this) {
            try {
                if (this.queue.size() >= RangesKt.coerceAtLeast(this.config.getMaxBufferSize(), 1)) {
                    this.queue.removeFirst();
                }
                this.queue.addLast(jSONObject);
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public /* synthetic */ RemoteLogTelemetryTracker(TelemetrySdkContext telemetrySdkContext, String str, String str2, RemoteLogTelemetryApi remoteLogTelemetryApi, TelemetryLogsConfig telemetryLogsConfig, TrustedClock trustedClock, CoroutineScope coroutineScope, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(telemetrySdkContext, str, str2, remoteLogTelemetryApi, (i & 16) != 0 ? new TelemetryLogsConfig(0, 0L, 3, null) : telemetryLogsConfig, trustedClock, (i & 64) != 0 ? ThreadUtils.INSTANCE.createIOScope("RemoteLogTelemetryTracker") : coroutineScope);
    }
}
