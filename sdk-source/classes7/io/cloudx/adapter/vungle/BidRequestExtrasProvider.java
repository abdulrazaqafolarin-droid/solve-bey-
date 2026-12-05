package io.cloudx.adapter.vungle;

import android.content.Context;
import androidx.annotation.Keep;
import com.vungle.ads.BidTokenCallback;
import com.vungle.ads.VungleAds;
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

/* JADX INFO: compiled from: VungleBidRequestExtrasProvider.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Keep
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"Lio/cloudx/adapter/vungle/BidRequestExtrasProvider;", "Lio/cloudx/sdk/adapter/CloudXAdapterBidRequestExtrasProvider;", "<init>", "()V", "provideExtras", "", "params", "Lio/cloudx/sdk/adapter/CloudXAdapterBidExtrasParams;", "adapter-vungle_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BidRequestExtrasProvider implements CloudXAdapterBidRequestExtrasProvider {

    @NotNull
    public static final BidRequestExtrasProvider INSTANCE = new BidRequestExtrasProvider();

    private BidRequestExtrasProvider() {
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
        Context context = params.getContext();
        CloudXLogger.DefaultImpls.d$default(logger, "Requesting Vungle bid token", null, 2, null);
        VungleAds.INSTANCE.getBiddingToken(context, new BidTokenCallback() { // from class: io.cloudx.adapter.vungle.BidRequestExtrasProvider.provideExtras.1
            @Override // com.vungle.ads.BidTokenCallback
            public void onBidTokenCollected(String bidToken) {
                Intrinsics.checkNotNullParameter(bidToken, "bidToken");
                CloudXLogger.DefaultImpls.d$default(logger, "Bid token collected successfully", null, 2, null);
                params.getListener().onExtrasProvided(MapsKt.mapOf(TuplesKt.to("bid_token", bidToken)));
            }

            @Override // com.vungle.ads.BidTokenCallback
            public void onBidTokenError(String errorMessage) {
                Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                CloudXLogger.DefaultImpls.e$default(logger, "Bid token collection failed: " + errorMessage, null, 2, null);
                params.getListener().onExtrasProvisionFailed(CloudXErrorKt.toCloudXError$default(CloudXErrorCode.INSTANCE.getADAPTER_INTERNAL_ERROR(), "Vungle bid token error: " + errorMessage, null, 2, null));
            }
        });
    }
}
