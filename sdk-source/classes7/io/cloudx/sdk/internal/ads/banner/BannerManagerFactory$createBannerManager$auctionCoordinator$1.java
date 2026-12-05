package io.cloudx.sdk.internal.ads.banner;

import android.content.Context;
import io.cloudx.sdk.CloudXAdFormat;
import io.cloudx.sdk.adapter.CloudXAdViewAdapter;
import io.cloudx.sdk.adapter.CloudXAdViewAdapterListener;
import io.cloudx.sdk.adapter.CloudXAdViewSize;
import io.cloudx.sdk.internal.AdType;
import io.cloudx.sdk.internal.AdTypeKt;
import io.cloudx.sdk.internal.ads.AdLifecycleTracker;
import io.cloudx.sdk.internal.ads.AdapterParams;
import io.cloudx.sdk.internal.tracker.TrackingFieldResolver;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: BannerManagerFactory.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lio/cloudx/sdk/internal/ads/banner/BannerAdapterDelegate;", "adapterParams", "Lio/cloudx/sdk/internal/ads/AdapterParams;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "io.cloudx.sdk.internal.ads.banner.BannerManagerFactory$createBannerManager$auctionCoordinator$1", f = "BannerManagerFactory.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class BannerManagerFactory$createBannerManager$auctionCoordinator$1 extends SuspendLambda implements Function2<AdapterParams, Continuation<? super BannerAdapterDelegate>, Object> {
    final /* synthetic */ AdType $adType;
    final /* synthetic */ CXAdViewContainer $adViewContainer;
    final /* synthetic */ CloudXAdViewSize $adViewSize;
    final /* synthetic */ Context $context;
    final /* synthetic */ Function0<String> $customDataProvider;
    final /* synthetic */ Function0<String> $placementProvider;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ BannerManagerFactory this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BannerManagerFactory$createBannerManager$auctionCoordinator$1(Function0<String> function0, Function0<String> function1, AdType adType, BannerManagerFactory bannerManagerFactory, CXAdViewContainer cXAdViewContainer, Context context, CloudXAdViewSize cloudXAdViewSize, Continuation<? super BannerManagerFactory$createBannerManager$auctionCoordinator$1> continuation) {
        super(2, continuation);
        this.$placementProvider = function0;
        this.$customDataProvider = function1;
        this.$adType = adType;
        this.this$0 = bannerManagerFactory;
        this.$adViewContainer = cXAdViewContainer;
        this.$context = context;
        this.$adViewSize = cloudXAdViewSize;
    }

    public static final CloudXAdViewAdapter d(BannerManagerFactory bannerManagerFactory, Context context, AdapterParams adapterParams, CloudXAdViewSize cloudXAdViewSize, CloudXAdViewAdapterListener cloudXAdViewAdapterListener) {
        return bannerManagerFactory.a(context, adapterParams, cloudXAdViewSize, cloudXAdViewAdapterListener);
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final Object invoke(AdapterParams adapterParams, Continuation<? super BannerAdapterDelegate> continuation) {
        return ((BannerManagerFactory$createBannerManager$auctionCoordinator$1) create(adapterParams, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        BannerManagerFactory$createBannerManager$auctionCoordinator$1 bannerManagerFactory$createBannerManager$auctionCoordinator$1 = new BannerManagerFactory$createBannerManager$auctionCoordinator$1(this.$placementProvider, this.$customDataProvider, this.$adType, this.this$0, this.$adViewContainer, this.$context, this.$adViewSize, continuation);
        bannerManagerFactory$createBannerManager$auctionCoordinator$1.L$0 = obj;
        return bannerManagerFactory$createBannerManager$auctionCoordinator$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        final AdapterParams adapterParams = (AdapterParams) this.L$0;
        String strInvoke = this.$placementProvider.invoke();
        String strInvoke2 = this.$customDataProvider.invoke();
        if (strInvoke != null) {
            this.this$0.trackingFieldResolver.setSdkParam(adapterParams.getAuctionId(), TrackingFieldResolver.SDK_PARAM_PLACEMENT, strInvoke);
        }
        if (strInvoke2 != null) {
            this.this$0.trackingFieldResolver.setSdkParam(adapterParams.getAuctionId(), TrackingFieldResolver.SDK_PARAM_CUSTOM_DATA, strInvoke2);
        }
        CloudXAdFormat cloudXAdFormat = AdTypeKt.toCloudXAdFormat(this.$adType);
        String adUnitId = adapterParams.getAdUnitId();
        String networkName = adapterParams.getBid().getAdNetwork().getNetworkName();
        String networkPlacement = adapterParams.getBid().getNetworkPlacement();
        double revenue = adapterParams.getRevenue();
        AdLifecycleTracker adLifecycleTracker = new AdLifecycleTracker(this.this$0.sessionMetricsTracker, this.this$0.metricsTracker, this.this$0.eventTracker, this.this$0.winLossTracker, this.this$0.eventTelemetryTracker, this.this$0.metricsTelemetryTracker, adapterParams.getAuctionId(), adapterParams.getAdUnitId(), adapterParams.getBid(), this.$adType, adapterParams.getAuctionTelemetryPayload());
        CXAdViewContainer cXAdViewContainer = this.$adViewContainer;
        final BannerManagerFactory bannerManagerFactory = this.this$0;
        final Context context = this.$context;
        final CloudXAdViewSize cloudXAdViewSize = this.$adViewSize;
        return new BannerAdapterDelegateImpl(cloudXAdFormat, adUnitId, networkName, networkPlacement, revenue, strInvoke, strInvoke2, adLifecycleTracker, cXAdViewContainer, new Function1() { // from class: io.cloudx.sdk.internal.ads.banner.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return BannerManagerFactory$createBannerManager$auctionCoordinator$1.d(bannerManagerFactory, context, adapterParams, cloudXAdViewSize, (CloudXAdViewAdapterListener) obj2);
            }
        });
    }
}
