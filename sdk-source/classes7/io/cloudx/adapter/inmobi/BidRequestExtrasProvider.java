package io.cloudx.adapter.inmobi;

import androidx.annotation.Keep;
import com.inmobi.sdk.InMobiSdk;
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

/* JADX INFO: compiled from: InMobiBidRequestExtrasProvider.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Keep
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\f"}, d2 = {"Lio/cloudx/adapter/inmobi/BidRequestExtrasProvider;", "Lio/cloudx/sdk/adapter/CloudXAdapterBidRequestExtrasProvider;", "<init>", "()V", "extrasThreadRequirement", "Lio/cloudx/sdk/adapter/CloudXAdapterThreadRequirement;", "getExtrasThreadRequirement", "()Lio/cloudx/sdk/adapter/CloudXAdapterThreadRequirement;", "provideExtras", "", "params", "Lio/cloudx/sdk/adapter/CloudXAdapterBidExtrasParams;", "adapter-inmobi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BidRequestExtrasProvider implements CloudXAdapterBidRequestExtrasProvider {

    @NotNull
    public static final BidRequestExtrasProvider INSTANCE = new BidRequestExtrasProvider();

    @NotNull
    private static final CloudXAdapterThreadRequirement extrasThreadRequirement = CloudXAdapterThreadRequirement.INSTANCE.getMAIN();

    private BidRequestExtrasProvider() {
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
        if (!InMobiSdk.isSDKInitialized()) {
            CloudXLogger.DefaultImpls.e$default(logger, "InMobi SDK not initialized, cannot get bid token", null, 2, null);
            params.getListener().onExtrasProvisionFailed(CloudXErrorKt.toCloudXError$default(CloudXErrorCode.INSTANCE.getADAPTER_NOT_INITIALIZED(), "InMobi SDK not initialized", null, 2, null));
            return;
        }
        Map<String, String> inMobiExtras = InMobiUtilsKt.getInMobiExtras(params.getSdkVersion());
        CloudXLogger.DefaultImpls.d$default(logger, "Requesting InMobi token with partner extras: " + inMobiExtras, null, 2, null);
        String token = InMobiSdk.getToken(inMobiExtras, (String) null);
        if (token == null || token.length() == 0) {
            CloudXLogger.DefaultImpls.w$default(logger, "InMobi bid token is null or empty", null, 2, null);
            params.getListener().onExtrasProvisionFailed(CloudXErrorKt.toCloudXError$default(CloudXErrorCode.INSTANCE.getADAPTER_INTERNAL_ERROR(), "InMobi bid token is null or empty", null, 2, null));
        } else {
            CloudXLogger.DefaultImpls.d$default(logger, "Bid token collected successfully", null, 2, null);
            params.getListener().onExtrasProvided(MapsKt.mapOf(TuplesKt.to("bid_token", token)));
        }
    }
}
