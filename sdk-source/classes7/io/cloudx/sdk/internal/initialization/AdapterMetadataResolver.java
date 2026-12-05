package io.cloudx.sdk.internal.initialization;

import io.cloudx.sdk.CloudXLogger;
import io.cloudx.sdk.adapter.CloudXAdapterMetadataProvider;
import io.cloudx.sdk.internal.AdNetwork;
import io.cloudx.sdk.internal.AdNetworkKt;
import io.cloudx.sdk.internal.CXLogger;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: AdapterMetadataResolver.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lio/cloudx/sdk/internal/initialization/AdapterMetadataResolver;", "", "<init>", "()V", "", "Lio/cloudx/sdk/internal/initialization/AdapterMetadata;", "resolve", "()Ljava/util/List;", "Lio/cloudx/sdk/CloudXLogger;", "a", "Lio/cloudx/sdk/CloudXLogger;", "logger", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAdapterMetadataResolver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdapterMetadataResolver.kt\nio/cloudx/sdk/internal/initialization/AdapterMetadataResolver\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,36:1\n1617#2,9:37\n1869#2:46\n1870#2:48\n1626#2:49\n1#3:47\n*S KotlinDebug\n*F\n+ 1 AdapterMetadataResolver.kt\nio/cloudx/sdk/internal/initialization/AdapterMetadataResolver\n*L\n20#1:37,9\n20#1:46\n20#1:48\n20#1:49\n20#1:47\n*E\n"})
public final class AdapterMetadataResolver {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final CloudXLogger logger = CXLogger.INSTANCE.forComponent("AdapterMetadataResolver");

    @NotNull
    public final List<AdapterMetadata> resolve() {
        List<AdNetwork> entries = AdNetwork.INSTANCE.getEntries();
        ArrayList arrayList = new ArrayList();
        for (AdNetwork adNetwork : entries) {
            String adapterPackagePrefix = AdNetworkKt.toAdapterPackagePrefix(adNetwork);
            AdapterMetadata adapterMetadata = null;
            if (adapterPackagePrefix != null) {
                Object objLoad$default = AdapterObjectLoader.load$default(AdapterObjectLoader.INSTANCE, adapterPackagePrefix + "MetadataProvider", this.logger, null, 4, null);
                CloudXAdapterMetadataProvider cloudXAdapterMetadataProvider = objLoad$default instanceof CloudXAdapterMetadataProvider ? (CloudXAdapterMetadataProvider) objLoad$default : null;
                if (cloudXAdapterMetadataProvider != null) {
                    CloudXLogger.DefaultImpls.d$default(this.logger, "Discovered adapter metadata: network=" + adNetwork.getNetworkName() + ", adapterVersion=" + cloudXAdapterMetadataProvider.getAdapterVersion() + ", networkSdkVersion=" + cloudXAdapterMetadataProvider.getNetworkSdkVersion(), null, 2, null);
                    adapterMetadata = new AdapterMetadata(adNetwork, cloudXAdapterMetadataProvider.getAdapterVersion(), cloudXAdapterMetadataProvider.getNetworkSdkVersion());
                }
            }
            if (adapterMetadata != null) {
                arrayList.add(adapterMetadata);
            }
        }
        return arrayList;
    }
}
