package com.mathsolvenow.panda.app.ad.manager;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.AdLoader;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdValue;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.OnPaidEventListener;
import com.google.android.gms.ads.ResponseInfo;
import com.google.android.gms.ads.nativead.NativeAd;
import com.google.android.gms.ads.nativead.NativeAdOptions;
import com.mathsolvenow.libbase.KtxKt;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.analytics.AdjustLogger;
import com.mathsolvenow.panda.analytics.FirebaseEvent;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.app.ad.AdLocal;
import com.mathsolvenow.panda.app.ad.AdPosition;
import com.mathsolvenow.panda.app.ad.AdStatus;
import com.mathsolvenow.panda.app.ad.AdType;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: NativeAdManager.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B/\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJK\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052*\u0010\u0011\u001a&\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u00100\rH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J_\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u001a\u0010\u0016\u001a\u0016\u0012\u0004\u0012\u00020\u0015\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u00100\u00142\"\u0010\u0018\u001a\u001e\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00100\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ'\u0010\"\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u00022\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b$\u0010%J\r\u0010&\u001a\u00020\u0010¢\u0006\u0004\b&\u0010\u001cJ\r\u0010'\u001a\u00020\u0010¢\u0006\u0004\b'\u0010\u001cJ\u000f\u0010(\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b(\u0010)J\r\u0010*\u001a\u00020\u0010¢\u0006\u0004\b*\u0010\u001cJ\u000f\u0010+\u001a\u00020\u0010H\u0002¢\u0006\u0004\b+\u0010\u001cR\u0018\u0010.\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u00100\u001a\u00020\u00058\u0002X\u0082D¢\u0006\u0006\n\u0004\b+\u0010/¨\u00061"}, d2 = {"Lcom/mathsolvenow/panda/app/ad/manager/NativeAdManager;", "Lcom/mathsolvenow/panda/app/ad/manager/BaseAdManager;", "Lcom/google/android/gms/ads/nativead/NativeAd;", "Landroid/content/Context;", "context", "", "adUnitId", "Lcom/mathsolvenow/panda/app/ad/AdLocal;", "adLocal", "Lcom/mathsolvenow/panda/app/ad/AdPosition;", "adPosition", "<init>", "(Landroid/content/Context;Ljava/lang/String;Lcom/mathsolvenow/panda/app/ad/AdLocal;Lcom/mathsolvenow/panda/app/ad/AdPosition;)V", "Lkotlin/Function4;", "Lcom/mathsolvenow/panda/app/ad/AdStatus;", "", "", "onAdLoaded", "loadAdInternal", "(Landroid/content/Context;Ljava/lang/String;Lkotlin/jvm/functions/Function4;)V", "Lkotlin/Function2;", "", "onLoadSuccess", "Lkotlin/Function3;", "onLoadFail", "loadPreAd", "(Landroid/content/Context;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;)V", "clearPreviousCallbacks", "()V", "Landroid/app/Activity;", "activity", "ad", "Lcom/mathsolvenow/panda/app/ad/manager/AdCallbacks;", "callbacks", "showAdInternal", "(Landroid/app/Activity;Lcom/google/android/gms/ads/nativead/NativeAd;Lcom/mathsolvenow/panda/app/ad/manager/AdCallbacks;)V", "setOnPaidEventListener", "(Lcom/google/android/gms/ads/nativead/NativeAd;)V", "handleAdShowFail", "handleAdClosed", "getCurrentAd", "()Lcom/google/android/gms/ads/nativead/NativeAd;", "destroyCurrentAd", "u", "t", "Lcom/mathsolvenow/panda/app/ad/manager/AdCallbacks;", "currentCallbacks", "Ljava/lang/String;", "TAG", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNativeAdManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NativeAdManager.kt\ncom/mathsolvenow/panda/app/ad/manager/NativeAdManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,239:1\n1#2:240\n*E\n"})
public final class NativeAdManager extends BaseAdManager<NativeAd> {

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    @Nullable
    public AdCallbacks currentCallbacks;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final String TAG;

    /* JADX INFO: renamed from: com.mathsolvenow.panda.app.ad.manager.NativeAdManager$loadAdInternal$1, reason: invalid class name */
    /* JADX INFO: compiled from: NativeAdManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.app.ad.manager.NativeAdManager$loadAdInternal$1", f = "NativeAdManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ NativeAdOptions $adRequest;
        final /* synthetic */ String $adUnitId;
        final /* synthetic */ Context $context;
        final /* synthetic */ Function4<AdStatus, Integer, String, String, Unit> $onAdLoaded;
        int label;
        final /* synthetic */ NativeAdManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(Context context, String str, NativeAdOptions nativeAdOptions, NativeAdManager nativeAdManager, Function4<? super AdStatus, ? super Integer, ? super String, ? super String, Unit> function4, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$adUnitId = str;
            this.$adRequest = nativeAdOptions;
            this.this$0 = nativeAdManager;
            this.$onAdLoaded = function4;
        }

        public static final void c(NativeAdManager nativeAdManager, Function4 function4, NativeAd nativeAd) {
            LogUtils.INSTANCE.debugInfo(nativeAdManager.TAG, "forNativeAd 原生广告已成功加载，ad:" + nativeAd);
            BuildersKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), (CoroutineContext) null, (CoroutineStart) null, new NativeAdManager$loadAdInternal$1$adLoader$1$1(nativeAdManager, nativeAd, function4, null), 3, (Object) null);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$context, this.$adUnitId, this.$adRequest, this.this$0, this.$onAdLoaded, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            AdLoader.Builder builder = new AdLoader.Builder(this.$context, this.$adUnitId);
            final NativeAdManager nativeAdManager = this.this$0;
            final Function4<AdStatus, Integer, String, String, Unit> function4 = this.$onAdLoaded;
            AdLoader.Builder builderForNativeAd = builder.forNativeAd(new NativeAd.OnNativeAdLoadedListener() { // from class: com.mathsolvenow.panda.app.ad.manager.j1
                public final void onNativeAdLoaded(NativeAd nativeAd) {
                    NativeAdManager.AnonymousClass1.c(nativeAdManager, function4, nativeAd);
                }
            });
            final NativeAdManager nativeAdManager2 = this.this$0;
            final Function4<AdStatus, Integer, String, String, Unit> function5 = this.$onAdLoaded;
            final String str = this.$adUnitId;
            AdLoader adLoaderBuild = builderForNativeAd.withAdListener(new AdListener() { // from class: com.mathsolvenow.panda.app.ad.manager.NativeAdManager$loadAdInternal$1$adLoader$2
                public void onAdClicked() {
                    Function1<String, Unit> onAdClick;
                    super.onAdClicked();
                    LogUtils.INSTANCE.debugInfo(nativeAdManager2.TAG, "onAdClicked 原生广告点击事件回调");
                    FirebaseLogger.INSTANCE.logEvent(nativeAdManager2.getFirebaseEvents().getClicked(), MapsKt.mapOf(new Pair[]{TuplesKt.to(FirebaseEvent.PARAMS_AD_ID, str), TuplesKt.to(FirebaseEvent.PARAMS_AD_FORMAT, nativeAdManager2.getAdType().getTypeName()), TuplesKt.to(FirebaseEvent.PARAMS_AD_POSITION, nativeAdManager2.getAdPosition().getValue()), TuplesKt.to(FirebaseEvent.PARAMS_AD_IS_PRELOAD, Boolean.FALSE)}));
                    AdCallbacks adCallbacks = nativeAdManager2.currentCallbacks;
                    if (adCallbacks == null || (onAdClick = adCallbacks.getOnAdClick()) == null) {
                        return;
                    }
                    onAdClick.invoke(str);
                }

                public void onAdClosed() {
                    super.onAdClosed();
                    LogUtils.INSTANCE.debugInfo(nativeAdManager2.TAG, "onAdClosed 原生广告关闭事件回调");
                }

                public void onAdFailedToLoad(LoadAdError adError) {
                    Intrinsics.checkNotNullParameter(adError, "adError");
                    LogUtils.INSTANCE.debugInfo(nativeAdManager2.TAG, "onAdFailedToLoad 原生广告加载失败，ad:" + adError.getMessage());
                    BuildersKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), (CoroutineContext) null, (CoroutineStart) null, new NativeAdManager$loadAdInternal$1$adLoader$2$onAdFailedToLoad$1(nativeAdManager2, function5, adError, null), 3, (Object) null);
                }

                public void onAdImpression() {
                    super.onAdImpression();
                    LogUtils.INSTANCE.debugInfo(nativeAdManager2.TAG, "onAdImpression 原生广告展示成功回调");
                    nativeAdManager2.recordNonSplashInterstitialAdShown();
                    FirebaseLogger.INSTANCE.logEvent(nativeAdManager2.getFirebaseEvents().getShowSuccess(), MapsKt.mapOf(new Pair[]{TuplesKt.to(FirebaseEvent.PARAMS_AD_ID, str), TuplesKt.to(FirebaseEvent.PARAMS_AD_FORMAT, nativeAdManager2.getAdType().getTypeName()), TuplesKt.to(FirebaseEvent.PARAMS_AD_POSITION, nativeAdManager2.getAdPosition().getValue()), TuplesKt.to(FirebaseEvent.PARAMS_AD_IS_PRELOAD, Boolean.FALSE)}));
                }

                public void onAdLoaded() {
                    super.onAdLoaded();
                    LogUtils.INSTANCE.debugInfo(nativeAdManager2.TAG, "onAdLoaded 原生广告load回调");
                }

                public void onAdOpened() {
                    super.onAdOpened();
                    LogUtils.INSTANCE.debugInfo(nativeAdManager2.TAG, "onAdOpened 原生广告打开回调");
                }

                public void onAdSwipeGestureClicked() {
                    super.onAdSwipeGestureClicked();
                    LogUtils.INSTANCE.debugInfo(nativeAdManager2.TAG, "onAdSwipeGestureClicked 点击广告时滑动手势");
                }
            }).withNativeAdOptions(this.$adRequest).build();
            Intrinsics.checkNotNullExpressionValue(adLoaderBuild, "build(...)");
            adLoaderBuild.loadAd(new AdRequest.Builder().build());
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public NativeAdManager() {
        this(null, null, null, null, 15, null);
    }

    public static final void v(NativeAdManager nativeAdManager, NativeAd nativeAd, AdValue adValue) {
        Intrinsics.checkNotNullParameter(adValue, "adValue");
        LogUtils.INSTANCE.debugInfo(nativeAdManager.TAG, "setOnPaidEventListener 广告收入回调，adValue:" + (adValue.getValueMicros() / 1000000.0d));
        AdjustLogger.INSTANCE.logAdmobRevenue(adValue);
        FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
        ResponseInfo responseInfo = nativeAd.getResponseInfo();
        firebaseLogger.logAdmobRevenue(adValue, responseInfo != null ? responseInfo.getMediationAdapterClassName() : null, nativeAdManager.getAdUnitId(), nativeAdManager.getAdType().getTypeName(), nativeAdManager.getAdPosition().getValue(), (224 & 32) != 0 ? null : null, (224 & 64) != 0 ? null : null, (224 & 128) != 0 ? null : null);
    }

    @Override // com.mathsolvenow.panda.app.ad.manager.BaseAdManager
    public void clearPreviousCallbacks() {
        this.currentCallbacks = null;
    }

    public final void destroyCurrentAd() {
        u();
        setLoadingAd(false);
        setAdLoadedAndReadyToShow(false);
        this.currentCallbacks = null;
    }

    @Nullable
    public final NativeAd getCurrentAd() {
        return getAd();
    }

    public final void handleAdClosed() {
        Function1<String, Unit> onAdClosed;
        LogUtils.INSTANCE.debugInfo(this.TAG, "handleAdClosed 业务侧点击close");
        FirebaseLogger.INSTANCE.logEvent(getFirebaseEvents().getClosed(), MapsKt.mapOf(new Pair[]{TuplesKt.to(FirebaseEvent.PARAMS_AD_ID, getAdUnitId()), TuplesKt.to(FirebaseEvent.PARAMS_AD_FORMAT, getAdType().getTypeName()), TuplesKt.to(FirebaseEvent.PARAMS_AD_POSITION, getAdPosition().getValue()), TuplesKt.to(FirebaseEvent.PARAMS_AD_IS_PRELOAD, Boolean.FALSE)}));
        u();
        AdCallbacks adCallbacks = this.currentCallbacks;
        if (adCallbacks != null && (onAdClosed = adCallbacks.getOnAdClosed()) != null) {
            onAdClosed.invoke(getAdUnitId());
        }
        destroyCurrentAd();
    }

    public final void handleAdShowFail() {
        Function2<String, String, Unit> onAdFailedToShow;
        LogUtils.INSTANCE.debugInfo(this.TAG, "handleAdClosed 业务侧点击close");
        FirebaseLogger.INSTANCE.logEvent(getFirebaseEvents().getShowFail(), MapsKt.mapOf(new Pair[]{TuplesKt.to(FirebaseEvent.PARAMS_AD_ID, getAdUnitId()), TuplesKt.to(FirebaseEvent.PARAMS_AD_FORMAT, getAdType().getTypeName()), TuplesKt.to(FirebaseEvent.PARAMS_AD_POSITION, getAdPosition().getValue()), TuplesKt.to(FirebaseEvent.PARAMS_AD_IS_PRELOAD, Boolean.FALSE)}));
        u();
        AdCallbacks adCallbacks = this.currentCallbacks;
        if (adCallbacks != null && (onAdFailedToShow = adCallbacks.getOnAdFailedToShow()) != null) {
            onAdFailedToShow.invoke("0", "no Ad~");
        }
        destroyCurrentAd();
    }

    @Override // com.mathsolvenow.panda.app.ad.manager.BaseAdManager
    public void loadAdInternal(@NotNull Context context, @NotNull String adUnitId, @NotNull Function4<? super AdStatus, ? super Integer, ? super String, ? super String, Unit> onAdLoaded) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        Intrinsics.checkNotNullParameter(onAdLoaded, "onAdLoaded");
        LogUtils.INSTANCE.debugInfo(this.TAG, "loadAdInternal 开始加载广告");
        NativeAdOptions nativeAdOptionsBuild = new NativeAdOptions.Builder().setMediaAspectRatio(3).setAdChoicesPlacement(0).build();
        Intrinsics.checkNotNullExpressionValue(nativeAdOptionsBuild, "build(...)");
        BuildersKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(context, adUnitId, nativeAdOptionsBuild, this, onAdLoaded, null), 3, (Object) null);
    }

    @Override // com.mathsolvenow.panda.app.ad.manager.BaseAdManager
    public void loadPreAd(@NotNull Context context, @NotNull String adUnitId, @NotNull Function2<? super Long, ? super String, Unit> onLoadSuccess, @NotNull Function3<? super Integer, ? super String, ? super Long, Unit> onLoadFail) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        Intrinsics.checkNotNullParameter(onLoadSuccess, "onLoadSuccess");
        Intrinsics.checkNotNullParameter(onLoadFail, "onLoadFail");
    }

    public final void u() {
        NativeAd ad = getAd();
        if (ad != null) {
            ad.destroy();
        }
        setAd(null);
    }

    public /* synthetic */ NativeAdManager(Context context, String str, AdLocal adLocal, AdPosition adPosition, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? KtxKt.getAppContext() : context, (i & 2) != 0 ? AdUnitIds.INSTANCE.getNATIVE_HISTORY_AD_ID() : str, (i & 4) != 0 ? AdLocal.History : adLocal, (i & 8) != 0 ? AdPosition.History : adPosition);
    }

    @Override // com.mathsolvenow.panda.app.ad.manager.BaseAdManager
    public void setOnPaidEventListener(@NotNull final NativeAd ad) {
        Intrinsics.checkNotNullParameter(ad, "ad");
        ad.setOnPaidEventListener(new OnPaidEventListener() { // from class: com.mathsolvenow.panda.app.ad.manager.i1
            public final void onPaidEvent(AdValue adValue) {
                NativeAdManager.v(this.a, ad, adValue);
            }
        });
    }

    @Override // com.mathsolvenow.panda.app.ad.manager.BaseAdManager
    public void showAdInternal(@NotNull Activity activity, @NotNull NativeAd ad, @NotNull AdCallbacks callbacks) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(ad, "ad");
        Intrinsics.checkNotNullParameter(callbacks, "callbacks");
        this.currentCallbacks = callbacks;
        setOnPaidEventListener(ad);
        callbacks.getOnAdShowSuccess().invoke(getAdUnitId());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeAdManager(@NotNull Context context, @NotNull String str, @NotNull AdLocal adLocal, @NotNull AdPosition adPosition) {
        super(context, str, AdType.NATIVE_AD, adPosition, new AdFirebaseEvents(FirebaseEvent.ads_native_load_success, FirebaseEvent.ads_native_load_fail, FirebaseEvent.ads_native_show_success, FirebaseEvent.ads_native_show_fail, FirebaseEvent.ads_native_show_reject, FirebaseEvent.ads_native_clicked, FirebaseEvent.ads_native_closed, FirebaseEvent.ads_native_request_sent, FirebaseEvent.Intmode_Int_request_to_close_time));
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "adUnitId");
        Intrinsics.checkNotNullParameter(adLocal, "adLocal");
        Intrinsics.checkNotNullParameter(adPosition, "adPosition");
        this.TAG = "广告服务-NativeAdManager";
    }
}
