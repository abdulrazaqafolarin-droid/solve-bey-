package io.cloudx.sdk.internal;

import android.content.Context;
import com.unity3d.services.ads.gmascar.bridges.mobileads.MobileAdsBridgeBase;
import com.unity3d.services.core.fid.Constants;
import io.cloudx.sdk.CloudXError;
import io.cloudx.sdk.CloudXErrorCode;
import io.cloudx.sdk.CloudXErrorKt;
import io.cloudx.sdk.CloudXInitializationConfiguration;
import io.cloudx.sdk.CloudXInitializationListener;
import io.cloudx.sdk.CloudXLogger;
import io.cloudx.sdk.internal.ilrd.IlrdTracker;
import io.cloudx.sdk.internal.initialization.InitializationService;
import io.cloudx.sdk.internal.initialization.InitializationState;
import io.cloudx.sdk.internal.privacy.AdapterPrivacyForwarder;
import io.cloudx.sdk.internal.privacy.ManualPrivacyState;
import io.cloudx.sdk.internal.telemetry.MetricsTelemetryTracker;
import io.cloudx.sdk.internal.telemetry.TelemetryMetric;
import io.cloudx.sdk.internal.telemetry.TelemetryMetricsCollector;
import io.cloudx.sdk.internal.tracker.metrics.MetricsCollector;
import io.cloudx.sdk.internal.tracker.metrics.MetricsData;
import io.cloudx.sdk.internal.tracker.metrics.MetricsTracker;
import io.cloudx.sdk.internal.tracker.metrics.MetricsType;
import io.cloudx.sdk.internal.util.CXResult;
import io.cloudx.sdk.internal.util.ThreadUtils;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlin.time.Duration;
import kotlin.time.TimedValue;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CXSdk.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 ?2\u00020\u0001:\u0001?B9\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0014¢\u0006\u0004\b\u0017\u0010\u0018J*\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0082@¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001fR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010'\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010+\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010/\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u001a\u00104\u001a\b\u0012\u0004\u0012\u000201008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u001d\u0010:\u001a\b\u0012\u0004\u0012\u000201058\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u0013\u0010>\u001a\u0004\u0018\u00010;8F¢\u0006\u0006\u001a\u0004\b<\u0010=¨\u0006@"}, d2 = {"Lio/cloudx/sdk/internal/CXSdk;", "", "Lkotlinx/coroutines/CoroutineScope;", "scope", "Lio/cloudx/sdk/internal/initialization/InitializationService;", "initService", "Lio/cloudx/sdk/internal/tracker/metrics/MetricsCollector;", "metricsCollector", "Lio/cloudx/sdk/internal/telemetry/TelemetryMetricsCollector;", "telemetryMetricsCollector", "Lkotlinx/coroutines/CoroutineDispatcher;", "ioDispatcher", "<init>", "(Lkotlinx/coroutines/CoroutineScope;Lio/cloudx/sdk/internal/initialization/InitializationService;Lio/cloudx/sdk/internal/tracker/metrics/MetricsCollector;Lio/cloudx/sdk/internal/telemetry/TelemetryMetricsCollector;Lkotlinx/coroutines/CoroutineDispatcher;)V", "Landroid/content/Context;", "context", "Lio/cloudx/sdk/CloudXInitializationConfiguration;", "configuration", "Lio/cloudx/sdk/CloudXInitializationListener;", "listener", "", MobileAdsBridgeBase.initializeMethodName, "(Landroid/content/Context;Lio/cloudx/sdk/CloudXInitializationConfiguration;Lio/cloudx/sdk/CloudXInitializationListener;)V", "deinitialize", "()V", "c", "(Landroid/content/Context;Lio/cloudx/sdk/CloudXInitializationConfiguration;Lio/cloudx/sdk/CloudXInitializationListener;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Lkotlinx/coroutines/CoroutineScope;", "b", "Lio/cloudx/sdk/internal/initialization/InitializationService;", "Lio/cloudx/sdk/internal/tracker/metrics/MetricsCollector;", "d", "Lio/cloudx/sdk/internal/telemetry/TelemetryMetricsCollector;", "e", "Lkotlinx/coroutines/CoroutineDispatcher;", "Lio/cloudx/sdk/CloudXLogger;", "f", "Lio/cloudx/sdk/CloudXLogger;", "logger", "Lkotlinx/coroutines/sync/Mutex;", "g", "Lkotlinx/coroutines/sync/Mutex;", "initMutex", "", "h", "J", "initGeneration", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lio/cloudx/sdk/internal/initialization/InitializationState;", "i", "Lkotlinx/coroutines/flow/MutableStateFlow;", "_initState", "Lkotlinx/coroutines/flow/StateFlow;", "j", "Lkotlinx/coroutines/flow/StateFlow;", "getInitState", "()Lkotlinx/coroutines/flow/StateFlow;", "initState", "Lio/cloudx/sdk/internal/CXSdkContext;", "getSdkContext", "()Lio/cloudx/sdk/internal/CXSdkContext;", "sdkContext", "Companion", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCXSdk.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CXSdk.kt\nio/cloudx/sdk/internal/CXSdk\n+ 2 CXResult.kt\nio/cloudx/sdk/internal/util/CXResult\n*L\n1#1,188:1\n24#2,5:189\n*S KotlinDebug\n*F\n+ 1 CXSdk.kt\nio/cloudx/sdk/internal/CXSdk\n*L\n111#1:189,5\n*E\n"})
public final class CXSdk {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final Lazy<CXSdk> k = LazyKt.lazy(new Function0() { // from class: io.cloudx.sdk.internal.b
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CXSdk.b();
        }
    });

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final CoroutineScope scope;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InitializationService initService;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final MetricsCollector metricsCollector;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final TelemetryMetricsCollector telemetryMetricsCollector;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final CoroutineDispatcher ioDispatcher;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final CloudXLogger logger;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final Mutex initMutex;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public long initGeneration;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final MutableStateFlow<InitializationState> _initState;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final StateFlow<InitializationState> initState;

    /* JADX INFO: compiled from: CXSdk.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0016\u0010\n\u001a\u0004\u0018\u00010\u00068@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\t¨\u0006\f"}, d2 = {"Lio/cloudx/sdk/internal/CXSdk$Companion;", "", "<init>", "()V", "_instance", "Lkotlin/Lazy;", "Lio/cloudx/sdk/internal/CXSdk;", "instance", Constants.GET_INSTANCE, "()Lio/cloudx/sdk/internal/CXSdk;", "instanceOrNull", "getInstanceOrNull$sdk_release", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final CXSdk getInstance() {
            return (CXSdk) CXSdk.k.getValue();
        }

        @Nullable
        public final CXSdk getInstanceOrNull$sdk_release() {
            if (CXSdk.k.isInitialized()) {
                return (CXSdk) CXSdk.k.getValue();
            }
            return null;
        }

        public Companion() {
        }
    }

    /* JADX INFO: renamed from: io.cloudx.sdk.internal.CXSdk$initialize$1, reason: invalid class name */
    /* JADX INFO: compiled from: CXSdk.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.cloudx.sdk.internal.CXSdk$initialize$1", f = "CXSdk.kt", i = {0, 1}, l = {194, 69}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$0"})
    @SourceDebugExtension({"SMAP\nCXSdk.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CXSdk.kt\nio/cloudx/sdk/internal/CXSdk$initialize$1\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,188:1\n116#2,11:189\n*S KotlinDebug\n*F\n+ 1 CXSdk.kt\nio/cloudx/sdk/internal/CXSdk$initialize$1\n*L\n55#1:189,11\n*E\n"})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ CloudXInitializationConfiguration $configuration;
        final /* synthetic */ Context $context;
        final /* synthetic */ CloudXInitializationListener $listener;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(CloudXInitializationListener cloudXInitializationListener, Context context, CloudXInitializationConfiguration cloudXInitializationConfiguration, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$listener = cloudXInitializationListener;
            this.$context = context;
            this.$configuration = cloudXInitializationConfiguration;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CXSdk.this.new AnonymousClass1(this.$listener, this.$context, this.$configuration, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Mutex mutex;
            CXSdk cXSdk;
            CloudXInitializationListener cloudXInitializationListener;
            Context context;
            CloudXInitializationConfiguration cloudXInitializationConfiguration;
            Mutex mutex2;
            Throwable th;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    mutex = CXSdk.this.initMutex;
                    cXSdk = CXSdk.this;
                    cloudXInitializationListener = this.$listener;
                    Context context2 = this.$context;
                    CloudXInitializationConfiguration cloudXInitializationConfiguration2 = this.$configuration;
                    this.L$0 = mutex;
                    this.L$1 = cXSdk;
                    this.L$2 = cloudXInitializationListener;
                    this.L$3 = context2;
                    this.L$4 = cloudXInitializationConfiguration2;
                    this.label = 1;
                    if (mutex.lock((Object) null, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    context = context2;
                    cloudXInitializationConfiguration = cloudXInitializationConfiguration2;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        mutex2 = (Mutex) this.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            Unit unit = Unit.INSTANCE;
                            mutex2.unlock((Object) null);
                            return Unit.INSTANCE;
                        } catch (Throwable th2) {
                            th = th2;
                            mutex2.unlock((Object) null);
                            throw th;
                        }
                    }
                    cloudXInitializationConfiguration = (CloudXInitializationConfiguration) this.L$4;
                    context = (Context) this.L$3;
                    cloudXInitializationListener = (CloudXInitializationListener) this.L$2;
                    cXSdk = (CXSdk) this.L$1;
                    Mutex mutex3 = (Mutex) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    mutex = mutex3;
                }
                InitializationState initializationState = (InitializationState) cXSdk.getInitState().getValue();
                if (initializationState instanceof InitializationState.Initialized) {
                    if (cloudXInitializationListener != null) {
                        cloudXInitializationListener.onInitialized(CXSdkConfiguration.INSTANCE);
                    }
                } else if (Intrinsics.areEqual(initializationState, InitializationState.Initializing.INSTANCE)) {
                    CloudXLogger.DefaultImpls.w$default(cXSdk.logger, "Unexpected Initializing state inside mutex", null, 2, null);
                    if (cloudXInitializationListener != null) {
                        cloudXInitializationListener.onInitializationFailed(CloudXErrorKt.toCloudXError$default(CloudXErrorCode.INSTANCE.getINTERNAL_ERROR(), null, null, 3, null));
                    }
                } else {
                    if (!Intrinsics.areEqual(initializationState, InitializationState.Uninitialized.INSTANCE)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    Context applicationContext = context.getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                    this.L$0 = mutex;
                    this.L$1 = null;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.L$4 = null;
                    this.label = 2;
                    if (cXSdk.c(applicationContext, cloudXInitializationConfiguration, cloudXInitializationListener, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                mutex2 = mutex;
                Unit unit2 = Unit.INSTANCE;
                mutex2.unlock((Object) null);
                return Unit.INSTANCE;
            } catch (Throwable th3) {
                mutex2 = mutex;
                th = th3;
                mutex2.unlock((Object) null);
                throw th;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public CXSdk() {
        this(null, null, null, null, null, 31, null);
    }

    public static final CXSdk b() {
        return new CXSdk(null, null, null, null, null, 31, null);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00a9 A[Catch: Exception -> 0x003d, CancellationException -> 0x0040, TryCatch #4 {CancellationException -> 0x0040, Exception -> 0x003d, blocks: (B:12:0x0039, B:32:0x0099, B:34:0x00a9, B:36:0x00b7, B:38:0x00db, B:40:0x012c, B:41:0x0133, B:43:0x0137, B:45:0x0143, B:47:0x0169, B:49:0x018e, B:50:0x0192, B:51:0x0197), top: B:69:0x0039 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x00b7 A[Catch: Exception -> 0x003d, CancellationException -> 0x0040, TryCatch #4 {CancellationException -> 0x0040, Exception -> 0x003d, blocks: (B:12:0x0039, B:32:0x0099, B:34:0x00a9, B:36:0x00b7, B:38:0x00db, B:40:0x012c, B:41:0x0133, B:43:0x0137, B:45:0x0143, B:47:0x0169, B:49:0x018e, B:50:0x0192, B:51:0x0197), top: B:69:0x0039 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00db A[Catch: Exception -> 0x003d, CancellationException -> 0x0040, TryCatch #4 {CancellationException -> 0x0040, Exception -> 0x003d, blocks: (B:12:0x0039, B:32:0x0099, B:34:0x00a9, B:36:0x00b7, B:38:0x00db, B:40:0x012c, B:41:0x0133, B:43:0x0137, B:45:0x0143, B:47:0x0169, B:49:0x018e, B:50:0x0192, B:51:0x0197), top: B:69:0x0039 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x012c A[Catch: Exception -> 0x003d, CancellationException -> 0x0040, TryCatch #4 {CancellationException -> 0x0040, Exception -> 0x003d, blocks: (B:12:0x0039, B:32:0x0099, B:34:0x00a9, B:36:0x00b7, B:38:0x00db, B:40:0x012c, B:41:0x0133, B:43:0x0137, B:45:0x0143, B:47:0x0169, B:49:0x018e, B:50:0x0192, B:51:0x0197), top: B:69:0x0039 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x0133 A[Catch: Exception -> 0x003d, CancellationException -> 0x0040, TryCatch #4 {CancellationException -> 0x0040, Exception -> 0x003d, blocks: (B:12:0x0039, B:32:0x0099, B:34:0x00a9, B:36:0x00b7, B:38:0x00db, B:40:0x012c, B:41:0x0133, B:43:0x0137, B:45:0x0143, B:47:0x0169, B:49:0x018e, B:50:0x0192, B:51:0x0197), top: B:69:0x0039 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x0137 A[Catch: Exception -> 0x003d, CancellationException -> 0x0040, TryCatch #4 {CancellationException -> 0x0040, Exception -> 0x003d, blocks: (B:12:0x0039, B:32:0x0099, B:34:0x00a9, B:36:0x00b7, B:38:0x00db, B:40:0x012c, B:41:0x0133, B:43:0x0137, B:45:0x0143, B:47:0x0169, B:49:0x018e, B:50:0x0192, B:51:0x0197), top: B:69:0x0039 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x0143 A[Catch: Exception -> 0x003d, CancellationException -> 0x0040, TryCatch #4 {CancellationException -> 0x0040, Exception -> 0x003d, blocks: (B:12:0x0039, B:32:0x0099, B:34:0x00a9, B:36:0x00b7, B:38:0x00db, B:40:0x012c, B:41:0x0133, B:43:0x0137, B:45:0x0143, B:47:0x0169, B:49:0x018e, B:50:0x0192, B:51:0x0197), top: B:69:0x0039 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x0169 A[Catch: Exception -> 0x003d, CancellationException -> 0x0040, TryCatch #4 {CancellationException -> 0x0040, Exception -> 0x003d, blocks: (B:12:0x0039, B:32:0x0099, B:34:0x00a9, B:36:0x00b7, B:38:0x00db, B:40:0x012c, B:41:0x0133, B:43:0x0137, B:45:0x0143, B:47:0x0169, B:49:0x018e, B:50:0x0192, B:51:0x0197), top: B:69:0x0039 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x018e A[Catch: Exception -> 0x003d, CancellationException -> 0x0040, TryCatch #4 {CancellationException -> 0x0040, Exception -> 0x003d, blocks: (B:12:0x0039, B:32:0x0099, B:34:0x00a9, B:36:0x00b7, B:38:0x00db, B:40:0x012c, B:41:0x0133, B:43:0x0137, B:45:0x0143, B:47:0x0169, B:49:0x018e, B:50:0x0192, B:51:0x0197), top: B:69:0x0039 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x0192 A[Catch: Exception -> 0x003d, CancellationException -> 0x0040, TryCatch #4 {CancellationException -> 0x0040, Exception -> 0x003d, blocks: (B:12:0x0039, B:32:0x0099, B:34:0x00a9, B:36:0x00b7, B:38:0x00db, B:40:0x012c, B:41:0x0133, B:43:0x0137, B:45:0x0143, B:47:0x0169, B:49:0x018e, B:50:0x0192, B:51:0x0197), top: B:69:0x0039 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:60:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:62:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:67:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Instruction removed from duplicated block: B:36:0x00b7, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:38:0x00db, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:45:0x0143, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:47:0x0169, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:58:0x01a4, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:60:0x01ca, please report this as an issue */
    public final Object c(Context context, CloudXInitializationConfiguration cloudXInitializationConfiguration, CloudXInitializationListener cloudXInitializationListener, Continuation<? super Unit> continuation) {
        CXSdk$performInitialization$1 cXSdk$performInitialization$1;
        long j;
        CXResult cXResult;
        long j2;
        CloudXError error;
        CXSdkContext cXSdkContext;
        CloudXInitializationListener cloudXInitializationListener2 = cloudXInitializationListener;
        if (continuation instanceof CXSdk$performInitialization$1) {
            cXSdk$performInitialization$1 = (CXSdk$performInitialization$1) continuation;
            int i = cXSdk$performInitialization$1.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                cXSdk$performInitialization$1.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                cXSdk$performInitialization$1 = new CXSdk$performInitialization$1(this, continuation);
            }
        } else {
            cXSdk$performInitialization$1 = new CXSdk$performInitialization$1(this, continuation);
        }
        Object objWithContext = cXSdk$performInitialization$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = cXSdk$performInitialization$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objWithContext);
            if (StringsKt.isBlank(cloudXInitializationConfiguration.getAppKey())) {
                CloudXLogger.DefaultImpls.e$default(this.logger, "App key is blank or empty", null, 2, null);
                if (cloudXInitializationListener2 != null) {
                    cloudXInitializationListener2.onInitializationFailed(CloudXErrorKt.toCloudXError$default(CloudXErrorCode.INSTANCE.getINVALID_APP_KEY(), null, null, 3, null));
                }
                return Unit.INSTANCE;
            }
            long j3 = this.initGeneration + 1;
            this.initGeneration = j3;
            this._initState.setValue(InitializationState.Initializing.INSTANCE);
            try {
                CoroutineDispatcher coroutineDispatcher = this.ioDispatcher;
                CXSdk$performInitialization$2 cXSdk$performInitialization$2 = new CXSdk$performInitialization$2(this, context, cloudXInitializationConfiguration, null);
                cXSdk$performInitialization$1.L$0 = cloudXInitializationListener2;
                cXSdk$performInitialization$1.J$0 = j3;
                cXSdk$performInitialization$1.label = 1;
                objWithContext = BuildersKt.withContext(coroutineDispatcher, cXSdk$performInitialization$2, cXSdk$performInitialization$1);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                j = j3;
                TimedValue timedValue = (TimedValue) objWithContext;
                cXResult = (CXResult) timedValue.component1();
                j2 = timedValue.component2-UwyO8pc();
                if (cXResult instanceof CXResult.Success) {
                    cXSdkContext = (CXSdkContext) ((CXResult.Success) cXResult).getValue();
                    if (j != this.initGeneration) {
                        CloudXLogger.DefaultImpls.i$default(this.logger, "Discarding stale initialization success (generation " + j + ", current " + this.initGeneration + ')', null, 2, null);
                        return Unit.INSTANCE;
                    }
                    CloudXLogger.DefaultImpls.i$default(this.logger, "CloudX SDK initialization succeeded in " + Duration.getInWholeMilliseconds-impl(j2) + "ms", null, 2, null);
                    this._initState.setValue(new InitializationState.Initialized(cXSdkContext));
                    cXSdkContext.getMetricsTracker().trackMethodCall(MetricsType.Method.SdkInitMethod.INSTANCE, new MetricsData().durationMs(Duration.getInWholeMilliseconds-impl(j2)));
                    cXSdkContext.getMetricsTelemetryTracker().track(new TelemetryMetric.SdkInit(Duration.getInWholeMilliseconds-impl(j2)));
                    if (cloudXInitializationListener2 != null) {
                        cloudXInitializationListener2.onInitialized(CXSdkConfiguration.INSTANCE);
                    }
                } else {
                    if (cXResult instanceof CXResult.Failure) {
                        throw new NoWhenBranchMatchedException();
                    }
                    error = ((CXResult.Failure) cXResult).getError();
                    if (j != this.initGeneration) {
                        CloudXLogger.DefaultImpls.i$default(this.logger, "Discarding stale initialization failure (generation " + j + ", current " + this.initGeneration + ')', null, 2, null);
                        return Unit.INSTANCE;
                    }
                    this.logger.e("CloudX SDK initialization failed: " + error.getFormattedMessage(), error.getCause());
                    this._initState.setValue(InitializationState.Uninitialized.INSTANCE);
                    if (cloudXInitializationListener2 != null) {
                        cloudXInitializationListener2.onInitializationFailed(error);
                    }
                }
            } catch (CancellationException e) {
                e = e;
                j = j3;
                if (j == this.initGeneration) {
                    this._initState.setValue(InitializationState.Uninitialized.INSTANCE);
                }
                throw e;
            } catch (Exception e2) {
                e = e2;
                j = j3;
                if (j != this.initGeneration) {
                    CloudXLogger.DefaultImpls.i$default(this.logger, "Discarding stale initialization exception (generation " + j + ", current " + this.initGeneration + ')', null, 2, null);
                    return Unit.INSTANCE;
                }
                this.logger.e("CloudX SDK initialization failed: " + e.getMessage(), e);
                this._initState.setValue(InitializationState.Uninitialized.INSTANCE);
                if (cloudXInitializationListener2 != null) {
                    cloudXInitializationListener2.onInitializationFailed(CloudXErrorKt.toCloudXError(e));
                }
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = cXSdk$performInitialization$1.J$0;
            cloudXInitializationListener2 = (CloudXInitializationListener) cXSdk$performInitialization$1.L$0;
            try {
                ResultKt.throwOnFailure(objWithContext);
                TimedValue timedValue2 = (TimedValue) objWithContext;
                cXResult = (CXResult) timedValue2.component1();
                j2 = timedValue2.component2-UwyO8pc();
                if (cXResult instanceof CXResult.Success) {
                    cXSdkContext = (CXSdkContext) ((CXResult.Success) cXResult).getValue();
                    if (j != this.initGeneration) {
                        CloudXLogger.DefaultImpls.i$default(this.logger, "Discarding stale initialization success (generation " + j + ", current " + this.initGeneration + ')', null, 2, null);
                        return Unit.INSTANCE;
                    }
                    CloudXLogger.DefaultImpls.i$default(this.logger, "CloudX SDK initialization succeeded in " + Duration.getInWholeMilliseconds-impl(j2) + "ms", null, 2, null);
                    this._initState.setValue(new InitializationState.Initialized(cXSdkContext));
                    cXSdkContext.getMetricsTracker().trackMethodCall(MetricsType.Method.SdkInitMethod.INSTANCE, new MetricsData().durationMs(Duration.getInWholeMilliseconds-impl(j2)));
                    cXSdkContext.getMetricsTelemetryTracker().track(new TelemetryMetric.SdkInit(Duration.getInWholeMilliseconds-impl(j2)));
                    if (cloudXInitializationListener2 != null) {
                        cloudXInitializationListener2.onInitialized(CXSdkConfiguration.INSTANCE);
                    }
                } else {
                    if (cXResult instanceof CXResult.Failure) {
                        throw new NoWhenBranchMatchedException();
                    }
                    error = ((CXResult.Failure) cXResult).getError();
                    if (j != this.initGeneration) {
                        CloudXLogger.DefaultImpls.i$default(this.logger, "Discarding stale initialization failure (generation " + j + ", current " + this.initGeneration + ')', null, 2, null);
                        return Unit.INSTANCE;
                    }
                    this.logger.e("CloudX SDK initialization failed: " + error.getFormattedMessage(), error.getCause());
                    this._initState.setValue(InitializationState.Uninitialized.INSTANCE);
                    if (cloudXInitializationListener2 != null) {
                        cloudXInitializationListener2.onInitializationFailed(error);
                    }
                }
            } catch (CancellationException e3) {
                e = e3;
                if (j == this.initGeneration) {
                    this._initState.setValue(InitializationState.Uninitialized.INSTANCE);
                }
                throw e;
            } catch (Exception e4) {
                e = e4;
                if (j != this.initGeneration) {
                    CloudXLogger.DefaultImpls.i$default(this.logger, "Discarding stale initialization exception (generation " + j + ", current " + this.initGeneration + ')', null, 2, null);
                    return Unit.INSTANCE;
                }
                this.logger.e("CloudX SDK initialization failed: " + e.getMessage(), e);
                this._initState.setValue(InitializationState.Uninitialized.INSTANCE);
                if (cloudXInitializationListener2 != null) {
                    cloudXInitializationListener2.onInitializationFailed(CloudXErrorKt.toCloudXError(e));
                }
            }
        }
        return Unit.INSTANCE;
    }

    public final void deinitialize() {
        AdapterPrivacyForwarder adapterPrivacyForwarder;
        IlrdTracker ilrdTracker;
        MetricsTelemetryTracker metricsTelemetryTracker;
        MetricsTracker metricsTracker;
        CloudXLogger.DefaultImpls.i$default(this.logger, "Deinitializing SDK", null, 2, null);
        this.initGeneration++;
        JobKt.cancelChildren$default(this.scope.getCoroutineContext(), (CancellationException) null, 1, (Object) null);
        CXLogger.INSTANCE.resetHandlers();
        CXSdkContext sdkContext = getSdkContext();
        if (sdkContext != null && (metricsTracker = sdkContext.getMetricsTracker()) != null) {
            metricsTracker.stop();
        }
        CXSdkContext sdkContext2 = getSdkContext();
        if (sdkContext2 != null && (metricsTelemetryTracker = sdkContext2.getMetricsTelemetryTracker()) != null) {
            metricsTelemetryTracker.stop();
        }
        CXSdkContext sdkContext3 = getSdkContext();
        if (sdkContext3 != null && (ilrdTracker = sdkContext3.getIlrdTracker()) != null) {
            ilrdTracker.stop();
        }
        this.metricsCollector.detachTracker();
        this.telemetryMetricsCollector.detachTracker();
        CXSdkContext sdkContext4 = getSdkContext();
        if (sdkContext4 != null && (adapterPrivacyForwarder = sdkContext4.getAdapterPrivacyForwarder()) != null) {
            adapterPrivacyForwarder.stopListening();
        }
        ManualPrivacyState.INSTANCE.clear();
        this._initState.setValue(InitializationState.Uninitialized.INSTANCE);
    }

    @NotNull
    public final StateFlow<InitializationState> getInitState() {
        return this.initState;
    }

    @Nullable
    public final CXSdkContext getSdkContext() {
        Object value = this.initState.getValue();
        InitializationState.Initialized initialized = value instanceof InitializationState.Initialized ? (InitializationState.Initialized) value : null;
        if (initialized != null) {
            return initialized.getSdkContext();
        }
        return null;
    }

    public final void initialize(@NotNull Context context, @NotNull CloudXInitializationConfiguration configuration, @Nullable CloudXInitializationListener listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        BuildersKt.launch$default(this.scope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(listener, context, configuration, null), 3, (Object) null);
    }

    public CXSdk(@NotNull CoroutineScope scope, @NotNull InitializationService initService, @NotNull MetricsCollector metricsCollector, @NotNull TelemetryMetricsCollector telemetryMetricsCollector, @NotNull CoroutineDispatcher ioDispatcher) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(initService, "initService");
        Intrinsics.checkNotNullParameter(metricsCollector, "metricsCollector");
        Intrinsics.checkNotNullParameter(telemetryMetricsCollector, "telemetryMetricsCollector");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        this.scope = scope;
        this.initService = initService;
        this.metricsCollector = metricsCollector;
        this.telemetryMetricsCollector = telemetryMetricsCollector;
        this.ioDispatcher = ioDispatcher;
        this.logger = CXLogger.INSTANCE.forComponent("CXSdk");
        this.initMutex = MutexKt.Mutex$default(false, 1, (Object) null);
        MutableStateFlow<InitializationState> MutableStateFlow = StateFlowKt.MutableStateFlow(InitializationState.Uninitialized.INSTANCE);
        this._initState = MutableStateFlow;
        this.initState = FlowKt.asStateFlow(MutableStateFlow);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ CXSdk(CoroutineScope coroutineScope, InitializationService initializationService, MetricsCollector metricsCollector, TelemetryMetricsCollector telemetryMetricsCollector, CoroutineDispatcher coroutineDispatcher, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? ThreadUtils.INSTANCE.createMainScope("CXSdk") : coroutineScope, (i & 2) != 0 ? new InitializationService(null, 1, 0 == true ? 1 : 0) : initializationService, (i & 4) != 0 ? MetricsCollector.INSTANCE.getInstance() : metricsCollector, (i & 8) != 0 ? TelemetryMetricsCollector.INSTANCE.getInstance() : telemetryMetricsCollector, (i & 16) != 0 ? ThreadUtils.INSTANCE.getIODispatcher() : coroutineDispatcher);
    }
}
