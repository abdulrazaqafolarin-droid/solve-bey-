package io.cloudx.sdk.internal.initialization;

import io.cloudx.sdk.internal.AdNetwork;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AdapterMetadata.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0080\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ.\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0010\u0010\fJ\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001c\u001a\u0004\b\u001f\u0010\f¨\u0006 "}, d2 = {"Lio/cloudx/sdk/internal/initialization/AdapterMetadata;", "", "Lio/cloudx/sdk/internal/AdNetwork;", "network", "", "adapterVersion", "networkSdkVersion", "<init>", "(Lio/cloudx/sdk/internal/AdNetwork;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Lio/cloudx/sdk/internal/AdNetwork;", "component2", "()Ljava/lang/String;", "component3", "copy", "(Lio/cloudx/sdk/internal/AdNetwork;Ljava/lang/String;Ljava/lang/String;)Lio/cloudx/sdk/internal/initialization/AdapterMetadata;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lio/cloudx/sdk/internal/AdNetwork;", "getNetwork", "b", "Ljava/lang/String;", "getAdapterVersion", "c", "getNetworkSdkVersion", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class AdapterMetadata {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AdNetwork network;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String adapterVersion;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String networkSdkVersion;

    public AdapterMetadata(@NotNull AdNetwork network, @NotNull String adapterVersion, @NotNull String networkSdkVersion) {
        Intrinsics.checkNotNullParameter(network, "network");
        Intrinsics.checkNotNullParameter(adapterVersion, "adapterVersion");
        Intrinsics.checkNotNullParameter(networkSdkVersion, "networkSdkVersion");
        this.network = network;
        this.adapterVersion = adapterVersion;
        this.networkSdkVersion = networkSdkVersion;
    }

    public static /* synthetic */ AdapterMetadata copy$default(AdapterMetadata adapterMetadata, AdNetwork adNetwork, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            adNetwork = adapterMetadata.network;
        }
        if ((i & 2) != 0) {
            str = adapterMetadata.adapterVersion;
        }
        if ((i & 4) != 0) {
            str2 = adapterMetadata.networkSdkVersion;
        }
        return adapterMetadata.copy(adNetwork, str, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final AdNetwork getNetwork() {
        return this.network;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAdapterVersion() {
        return this.adapterVersion;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getNetworkSdkVersion() {
        return this.networkSdkVersion;
    }

    @NotNull
    public final AdapterMetadata copy(@NotNull AdNetwork network, @NotNull String adapterVersion, @NotNull String networkSdkVersion) {
        Intrinsics.checkNotNullParameter(network, "network");
        Intrinsics.checkNotNullParameter(adapterVersion, "adapterVersion");
        Intrinsics.checkNotNullParameter(networkSdkVersion, "networkSdkVersion");
        return new AdapterMetadata(network, adapterVersion, networkSdkVersion);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdapterMetadata)) {
            return false;
        }
        AdapterMetadata adapterMetadata = (AdapterMetadata) other;
        return Intrinsics.areEqual(this.network, adapterMetadata.network) && Intrinsics.areEqual(this.adapterVersion, adapterMetadata.adapterVersion) && Intrinsics.areEqual(this.networkSdkVersion, adapterMetadata.networkSdkVersion);
    }

    @NotNull
    public final String getAdapterVersion() {
        return this.adapterVersion;
    }

    @NotNull
    public final AdNetwork getNetwork() {
        return this.network;
    }

    @NotNull
    public final String getNetworkSdkVersion() {
        return this.networkSdkVersion;
    }

    public int hashCode() {
        return (((this.network.hashCode() * 31) + this.adapterVersion.hashCode()) * 31) + this.networkSdkVersion.hashCode();
    }

    @NotNull
    public String toString() {
        return "AdapterMetadata(network=" + this.network + ", adapterVersion=" + this.adapterVersion + ", networkSdkVersion=" + this.networkSdkVersion + ')';
    }
}
