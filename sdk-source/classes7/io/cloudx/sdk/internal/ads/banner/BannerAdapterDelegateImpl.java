package io.cloudx.sdk.internal.ads.banner;

import android.os.Bundle;
import android.view.View;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.ads.metadata.MediationMetaData;
import io.cloudx.sdk.CloudXAdFormat;
import io.cloudx.sdk.CloudXError;
import io.cloudx.sdk.CloudXNativeAd;
import io.cloudx.sdk.adapter.CloudXAdViewAdapter;
import io.cloudx.sdk.adapter.CloudXAdViewAdapterListener;
import io.cloudx.sdk.internal.adapter.AdapterParamsFactory;
import io.cloudx.sdk.internal.ads.AdLifecycleTracker;
import io.cloudx.sdk.internal.util.ThreadUtils;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: BannerAdapterDelegate.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001Bx\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012!\u0010\u0016\u001a\u001d\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u00150\u0010¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019H\u0096@¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001f\u0010 R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001f\u0010%\u001a\u0004\b&\u0010'R\u001a\u0010\u0006\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b(\u0010%\u001a\u0004\b)\u0010'R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b*\u0010%\u001a\u0004\b+\u0010'R\u001a\u0010\t\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b0\u0010%\u001a\u0004\b1\u0010'R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010%R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u0010:\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u001a\u0010?\u001a\b\u0012\u0004\u0012\u00020<0;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u001c\u0010D\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010A0@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR \u0010J\u001a\b\u0012\u0004\u0012\u00020<0E8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bH\u0010IR\"\u0010P\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010A0K8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bN\u0010OR\u0018\u0010T\u001a\u0004\u0018\u00010Q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\u0014\u0010W\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010V¨\u0006X"}, d2 = {"Lio/cloudx/sdk/internal/ads/banner/BannerAdapterDelegateImpl;", "Lio/cloudx/sdk/internal/ads/banner/BannerAdapterDelegate;", "Lio/cloudx/sdk/CloudXAdFormat;", "adFormat", "", HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID, "networkName", "networkPlacement", "", "revenue", "placement", "customData", "Lio/cloudx/sdk/internal/ads/AdLifecycleTracker;", "adLifecycleTracker", "Lio/cloudx/sdk/internal/ads/banner/CXAdViewContainer;", "adViewContainer", "Lkotlin/Function1;", "Lio/cloudx/sdk/adapter/CloudXAdViewAdapterListener;", "Lkotlin/ParameterName;", MediationMetaData.KEY_NAME, "listener", "Lio/cloudx/sdk/adapter/CloudXAdViewAdapter;", "createBannerAdapter", "<init>", "(Lio/cloudx/sdk/CloudXAdFormat;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DLjava/lang/String;Ljava/lang/String;Lio/cloudx/sdk/internal/ads/AdLifecycleTracker;Lio/cloudx/sdk/internal/ads/banner/CXAdViewContainer;Lkotlin/jvm/functions/Function1;)V", "", "load", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "destroy", "()V", "b", "()Lio/cloudx/sdk/adapter/CloudXAdViewAdapterListener;", "a", "Lio/cloudx/sdk/CloudXAdFormat;", "getAdFormat", "()Lio/cloudx/sdk/CloudXAdFormat;", "Ljava/lang/String;", "getAdUnitId", "()Ljava/lang/String;", "c", "getNetworkName", "d", "getNetworkPlacement", "e", "D", "getRevenue", "()D", "f", "getPlacement", "g", "h", "Lio/cloudx/sdk/internal/ads/AdLifecycleTracker;", "i", "Lio/cloudx/sdk/internal/ads/banner/CXAdViewContainer;", "Lkotlinx/coroutines/CoroutineScope;", "j", "Lkotlinx/coroutines/CoroutineScope;", "scope", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lio/cloudx/sdk/internal/ads/banner/BannerAdapterDelegateEvent;", "k", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "_event", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lio/cloudx/sdk/CloudXError;", "l", "Lkotlinx/coroutines/flow/MutableStateFlow;", "_lastErrorEvent", "Lkotlinx/coroutines/flow/SharedFlow;", "m", "Lkotlinx/coroutines/flow/SharedFlow;", "getEvent", "()Lkotlinx/coroutines/flow/SharedFlow;", "event", "Lkotlinx/coroutines/flow/StateFlow;", "n", "Lkotlinx/coroutines/flow/StateFlow;", "getLastErrorEvent", "()Lkotlinx/coroutines/flow/StateFlow;", "lastErrorEvent", "Landroid/view/View;", "o", "Landroid/view/View;", "loadedView", "p", "Lio/cloudx/sdk/adapter/CloudXAdViewAdapter;", "bannerAdapter", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BannerAdapterDelegateImpl implements BannerAdapterDelegate {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final CloudXAdFormat adFormat;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String adUnitId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final String networkName;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    public final String networkPlacement;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final double revenue;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @Nullable
    public final String placement;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @Nullable
    public final String customData;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final AdLifecycleTracker adLifecycleTracker;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final CXAdViewContainer adViewContainer;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final CoroutineScope scope;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final MutableSharedFlow<BannerAdapterDelegateEvent> _event;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final MutableStateFlow<CloudXError> _lastErrorEvent;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final SharedFlow<BannerAdapterDelegateEvent> event;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final StateFlow<CloudXError> lastErrorEvent;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @Nullable
    public volatile View loadedView;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final CloudXAdViewAdapter bannerAdapter;

    /* JADX INFO: renamed from: io.cloudx.sdk.internal.ads.banner.BannerAdapterDelegateImpl$load$1, reason: invalid class name */
    /* JADX INFO: compiled from: BannerAdapterDelegate.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.cloudx.sdk.internal.ads.banner.BannerAdapterDelegateImpl", f = "BannerAdapterDelegate.kt", i = {}, l = {82}, m = "load", n = {}, s = {})
    public static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return BannerAdapterDelegateImpl.this.load(this);
        }
    }

    public BannerAdapterDelegateImpl(@NotNull CloudXAdFormat adFormat, @NotNull String adUnitId, @NotNull String networkName, @Nullable String str, double d, @Nullable String str2, @Nullable String str3, @NotNull AdLifecycleTracker adLifecycleTracker, @NotNull CXAdViewContainer adViewContainer, @NotNull Function1<? super CloudXAdViewAdapterListener, ? extends CloudXAdViewAdapter> createBannerAdapter) {
        Intrinsics.checkNotNullParameter(adFormat, "adFormat");
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        Intrinsics.checkNotNullParameter(networkName, "networkName");
        Intrinsics.checkNotNullParameter(adLifecycleTracker, "adLifecycleTracker");
        Intrinsics.checkNotNullParameter(adViewContainer, "adViewContainer");
        Intrinsics.checkNotNullParameter(createBannerAdapter, "createBannerAdapter");
        this.adFormat = adFormat;
        this.adUnitId = adUnitId;
        this.networkName = networkName;
        this.networkPlacement = str;
        this.revenue = d;
        this.placement = str2;
        this.customData = str3;
        this.adLifecycleTracker = adLifecycleTracker;
        this.adViewContainer = adViewContainer;
        this.scope = ThreadUtils.INSTANCE.createMainScope("BannerAdapterDelegate");
        MutableSharedFlow<BannerAdapterDelegateEvent> mutableSharedFlowMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 0, (BufferOverflow) null, 7, (Object) null);
        this._event = mutableSharedFlowMutableSharedFlow$default;
        MutableStateFlow<CloudXError> MutableStateFlow = StateFlowKt.MutableStateFlow((Object) null);
        this._lastErrorEvent = MutableStateFlow;
        this.event = mutableSharedFlowMutableSharedFlow$default;
        this.lastErrorEvent = MutableStateFlow;
        this.bannerAdapter = createBannerAdapter.invoke(b());
    }

    public static final Unit c(BannerAdapterDelegateImpl bannerAdapterDelegateImpl, View view) {
        bannerAdapterDelegateImpl.adViewContainer.onRemove(view);
        return Unit.INSTANCE;
    }

    public final CloudXAdViewAdapterListener b() {
        return new CloudXAdViewAdapterListener() { // from class: io.cloudx.sdk.internal.ads.banner.BannerAdapterDelegateImpl$createAdapterListener$1
            @Override // io.cloudx.sdk.adapter.CloudXAdViewAdapterListener
            public void onAdClicked(Bundle extraInfo) {
                this.a.adLifecycleTracker.trackClick(this.a.getPlacement(), this.a.customData);
                BuildersKt.launch$default(this.a.scope, (CoroutineContext) null, (CoroutineStart) null, new BannerAdapterDelegateImpl$createAdapterListener$1$onAdClicked$1(this.a, null), 3, (Object) null);
            }

            @Override // io.cloudx.sdk.adapter.CloudXAdViewAdapterListener
            public void onAdCollapsed(Bundle extraInfo) {
                BuildersKt.launch$default(this.a.scope, (CoroutineContext) null, (CoroutineStart) null, new BannerAdapterDelegateImpl$createAdapterListener$1$onAdCollapsed$1(this.a, null), 3, (Object) null);
            }

            @Override // io.cloudx.sdk.adapter.CloudXAdViewAdapterListener
            public void onAdDisplayed(Bundle extraInfo) {
                BuildersKt.launch$default(this.a.scope, (CoroutineContext) null, (CoroutineStart) null, new BannerAdapterDelegateImpl$createAdapterListener$1$onAdDisplayed$1(this.a, null), 3, (Object) null);
            }

            @Override // io.cloudx.sdk.adapter.CloudXAdapterErrorListener
            public void onAdError(CloudXError error, Bundle extraInfo) {
                Intrinsics.checkNotNullParameter(error, "error");
                this.a.adLifecycleTracker.trackError(error);
                BuildersKt.launch$default(this.a.scope, (CoroutineContext) null, (CoroutineStart) null, new BannerAdapterDelegateImpl$createAdapterListener$1$onAdError$1(this.a, error, null), 3, (Object) null);
            }

            @Override // io.cloudx.sdk.adapter.CloudXAdViewAdapterListener
            public void onAdExpanded(Bundle extraInfo) {
                BuildersKt.launch$default(this.a.scope, (CoroutineContext) null, (CoroutineStart) null, new BannerAdapterDelegateImpl$createAdapterListener$1$onAdExpanded$1(this.a, null), 3, (Object) null);
            }

            @Override // io.cloudx.sdk.adapter.CloudXAdViewAdapterListener
            public void onAdHidden(Bundle extraInfo) {
                BuildersKt.launch$default(this.a.scope, (CoroutineContext) null, (CoroutineStart) null, new BannerAdapterDelegateImpl$createAdapterListener$1$onAdHidden$1(this.a, null), 3, (Object) null);
            }

            @Override // io.cloudx.sdk.adapter.CloudXAdViewAdapterListener
            public void onAdImpression(Bundle extraInfo) {
                this.a.adLifecycleTracker.trackImpression(this.a.getPlacement(), this.a.customData);
                BuildersKt.launch$default(this.a.scope, (CoroutineContext) null, (CoroutineStart) null, new BannerAdapterDelegateImpl$createAdapterListener$1$onAdImpression$1(this.a, null), 3, (Object) null);
            }

            @Override // io.cloudx.sdk.adapter.CloudXAdViewAdapterListener
            public void onAdLoaded(View view, Bundle extraInfo) {
                Intrinsics.checkNotNullParameter(view, "view");
                BuildersKt.launch$default(this.a.scope, (CoroutineContext) null, (CoroutineStart) null, new BannerAdapterDelegateImpl$createAdapterListener$1$onAdLoaded$1(this.a, view, null), 3, (Object) null);
            }
        };
    }

    @Override // io.cloudx.sdk.CloudXDestroyable
    public void destroy() {
        CoroutineScopeKt.cancel$default(this.scope, (CancellationException) null, 1, (Object) null);
        this.bannerAdapter.destroy();
        final View view = this.loadedView;
        this.loadedView = null;
        if (view != null) {
            ThreadUtils.INSTANCE.runOnMain(new Function0() { // from class: io.cloudx.sdk.internal.ads.banner.a
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return BannerAdapterDelegateImpl.c(this.a, view);
                }
            });
        }
    }

    @Override // io.cloudx.sdk.CloudXAd
    @NotNull
    public CloudXAdFormat getAdFormat() {
        return this.adFormat;
    }

    @Override // io.cloudx.sdk.CloudXAd
    @NotNull
    public String getAdUnitId() {
        return this.adUnitId;
    }

    @Override // io.cloudx.sdk.internal.ads.banner.BannerAdapterDelegate
    @NotNull
    public SharedFlow<BannerAdapterDelegateEvent> getEvent() {
        return this.event;
    }

    @Override // io.cloudx.sdk.internal.ads.LastErrorEvent
    @NotNull
    public StateFlow<CloudXError> getLastErrorEvent() {
        return this.lastErrorEvent;
    }

    @Override // io.cloudx.sdk.CloudXAd
    @Nullable
    public CloudXNativeAd getNativeAd() {
        return BannerAdapterDelegate.DefaultImpls.getNativeAd(this);
    }

    @Override // io.cloudx.sdk.CloudXAd
    @NotNull
    public String getNetworkName() {
        return this.networkName;
    }

    @Override // io.cloudx.sdk.CloudXAd
    @Nullable
    public String getNetworkPlacement() {
        return this.networkPlacement;
    }

    @Override // io.cloudx.sdk.CloudXAd
    @Nullable
    public String getPlacement() {
        return this.placement;
    }

    @Override // io.cloudx.sdk.CloudXAd
    public double getRevenue() {
        return this.revenue;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // io.cloudx.sdk.internal.ads.CXAdapterDelegate
    @Nullable
    public Object load(@NotNull Continuation<? super Boolean> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                anonymousClass1.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objAwait = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objAwait);
            Deferred deferredAsync$default = BuildersKt.async$default(this.scope, (CoroutineContext) null, (CoroutineStart) null, new BannerAdapterDelegateImpl$load$evtJob$1(this, null), 3, (Object) null);
            this.bannerAdapter.load(AdapterParamsFactory.INSTANCE.createLoadParams());
            anonymousClass1.label = 1;
            objAwait = deferredAsync$default.await(anonymousClass1);
            if (objAwait == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objAwait);
        }
        return Boxing.boxBoolean(objAwait instanceof BannerAdapterDelegateEvent.Load);
    }
}
