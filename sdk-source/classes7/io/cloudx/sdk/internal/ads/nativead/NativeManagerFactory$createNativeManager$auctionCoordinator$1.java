package io.cloudx.sdk.internal.ads.nativead;

import io.cloudx.sdk.CloudXAdFormat;
import io.cloudx.sdk.adapter.CloudXNativeAdAdapter;
import io.cloudx.sdk.adapter.CloudXNativeAdAdapterListener;
import io.cloudx.sdk.internal.AdType;
import io.cloudx.sdk.internal.AdTypeKt;
import io.cloudx.sdk.internal.ads.AdLifecycleTracker;
import io.cloudx.sdk.internal.ads.AdapterParams;
import io.cloudx.sdk.internal.tracker.TrackingFieldResolver;
import java.util.Map;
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

/* JADX INFO: compiled from: NativeManagerFactory.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lio/cloudx/sdk/internal/ads/nativead/NativeAdapterDelegate;", "adapterParams", "Lio/cloudx/sdk/internal/ads/AdapterParams;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "io.cloudx.sdk.internal.ads.nativead.NativeManagerFactory$createNativeManager$auctionCoordinator$1", f = "NativeManagerFactory.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class NativeManagerFactory$createNativeManager$auctionCoordinator$1 extends SuspendLambda implements Function2<AdapterParams, Continuation<? super NativeAdapterDelegate>, Object> {
    final /* synthetic */ AdType.Native $adType;
    final /* synthetic */ Function0<Map<String, Object>> $adapterLocalExtrasProvider;
    final /* synthetic */ Function0<String> $customDataProvider;
    final /* synthetic */ Function0<String> $placementProvider;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ NativeManagerFactory this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public NativeManagerFactory$createNativeManager$auctionCoordinator$1(Function0<String> function0, Function0<String> function1, AdType.Native r3, NativeManagerFactory nativeManagerFactory, Function0<? extends Map<String, ? extends Object>> function2, Continuation<? super NativeManagerFactory$createNativeManager$auctionCoordinator$1> continuation) {
        super(2, continuation);
        this.$placementProvider = function0;
        this.$customDataProvider = function1;
        this.$adType = r3;
        this.this$0 = nativeManagerFactory;
        this.$adapterLocalExtrasProvider = function2;
    }

    public static final CloudXNativeAdAdapter d(NativeManagerFactory nativeManagerFactory, AdapterParams adapterParams, Function0 function0, CloudXNativeAdAdapterListener cloudXNativeAdAdapterListener) {
        return nativeManagerFactory.a(adapterParams, (Map) function0.invoke(), cloudXNativeAdAdapterListener);
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final Object invoke(AdapterParams adapterParams, Continuation<? super NativeAdapterDelegate> continuation) {
        return ((NativeManagerFactory$createNativeManager$auctionCoordinator$1) create(adapterParams, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        NativeManagerFactory$createNativeManager$auctionCoordinator$1 nativeManagerFactory$createNativeManager$auctionCoordinator$1 = new NativeManagerFactory$createNativeManager$auctionCoordinator$1(this.$placementProvider, this.$customDataProvider, this.$adType, this.this$0, this.$adapterLocalExtrasProvider, continuation);
        nativeManagerFactory$createNativeManager$auctionCoordinator$1.L$0 = obj;
        return nativeManagerFactory$createNativeManager$auctionCoordinator$1;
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
        if (strInvoke != null) {
            this.this$0.trackingFieldResolver.setSdkParam(adapterParams.getAuctionId(), TrackingFieldResolver.SDK_PARAM_PLACEMENT, strInvoke);
        }
        String strInvoke2 = this.$customDataProvider.invoke();
        if (strInvoke2 != null) {
            this.this$0.trackingFieldResolver.setSdkParam(adapterParams.getAuctionId(), TrackingFieldResolver.SDK_PARAM_CUSTOM_DATA, strInvoke2);
        }
        CloudXAdFormat cloudXAdFormat = AdTypeKt.toCloudXAdFormat(this.$adType);
        String adUnitId = adapterParams.getAdUnitId();
        String networkName = adapterParams.getBid().getAdNetwork().getNetworkName();
        String networkPlacement = adapterParams.getBid().getNetworkPlacement();
        double revenue = adapterParams.getRevenue();
        String strInvoke3 = this.$placementProvider.invoke();
        AdLifecycleTracker adLifecycleTracker = new AdLifecycleTracker(this.this$0.sessionMetricsTracker, this.this$0.metricsTracker, this.this$0.eventTracker, this.this$0.winLossTracker, this.this$0.eventTelemetryTracker, this.this$0.metricsTelemetryTracker, adapterParams.getAuctionId(), adapterParams.getAdUnitId(), adapterParams.getBid(), this.$adType, adapterParams.getAuctionTelemetryPayload());
        final NativeManagerFactory nativeManagerFactory = this.this$0;
        final Function0<Map<String, Object>> function0 = this.$adapterLocalExtrasProvider;
        return new NativeAdapterDelegateImpl(cloudXAdFormat, adUnitId, networkName, networkPlacement, revenue, strInvoke3, adLifecycleTracker, new Function1() { // from class: io.cloudx.sdk.internal.ads.nativead.e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return NativeManagerFactory$createNativeManager$auctionCoordinator$1.d(nativeManagerFactory, adapterParams, function0, (CloudXNativeAdAdapterListener) obj2);
            }
        });
    }
}
