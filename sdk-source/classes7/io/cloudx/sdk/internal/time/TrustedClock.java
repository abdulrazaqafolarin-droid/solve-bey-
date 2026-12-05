package io.cloudx.sdk.internal.time;

import io.cloudx.sdk.internal.common.service.TimeProviderService;
import io.cloudx.sdk.internal.common.service.TimeProviderServiceKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TrustedClock.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lio/cloudx/sdk/internal/time/TrustedClock;", "", "Lio/cloudx/sdk/internal/common/service/TimeProviderService;", "timeProvider", "<init>", "(Lio/cloudx/sdk/internal/common/service/TimeProviderService;)V", "", "now", "()Ljava/lang/Long;", "serverTimestampMillis", "", "sync", "(J)V", "a", "Lio/cloudx/sdk/internal/common/service/TimeProviderService;", "Lio/cloudx/sdk/internal/time/TimeSyncData;", "b", "Lio/cloudx/sdk/internal/time/TimeSyncData;", "syncData", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TrustedClock {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final TimeProviderService timeProvider;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    public volatile TimeSyncData syncData;

    /* JADX WARN: Multi-variable type inference failed */
    public TrustedClock() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Nullable
    public final Long now() {
        TimeSyncData timeSyncData = this.syncData;
        if (timeSyncData == null) {
            return null;
        }
        return Long.valueOf(timeSyncData.getServerTimestampMillis() + (this.timeProvider.elapsedRealtime() - timeSyncData.getElapsedRealtimeAtSyncMillis()));
    }

    public final void sync(long serverTimestampMillis) {
        this.syncData = new TimeSyncData(serverTimestampMillis, this.timeProvider.elapsedRealtime());
    }

    public TrustedClock(@NotNull TimeProviderService timeProvider) {
        Intrinsics.checkNotNullParameter(timeProvider, "timeProvider");
        this.timeProvider = timeProvider;
    }

    public /* synthetic */ TrustedClock(TimeProviderService timeProviderService, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? TimeProviderServiceKt.TimeProviderService() : timeProviderService);
    }
}
