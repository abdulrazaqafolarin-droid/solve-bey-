package io.cloudx.sdk.internal.ads.fullscreen.rewarded;

import android.app.Activity;
import android.os.Bundle;
import com.tiktok.appevents.contents.TTContentsEventConstants;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.ads.metadata.MediationMetaData;
import io.cloudx.sdk.CloudXAdFormat;
import io.cloudx.sdk.CloudXError;
import io.cloudx.sdk.CloudXNativeAd;
import io.cloudx.sdk.CloudXReward;
import io.cloudx.sdk.adapter.CloudXRewardedAdapter;
import io.cloudx.sdk.adapter.CloudXRewardedAdapterListener;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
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

/* JADX INFO: compiled from: RewardedAdapterDelegate.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001Br\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u001c\u0010\f\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u000b0\n\u0012!\u0010\u0013\u001a\u001d\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00120\r¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016H\u0096@¢\u0006\u0004\b\u0017\u0010\u0018J+\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001b\u001a\u0004\u0018\u00010\u00022\b\u0010\u001c\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u000bH\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u000eH\u0002¢\u0006\u0004\b#\u0010$R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b#\u0010%\u001a\u0004\b&\u0010'R\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b(\u0010%\u001a\u0004\b)\u0010'R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b*\u0010%\u001a\u0004\b+\u0010'R\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R*\u0010\f\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u000b0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u001a\u00109\u001a\u0002048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R(\u0010\u001b\u001a\u0004\u0018\u00010\u00022\b\u0010:\u001a\u0004\u0018\u00010\u00028\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\b;\u0010%\u001a\u0004\b<\u0010'R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010%R\u0014\u0010A\u001a\u00020>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u001a\u0010F\u001a\b\u0012\u0004\u0012\u00020C0B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u001c\u0010K\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010H0G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010JR \u0010Q\u001a\b\u0012\u0004\u0012\u00020C0L8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\bO\u0010PR\"\u0010W\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010H0R8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bS\u0010T\u001a\u0004\bU\u0010VR\u0014\u0010Z\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010Y¨\u0006["}, d2 = {"Lio/cloudx/sdk/internal/ads/fullscreen/rewarded/RewardedAdapterDelegateImpl;", "Lio/cloudx/sdk/internal/ads/fullscreen/rewarded/RewardedAdapterDelegate;", "", HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID, "networkName", "networkPlacement", "", "revenue", "Lio/cloudx/sdk/internal/ads/AdLifecycleTracker;", "adLifecycleTracker", "Lkotlin/Function2;", "", "trackPlacementAndCustomData", "Lkotlin/Function1;", "Lio/cloudx/sdk/adapter/CloudXRewardedAdapterListener;", "Lkotlin/ParameterName;", MediationMetaData.KEY_NAME, "listener", "Lio/cloudx/sdk/adapter/CloudXRewardedAdapter;", "createRewardedAdapter", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DLio/cloudx/sdk/internal/ads/AdLifecycleTracker;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)V", "", "load", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/app/Activity;", "activity", "placement", "customData", "show", "(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;)V", "isAdReady", "()Z", "destroy", "()V", "a", "()Lio/cloudx/sdk/adapter/CloudXRewardedAdapterListener;", "Ljava/lang/String;", "getAdUnitId", "()Ljava/lang/String;", "b", "getNetworkName", "c", "getNetworkPlacement", "d", "D", "getRevenue", "()D", "e", "Lio/cloudx/sdk/internal/ads/AdLifecycleTracker;", "f", "Lkotlin/jvm/functions/Function2;", "Lio/cloudx/sdk/CloudXAdFormat;", "g", "Lio/cloudx/sdk/CloudXAdFormat;", "getAdFormat", "()Lio/cloudx/sdk/CloudXAdFormat;", "adFormat", TTContentsEventConstants.Params.EVENT_PROPERTY_VALUE, "h", "getPlacement", "i", "Lkotlinx/coroutines/CoroutineScope;", "j", "Lkotlinx/coroutines/CoroutineScope;", "scope", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lio/cloudx/sdk/internal/ads/fullscreen/rewarded/RewardedAdapterDelegateEvent;", "k", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "_event", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lio/cloudx/sdk/CloudXError;", "l", "Lkotlinx/coroutines/flow/MutableStateFlow;", "_lastErrorEvent", "Lkotlinx/coroutines/flow/SharedFlow;", "m", "Lkotlinx/coroutines/flow/SharedFlow;", "getEvent", "()Lkotlinx/coroutines/flow/SharedFlow;", "event", "Lkotlinx/coroutines/flow/StateFlow;", "n", "Lkotlinx/coroutines/flow/StateFlow;", "getLastErrorEvent", "()Lkotlinx/coroutines/flow/StateFlow;", "lastErrorEvent", "o", "Lio/cloudx/sdk/adapter/CloudXRewardedAdapter;", "rewardedAdapter", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RewardedAdapterDelegateImpl implements RewardedAdapterDelegate {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String adUnitId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String networkName;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    public final String networkPlacement;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final double revenue;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final AdLifecycleTracker adLifecycleTracker;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Function2<String, String, Unit> trackPlacementAndCustomData;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final CloudXAdFormat adFormat;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @Nullable
    public String placement;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @Nullable
    public String customData;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final CoroutineScope scope;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final MutableSharedFlow<RewardedAdapterDelegateEvent> _event;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final MutableStateFlow<CloudXError> _lastErrorEvent;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final SharedFlow<RewardedAdapterDelegateEvent> event;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final StateFlow<CloudXError> lastErrorEvent;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final CloudXRewardedAdapter rewardedAdapter;

    /* JADX INFO: renamed from: io.cloudx.sdk.internal.ads.fullscreen.rewarded.RewardedAdapterDelegateImpl$load$1, reason: invalid class name */
    /* JADX INFO: compiled from: RewardedAdapterDelegate.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.cloudx.sdk.internal.ads.fullscreen.rewarded.RewardedAdapterDelegateImpl", f = "RewardedAdapterDelegate.kt", i = {}, l = {79}, m = "load", n = {}, s = {})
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
            return RewardedAdapterDelegateImpl.this.load(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RewardedAdapterDelegateImpl(@NotNull String adUnitId, @NotNull String networkName, @Nullable String str, double d, @NotNull AdLifecycleTracker adLifecycleTracker, @NotNull Function2<? super String, ? super String, Unit> trackPlacementAndCustomData, @NotNull Function1<? super CloudXRewardedAdapterListener, ? extends CloudXRewardedAdapter> createRewardedAdapter) {
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        Intrinsics.checkNotNullParameter(networkName, "networkName");
        Intrinsics.checkNotNullParameter(adLifecycleTracker, "adLifecycleTracker");
        Intrinsics.checkNotNullParameter(trackPlacementAndCustomData, "trackPlacementAndCustomData");
        Intrinsics.checkNotNullParameter(createRewardedAdapter, "createRewardedAdapter");
        this.adUnitId = adUnitId;
        this.networkName = networkName;
        this.networkPlacement = str;
        this.revenue = d;
        this.adLifecycleTracker = adLifecycleTracker;
        this.trackPlacementAndCustomData = trackPlacementAndCustomData;
        this.adFormat = CloudXAdFormat.INSTANCE.getREWARDED();
        this.scope = ThreadUtils.INSTANCE.createMainScope("RewardedAdapterDelegate");
        MutableSharedFlow<RewardedAdapterDelegateEvent> mutableSharedFlowMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 0, (BufferOverflow) null, 7, (Object) null);
        this._event = mutableSharedFlowMutableSharedFlow$default;
        MutableStateFlow<CloudXError> MutableStateFlow = StateFlowKt.MutableStateFlow((Object) null);
        this._lastErrorEvent = MutableStateFlow;
        this.event = mutableSharedFlowMutableSharedFlow$default;
        this.lastErrorEvent = MutableStateFlow;
        this.rewardedAdapter = createRewardedAdapter.invoke(a());
    }

    public final CloudXRewardedAdapterListener a() {
        return new CloudXRewardedAdapterListener() { // from class: io.cloudx.sdk.internal.ads.fullscreen.rewarded.RewardedAdapterDelegateImpl$createAdapterListener$1
            @Override // io.cloudx.sdk.adapter.CloudXRewardedAdapterListener
            public void onAdClicked(Bundle extraInfo) {
                this.a.adLifecycleTracker.trackClick(this.a.getPlacement(), this.a.customData);
                BuildersKt.launch$default(this.a.scope, (CoroutineContext) null, (CoroutineStart) null, new RewardedAdapterDelegateImpl$createAdapterListener$1$onAdClicked$1(this.a, null), 3, (Object) null);
            }

            @Override // io.cloudx.sdk.adapter.CloudXRewardedAdapterListener
            public void onAdDisplayed(Bundle extraInfo) {
                BuildersKt.launch$default(this.a.scope, (CoroutineContext) null, (CoroutineStart) null, new RewardedAdapterDelegateImpl$createAdapterListener$1$onAdDisplayed$1(this.a, null), 3, (Object) null);
            }

            @Override // io.cloudx.sdk.adapter.CloudXAdapterErrorListener
            public void onAdError(CloudXError error, Bundle extraInfo) {
                Intrinsics.checkNotNullParameter(error, "error");
                this.a.adLifecycleTracker.trackError(error);
                BuildersKt.launch$default(this.a.scope, (CoroutineContext) null, (CoroutineStart) null, new RewardedAdapterDelegateImpl$createAdapterListener$1$onAdError$1(this.a, error, null), 3, (Object) null);
            }

            @Override // io.cloudx.sdk.adapter.CloudXRewardedAdapterListener
            public void onAdHidden(Bundle extraInfo) {
                BuildersKt.launch$default(this.a.scope, (CoroutineContext) null, (CoroutineStart) null, new RewardedAdapterDelegateImpl$createAdapterListener$1$onAdHidden$1(this.a, null), 3, (Object) null);
            }

            @Override // io.cloudx.sdk.adapter.CloudXRewardedAdapterListener
            public void onAdImpression(Bundle extraInfo) {
                this.a.adLifecycleTracker.trackImpression(this.a.getPlacement(), this.a.customData);
                BuildersKt.launch$default(this.a.scope, (CoroutineContext) null, (CoroutineStart) null, new RewardedAdapterDelegateImpl$createAdapterListener$1$onAdImpression$1(this.a, null), 3, (Object) null);
            }

            @Override // io.cloudx.sdk.adapter.CloudXRewardedAdapterListener
            public void onAdLoaded(Bundle extraInfo) {
                BuildersKt.launch$default(this.a.scope, (CoroutineContext) null, (CoroutineStart) null, new RewardedAdapterDelegateImpl$createAdapterListener$1$onAdLoaded$1(this.a, null), 3, (Object) null);
            }

            @Override // io.cloudx.sdk.adapter.CloudXRewardedAdapterListener
            public void onUserRewarded(CloudXReward reward, Bundle extraInfo) {
                Intrinsics.checkNotNullParameter(reward, "reward");
                this.a.adLifecycleTracker.trackReward(reward, this.a.getPlacement(), this.a.customData);
                BuildersKt.launch$default(this.a.scope, (CoroutineContext) null, (CoroutineStart) null, new RewardedAdapterDelegateImpl$createAdapterListener$1$onUserRewarded$1(this.a, reward, null), 3, (Object) null);
            }
        };
    }

    @Override // io.cloudx.sdk.CloudXDestroyable
    public void destroy() {
        CoroutineScopeKt.cancel$default(this.scope, (CancellationException) null, 1, (Object) null);
        this.rewardedAdapter.destroy();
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

    @Override // io.cloudx.sdk.internal.ads.fullscreen.FullscreenAdAdapterDelegate
    @NotNull
    public SharedFlow<RewardedAdapterDelegateEvent> getEvent() {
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
        return RewardedAdapterDelegate.DefaultImpls.getNativeAd(this);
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

    @Override // io.cloudx.sdk.internal.ads.fullscreen.FullscreenAdAdapterDelegate
    public boolean isAdReady() {
        return this.rewardedAdapter.isAdReady();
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
            Deferred deferredAsync$default = BuildersKt.async$default(this.scope, (CoroutineContext) null, (CoroutineStart) null, new RewardedAdapterDelegateImpl$load$evtJob$1(this, null), 3, (Object) null);
            this.rewardedAdapter.load(AdapterParamsFactory.INSTANCE.createLoadParams());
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
        return Boxing.boxBoolean(objAwait instanceof RewardedAdapterDelegateEvent.Load);
    }

    @Override // io.cloudx.sdk.internal.ads.fullscreen.FullscreenAdAdapterDelegate
    public void show(@NotNull Activity activity, @Nullable String placement, @Nullable String customData) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.placement = placement;
        this.customData = customData;
        this.trackPlacementAndCustomData.invoke(placement, customData);
        this.rewardedAdapter.show(AdapterParamsFactory.INSTANCE.createShowParams(activity));
    }
}
