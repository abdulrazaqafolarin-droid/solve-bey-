package io.cloudx.sdk.internal.initialization;

import io.cloudx.sdk.CloudXErrorCode;
import io.cloudx.sdk.CloudXLogger;
import io.cloudx.sdk.internal.telemetry.MetricsTelemetryTracker;
import io.cloudx.sdk.internal.telemetry.TelemetryError;
import io.cloudx.sdk.internal.telemetry.TelemetryMetric;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AdapterObjectLoader.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\n\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ)\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lio/cloudx/sdk/internal/initialization/AdapterObjectLoader;", "", "<init>", "()V", "", "className", "Lio/cloudx/sdk/CloudXLogger;", "logger", "Lio/cloudx/sdk/internal/telemetry/MetricsTelemetryTracker;", "tracker", "load", "(Ljava/lang/String;Lio/cloudx/sdk/CloudXLogger;Lio/cloudx/sdk/internal/telemetry/MetricsTelemetryTracker;)Ljava/lang/Object;", "message", "cause", "Lio/cloudx/sdk/internal/telemetry/TelemetryMetric$AdapterDiscoveryFailure;", "a", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lio/cloudx/sdk/internal/telemetry/TelemetryMetric$AdapterDiscoveryFailure;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AdapterObjectLoader {

    @NotNull
    public static final AdapterObjectLoader INSTANCE = new AdapterObjectLoader();

    public static /* synthetic */ Object load$default(AdapterObjectLoader adapterObjectLoader, String str, CloudXLogger cloudXLogger, MetricsTelemetryTracker metricsTelemetryTracker, int i, Object obj) {
        if ((i & 4) != 0) {
            metricsTelemetryTracker = null;
        }
        return adapterObjectLoader.load(str, cloudXLogger, metricsTelemetryTracker);
    }

    public final TelemetryMetric.AdapterDiscoveryFailure a(String className, String message, String cause) {
        return new TelemetryMetric.AdapterDiscoveryFailure(className, new TelemetryError(CloudXErrorCode.INSTANCE.getINTERNAL_ERROR().getCode(), message, cause));
    }

    @Nullable
    public final Object load(@NotNull String className, @NotNull CloudXLogger logger, @Nullable MetricsTelemetryTracker tracker) {
        Intrinsics.checkNotNullParameter(className, "className");
        Intrinsics.checkNotNullParameter(logger, "logger");
        try {
            Object obj = Class.forName(className).getField("INSTANCE").get(null);
            if (obj == null) {
                CloudXLogger.DefaultImpls.e$default(logger, "Adapter object INSTANCE is null: " + className, null, 2, null);
                if (tracker != null) {
                    tracker.track(a(className, "null INSTANCE", null));
                }
            }
            return obj;
        } catch (ClassNotFoundException unused) {
            CloudXLogger.DefaultImpls.d$default(logger, "Adapter object not found: " + className, null, 2, null);
            return null;
        } catch (NoSuchFieldException e) {
            logger.e("Adapter object missing INSTANCE field: " + className, e);
            if (tracker == null) {
                return null;
            }
            tracker.track(a(className, "missing INSTANCE field", e.toString()));
            return null;
        } catch (Exception e2) {
            logger.e("Adapter object load failed: " + className, e2);
            if (tracker == null) {
                return null;
            }
            tracker.track(a(className, "unexpected failure", e2.toString()));
            return null;
        } catch (LinkageError e3) {
            logger.e("Adapter object failed to link: " + className, e3);
            if (tracker == null) {
                return null;
            }
            tracker.track(a(className, "link failure", e3.toString()));
            return null;
        }
    }
}
