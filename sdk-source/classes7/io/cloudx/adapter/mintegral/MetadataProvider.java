package io.cloudx.adapter.mintegral;

import androidx.annotation.Keep;
import io.cloudx.sdk.adapter.CloudXAdapterMetadataProvider;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: MintegralMetadataProvider.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Keep
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lio/cloudx/adapter/mintegral/MetadataProvider;", "Lio/cloudx/sdk/adapter/CloudXAdapterMetadataProvider;", "<init>", "()V", "adapterVersion", "", "getAdapterVersion", "()Ljava/lang/String;", "networkSdkVersion", "getNetworkSdkVersion", "adapter-mintegral_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MetadataProvider implements CloudXAdapterMetadataProvider {

    @NotNull
    public static final MetadataProvider INSTANCE = new MetadataProvider();

    @NotNull
    private static final String adapterVersion = "3.2.0";

    @NotNull
    private static final String networkSdkVersion = "17.0.91";

    private MetadataProvider() {
    }

    @Override // io.cloudx.sdk.adapter.CloudXAdapterMetadataProvider
    @NotNull
    public String getAdapterVersion() {
        return adapterVersion;
    }

    @Override // io.cloudx.sdk.adapter.CloudXAdapterMetadataProvider
    @NotNull
    public String getNetworkSdkVersion() {
        return networkSdkVersion;
    }
}
