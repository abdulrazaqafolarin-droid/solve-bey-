package io.cloudx.sdk.internal.initialization;

import io.cloudx.sdk.CloudXErrorCode;
import io.cloudx.sdk.CloudXErrorKt;
import io.cloudx.sdk.CloudXLogger;
import io.cloudx.sdk.adapter.CloudXAdViewAdapterFactory;
import io.cloudx.sdk.adapter.CloudXAdapterBidRequestExtrasProvider;
import io.cloudx.sdk.adapter.CloudXAdapterInitializer;
import io.cloudx.sdk.adapter.CloudXInterstitialAdapterFactory;
import io.cloudx.sdk.adapter.CloudXNativeAdAdapterFactory;
import io.cloudx.sdk.adapter.CloudXRewardedAdapterFactory;
import io.cloudx.sdk.internal.AdNetwork;
import io.cloudx.sdk.internal.AdNetworkKt;
import io.cloudx.sdk.internal.CXLogger;
import io.cloudx.sdk.internal.renderer.CloudXRendererAdViewFactory;
import io.cloudx.sdk.internal.renderer.CloudXRendererInitializer;
import io.cloudx.sdk.internal.renderer.CloudXRendererInterstitialFactory;
import io.cloudx.sdk.internal.renderer.CloudXRendererRewardedFactory;
import io.cloudx.sdk.internal.telemetry.MetricsTelemetryTracker;
import io.cloudx.sdk.internal.util.CXResult;
import io.cloudx.sdk.internal.util.CXResultKt;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: AdapterFactoryResolver.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lio/cloudx/sdk/internal/initialization/AdapterFactoryResolver;", "", "<init>", "()V", "", "Lio/cloudx/sdk/internal/AdNetwork;", "networks", "Lio/cloudx/sdk/internal/telemetry/MetricsTelemetryTracker;", "tracker", "Lio/cloudx/sdk/internal/util/CXResult;", "Lio/cloudx/sdk/internal/initialization/AdapterFactories;", "resolveAdapterFactories", "(Ljava/util/Set;Lio/cloudx/sdk/internal/telemetry/MetricsTelemetryTracker;)Lio/cloudx/sdk/internal/util/CXResult;", "Lio/cloudx/sdk/CloudXLogger;", "a", "Lio/cloudx/sdk/CloudXLogger;", "logger", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAdapterFactoryResolver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdapterFactoryResolver.kt\nio/cloudx/sdk/internal/initialization/AdapterFactoryResolver\n*L\n1#1,90:1\n85#1,4:91\n85#1,4:95\n85#1,4:99\n85#1,4:103\n85#1,4:107\n85#1,4:111\n*S KotlinDebug\n*F\n+ 1 AdapterFactoryResolver.kt\nio/cloudx/sdk/internal/initialization/AdapterFactoryResolver\n*L\n50#1:91,4\n51#1:95,4\n52#1:99,4\n53#1:103,4\n54#1:107,4\n55#1:111,4\n*E\n"})
public final class AdapterFactoryResolver {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final CloudXLogger logger = CXLogger.INSTANCE.forComponent("AdapterFactoryResolver");

    @NotNull
    public final CXResult<AdapterFactories> resolveAdapterFactories(@NotNull Set<? extends AdNetwork> networks, @NotNull MetricsTelemetryTracker tracker) {
        Intrinsics.checkNotNullParameter(networks, "networks");
        Intrinsics.checkNotNullParameter(tracker, "tracker");
        if (networks.isEmpty()) {
            CloudXLogger.DefaultImpls.e$default(this.logger, "No ad networks configured", null, 2, null);
            return CXResultKt.toFailure(CloudXErrorKt.CloudXError$default(CloudXErrorCode.INSTANCE.getNO_NETWORKS_CONFIGURED(), null, null, 6, null));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
        LinkedHashMap linkedHashMap5 = new LinkedHashMap();
        LinkedHashMap linkedHashMap6 = new LinkedHashMap();
        for (AdNetwork adNetwork : networks) {
            if (Intrinsics.areEqual(adNetwork, AdNetwork.CloudX.INSTANCE)) {
                linkedHashMap.put(adNetwork, CloudXRendererInitializer.INSTANCE);
            } else {
                String adapterPackagePrefix = AdNetworkKt.toAdapterPackagePrefix(adNetwork);
                if (adapterPackagePrefix != null) {
                    AdapterObjectLoader adapterObjectLoader = AdapterObjectLoader.INSTANCE;
                    Object objLoad = adapterObjectLoader.load(adapterPackagePrefix + "Initializer", this.logger, tracker);
                    if (!(objLoad instanceof CloudXAdapterInitializer)) {
                        objLoad = null;
                    }
                    CloudXAdapterInitializer cloudXAdapterInitializer = (CloudXAdapterInitializer) objLoad;
                    if (cloudXAdapterInitializer != null) {
                        linkedHashMap.put(adNetwork, cloudXAdapterInitializer);
                    }
                    Object objLoad2 = adapterObjectLoader.load(adapterPackagePrefix + "BidRequestExtrasProvider", this.logger, tracker);
                    if (!(objLoad2 instanceof CloudXAdapterBidRequestExtrasProvider)) {
                        objLoad2 = null;
                    }
                    CloudXAdapterBidRequestExtrasProvider cloudXAdapterBidRequestExtrasProvider = (CloudXAdapterBidRequestExtrasProvider) objLoad2;
                    if (cloudXAdapterBidRequestExtrasProvider != null) {
                        linkedHashMap2.put(adNetwork, cloudXAdapterBidRequestExtrasProvider);
                    }
                    Object objLoad3 = adapterObjectLoader.load(adapterPackagePrefix + "AdViewFactory", this.logger, tracker);
                    if (!(objLoad3 instanceof CloudXAdViewAdapterFactory)) {
                        objLoad3 = null;
                    }
                    CloudXAdViewAdapterFactory cloudXAdViewAdapterFactory = (CloudXAdViewAdapterFactory) objLoad3;
                    if (cloudXAdViewAdapterFactory != null) {
                        linkedHashMap3.put(adNetwork, cloudXAdViewAdapterFactory);
                    }
                    Object objLoad4 = adapterObjectLoader.load(adapterPackagePrefix + "InterstitialFactory", this.logger, tracker);
                    if (!(objLoad4 instanceof CloudXInterstitialAdapterFactory)) {
                        objLoad4 = null;
                    }
                    CloudXInterstitialAdapterFactory cloudXInterstitialAdapterFactory = (CloudXInterstitialAdapterFactory) objLoad4;
                    if (cloudXInterstitialAdapterFactory != null) {
                        linkedHashMap4.put(adNetwork, cloudXInterstitialAdapterFactory);
                    }
                    Object objLoad5 = adapterObjectLoader.load(adapterPackagePrefix + "RewardedFactory", this.logger, tracker);
                    if (!(objLoad5 instanceof CloudXRewardedAdapterFactory)) {
                        objLoad5 = null;
                    }
                    CloudXRewardedAdapterFactory cloudXRewardedAdapterFactory = (CloudXRewardedAdapterFactory) objLoad5;
                    if (cloudXRewardedAdapterFactory != null) {
                        linkedHashMap5.put(adNetwork, cloudXRewardedAdapterFactory);
                    }
                    Object objLoad6 = adapterObjectLoader.load(adapterPackagePrefix + "NativeFactory", this.logger, tracker);
                    if (!(objLoad6 instanceof CloudXNativeAdAdapterFactory)) {
                        objLoad6 = null;
                    }
                    CloudXNativeAdAdapterFactory cloudXNativeAdAdapterFactory = (CloudXNativeAdAdapterFactory) objLoad6;
                    if (cloudXNativeAdAdapterFactory != null) {
                        linkedHashMap6.put(adNetwork, cloudXNativeAdAdapterFactory);
                    }
                }
            }
        }
        if (!linkedHashMap.isEmpty()) {
            return CXResultKt.toSuccess(new AdapterFactories(linkedHashMap, linkedHashMap2, linkedHashMap3, linkedHashMap4, linkedHashMap5, linkedHashMap6, new CloudXRendererFactorySet(CloudXRendererAdViewFactory.INSTANCE, CloudXRendererInterstitialFactory.INSTANCE, CloudXRendererRewardedFactory.INSTANCE)));
        }
        CloudXLogger.DefaultImpls.e$default(this.logger, "No ad network adapters found", null, 2, null);
        return CXResultKt.toFailure(CloudXErrorKt.CloudXError$default(CloudXErrorCode.INSTANCE.getNO_ADAPTERS_FOUND(), null, null, 6, null));
    }
}
