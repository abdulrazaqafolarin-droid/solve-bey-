package io.cloudx.adapter.meta;

import android.content.Context;
import androidx.annotation.Keep;
import com.facebook.ads.AdSettings;
import com.facebook.ads.BidderTokenProvider;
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
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MetaBidRequestExtrasProvider.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Keep
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\n\u0010\f\u001a\u0004\u0018\u00010\rH\u0002J\u0012\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lio/cloudx/adapter/meta/BidRequestExtrasProvider;", "Lio/cloudx/sdk/adapter/CloudXAdapterBidRequestExtrasProvider;", "<init>", "()V", "extrasThreadRequirement", "Lio/cloudx/sdk/adapter/CloudXAdapterThreadRequirement;", "getExtrasThreadRequirement", "()Lio/cloudx/sdk/adapter/CloudXAdapterThreadRequirement;", "provideExtras", "", "params", "Lio/cloudx/sdk/adapter/CloudXAdapterBidExtrasParams;", "resolveTestAdTypePrefix", "", "testAdTypeToPrefix", "type", "Lcom/facebook/ads/AdSettings$TestAdType;", "adapter-meta_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BidRequestExtrasProvider implements CloudXAdapterBidRequestExtrasProvider {

    @NotNull
    public static final BidRequestExtrasProvider INSTANCE = new BidRequestExtrasProvider();

    @NotNull
    private static final CloudXAdapterThreadRequirement extrasThreadRequirement = CloudXAdapterThreadRequirement.INSTANCE.getBACKGROUND();

    private BidRequestExtrasProvider() {
    }

    private final String resolveTestAdTypePrefix() {
        try {
            AdSettings.TestAdType testAdType = AdSettings.getTestAdType();
            if (testAdType == null) {
                return null;
            }
            return testAdTypeToPrefix(testAdType);
        } catch (Exception unused) {
            return null;
        }
    }

    private final String testAdTypeToPrefix(AdSettings.TestAdType type) {
        String adTypeString;
        if (type == AdSettings.TestAdType.DEFAULT || (adTypeString = type.getAdTypeString()) == null || StringsKt.isBlank(adTypeString)) {
            return null;
        }
        return adTypeString;
    }

    @Override // io.cloudx.sdk.adapter.CloudXAdapterBidRequestExtrasProvider
    @NotNull
    public CloudXAdapterThreadRequirement getExtrasThreadRequirement() {
        return extrasThreadRequirement;
    }

    @Override // io.cloudx.sdk.adapter.CloudXAdapterBidRequestExtrasProvider
    @Nullable
    public Map<String, Object> provideBidderParams() {
        return CloudXAdapterBidRequestExtrasProvider.DefaultImpls.provideBidderParams(this);
    }

    @Override // io.cloudx.sdk.adapter.CloudXAdapterBidRequestExtrasProvider
    public void provideExtras(@NotNull CloudXAdapterBidExtrasParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        CloudXLogger logger = params.getLogger();
        Context context = params.getContext();
        CloudXLogger.DefaultImpls.d$default(logger, "Requesting Meta bidder token", null, 2, null);
        String bidderToken = BidderTokenProvider.getBidderToken(context);
        if (bidderToken == null) {
            CloudXLogger.DefaultImpls.w$default(logger, "Meta bidder token is null", null, 2, null);
            params.getListener().onExtrasProvisionFailed(CloudXErrorKt.toCloudXError$default(CloudXErrorCode.INSTANCE.getADAPTER_INTERNAL_ERROR(), "Meta bidder token is null", null, 2, null));
            return;
        }
        Map mapMutableMapOf = MapsKt.mutableMapOf(TuplesKt.to("bidder_token", bidderToken));
        String strResolveTestAdTypePrefix = resolveTestAdTypePrefix();
        if (strResolveTestAdTypePrefix != null) {
            mapMutableMapOf.put("test_ad_type_prefix", strResolveTestAdTypePrefix);
            CloudXLogger.DefaultImpls.d$default(logger, "Including test_ad_type_prefix: " + strResolveTestAdTypePrefix, null, 2, null);
        }
        CloudXLogger.DefaultImpls.d$default(logger, "Bidder token collected successfully", null, 2, null);
        params.getListener().onExtrasProvided(MapsKt.toMap(mapMutableMapOf));
    }
}
