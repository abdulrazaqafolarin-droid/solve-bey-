package com.mathsolvenow.web.network;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: NativeResourceProxy.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ:\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0017\u001a\u00020\u00022\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\rR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001d\u001a\u0004\b \u0010\r¨\u0006!"}, d2 = {"Lcom/mathsolvenow/web/network/NativeNetworkConfig;", "", "", "enabled", "", "", "allowedOrigins", "allowedPathPrefixes", "<init>", "(ZLjava/util/Set;Ljava/util/Set;)V", "component1", "()Z", "component2", "()Ljava/util/Set;", "component3", "copy", "(ZLjava/util/Set;Ljava/util/Set;)Lcom/mathsolvenow/web/network/NativeNetworkConfig;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "getEnabled", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/Set;", "getAllowedOrigins", "c", "getAllowedPathPrefixes", "web-network_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class NativeNetworkConfig {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean enabled;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final Set<String> allowedOrigins;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final Set<String> allowedPathPrefixes;

    public NativeNetworkConfig() {
        this(false, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ NativeNetworkConfig copy$default(NativeNetworkConfig nativeNetworkConfig, boolean z, Set set, Set set2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = nativeNetworkConfig.enabled;
        }
        if ((i & 2) != 0) {
            set = nativeNetworkConfig.allowedOrigins;
        }
        if ((i & 4) != 0) {
            set2 = nativeNetworkConfig.allowedPathPrefixes;
        }
        return nativeNetworkConfig.copy(z, set, set2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    @NotNull
    public final Set<String> component2() {
        return this.allowedOrigins;
    }

    @NotNull
    public final Set<String> component3() {
        return this.allowedPathPrefixes;
    }

    @NotNull
    public final NativeNetworkConfig copy(boolean enabled, @NotNull Set<String> allowedOrigins, @NotNull Set<String> allowedPathPrefixes) {
        Intrinsics.checkNotNullParameter(allowedOrigins, "allowedOrigins");
        Intrinsics.checkNotNullParameter(allowedPathPrefixes, "allowedPathPrefixes");
        return new NativeNetworkConfig(enabled, allowedOrigins, allowedPathPrefixes);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NativeNetworkConfig)) {
            return false;
        }
        NativeNetworkConfig nativeNetworkConfig = (NativeNetworkConfig) other;
        return this.enabled == nativeNetworkConfig.enabled && Intrinsics.areEqual(this.allowedOrigins, nativeNetworkConfig.allowedOrigins) && Intrinsics.areEqual(this.allowedPathPrefixes, nativeNetworkConfig.allowedPathPrefixes);
    }

    @NotNull
    public final Set<String> getAllowedOrigins() {
        return this.allowedOrigins;
    }

    @NotNull
    public final Set<String> getAllowedPathPrefixes() {
        return this.allowedPathPrefixes;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.enabled) * 31) + this.allowedOrigins.hashCode()) * 31) + this.allowedPathPrefixes.hashCode();
    }

    @NotNull
    public String toString() {
        return "NativeNetworkConfig(enabled=" + this.enabled + ", allowedOrigins=" + this.allowedOrigins + ", allowedPathPrefixes=" + this.allowedPathPrefixes + ")";
    }

    public NativeNetworkConfig(boolean z, @NotNull Set<String> set, @NotNull Set<String> set2) {
        Intrinsics.checkNotNullParameter(set, "allowedOrigins");
        Intrinsics.checkNotNullParameter(set2, "allowedPathPrefixes");
        this.enabled = z;
        this.allowedOrigins = set;
        this.allowedPathPrefixes = set2;
    }

    public /* synthetic */ NativeNetworkConfig(boolean z, Set set, Set set2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? SetsKt.emptySet() : set, (i & 4) != 0 ? SetsKt.emptySet() : set2);
    }
}
