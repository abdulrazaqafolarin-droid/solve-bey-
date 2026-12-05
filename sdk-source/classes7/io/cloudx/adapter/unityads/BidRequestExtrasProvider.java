package io.cloudx.adapter.unityads;

import androidx.annotation.Keep;
import com.unity3d.ads.IUnityAdsTokenListener;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.TokenConfiguration;
import com.unity3d.ads.UnityAds;
import io.cloudx.adapter.unityads.BidRequestExtrasProvider;
import io.cloudx.sdk.CloudXAdFormat;
import io.cloudx.sdk.CloudXErrorCode;
import io.cloudx.sdk.CloudXErrorKt;
import io.cloudx.sdk.CloudXLogger;
import io.cloudx.sdk.adapter.CloudXAdapterBidExtrasParams;
import io.cloudx.sdk.adapter.CloudXAdapterBidRequestExtrasProvider;
import io.cloudx.sdk.adapter.CloudXAdapterThreadRequirement;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: UnityAdsBidRequestExtrasProvider.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Keep
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¨\u0006\f"}, d2 = {"Lio/cloudx/adapter/unityads/BidRequestExtrasProvider;", "Lio/cloudx/sdk/adapter/CloudXAdapterBidRequestExtrasProvider;", "<init>", "()V", "mediationInfo", "Lcom/unity3d/ads/MediationInfo;", "sdkVersion", "", "provideExtras", "", "params", "Lio/cloudx/sdk/adapter/CloudXAdapterBidExtrasParams;", "adapter-unityads_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BidRequestExtrasProvider implements CloudXAdapterBidRequestExtrasProvider {

    @NotNull
    public static final BidRequestExtrasProvider INSTANCE = new BidRequestExtrasProvider();

    private BidRequestExtrasProvider() {
    }

    private final MediationInfo mediationInfo(String sdkVersion) {
        return new MediationInfo("cloudx", sdkVersion, "3.2.0");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void provideExtras$lambda$0(CloudXLogger cloudXLogger, CloudXAdapterBidExtrasParams cloudXAdapterBidExtrasParams, String str) {
        if (str != null) {
            CloudXLogger.DefaultImpls.d$default(cloudXLogger, "Bid token collected successfully", null, 2, null);
            cloudXAdapterBidExtrasParams.getListener().onExtrasProvided(MapsKt.mapOf(TuplesKt.to("bid_token", str)));
        } else {
            CloudXLogger.DefaultImpls.e$default(cloudXLogger, "Bid token is null", null, 2, null);
            cloudXAdapterBidExtrasParams.getListener().onExtrasProvisionFailed(CloudXErrorKt.toCloudXError$default(CloudXErrorCode.INSTANCE.getADAPTER_INTERNAL_ERROR(), "Unity bid token is null", null, 2, null));
        }
    }

    @Override // io.cloudx.sdk.adapter.CloudXAdapterBidRequestExtrasProvider
    @NotNull
    public CloudXAdapterThreadRequirement getExtrasThreadRequirement() {
        return CloudXAdapterBidRequestExtrasProvider.DefaultImpls.getExtrasThreadRequirement(this);
    }

    @Override // io.cloudx.sdk.adapter.CloudXAdapterBidRequestExtrasProvider
    @Nullable
    public Map<String, Object> provideBidderParams() {
        return CloudXAdapterBidRequestExtrasProvider.DefaultImpls.provideBidderParams(this);
    }

    @Override // io.cloudx.sdk.adapter.CloudXAdapterBidRequestExtrasProvider
    public void provideExtras(@NotNull final CloudXAdapterBidExtrasParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        final CloudXLogger logger = params.getLogger();
        CloudXAdFormat adFormat = params.getAdFormat();
        if (!UnityAds.isInitialized()) {
            CloudXLogger.DefaultImpls.w$default(logger, "Unity Ads not initialized, cannot provide bid token", null, 2, null);
            params.getListener().onExtrasProvisionFailed(CloudXErrorKt.toCloudXError$default(CloudXErrorCode.INSTANCE.getADAPTER_NOT_INITIALIZED(), "Unity Ads not initialized", null, 2, null));
            return;
        }
        TokenConfiguration tokenConfigurationBuild = new TokenConfiguration.Builder(UnityAdsBidRequestExtrasProviderKt.a(adFormat)).withMediationInfo(mediationInfo(params.getSdkVersion())).build();
        CloudXLogger.DefaultImpls.d$default(logger, "Requesting Unity Ads bid token for format: " + adFormat.getName(), null, 2, null);
        UnityAds.getToken(tokenConfigurationBuild, new IUnityAdsTokenListener() { // from class: x1.a
            @Override // com.unity3d.ads.IUnityAdsTokenListener
            public final void onUnityAdsTokenReady(String str) {
                BidRequestExtrasProvider.provideExtras$lambda$0(logger, params, str);
            }
        });
    }
}
