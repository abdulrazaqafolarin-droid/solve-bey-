package io.cloudx.sdk.internal.time;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TrustedClock.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0011\u0010\u0014¨\u0006\u0015"}, d2 = {"Lio/cloudx/sdk/internal/time/TimeSyncData;", "", "", "serverTimestampMillis", "elapsedRealtimeAtSyncMillis", "<init>", "(JJ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "b", "()J", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
final /* data */ class TimeSyncData {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final long serverTimestampMillis;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final long elapsedRealtimeAtSyncMillis;

    public TimeSyncData(long j, long j2) {
        this.serverTimestampMillis = j;
        this.elapsedRealtimeAtSyncMillis = j2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getElapsedRealtimeAtSyncMillis() {
        return this.elapsedRealtimeAtSyncMillis;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getServerTimestampMillis() {
        return this.serverTimestampMillis;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TimeSyncData)) {
            return false;
        }
        TimeSyncData timeSyncData = (TimeSyncData) other;
        return this.serverTimestampMillis == timeSyncData.serverTimestampMillis && this.elapsedRealtimeAtSyncMillis == timeSyncData.elapsedRealtimeAtSyncMillis;
    }

    public int hashCode() {
        return (Long.hashCode(this.serverTimestampMillis) * 31) + Long.hashCode(this.elapsedRealtimeAtSyncMillis);
    }

    @NotNull
    public String toString() {
        return "TimeSyncData(serverTimestampMillis=" + this.serverTimestampMillis + ", elapsedRealtimeAtSyncMillis=" + this.elapsedRealtimeAtSyncMillis + ')';
    }
}
