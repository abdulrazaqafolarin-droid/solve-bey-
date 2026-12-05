package io.cloudx.sdk.internal.ads.fullscreen.interstitial;

import io.cloudx.sdk.adapter.CloudXInterstitialAdapter;
import io.cloudx.sdk.adapter.CloudXInterstitialAdapterListener;
import io.cloudx.sdk.internal.AdType;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: InterstitialManagerFactory.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lio/cloudx/sdk/internal/ads/fullscreen/interstitial/InterstitialAdapterDelegate;", "adapterParams", "Lio/cloudx/sdk/internal/ads/AdapterParams;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "io.cloudx.sdk.internal.ads.fullscreen.interstitial.InterstitialManagerFactory$createInterstitialManager$auctionCoordinator$1", f = "InterstitialManagerFactory.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class InterstitialManagerFactory$createInterstitialManager$auctionCoordinator$1 extends SuspendLambda implements Function2<AdapterParams, Continuation<? super InterstitialAdapterDelegate>, Object> {
    final /* synthetic */ AdType.Interstitial $adType;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ InterstitialManagerFactory this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InterstitialManagerFactory$createInterstitialManager$auctionCoordinator$1(InterstitialManagerFactory interstitialManagerFactory, AdType.Interstitial interstitial, Continuation<? super InterstitialManagerFactory$createInterstitialManager$auctionCoordinator$1> continuation) {
        super(2, continuation);
        this.this$0 = interstitialManagerFactory;
        this.$adType = interstitial;
    }

    public static final Unit e(InterstitialManagerFactory interstitialManagerFactory, AdapterParams adapterParams, String str, String str2) {
        if (str != null) {
            interstitialManagerFactory.trackingFieldResolver.setSdkParam(adapterParams.getAuctionId(), TrackingFieldResolver.SDK_PARAM_PLACEMENT, str);
        }
        if (str2 != null) {
            interstitialManagerFactory.trackingFieldResolver.setSdkParam(adapterParams.getAuctionId(), TrackingFieldResolver.SDK_PARAM_CUSTOM_DATA, str2);
        }
        return Unit.INSTANCE;
    }

    public static final CloudXInterstitialAdapter f(InterstitialManagerFactory interstitialManagerFactory, AdapterParams adapterParams, CloudXInterstitialAdapterListener cloudXInterstitialAdapterListener) {
        return interstitialManagerFactory.a(adapterParams, cloudXInterstitialAdapterListener);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        InterstitialManagerFactory$createInterstitialManager$auctionCoordinator$1 interstitialManagerFactory$createInterstitialManager$auctionCoordinator$1 = new InterstitialManagerFactory$createInterstitialManager$auctionCoordinator$1(this.this$0, this.$adType, continuation);
        interstitialManagerFactory$createInterstitialManager$auctionCoordinator$1.L$0 = obj;
        return interstitialManagerFactory$createInterstitialManager$auctionCoordinator$1;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final Object invoke(AdapterParams adapterParams, Continuation<? super InterstitialAdapterDelegate> continuation) {
        return ((InterstitialManagerFactory$createInterstitialManager$auctionCoordinator$1) create(adapterParams, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        final AdapterParams adapterParams = (AdapterParams) this.L$0;
        final InterstitialManagerFactory interstitialManagerFactory = this.this$0;
        Function2 function2 = new Function2() { // from class: io.cloudx.sdk.internal.ads.fullscreen.interstitial.b
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj2, Object obj3) {
                return InterstitialManagerFactory$createInterstitialManager$auctionCoordinator$1.e(interstitialManagerFactory, adapterParams, (String) obj2, (String) obj3);
            }
        };
        String adUnitId = adapterParams.getAdUnitId();
        String networkName = adapterParams.getBid().getAdNetwork().getNetworkName();
        String networkPlacement = adapterParams.getBid().getNetworkPlacement();
        double revenue = adapterParams.getRevenue();
        AdLifecycleTracker adLifecycleTracker = new AdLifecycleTracker(this.this$0.sessionMetricsTracker, this.this$0.metricsTracker, this.this$0.eventTracker, this.this$0.winLossTracker, this.this$0.eventTelemetryTracker, this.this$0.metricsTelemetryTracker, adapterParams.getAuctionId(), adapterParams.getAdUnitId(), adapterParams.getBid(), this.$adType, adapterParams.getAuctionTelemetryPayload());
        final InterstitialManagerFactory interstitialManagerFactory2 = this.this$0;
        return new InterstitialAdapterDelegateImpl(adUnitId, networkName, networkPlacement, revenue, adLifecycleTracker, function2, new Function1() { // from class: io.cloudx.sdk.internal.ads.fullscreen.interstitial.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return InterstitialManagerFactory$createInterstitialManager$auctionCoordinator$1.f(interstitialManagerFactory2, adapterParams, (CloudXInterstitialAdapterListener) obj2);
            }
        });
    }
}
