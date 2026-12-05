package io.cloudx.sdk.internal.httpclient;

import com.vungle.ads.internal.presenter.MRAIDPresenter;
import io.cloudx.sdk.CloudXErrorKt;
import io.cloudx.sdk.internal.telemetry.TelemetryError;
import io.cloudx.sdk.internal.telemetry.TelemetryErrorKt;
import io.cloudx.sdk.internal.telemetry.TelemetryHttp;
import io.cloudx.sdk.internal.telemetry.TelemetryMetric;
import io.cloudx.sdk.internal.telemetry.TelemetryMetricsCollector;
import io.cloudx.sdk.internal.tracker.metrics.MetricsCollector;
import io.cloudx.sdk.internal.tracker.metrics.MetricsData;
import io.cloudx.sdk.internal.tracker.metrics.MetricsType;
import java.io.IOException;
import java.io.InterruptedIOException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.time.Duration;
import kotlin.time.DurationUnit;
import kotlin.time.TimeSource;
import okhttp3.Call;
import okhttp3.EventListener;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MetricsEventListener.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0000\u0018\u0000 92\u00020\u0001:\u00019B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0015\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0015\u0010\u0010J\u0017\u0010\u0016\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0016\u0010\fJ\u001f\u0010\u0019\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJK\u0010$\u001a\u00020#*\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\r2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b$\u0010%J\u0013\u0010'\u001a\u00020&*\u00020\u001bH\u0002¢\u0006\u0004\b'\u0010(R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010)R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010*R\u0018\u0010.\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u00101\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00104\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00106\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00103R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108¨\u0006:"}, d2 = {"Lio/cloudx/sdk/internal/httpclient/MetricsEventListener;", "Lokhttp3/EventListener;", "Lio/cloudx/sdk/internal/tracker/metrics/MetricsCollector;", "collector", "Lio/cloudx/sdk/internal/telemetry/TelemetryMetricsCollector;", "telemetryCollector", "<init>", "(Lio/cloudx/sdk/internal/tracker/metrics/MetricsCollector;Lio/cloudx/sdk/internal/telemetry/TelemetryMetricsCollector;)V", "Lokhttp3/Call;", "call", "", "callStart", "(Lokhttp3/Call;)V", "", "byteCount", "requestBodyEnd", "(Lokhttp3/Call;J)V", "Lokhttp3/Response;", "response", "responseHeadersEnd", "(Lokhttp3/Call;Lokhttp3/Response;)V", "responseBodyEnd", "callEnd", "Ljava/io/IOException;", "ioe", "callFailed", "(Lokhttp3/Call;Ljava/io/IOException;)V", "Lio/cloudx/sdk/internal/httpclient/CXRequestType;", "durationMs", "", "httpCode", "requestSize", "responseSize", "Lio/cloudx/sdk/internal/telemetry/TelemetryError;", MRAIDPresenter.ERROR, "Lio/cloudx/sdk/internal/telemetry/TelemetryMetric;", "b", "(Lio/cloudx/sdk/internal/httpclient/CXRequestType;JLjava/lang/Integer;Ljava/lang/Long;Ljava/lang/Long;Lio/cloudx/sdk/internal/telemetry/TelemetryError;)Lio/cloudx/sdk/internal/telemetry/TelemetryMetric;", "Lio/cloudx/sdk/internal/tracker/metrics/MetricsType$Network;", "a", "(Lio/cloudx/sdk/internal/httpclient/CXRequestType;)Lio/cloudx/sdk/internal/tracker/metrics/MetricsType$Network;", "Lio/cloudx/sdk/internal/tracker/metrics/MetricsCollector;", "Lio/cloudx/sdk/internal/telemetry/TelemetryMetricsCollector;", "Lkotlin/time/TimeSource$Monotonic$ValueTimeMark;", "c", "Lkotlin/time/TimeSource$Monotonic$ValueTimeMark;", "callStartMark", "d", "Lio/cloudx/sdk/internal/httpclient/CXRequestType;", "requestType", "e", "J", "requestBodyBytes", "f", "responseBodyBytes", "g", "Ljava/lang/Integer;", "Companion", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMetricsEventListener.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MetricsEventListener.kt\nio/cloudx/sdk/internal/httpclient/MetricsEventListener\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,143:1\n1#2:144\n*E\n"})
public final class MetricsEventListener extends EventListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final MetricsCollector collector;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final TelemetryMetricsCollector telemetryCollector;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    public TimeSource.Monotonic.ValueTimeMark callStartMark;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    public CXRequestType requestType;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public long requestBodyBytes;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public long responseBodyBytes;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @Nullable
    public Integer httpCode;

    /* JADX INFO: compiled from: MetricsEventListener.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lio/cloudx/sdk/internal/httpclient/MetricsEventListener$Companion;", "", "<init>", "()V", "factory", "Lokhttp3/EventListener$Factory;", "collector", "Lio/cloudx/sdk/internal/tracker/metrics/MetricsCollector;", "telemetryCollector", "Lio/cloudx/sdk/internal/telemetry/TelemetryMetricsCollector;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static final EventListener b(MetricsCollector metricsCollector, TelemetryMetricsCollector telemetryMetricsCollector, Call it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return new MetricsEventListener(metricsCollector, telemetryMetricsCollector);
        }

        public static /* synthetic */ EventListener.Factory factory$default(Companion companion, MetricsCollector metricsCollector, TelemetryMetricsCollector telemetryMetricsCollector, int i, Object obj) {
            if ((i & 1) != 0) {
                metricsCollector = MetricsCollector.INSTANCE.getInstance();
            }
            if ((i & 2) != 0) {
                telemetryMetricsCollector = TelemetryMetricsCollector.INSTANCE.getInstance();
            }
            return companion.factory(metricsCollector, telemetryMetricsCollector);
        }

        @NotNull
        public final EventListener.Factory factory(@NotNull final MetricsCollector collector, @NotNull final TelemetryMetricsCollector telemetryCollector) {
            Intrinsics.checkNotNullParameter(collector, "collector");
            Intrinsics.checkNotNullParameter(telemetryCollector, "telemetryCollector");
            return new EventListener.Factory() { // from class: io.cloudx.sdk.internal.httpclient.e
                public final EventListener create(Call call) {
                    return MetricsEventListener.Companion.b(collector, telemetryCollector, call);
                }
            };
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: MetricsEventListener.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CXRequestType.values().length];
            try {
                iArr[CXRequestType.CONFIG.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CXRequestType.GEO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CXRequestType.BID.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public MetricsEventListener(@NotNull MetricsCollector collector, @NotNull TelemetryMetricsCollector telemetryCollector) {
        Intrinsics.checkNotNullParameter(collector, "collector");
        Intrinsics.checkNotNullParameter(telemetryCollector, "telemetryCollector");
        this.collector = collector;
        this.telemetryCollector = telemetryCollector;
    }

    public static /* synthetic */ TelemetryMetric c(MetricsEventListener metricsEventListener, CXRequestType cXRequestType, long j, Integer num, Long l, Long l2, TelemetryError telemetryError, int i, Object obj) {
        return metricsEventListener.b(cXRequestType, j, (i & 2) != 0 ? null : num, (i & 4) != 0 ? null : l, (i & 8) != 0 ? null : l2, (i & 16) != 0 ? null : telemetryError);
    }

    public final MetricsType.Network a(CXRequestType cXRequestType) {
        int i = WhenMappings.$EnumSwitchMapping$0[cXRequestType.ordinal()];
        if (i == 1) {
            return MetricsType.Network.SdkInit.INSTANCE;
        }
        if (i == 2) {
            return MetricsType.Network.GeoApi.INSTANCE;
        }
        if (i == 3) {
            return MetricsType.Network.BidRequest.INSTANCE;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final TelemetryMetric b(CXRequestType cXRequestType, long j, Integer num, Long l, Long l2, TelemetryError telemetryError) {
        TelemetryHttp telemetryHttp = new TelemetryHttp(j, num, l, l2, telemetryError);
        int i = WhenMappings.$EnumSwitchMapping$0[cXRequestType.ordinal()];
        if (i == 1) {
            return new TelemetryMetric.SdkInitRequest(telemetryHttp);
        }
        if (i == 2) {
            return new TelemetryMetric.GeoRequest(telemetryHttp);
        }
        if (i == 3) {
            return new TelemetryMetric.BidRequest(telemetryHttp);
        }
        throw new NoWhenBranchMatchedException();
    }

    public void callEnd(@NotNull Call call) {
        TimeSource.Monotonic.ValueTimeMark valueTimeMark;
        Intrinsics.checkNotNullParameter(call, "call");
        CXRequestType cXRequestType = this.requestType;
        if (cXRequestType == null || (valueTimeMark = this.callStartMark) == null) {
            return;
        }
        long j = Duration.toLong-impl(TimeSource.Monotonic.ValueTimeMark.elapsedNow-UwyO8pc(valueTimeMark.unbox-impl()), DurationUnit.MILLISECONDS);
        MetricsData metricsDataDurationMs = new MetricsData().durationMs(j);
        Integer num = this.httpCode;
        if (num != null) {
            metricsDataDurationMs.httpCode(num.intValue());
        }
        long j2 = this.requestBodyBytes;
        if (j2 > 0) {
            metricsDataDurationMs.requestSize(j2);
        }
        long j3 = this.responseBodyBytes;
        if (j3 > 0) {
            metricsDataDurationMs.responseSize(j3);
        }
        this.collector.trackNetworkCall(a(cXRequestType), metricsDataDurationMs);
        TelemetryMetricsCollector telemetryMetricsCollector = this.telemetryCollector;
        Integer num2 = this.httpCode;
        Long lValueOf = Long.valueOf(this.requestBodyBytes);
        Long l = lValueOf.longValue() > 0 ? lValueOf : null;
        Long lValueOf2 = Long.valueOf(this.responseBodyBytes);
        telemetryMetricsCollector.track(c(this, cXRequestType, j, num2, l, lValueOf2.longValue() > 0 ? lValueOf2 : null, null, 16, null));
    }

    public void callFailed(@NotNull Call call, @NotNull IOException ioe) {
        CXRequestType cXRequestType;
        TimeSource.Monotonic.ValueTimeMark valueTimeMark;
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(ioe, "ioe");
        if (!(ioe instanceof InterruptedIOException) || (cXRequestType = this.requestType) == null || (valueTimeMark = this.callStartMark) == null) {
            return;
        }
        long j = Duration.toLong-impl(TimeSource.Monotonic.ValueTimeMark.elapsedNow-UwyO8pc(valueTimeMark.unbox-impl()), DurationUnit.MILLISECONDS);
        MetricsData metricsDataDurationMs = new MetricsData().durationMs(j);
        long j2 = this.requestBodyBytes;
        if (j2 > 0) {
            metricsDataDurationMs.requestSize(j2);
        }
        this.collector.trackNetworkCall(a(cXRequestType), metricsDataDurationMs.cause(ioe));
        TelemetryMetricsCollector telemetryMetricsCollector = this.telemetryCollector;
        Long lValueOf = Long.valueOf(this.requestBodyBytes);
        if (lValueOf.longValue() <= 0) {
            lValueOf = null;
        }
        telemetryMetricsCollector.track(c(this, cXRequestType, j, null, lValueOf, null, TelemetryErrorKt.toTelemetryError(CloudXErrorKt.toCloudXError(ioe)), 10, null));
    }

    public void callStart(@NotNull Call call) {
        Intrinsics.checkNotNullParameter(call, "call");
        this.callStartMark = TimeSource.Monotonic.ValueTimeMark.box-impl(TimeSource.Monotonic.INSTANCE.markNow-z9LOYto());
        this.requestType = (CXRequestType) call.request().tag(CXRequestType.class);
    }

    public void requestBodyEnd(@NotNull Call call, long byteCount) {
        Intrinsics.checkNotNullParameter(call, "call");
        this.requestBodyBytes = byteCount;
    }

    public void responseBodyEnd(@NotNull Call call, long byteCount) {
        Intrinsics.checkNotNullParameter(call, "call");
        this.responseBodyBytes = byteCount;
    }

    public void responseHeadersEnd(@NotNull Call call, @NotNull Response response) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(response, "response");
        this.httpCode = Integer.valueOf(response.code());
    }
}
