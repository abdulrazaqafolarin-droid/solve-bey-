package io.cloudx.sdk.internal.remotelog;

import io.cloudx.sdk.CloudXLogLevel;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: RemoteLogConfig.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0080\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014JB\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u000eR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010\u0010R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010\u0012R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010\u0014¨\u0006+"}, d2 = {"Lio/cloudx/sdk/internal/remotelog/RemoteLogConfig;", "", "Lio/cloudx/sdk/CloudXLogLevel;", "minLevel", "", "", "messageFilters", "", "durationSeconds", "", "maxEntries", "<init>", "(Lio/cloudx/sdk/CloudXLogLevel;Ljava/util/List;Ljava/lang/Long;Ljava/lang/Integer;)V", "component1", "()Lio/cloudx/sdk/CloudXLogLevel;", "component2", "()Ljava/util/List;", "component3", "()Ljava/lang/Long;", "component4", "()Ljava/lang/Integer;", "copy", "(Lio/cloudx/sdk/CloudXLogLevel;Ljava/util/List;Ljava/lang/Long;Ljava/lang/Integer;)Lio/cloudx/sdk/internal/remotelog/RemoteLogConfig;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lio/cloudx/sdk/CloudXLogLevel;", "getMinLevel", "b", "Ljava/util/List;", "getMessageFilters", "c", "Ljava/lang/Long;", "getDurationSeconds", "d", "Ljava/lang/Integer;", "getMaxEntries", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class RemoteLogConfig {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final CloudXLogLevel minLevel;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<String> messageFilters;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @Nullable
    public final Long durationSeconds;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    @Nullable
    public final Integer maxEntries;

    public RemoteLogConfig(@NotNull CloudXLogLevel minLevel, @NotNull List<String> messageFilters, @Nullable Long l, @Nullable Integer num) {
        Intrinsics.checkNotNullParameter(minLevel, "minLevel");
        Intrinsics.checkNotNullParameter(messageFilters, "messageFilters");
        this.minLevel = minLevel;
        this.messageFilters = messageFilters;
        this.durationSeconds = l;
        this.maxEntries = num;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RemoteLogConfig copy$default(RemoteLogConfig remoteLogConfig, CloudXLogLevel cloudXLogLevel, List list, Long l, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            cloudXLogLevel = remoteLogConfig.minLevel;
        }
        if ((i & 2) != 0) {
            list = remoteLogConfig.messageFilters;
        }
        if ((i & 4) != 0) {
            l = remoteLogConfig.durationSeconds;
        }
        if ((i & 8) != 0) {
            num = remoteLogConfig.maxEntries;
        }
        return remoteLogConfig.copy(cloudXLogLevel, list, l, num);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CloudXLogLevel getMinLevel() {
        return this.minLevel;
    }

    @NotNull
    public final List<String> component2() {
        return this.messageFilters;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Long getDurationSeconds() {
        return this.durationSeconds;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getMaxEntries() {
        return this.maxEntries;
    }

    @NotNull
    public final RemoteLogConfig copy(@NotNull CloudXLogLevel minLevel, @NotNull List<String> messageFilters, @Nullable Long durationSeconds, @Nullable Integer maxEntries) {
        Intrinsics.checkNotNullParameter(minLevel, "minLevel");
        Intrinsics.checkNotNullParameter(messageFilters, "messageFilters");
        return new RemoteLogConfig(minLevel, messageFilters, durationSeconds, maxEntries);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RemoteLogConfig)) {
            return false;
        }
        RemoteLogConfig remoteLogConfig = (RemoteLogConfig) other;
        return this.minLevel == remoteLogConfig.minLevel && Intrinsics.areEqual(this.messageFilters, remoteLogConfig.messageFilters) && Intrinsics.areEqual(this.durationSeconds, remoteLogConfig.durationSeconds) && Intrinsics.areEqual(this.maxEntries, remoteLogConfig.maxEntries);
    }

    @Nullable
    public final Long getDurationSeconds() {
        return this.durationSeconds;
    }

    @Nullable
    public final Integer getMaxEntries() {
        return this.maxEntries;
    }

    @NotNull
    public final List<String> getMessageFilters() {
        return this.messageFilters;
    }

    @NotNull
    public final CloudXLogLevel getMinLevel() {
        return this.minLevel;
    }

    public int hashCode() {
        int iHashCode = ((this.minLevel.hashCode() * 31) + this.messageFilters.hashCode()) * 31;
        Long l = this.durationSeconds;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Integer num = this.maxEntries;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "RemoteLogConfig(minLevel=" + this.minLevel + ", messageFilters=" + this.messageFilters + ", durationSeconds=" + this.durationSeconds + ", maxEntries=" + this.maxEntries + ')';
    }

    public /* synthetic */ RemoteLogConfig(CloudXLogLevel cloudXLogLevel, List list, Long l, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(cloudXLogLevel, (i & 2) != 0 ? CollectionsKt.emptyList() : list, (i & 4) != 0 ? null : l, (i & 8) != 0 ? null : num);
    }
}
