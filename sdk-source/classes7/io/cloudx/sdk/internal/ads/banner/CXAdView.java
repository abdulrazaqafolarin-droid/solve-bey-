package io.cloudx.sdk.internal.ads.banner;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.tiktok.appevents.contents.TTContentsEventConstants;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import io.cloudx.sdk.CloudXAdRevenueListener;
import io.cloudx.sdk.CloudXAdView;
import io.cloudx.sdk.CloudXAdViewListener;
import io.cloudx.sdk.CloudXError;
import io.cloudx.sdk.CloudXErrorCode;
import io.cloudx.sdk.CloudXErrorKt;
import io.cloudx.sdk.CloudXLogger;
import io.cloudx.sdk.adapter.CloudXAdViewSize;
import io.cloudx.sdk.internal.AdType;
import io.cloudx.sdk.internal.AdTypeKt;
import io.cloudx.sdk.internal.CXLogger;
import io.cloudx.sdk.internal.CXSdk;
import io.cloudx.sdk.internal.CXSdkContext;
import io.cloudx.sdk.internal.ads.PubBidRequestExtras;
import io.cloudx.sdk.internal.common.ViewabilityTracker;
import io.cloudx.sdk.internal.common.ViewabilityTrackerKt;
import io.cloudx.sdk.internal.config.AdUnitValidatorKt;
import io.cloudx.sdk.internal.config.Config;
import io.cloudx.sdk.internal.initialization.InitializationState;
import io.cloudx.sdk.internal.util.CXResult;
import io.cloudx.sdk.internal.util.ThreadUtils;
import io.cloudx.sdk.internal.util.UtilsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;

/* JADX INFO: compiled from: CXAdView.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000±\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b*\u0001\n\b\u0001\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010!\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\u00132\u0006\u0010 \u001a\u00020\u001bH\u0014¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\rH\u0016¢\u0006\u0004\b#\u0010\u000fJ\u000f\u0010$\u001a\u00020\rH\u0016¢\u0006\u0004\b$\u0010\u000fJ\u000f\u0010%\u001a\u00020\rH\u0016¢\u0006\u0004\b%\u0010\u000fJ\u0019\u0010'\u001a\u00020\r2\b\u0010&\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b'\u0010(J\u0019\u0010*\u001a\u00020\r2\b\u0010)\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b*\u0010(J!\u0010.\u001a\u00020\r2\u0006\u0010+\u001a\u00020\u00042\b\u0010-\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\rH\u0016¢\u0006\u0004\b0\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00101R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u00102R\u0014\u00105\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u00104R\u0014\u00108\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u00107R\u0014\u0010;\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010:R\u001a\u0010?\u001a\b\u0012\u0004\u0012\u00020=0<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010>R\u0014\u0010C\u001a\u00020@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0018\u0010G\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010J\u001a\u00020=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0018\u0010N\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0018\u0010&\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u00101R\u0018\u0010)\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u00101R\u0014\u0010T\u001a\u00020Q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR(\u0010Y\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0012\u0004\u0012\u00020\u00150V0U8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010XR.\u0010a\u001a\u0004\u0018\u00010Z2\b\u0010-\u001a\u0004\u0018\u00010Z8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`R.\u0010i\u001a\u0004\u0018\u00010b2\b\u0010-\u001a\u0004\u0018\u00010b8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bc\u0010d\u001a\u0004\be\u0010f\"\u0004\bg\u0010h¨\u0006j"}, d2 = {"Lio/cloudx/sdk/internal/ads/banner/CXAdView;", "Lio/cloudx/sdk/CloudXAdView;", "Landroid/content/Context;", "context", "", HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID, "Lio/cloudx/sdk/internal/AdType;", "adType", "<init>", "(Landroid/content/Context;Ljava/lang/String;Lio/cloudx/sdk/internal/AdType;)V", "io/cloudx/sdk/internal/ads/banner/CXAdView$createAdViewContainer$1", "a", "()Lio/cloudx/sdk/internal/ads/banner/CXAdView$createAdViewContainer$1;", "", "f", "()V", "Landroid/widget/FrameLayout$LayoutParams;", "c", "()Landroid/widget/FrameLayout$LayoutParams;", "Landroid/view/View;", "bannerViewToAdd", "Landroid/view/ViewGroup;", "b", "(Landroid/view/View;)Landroid/view/ViewGroup;", "bannerView", "e", "(Landroid/view/View;)V", "", "idx", "d", "(I)V", "changedView", "visibility", "onVisibilityChanged", "(Landroid/view/View;I)V", "load", "startAutoRefresh", "stopAutoRefresh", "placement", "setPlacement", "(Ljava/lang/String;)V", "customData", "setCustomData", "key", "", TTContentsEventConstants.Params.EVENT_PROPERTY_VALUE, "setExtraParameter", "(Ljava/lang/String;Ljava/lang/Object;)V", "destroy", "Ljava/lang/String;", "Lio/cloudx/sdk/internal/AdType;", "Lio/cloudx/sdk/CloudXLogger;", "Lio/cloudx/sdk/CloudXLogger;", "logger", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlinx/coroutines/CoroutineScope;", "mainScope", "Lkotlinx/coroutines/Job;", "Lkotlinx/coroutines/Job;", "initJob", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "Lkotlinx/coroutines/flow/MutableStateFlow;", "isBannerShown", "Lio/cloudx/sdk/internal/common/ViewabilityTracker;", "g", "Lio/cloudx/sdk/internal/common/ViewabilityTracker;", "viewabilityTracker", "Lio/cloudx/sdk/internal/ads/banner/BannerManager;", "h", "Lio/cloudx/sdk/internal/ads/banner/BannerManager;", "bannerManager", "i", "Z", "isDestroyed", "Lio/cloudx/sdk/CloudXError;", "j", "Lio/cloudx/sdk/CloudXError;", "adUnitError", "k", "l", "Lio/cloudx/sdk/internal/ads/PubBidRequestExtras;", "m", "Lio/cloudx/sdk/internal/ads/PubBidRequestExtras;", "pubBidRequestExtras", "", "Lkotlin/Pair;", "n", "Ljava/util/List;", "orderedBannerToContainerList", "Lio/cloudx/sdk/CloudXAdViewListener;", "o", "Lio/cloudx/sdk/CloudXAdViewListener;", "getListener", "()Lio/cloudx/sdk/CloudXAdViewListener;", "setListener", "(Lio/cloudx/sdk/CloudXAdViewListener;)V", "listener", "Lio/cloudx/sdk/CloudXAdRevenueListener;", "p", "Lio/cloudx/sdk/CloudXAdRevenueListener;", "getRevenueListener", "()Lio/cloudx/sdk/CloudXAdRevenueListener;", "setRevenueListener", "(Lio/cloudx/sdk/CloudXAdRevenueListener;)V", "revenueListener", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SuppressLint({"ViewConstructor"})
@SourceDebugExtension({"SMAP\nCXAdView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CXAdView.kt\nio/cloudx/sdk/internal/ads/banner/CXAdView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,248:1\n1#2:249\n360#3,7:250\n*S KotlinDebug\n*F\n+ 1 CXAdView.kt\nio/cloudx/sdk/internal/ads/banner/CXAdView\n*L\n241#1:250,7\n*E\n"})
public final class CXAdView extends CloudXAdView {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String adUnitId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final AdType adType;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final CloudXLogger logger;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final CoroutineScope mainScope;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Job initJob;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final MutableStateFlow<Boolean> isBannerShown;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final ViewabilityTracker viewabilityTracker;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @Nullable
    public BannerManager bannerManager;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public volatile boolean isDestroyed;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @Nullable
    public CloudXError adUnitError;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @Nullable
    public String placement;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @Nullable
    public String customData;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final PubBidRequestExtras pubBidRequestExtras;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final List<Pair<View, ViewGroup>> orderedBannerToContainerList;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @Nullable
    public CloudXAdViewListener listener;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    @Nullable
    public CloudXAdRevenueListener revenueListener;

    /* JADX INFO: renamed from: io.cloudx.sdk.internal.ads.banner.CXAdView$1, reason: invalid class name */
    /* JADX INFO: compiled from: CXAdView.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.cloudx.sdk.internal.ads.banner.CXAdView$1", f = "CXAdView.kt", i = {}, l = {68}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nCXAdView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CXAdView.kt\nio/cloudx/sdk/internal/ads/banner/CXAdView$1\n+ 2 CXResult.kt\nio/cloudx/sdk/internal/util/CXResult\n*L\n1#1,248:1\n24#2,5:249\n*S KotlinDebug\n*F\n+ 1 CXAdView.kt\nio/cloudx/sdk/internal/ads/banner/CXAdView$1\n*L\n73#1:249,5\n*E\n"})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $context;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Context context, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$context = context;
        }

        public static final String d(CXAdView cXAdView) {
            return cXAdView.placement;
        }

        public static final String e(CXAdView cXAdView) {
            return cXAdView.customData;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CXAdView.this.new AnonymousClass1(this.$context, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<InitializationState> initState = CXSdk.INSTANCE.getInstance().getInitState();
                CXAdView$1$initState$1 cXAdView$1$initState$1 = new CXAdView$1$initState$1(null);
                this.label = 1;
                obj = FlowKt.first(initState, cXAdView$1$initState$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type io.cloudx.sdk.internal.initialization.InitializationState.Initialized");
            CXSdkContext sdkContext = ((InitializationState.Initialized) obj).getSdkContext();
            CXResult<Config.AdUnit.Banner> cXResultValidateBannerAdUnit = AdUnitValidatorKt.validateBannerAdUnit(sdkContext.getConfig(), CXAdView.this.adUnitId, CXAdView.this.adType);
            final CXAdView cXAdView = CXAdView.this;
            Context context = this.$context;
            if (cXResultValidateBannerAdUnit instanceof CXResult.Success) {
                BannerManager bannerManagerCreateBannerManager = sdkContext.getBannerManagerFactory().createBannerManager(context, (Config.AdUnit.Banner) ((CXResult.Success) cXResultValidateBannerAdUnit).getValue(), cXAdView.adType, cXAdView.a(), cXAdView.viewabilityTracker.isViewable(), new Function0() { // from class: io.cloudx.sdk.internal.ads.banner.c
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CXAdView.AnonymousClass1.d(cXAdView);
                    }
                }, new Function0() { // from class: io.cloudx.sdk.internal.ads.banner.d
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CXAdView.AnonymousClass1.e(cXAdView);
                    }
                }, new CXAdView$1$1$3(cXAdView.pubBidRequestExtras));
                bannerManagerCreateBannerManager.setListener(cXAdView.getListener());
                bannerManagerCreateBannerManager.setRevenueListener(cXAdView.getRevenueListener());
                cXAdView.bannerManager = bannerManagerCreateBannerManager;
            } else {
                if (!(cXResultValidateBannerAdUnit instanceof CXResult.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                CloudXError error = ((CXResult.Failure) cXResultValidateBannerAdUnit).getError();
                cXAdView.adUnitError = error;
                CloudXLogger.DefaultImpls.e$default(cXAdView.logger, error.getFormattedMessage(), null, 2, null);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: io.cloudx.sdk.internal.ads.banner.CXAdView$load$2, reason: invalid class name */
    /* JADX INFO: compiled from: CXAdView.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.cloudx.sdk.internal.ads.banner.CXAdView$load$2", f = "CXAdView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ CloudXError $error;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(CloudXError cloudXError, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$error = cloudXError;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CXAdView.this.new AnonymousClass2(this.$error, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            CloudXAdViewListener listener = CXAdView.this.getListener();
            if (listener != null) {
                listener.onAdLoadFailed(CXAdView.this.adUnitId, this.$error);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: io.cloudx.sdk.internal.ads.banner.CXAdView$startAutoRefresh$1, reason: invalid class name */
    /* JADX INFO: compiled from: CXAdView.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.cloudx.sdk.internal.ads.banner.CXAdView$startAutoRefresh$1", f = "CXAdView.kt", i = {}, l = {143}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CXAdView.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Job job = CXAdView.this.initJob;
                this.label = 1;
                if (job.join(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            BannerManager bannerManager = CXAdView.this.bannerManager;
            if (bannerManager != null) {
                bannerManager.startAutoRefresh();
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: io.cloudx.sdk.internal.ads.banner.CXAdView$stopAutoRefresh$1, reason: invalid class name */
    /* JADX INFO: compiled from: CXAdView.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.cloudx.sdk.internal.ads.banner.CXAdView$stopAutoRefresh$1", f = "CXAdView.kt", i = {}, l = {153}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CXAdView.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Job job = CXAdView.this.initJob;
                this.label = 1;
                if (job.join(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            BannerManager bannerManager = CXAdView.this.bannerManager;
            if (bannerManager != null) {
                bannerManager.stopAutoRefresh();
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CXAdView(@NotNull Context context, @NotNull String adUnitId, @NotNull AdType adType) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        Intrinsics.checkNotNullParameter(adType, "adType");
        this.adUnitId = adUnitId;
        this.adType = adType;
        this.logger = CXLogger.INSTANCE.forAdUnit("CXAdView", adUnitId);
        CoroutineScope coroutineScopeCreateMainScope = ThreadUtils.INSTANCE.createMainScope("CXAdView");
        this.mainScope = coroutineScopeCreateMainScope;
        MutableStateFlow<Boolean> MutableStateFlow = StateFlowKt.MutableStateFlow(Boolean.valueOf(isShown()));
        this.isBannerShown = MutableStateFlow;
        this.viewabilityTracker = ViewabilityTrackerKt.createViewabilityTracker(this, coroutineScopeCreateMainScope, MutableStateFlow);
        this.pubBidRequestExtras = new PubBidRequestExtras();
        this.orderedBannerToContainerList = new ArrayList();
        this.initJob = BuildersKt.launch$default(coroutineScopeCreateMainScope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(context, null), 3, (Object) null);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [io.cloudx.sdk.internal.ads.banner.CXAdView$createAdViewContainer$1] */
    public final CXAdView$createAdViewContainer$1 a() {
        return new CXAdViewContainer() { // from class: io.cloudx.sdk.internal.ads.banner.CXAdView$createAdViewContainer$1
            @Override // io.cloudx.sdk.internal.ads.banner.CXAdViewContainer
            public void onAdd(View bannerView) {
                Intrinsics.checkNotNullParameter(bannerView, "bannerView");
                this.a.b(bannerView);
            }

            @Override // io.cloudx.sdk.internal.ads.banner.CXAdViewContainer
            public void onRemove(View bannerView) {
                Intrinsics.checkNotNullParameter(bannerView, "bannerView");
                this.a.e(bannerView);
            }
        };
    }

    public final ViewGroup b(View bannerViewToAdd) {
        FrameLayout frameLayout = new FrameLayout(getContext());
        frameLayout.setVisibility(8);
        if (bannerViewToAdd != null) {
            try {
                CloudXAdViewSize size = AdTypeKt.size(this.adType);
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                int iDpToPx = UtilsKt.dpToPx(context, size.getW());
                Context context2 = getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                frameLayout.addView(bannerViewToAdd, new FrameLayout.LayoutParams(iDpToPx, UtilsKt.dpToPx(context2, size.getH()), 17));
                CloudXLogger.DefaultImpls.i$default(this.logger, "added banner view to the background layer: " + bannerViewToAdd.getClass().getSimpleName(), null, 2, null);
            } catch (Exception e) {
                this.logger.e("CXAdView exception during adding ad view " + bannerViewToAdd.getClass().getSimpleName(), e);
            }
        }
        addView(frameLayout, 0, c());
        List<Pair<View, ViewGroup>> list = this.orderedBannerToContainerList;
        if (bannerViewToAdd == null || !Intrinsics.areEqual(bannerViewToAdd.getParent(), frameLayout)) {
            bannerViewToAdd = null;
        }
        list.add(0, TuplesKt.to(bannerViewToAdd, frameLayout));
        f();
        return frameLayout;
    }

    public final FrameLayout.LayoutParams c() {
        return new FrameLayout.LayoutParams(-1, -1);
    }

    public final void d(int idx) {
        if (idx >= 0) {
            removeView(this.orderedBannerToContainerList.remove(idx).getSecond());
        }
        f();
    }

    @Override // io.cloudx.sdk.CloudXDestroyable
    public void destroy() {
        CloudXLogger.DefaultImpls.i$default(this.logger, "destroy()", null, 2, null);
        if (UtilsKt.guardDestroyed(this.isDestroyed, this.logger, "destroy")) {
            return;
        }
        this.isDestroyed = true;
        setListener(null);
        setRevenueListener(null);
        BannerManager bannerManager = this.bannerManager;
        if (bannerManager != null) {
            bannerManager.destroy();
        }
        this.bannerManager = null;
        Job.DefaultImpls.cancel$default(this.initJob, (CancellationException) null, 1, (Object) null);
        CoroutineScopeKt.cancel$default(this.mainScope, (CancellationException) null, 1, (Object) null);
        this.viewabilityTracker.destroy();
        ViewParent parent = getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(this);
        }
    }

    public final void e(View bannerView) {
        Iterator<Pair<View, ViewGroup>> it = this.orderedBannerToContainerList.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (Intrinsics.areEqual(it.next().getFirst(), bannerView)) {
                d(i);
            }
            i++;
        }
        i = -1;
        d(i);
    }

    public final void f() {
        ViewGroup viewGroup;
        Pair pair = (Pair) CollectionsKt.lastOrNull((List) this.orderedBannerToContainerList);
        if (pair == null || (viewGroup = (ViewGroup) pair.getSecond()) == null) {
            return;
        }
        viewGroup.setVisibility(0);
    }

    @Override // io.cloudx.sdk.CloudXAdView
    @Nullable
    public CloudXAdViewListener getListener() {
        return this.listener;
    }

    @Override // io.cloudx.sdk.CloudXAdView
    @Nullable
    public CloudXAdRevenueListener getRevenueListener() {
        return this.revenueListener;
    }

    @Override // io.cloudx.sdk.CloudXAdView
    public void load() {
        CloudXLogger.DefaultImpls.i$default(this.logger, "load()", null, 2, null);
        if (UtilsKt.guardDestroyed(this.isDestroyed, this.logger, "load")) {
            return;
        }
        CloudXError cloudXError = this.adUnitError;
        if (cloudXError != null) {
            BuildersKt.launch$default(this.mainScope, (CoroutineContext) null, (CoroutineStart) null, new CXAdView$load$1$1(this, cloudXError, null), 3, (Object) null);
            return;
        }
        BannerManager bannerManager = this.bannerManager;
        if (bannerManager != null) {
            if (bannerManager != null) {
                bannerManager.load();
            }
        } else if (CXSdk.INSTANCE.getInstance().getInitState().getValue() instanceof InitializationState.Uninitialized) {
            CloudXError cloudXError$default = CloudXErrorKt.toCloudXError$default(CloudXErrorCode.INSTANCE.getNOT_INITIALIZED(), null, null, 3, null);
            CloudXLogger.DefaultImpls.e$default(this.logger, cloudXError$default.getFormattedMessage(), null, 2, null);
            BuildersKt.launch$default(this.mainScope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass2(cloudXError$default, null), 3, (Object) null);
        }
    }

    @Override // android.view.View
    public void onVisibilityChanged(@NotNull View changedView, int visibility) {
        Intrinsics.checkNotNullParameter(changedView, "changedView");
        super.onVisibilityChanged(changedView, visibility);
        this.isBannerShown.setValue(Boolean.valueOf(visibility == 0));
    }

    @Override // io.cloudx.sdk.CloudXAdView
    public void setCustomData(@Nullable String customData) {
        this.customData = customData;
    }

    @Override // io.cloudx.sdk.CloudXAdView
    public void setExtraParameter(@NotNull String key, @Nullable Object value) throws JSONException {
        Intrinsics.checkNotNullParameter(key, "key");
        this.pubBidRequestExtras.set(key, value);
    }

    @Override // io.cloudx.sdk.CloudXAdView
    public void setListener(@Nullable CloudXAdViewListener cloudXAdViewListener) {
        this.listener = cloudXAdViewListener;
        BannerManager bannerManager = this.bannerManager;
        if (bannerManager != null) {
            bannerManager.setListener(cloudXAdViewListener);
        }
    }

    @Override // io.cloudx.sdk.CloudXAdView
    public void setPlacement(@Nullable String placement) {
        this.placement = placement;
    }

    @Override // io.cloudx.sdk.CloudXAdView
    public void setRevenueListener(@Nullable CloudXAdRevenueListener cloudXAdRevenueListener) {
        this.revenueListener = cloudXAdRevenueListener;
        BannerManager bannerManager = this.bannerManager;
        if (bannerManager != null) {
            bannerManager.setRevenueListener(cloudXAdRevenueListener);
        }
    }

    @Override // io.cloudx.sdk.CloudXAdView
    public void startAutoRefresh() {
        CloudXLogger.DefaultImpls.i$default(this.logger, "startAutoRefresh()", null, 2, null);
        if (UtilsKt.guardDestroyed(this.isDestroyed, this.logger, "startAutoRefresh")) {
            return;
        }
        BuildersKt.launch$default(this.mainScope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(null), 3, (Object) null);
    }

    @Override // io.cloudx.sdk.CloudXAdView
    public void stopAutoRefresh() {
        CloudXLogger.DefaultImpls.i$default(this.logger, "stopAutoRefresh()", null, 2, null);
        if (UtilsKt.guardDestroyed(this.isDestroyed, this.logger, "stopAutoRefresh")) {
            return;
        }
        BuildersKt.launch$default(this.mainScope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(null), 3, (Object) null);
    }
}
