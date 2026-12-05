package io.cloudx.sdk.internal.tracker.metrics;

import com.unity3d.services.core.device.reader.JsonStorageKeyNames;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MetricsTracking.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b`\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&J\u001c\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\t2\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&¨\u0006\n"}, d2 = {"Lio/cloudx/sdk/internal/tracker/metrics/MetricsTracking;", "", "trackMethodCall", "", "type", "Lio/cloudx/sdk/internal/tracker/metrics/MetricsType$Method;", JsonStorageKeyNames.DATA_KEY, "Lio/cloudx/sdk/internal/tracker/metrics/MetricsData;", "trackNetworkCall", "Lio/cloudx/sdk/internal/tracker/metrics/MetricsType$Network;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface MetricsTracking {

    /* JADX INFO: compiled from: MetricsTracking.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void trackMethodCall$default(MetricsTracking metricsTracking, MetricsType.Method method, MetricsData metricsData, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: trackMethodCall");
            }
            if ((i & 2) != 0) {
                metricsData = null;
            }
            metricsTracking.trackMethodCall(method, metricsData);
        }

        public static /* synthetic */ void trackNetworkCall$default(MetricsTracking metricsTracking, MetricsType.Network network, MetricsData metricsData, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: trackNetworkCall");
            }
            if ((i & 2) != 0) {
                metricsData = null;
            }
            metricsTracking.trackNetworkCall(network, metricsData);
        }
    }

    void trackMethodCall(@NotNull MetricsType.Method type, @Nullable MetricsData data);

    void trackNetworkCall(@NotNull MetricsType.Network type, @Nullable MetricsData data);
}
