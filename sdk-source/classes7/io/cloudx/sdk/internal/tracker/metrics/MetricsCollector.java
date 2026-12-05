package io.cloudx.sdk.internal.tracker.metrics;

import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.services.core.device.reader.JsonStorageKeyNames;
import com.unity3d.services.core.fid.Constants;
import io.cloudx.sdk.CloudXLogger;
import io.cloudx.sdk.internal.CXLogger;
import io.cloudx.sdk.internal.util.ThreadUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MetricsCollector.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0000\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\u001a\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u00152\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\u000e\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u0001J$\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u001a2\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u000b0\nH\u0002J\u0006\u0010\u001c\u001a\u00020\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u000b0\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lio/cloudx/sdk/internal/tracker/metrics/MetricsCollector;", "Lio/cloudx/sdk/internal/tracker/metrics/MetricsTracking;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "maxPendingMetrics", "", "<init>", "(Lkotlinx/coroutines/CoroutineScope;I)V", "pendingMetrics", "", "Lkotlin/Function1;", "", "tracker", "logger", "Lio/cloudx/sdk/CloudXLogger;", "trackMethodCall", "type", "Lio/cloudx/sdk/internal/tracker/metrics/MetricsType$Method;", JsonStorageKeyNames.DATA_KEY, "Lio/cloudx/sdk/internal/tracker/metrics/MetricsData;", "trackNetworkCall", "Lio/cloudx/sdk/internal/tracker/metrics/MetricsType$Network;", "attachTracker", "metricsTracker", "enqueue", "description", "", HandleInvocationsFromAdViewer.KEY_ACTION, "detachTracker", "Companion", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MetricsCollector implements MetricsTracking {
    private static final int MAX_PENDING_METRICS = 100;

    @NotNull
    private final CloudXLogger logger;
    private final int maxPendingMetrics;

    @NotNull
    private final List<Function1<MetricsTracking, Unit>> pendingMetrics;

    @NotNull
    private final CoroutineScope scope;

    @Nullable
    private MetricsTracking tracker;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final Lazy<MetricsCollector> instance$delegate = LazyKt.lazy(new Function0() { // from class: io.cloudx.sdk.internal.tracker.metrics.b
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MetricsCollector.instance_delegate$lambda$2();
        }
    });

    /* JADX INFO: compiled from: MetricsCollector.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u001b\u0010\u0006\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lio/cloudx/sdk/internal/tracker/metrics/MetricsCollector$Companion;", "", "<init>", "()V", "MAX_PENDING_METRICS", "", "instance", "Lio/cloudx/sdk/internal/tracker/metrics/MetricsCollector;", Constants.GET_INSTANCE, "()Lio/cloudx/sdk/internal/tracker/metrics/MetricsCollector;", "instance$delegate", "Lkotlin/Lazy;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final MetricsCollector getInstance() {
            return (MetricsCollector) MetricsCollector.instance$delegate.getValue();
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: io.cloudx.sdk.internal.tracker.metrics.MetricsCollector$attachTracker$1, reason: invalid class name */
    /* JADX INFO: compiled from: MetricsCollector.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.cloudx.sdk.internal.tracker.metrics.MetricsCollector$attachTracker$1", f = "MetricsCollector.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nMetricsCollector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MetricsCollector.kt\nio/cloudx/sdk/internal/tracker/metrics/MetricsCollector$attachTracker$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,69:1\n1869#2,2:70\n*S KotlinDebug\n*F\n+ 1 MetricsCollector.kt\nio/cloudx/sdk/internal/tracker/metrics/MetricsCollector$attachTracker$1\n*L\n38#1:70,2\n*E\n"})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ MetricsTracking $metricsTracker;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(MetricsTracking metricsTracking, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$metricsTracker = metricsTracking;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MetricsCollector.this.new AnonymousClass1(this.$metricsTracker, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            List list = MetricsCollector.this.pendingMetrics;
            MetricsTracking metricsTracking = this.$metricsTracker;
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((Function1) it.next()).invoke(metricsTracking);
            }
            MetricsCollector.this.pendingMetrics.clear();
            MetricsCollector.this.tracker = this.$metricsTracker;
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: io.cloudx.sdk.internal.tracker.metrics.MetricsCollector$detachTracker$1, reason: invalid class name */
    /* JADX INFO: compiled from: MetricsCollector.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.cloudx.sdk.internal.tracker.metrics.MetricsCollector$detachTracker$1", f = "MetricsCollector.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MetricsCollector.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MetricsCollector.this.tracker = null;
            MetricsCollector.this.pendingMetrics.clear();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: io.cloudx.sdk.internal.tracker.metrics.MetricsCollector$enqueue$1, reason: invalid class name */
    /* JADX INFO: compiled from: MetricsCollector.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.cloudx.sdk.internal.tracker.metrics.MetricsCollector$enqueue$1", f = "MetricsCollector.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<MetricsTracking, Unit> $action;
        final /* synthetic */ String $description;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(Function1<? super MetricsTracking, Unit> function1, String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$action = function1;
            this.$description = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MetricsCollector.this.new AnonymousClass1(this.$action, this.$description, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MetricsTracking metricsTracking = MetricsCollector.this.tracker;
            if (metricsTracking != null) {
                this.$action.invoke(metricsTracking);
            } else if (MetricsCollector.this.pendingMetrics.size() < MetricsCollector.this.maxPendingMetrics) {
                Boxing.boxBoolean(MetricsCollector.this.pendingMetrics.add(this.$action));
            } else {
                CloudXLogger.DefaultImpls.w$default(MetricsCollector.this.logger, "Metrics queue full, dropping metric: " + this.$description, null, 2, null);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MetricsCollector() {
        CoroutineScope coroutineScope = null;
        this(coroutineScope, 0, 3, coroutineScope);
    }

    private final void enqueue(String description, Function1<? super MetricsTracking, Unit> action) {
        BuildersKt.launch$default(this.scope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(action, description, null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MetricsCollector instance_delegate$lambda$2() {
        CoroutineScope coroutineScope = null;
        return new MetricsCollector(coroutineScope, 0, 3, coroutineScope);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit trackMethodCall$lambda$0(MetricsType.Method method, MetricsData metricsData, MetricsTracking it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.trackMethodCall(method, metricsData);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit trackNetworkCall$lambda$1(MetricsType.Network network, MetricsData metricsData, MetricsTracking it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.trackNetworkCall(network, metricsData);
        return Unit.INSTANCE;
    }

    public final void attachTracker(@NotNull MetricsTracking metricsTracker) {
        Intrinsics.checkNotNullParameter(metricsTracker, "metricsTracker");
        BuildersKt.launch$default(this.scope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(metricsTracker, null), 3, (Object) null);
    }

    public final void detachTracker() {
        BuildersKt.launch$default(this.scope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(null), 3, (Object) null);
    }

    @Override // io.cloudx.sdk.internal.tracker.metrics.MetricsTracking
    public void trackMethodCall(@NotNull final MetricsType.Method type, @Nullable final MetricsData data) {
        Intrinsics.checkNotNullParameter(type, "type");
        enqueue(type.toString(), new Function1() { // from class: io.cloudx.sdk.internal.tracker.metrics.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MetricsCollector.trackMethodCall$lambda$0(type, data, (MetricsTracking) obj);
            }
        });
    }

    @Override // io.cloudx.sdk.internal.tracker.metrics.MetricsTracking
    public void trackNetworkCall(@NotNull final MetricsType.Network type, @Nullable final MetricsData data) {
        Intrinsics.checkNotNullParameter(type, "type");
        enqueue(type.toString(), new Function1() { // from class: io.cloudx.sdk.internal.tracker.metrics.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MetricsCollector.trackNetworkCall$lambda$1(type, data, (MetricsTracking) obj);
            }
        });
    }

    public MetricsCollector(@NotNull CoroutineScope scope, int i) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.scope = scope;
        this.maxPendingMetrics = i;
        this.pendingMetrics = new ArrayList();
        this.logger = CXLogger.INSTANCE.forComponent("MetricsCollector");
    }

    public /* synthetic */ MetricsCollector(CoroutineScope coroutineScope, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? ThreadUtils.INSTANCE.createMainScope("MetricsCollector") : coroutineScope, (i2 & 2) != 0 ? 100 : i);
    }
}
