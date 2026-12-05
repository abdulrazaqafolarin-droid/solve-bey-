package io.cloudx.sdk.internal.ads.nativead;

import android.R;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.presenter.MRAIDPresenter;
import io.cloudx.sdk.CloudXAd;
import io.cloudx.sdk.CloudXAdRevenueListener;
import io.cloudx.sdk.CloudXDestroyable;
import io.cloudx.sdk.CloudXError;
import io.cloudx.sdk.CloudXErrorCode;
import io.cloudx.sdk.CloudXErrorKt;
import io.cloudx.sdk.CloudXLogger;
import io.cloudx.sdk.CloudXNativeAd;
import io.cloudx.sdk.CloudXNativeAdImage;
import io.cloudx.sdk.CloudXNativeAdListener;
import io.cloudx.sdk.CloudXNativeAdView;
import io.cloudx.sdk.internal.CXAdKt;
import io.cloudx.sdk.internal.CXLogger;
import io.cloudx.sdk.internal.ads.AdLoader;
import io.cloudx.sdk.internal.common.service.AppLifecycleEventsKt;
import io.cloudx.sdk.internal.common.service.TimeProviderService;
import io.cloudx.sdk.internal.common.service.TimeProviderServiceKt;
import io.cloudx.sdk.internal.telemetry.TelemetryAuctionContext;
import io.cloudx.sdk.internal.telemetry.TelemetryErrorKt;
import io.cloudx.sdk.internal.telemetry.TelemetryMetric;
import io.cloudx.sdk.internal.telemetry.TelemetryMetricsCollector;
import io.cloudx.sdk.internal.util.CXResult;
import io.cloudx.sdk.internal.util.ThreadUtils;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: NativeManager.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 a2\u00020\u0001:\u0001aB7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001b\u0010\u001f\u001a\u00020\u00162\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u00162\u0006\u0010\u000e\u001a\u00020\u0005H\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u00020\u00162\u0006\u0010\u000e\u001a\u00020\u0005H\u0002¢\u0006\u0004\b#\u0010\"J\u000f\u0010$\u001a\u00020\u0016H\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\u00162\u0006\u0010\u000e\u001a\u00020\u0005H\u0002¢\u0006\u0004\b&\u0010\"J\u0017\u0010'\u001a\u00020\u00162\u0006\u0010\u000e\u001a\u00020\u0005H\u0002¢\u0006\u0004\b'\u0010\"J\u000f\u0010(\u001a\u00020\u0016H\u0002¢\u0006\u0004\b(\u0010%J\u0017\u0010)\u001a\u00020\u00162\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b)\u0010*J\u001d\u0010-\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020+¢\u0006\u0004\b-\u0010.J\u0015\u0010/\u001a\u00020\u00162\u0006\u0010,\u001a\u00020+¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u0016H\u0016¢\u0006\u0004\b1\u0010%J\u000f\u00102\u001a\u00020\u0016H\u0004¢\u0006\u0004\b2\u0010%R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u00103R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u00104R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u00105R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u00106R\u0014\u00109\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u00108R\u0014\u0010<\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010;R$\u0010C\u001a\u0004\u0018\u00010=8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR$\u0010K\u001a\u0004\u0018\u00010D8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\u0018\u0010M\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010LR\u0018\u0010P\u001a\u0004\u0018\u00010N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010OR\u0018\u0010Q\u001a\u0004\u0018\u00010N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010OR\u0018\u0010S\u001a\u0004\u0018\u00010N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010OR\u0018\u0010U\u001a\u0004\u0018\u00010N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010OR\u0016\u0010Y\u001a\u00020V8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010XR\u0016\u0010\\\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010[R\u0014\u0010`\u001a\u00020]8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010_¨\u0006b"}, d2 = {"Lio/cloudx/sdk/internal/ads/nativead/NativeManager;", "Lio/cloudx/sdk/CloudXDestroyable;", "", HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID, "Lio/cloudx/sdk/internal/ads/AdLoader;", "Lio/cloudx/sdk/internal/ads/nativead/NativeAdapterDelegate;", "adLoader", "Lio/cloudx/sdk/internal/common/service/TimeProviderService;", "timeProvider", "Lkotlinx/coroutines/flow/Flow;", "Landroidx/lifecycle/Lifecycle$Event;", "appLifecycleEvents", "<init>", "(Ljava/lang/String;Lio/cloudx/sdk/internal/ads/AdLoader;Lio/cloudx/sdk/internal/common/service/TimeProviderService;Lkotlinx/coroutines/flow/Flow;)V", "delegate", "Lio/cloudx/sdk/CloudXNativeAdView;", "adView", "", "i", "(Lio/cloudx/sdk/internal/ads/nativead/NativeAdapterDelegate;Lio/cloudx/sdk/CloudXNativeAdView;)Z", "Lio/cloudx/sdk/CloudXNativeAd;", "nativeAd", "", "f", "(Lio/cloudx/sdk/CloudXNativeAdView;Lio/cloudx/sdk/CloudXNativeAd;)V", "", "Landroid/view/View;", "a", "(Lio/cloudx/sdk/CloudXNativeAdView;)Ljava/util/List;", "Lio/cloudx/sdk/CloudXError;", MRAIDPresenter.ERROR, "g", "(Lio/cloudx/sdk/CloudXError;)V", "c", "(Lio/cloudx/sdk/internal/ads/nativead/NativeAdapterDelegate;)V", "k", "e", "()V", "j", "d", "b", "load", "(Lio/cloudx/sdk/CloudXNativeAdView;)V", "Lio/cloudx/sdk/CloudXAd;", "ad", "render", "(Lio/cloudx/sdk/CloudXNativeAdView;Lio/cloudx/sdk/CloudXAd;)V", "destroyAd", "(Lio/cloudx/sdk/CloudXAd;)V", "destroy", "finalize", "Ljava/lang/String;", "Lio/cloudx/sdk/internal/ads/AdLoader;", "Lio/cloudx/sdk/internal/common/service/TimeProviderService;", "Lkotlinx/coroutines/flow/Flow;", "Lio/cloudx/sdk/CloudXLogger;", "Lio/cloudx/sdk/CloudXLogger;", "logger", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlinx/coroutines/CoroutineScope;", "scope", "Lio/cloudx/sdk/CloudXNativeAdListener;", "Lio/cloudx/sdk/CloudXNativeAdListener;", "getNativeAdListener", "()Lio/cloudx/sdk/CloudXNativeAdListener;", "setNativeAdListener", "(Lio/cloudx/sdk/CloudXNativeAdListener;)V", "nativeAdListener", "Lio/cloudx/sdk/CloudXAdRevenueListener;", "h", "Lio/cloudx/sdk/CloudXAdRevenueListener;", "getRevenueListener", "()Lio/cloudx/sdk/CloudXAdRevenueListener;", "setRevenueListener", "(Lio/cloudx/sdk/CloudXAdRevenueListener;)V", "revenueListener", "Lio/cloudx/sdk/internal/ads/nativead/NativeAdapterDelegate;", "currentDelegate", "Lkotlinx/coroutines/Job;", "Lkotlinx/coroutines/Job;", "loadJob", "eventObserverJob", "l", "expirationJob", "m", "foregroundObserverJob", "", "n", "J", "expirationDeadlineElapsed", "o", "Z", "isDestroyed", "Ljava/util/concurrent/atomic/AtomicLong;", "p", "Ljava/util/concurrent/atomic/AtomicLong;", "loadStartTimeMs", "Companion", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNativeManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NativeManager.kt\nio/cloudx/sdk/internal/ads/nativead/NativeManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,400:1\n1#2:401\n*E\n"})
public final class NativeManager implements CloudXDestroyable {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String adUnitId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final AdLoader<NativeAdapterDelegate> adLoader;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final TimeProviderService timeProvider;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Flow<Lifecycle.Event> appLifecycleEvents;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final CloudXLogger logger;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final CoroutineScope scope;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @Nullable
    public CloudXNativeAdListener nativeAdListener;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @Nullable
    public CloudXAdRevenueListener revenueListener;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @Nullable
    public NativeAdapterDelegate currentDelegate;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @Nullable
    public Job loadJob;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @Nullable
    public Job eventObserverJob;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @Nullable
    public Job expirationJob;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @Nullable
    public Job foregroundObserverJob;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public long expirationDeadlineElapsed;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public boolean isDestroyed;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final AtomicLong loadStartTimeMs;

    /* JADX INFO: renamed from: io.cloudx.sdk.internal.ads.nativead.NativeManager$load$1, reason: invalid class name */
    /* JADX INFO: compiled from: NativeManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.cloudx.sdk.internal.ads.nativead.NativeManager$load$1", f = "NativeManager.kt", i = {}, l = {80}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nNativeManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NativeManager.kt\nio/cloudx/sdk/internal/ads/nativead/NativeManager$load$1\n+ 2 CXResult.kt\nio/cloudx/sdk/internal/util/CXResult\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,400:1\n24#2,2:401\n26#2,3:404\n1#3:403\n*S KotlinDebug\n*F\n+ 1 NativeManager.kt\nio/cloudx/sdk/internal/ads/nativead/NativeManager$load$1\n*L\n80#1:401,2\n80#1:404,3\n*E\n"})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ CloudXNativeAdView $adView;
        final /* synthetic */ String $previousAuctionId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, CloudXNativeAdView cloudXNativeAdView, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$previousAuctionId = str;
            this.$adView = cloudXNativeAdView;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return NativeManager.this.new AnonymousClass1(this.$previousAuctionId, this.$adView, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    AdLoader adLoader = NativeManager.this.adLoader;
                    long j = NativeManager.this.loadStartTimeMs.get();
                    this.label = 1;
                    obj = adLoader.load(j, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                CXResult cXResult = (CXResult) obj;
                String str = this.$previousAuctionId;
                NativeManager nativeManager = NativeManager.this;
                CloudXNativeAdView cloudXNativeAdView = this.$adView;
                if (cXResult instanceof CXResult.Success) {
                    NativeAdapterDelegate nativeAdapterDelegate = (NativeAdapterDelegate) ((CXResult.Success) cXResult).getValue();
                    if (str != null) {
                        nativeManager.adLoader.clearAuctionDedup(str);
                    }
                    nativeManager.b();
                    nativeManager.currentDelegate = nativeAdapterDelegate;
                    nativeManager.c(nativeAdapterDelegate);
                    nativeManager.k(nativeAdapterDelegate);
                    nativeManager.d(nativeAdapterDelegate);
                    if (cloudXNativeAdView == null || nativeManager.i(nativeAdapterDelegate, cloudXNativeAdView)) {
                        NativeManager.h(nativeManager, null, 1, null);
                        CloudXAd dto = CXAdKt.toDto(nativeAdapterDelegate);
                        CloudXNativeAdListener nativeAdListener = nativeManager.getNativeAdListener();
                        if (nativeAdListener != null) {
                            nativeAdListener.onNativeAdLoaded(cloudXNativeAdView, dto);
                        }
                    } else {
                        nativeManager.loadStartTimeMs.set(0L);
                    }
                } else {
                    if (!(cXResult instanceof CXResult.Failure)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    CloudXError error = ((CXResult.Failure) cXResult).getError();
                    nativeManager.logger.e("Native ad load failed: " + error.getFormattedMessage(), error.getCause());
                    nativeManager.g(error);
                    CloudXNativeAdListener nativeAdListener2 = nativeManager.getNativeAdListener();
                    if (nativeAdListener2 != null) {
                        nativeAdListener2.onNativeAdLoadFailed(nativeManager.adUnitId, error);
                    }
                }
            } catch (CancellationException e) {
                throw e;
            } catch (Exception e2) {
                NativeManager.this.logger.e("Unexpected error during native ad load", e2);
                CloudXError cloudXError = CloudXErrorKt.toCloudXError(e2);
                NativeManager.this.g(cloudXError);
                CloudXNativeAdListener nativeAdListener3 = NativeManager.this.getNativeAdListener();
                if (nativeAdListener3 != null) {
                    nativeAdListener3.onNativeAdLoadFailed(NativeManager.this.adUnitId, cloudXError);
                }
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public NativeManager(@NotNull String adUnitId, @NotNull AdLoader<NativeAdapterDelegate> adLoader, @NotNull TimeProviderService timeProvider, @NotNull Flow<? extends Lifecycle.Event> appLifecycleEvents) {
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        Intrinsics.checkNotNullParameter(adLoader, "adLoader");
        Intrinsics.checkNotNullParameter(timeProvider, "timeProvider");
        Intrinsics.checkNotNullParameter(appLifecycleEvents, "appLifecycleEvents");
        this.adUnitId = adUnitId;
        this.adLoader = adLoader;
        this.timeProvider = timeProvider;
        this.appLifecycleEvents = appLifecycleEvents;
        this.logger = CXLogger.INSTANCE.forAdUnit("NativeManager", adUnitId);
        this.scope = ThreadUtils.INSTANCE.createMainScope("NativeManager");
        this.loadStartTimeMs = new AtomicLong(0L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g(CloudXError error) {
        long andSet = this.loadStartTimeMs.getAndSet(0L);
        if (andSet > 0) {
            AdLoader.AuctionSnapshot lastAuctionSnapshot = this.adLoader.getLastAuctionSnapshot();
            TelemetryMetricsCollector.INSTANCE.getInstance().track(new TelemetryMetric.MethodLoad(System.currentTimeMillis() - andSet, lastAuctionSnapshot.getContext(), lastAuctionSnapshot.getTelemetryPayload(), error != null ? TelemetryErrorKt.toTelemetryError(error) : null));
        }
    }

    public static /* synthetic */ void h(NativeManager nativeManager, CloudXError cloudXError, int i, Object obj) {
        if ((i & 1) != 0) {
            cloudXError = null;
        }
        nativeManager.g(cloudXError);
    }

    public final List<View> a(CloudXNativeAdView adView) {
        return CollectionsKt.listOfNotNull((Object[]) new View[]{adView.getCallToActionView(), adView.getTitleView(), adView.getBodyView(), adView.getIconView(), adView.getMediaContentViewGroup(), adView.getAdvertiserView()});
    }

    public final void b() {
        Job job = this.eventObserverJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.eventObserverJob = null;
        Job job2 = this.expirationJob;
        if (job2 != null) {
            Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        this.expirationJob = null;
        Job job3 = this.foregroundObserverJob;
        if (job3 != null) {
            Job.DefaultImpls.cancel$default(job3, (CancellationException) null, 1, (Object) null);
        }
        this.foregroundObserverJob = null;
        this.expirationDeadlineElapsed = 0L;
        NativeAdapterDelegate nativeAdapterDelegate = this.currentDelegate;
        if (nativeAdapterDelegate != null) {
            nativeAdapterDelegate.destroy();
        }
        this.currentDelegate = null;
    }

    public final void c(NativeAdapterDelegate delegate) {
        Job job = this.eventObserverJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.eventObserverJob = BuildersKt.launch$default(this.scope, (CoroutineContext) null, (CoroutineStart) null, new NativeManager$observeEvents$1(delegate, this, null), 3, (Object) null);
    }

    public final void d(NativeAdapterDelegate delegate) {
        Job job = this.foregroundObserverJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.foregroundObserverJob = BuildersKt.launch$default(this.scope, (CoroutineContext) null, (CoroutineStart) null, new NativeManager$observeForegroundState$1(this, delegate, null), 3, (Object) null);
    }

    @Override // io.cloudx.sdk.CloudXDestroyable
    public void destroy() {
        this.isDestroyed = true;
        this.adLoader.clearAuctionDedup();
        b();
        this.nativeAdListener = null;
        this.revenueListener = null;
        CoroutineScopeKt.cancel$default(this.scope, (CancellationException) null, 1, (Object) null);
    }

    public final void destroyAd(@NotNull CloudXAd ad) {
        Intrinsics.checkNotNullParameter(ad, "ad");
        NativeAdapterDelegate nativeAdapterDelegate = this.currentDelegate;
        if (nativeAdapterDelegate != null && Intrinsics.areEqual(nativeAdapterDelegate.getCom.unity3d.ads.core.domain.HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID java.lang.String(), ad.getCom.unity3d.ads.core.domain.HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID java.lang.String())) {
            this.adLoader.clearAuctionDedup();
            b();
        }
    }

    public final void e() {
        Job job = this.expirationJob;
        if (job != null && job.isActive()) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            this.expirationJob = null;
            CloudXLogger.DefaultImpls.d$default(this.logger, "Expiration timer paused (app backgrounded)", null, 2, null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:65:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:67:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f7  */
    public final void f(CloudXNativeAdView adView, CloudXNativeAd nativeAd) {
        ViewGroup mediaContentViewGroup;
        ViewGroup optionsContentViewGroup;
        Unit unit;
        Unit unit2;
        Drawable drawable;
        TextView titleView = adView.getTitleView();
        if (titleView != null) {
            String title = nativeAd.getTitle();
            if (title == null) {
                title = "";
            }
            titleView.setText(title);
        }
        TextView bodyView = adView.getBodyView();
        if (bodyView != null) {
            String body = nativeAd.getBody();
            if (body == null) {
                body = "";
            }
            bodyView.setText(body);
        }
        TextView advertiserView = adView.getAdvertiserView();
        if (advertiserView != null) {
            String advertiser = nativeAd.getAdvertiser();
            if (advertiser == null) {
                advertiser = "";
            }
            advertiserView.setText(advertiser);
        }
        View callToActionView = adView.getCallToActionView();
        Unit unit3 = null;
        TextView textView = callToActionView instanceof TextView ? (TextView) callToActionView : null;
        if (textView != null) {
            String callToAction = nativeAd.getCallToAction();
            textView.setText(callToAction != null ? callToAction : "");
        }
        View callToActionView2 = adView.getCallToActionView();
        if (callToActionView2 != null) {
            callToActionView2.setVisibility(nativeAd.getCallToAction() != null ? 0 : 8);
        }
        CloudXNativeAdImage icon = nativeAd.getIcon();
        if (icon == null || (drawable = icon.getDrawable()) == null) {
            ImageView iconView = adView.getIconView();
            if (iconView != null) {
                iconView.setVisibility(8);
            }
        } else {
            ImageView iconView2 = adView.getIconView();
            if (iconView2 != null) {
                iconView2.setImageDrawable(drawable);
            }
            ImageView iconView3 = adView.getIconView();
            if (iconView3 != null) {
                iconView3.setVisibility(0);
            }
        }
        View mediaView = nativeAd.getMediaView();
        if (mediaView == null) {
            mediaContentViewGroup = adView.getMediaContentViewGroup();
            if (mediaContentViewGroup != null) {
                mediaContentViewGroup.removeAllViews();
                mediaContentViewGroup.setVisibility(8);
                Unit unit4 = Unit.INSTANCE;
            }
        } else {
            ViewGroup mediaContentViewGroup2 = adView.getMediaContentViewGroup();
            if (mediaContentViewGroup2 != null) {
                mediaContentViewGroup2.removeAllViews();
                ViewParent parent = mediaView.getParent();
                ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup != null) {
                    viewGroup.removeView(mediaView);
                }
                mediaContentViewGroup2.addView(mediaView);
                mediaContentViewGroup2.setVisibility(0);
                unit2 = Unit.INSTANCE;
            } else {
                unit2 = null;
            }
            if (unit2 == null) {
                mediaContentViewGroup = adView.getMediaContentViewGroup();
                if (mediaContentViewGroup != null) {
                    mediaContentViewGroup.removeAllViews();
                    mediaContentViewGroup.setVisibility(8);
                    Unit unit5 = Unit.INSTANCE;
                }
            }
        }
        View optionsView = nativeAd.getOptionsView();
        if (optionsView == null) {
            optionsContentViewGroup = adView.getOptionsContentViewGroup();
            if (optionsContentViewGroup != null) {
                optionsContentViewGroup.removeAllViews();
                optionsContentViewGroup.setVisibility(8);
                Unit unit6 = Unit.INSTANCE;
            }
        } else {
            ViewGroup optionsContentViewGroup2 = adView.getOptionsContentViewGroup();
            if (optionsContentViewGroup2 != null) {
                optionsContentViewGroup2.removeAllViews();
                ViewParent parent2 = optionsView.getParent();
                ViewGroup viewGroup2 = parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null;
                if (viewGroup2 != null) {
                    viewGroup2.removeView(optionsView);
                }
                optionsContentViewGroup2.addView(optionsView);
                optionsContentViewGroup2.setVisibility(0);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                optionsContentViewGroup = adView.getOptionsContentViewGroup();
                if (optionsContentViewGroup != null) {
                    optionsContentViewGroup.removeAllViews();
                    optionsContentViewGroup.setVisibility(8);
                    Unit unit7 = Unit.INSTANCE;
                }
            }
        }
        Double starRating = nativeAd.getStarRating();
        if (starRating != null) {
            double dDoubleValue = starRating.doubleValue();
            ViewGroup starRatingContentViewGroup = adView.getStarRatingContentViewGroup();
            if (starRatingContentViewGroup != null) {
                try {
                    starRatingContentViewGroup.removeAllViews();
                    RatingBar ratingBar = new RatingBar(starRatingContentViewGroup.getContext(), null, R.attr.ratingBarStyleSmall);
                    ratingBar.setNumStars(5);
                    ratingBar.setRating((float) dDoubleValue);
                    ratingBar.setIsIndicator(true);
                    starRatingContentViewGroup.addView(ratingBar);
                    starRatingContentViewGroup.setVisibility(0);
                } catch (Exception e) {
                    CloudXLogger.DefaultImpls.w$default(this.logger, "Failed to create star rating view: " + e.getMessage(), null, 2, null);
                    starRatingContentViewGroup.setVisibility(8);
                }
                unit3 = Unit.INSTANCE;
            }
            if (unit3 != null) {
                return;
            }
        }
        ViewGroup starRatingContentViewGroup2 = adView.getStarRatingContentViewGroup();
        if (starRatingContentViewGroup2 != null) {
            starRatingContentViewGroup2.setVisibility(8);
        }
    }

    public final void finalize() {
        if (this.isDestroyed) {
            return;
        }
        CXLogger.w$default(CXLogger.INSTANCE, "NativeManager", "NativeManager for " + this.adUnitId + " was garbage-collected without destroy() being called. Always call destroy() to release ad resources.", null, 4, null);
    }

    @Nullable
    public final CloudXNativeAdListener getNativeAdListener() {
        return this.nativeAdListener;
    }

    @Nullable
    public final CloudXAdRevenueListener getRevenueListener() {
        return this.revenueListener;
    }

    public final boolean i(NativeAdapterDelegate delegate, CloudXNativeAdView adView) {
        CloudXNativeAd loadedNativeAd = delegate.getLoadedNativeAd();
        if (loadedNativeAd == null) {
            CloudXError cloudXError$default = CloudXErrorKt.toCloudXError$default(CloudXErrorCode.INSTANCE.getADAPTER_MISSING_NATIVE_AD_ASSETS(), "Cannot render: native ad assets not available", null, 2, null);
            CloudXLogger.DefaultImpls.e$default(this.logger, cloudXError$default.getFormattedMessage(), null, 2, null);
            CloudXNativeAdListener cloudXNativeAdListener = this.nativeAdListener;
            if (cloudXNativeAdListener == null) {
                return false;
            }
            cloudXNativeAdListener.onNativeAdLoadFailed(this.adUnitId, cloudXError$default);
            return false;
        }
        f(adView, loadedNativeAd);
        if (loadedNativeAd.prepareForInteraction(a(adView), adView)) {
            return true;
        }
        CloudXLogger.DefaultImpls.e$default(this.logger, "prepareForInteraction returned false — click/impression tracking may not work for ad unit " + this.adUnitId, null, 2, null);
        return true;
    }

    public final void j(NativeAdapterDelegate delegate) {
        long jElapsedRealtime = this.expirationDeadlineElapsed - this.timeProvider.elapsedRealtime();
        if (jElapsedRealtime <= 0) {
            CloudXLogger.DefaultImpls.i$default(this.logger, "Native ad expired while backgrounded", null, 2, null);
            CloudXNativeAdListener cloudXNativeAdListener = this.nativeAdListener;
            if (cloudXNativeAdListener != null) {
                cloudXNativeAdListener.onNativeAdExpired(CXAdKt.toDto(delegate));
                return;
            }
            return;
        }
        this.expirationJob = BuildersKt.launch$default(this.scope, (CoroutineContext) null, (CoroutineStart) null, new NativeManager$resumeExpirationTimer$1(jElapsedRealtime, this, delegate, null), 3, (Object) null);
        CloudXLogger.DefaultImpls.d$default(this.logger, "Expiration timer resumed — " + (jElapsedRealtime / ((long) UnityAdsConstants.SafeGuards.InitRequestTimeoutPolicy.MIN_TIMEOUT)) + "s remaining", null, 2, null);
    }

    public final void k(NativeAdapterDelegate delegate) {
        Job job = this.expirationJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.expirationDeadlineElapsed = this.timeProvider.elapsedRealtime() + 3600000;
        this.expirationJob = BuildersKt.launch$default(this.scope, (CoroutineContext) null, (CoroutineStart) null, new NativeManager$startExpirationTimer$1(this, delegate, null), 3, (Object) null);
    }

    public final void load(@Nullable CloudXNativeAdView adView) {
        this.loadStartTimeMs.compareAndSet(0L, System.currentTimeMillis());
        Job job = this.loadJob;
        if (job == null || !job.isActive()) {
            CloudXLogger.DefaultImpls.i$default(this.logger, "Loading native ad", null, 2, null);
            TelemetryAuctionContext context = this.adLoader.getLastAuctionSnapshot().getContext();
            this.loadJob = BuildersKt.launch$default(this.scope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(context != null ? context.getAuctionId() : null, adView, null), 3, (Object) null);
            return;
        }
        CloudXError cloudXError$default = CloudXErrorKt.toCloudXError$default(CloudXErrorCode.INSTANCE.getAD_NOT_READY(), "Native ad is already loading for ad unit " + this.adUnitId, null, 2, null);
        CloudXLogger.DefaultImpls.w$default(this.logger, cloudXError$default.getFormattedMessage(), null, 2, null);
        CloudXNativeAdListener cloudXNativeAdListener = this.nativeAdListener;
        if (cloudXNativeAdListener != null) {
            cloudXNativeAdListener.onNativeAdLoadFailed(this.adUnitId, cloudXError$default);
        }
    }

    public final void render(@NotNull CloudXNativeAdView adView, @NotNull CloudXAd ad) {
        Intrinsics.checkNotNullParameter(adView, "adView");
        Intrinsics.checkNotNullParameter(ad, "ad");
        NativeAdapterDelegate nativeAdapterDelegate = this.currentDelegate;
        if (nativeAdapterDelegate == null) {
            CloudXError cloudXError$default = CloudXErrorKt.toCloudXError$default(CloudXErrorCode.INSTANCE.getAD_NOT_READY(), "render() called but no ad is loaded", null, 2, null);
            CloudXLogger.DefaultImpls.e$default(this.logger, cloudXError$default.getFormattedMessage(), null, 2, null);
            CloudXNativeAdListener cloudXNativeAdListener = this.nativeAdListener;
            if (cloudXNativeAdListener != null) {
                cloudXNativeAdListener.onNativeAdLoadFailed(this.adUnitId, cloudXError$default);
                return;
            }
            return;
        }
        CloudXAd dto = CXAdKt.toDto(nativeAdapterDelegate);
        if (!Intrinsics.areEqual(ad.getCom.unity3d.ads.core.domain.HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID java.lang.String(), dto.getCom.unity3d.ads.core.domain.HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID java.lang.String()) || !Intrinsics.areEqual(ad.getNetworkName(), dto.getNetworkName()) || ad.getRevenue() != dto.getRevenue()) {
            CloudXError cloudXError$default2 = CloudXErrorKt.toCloudXError$default(CloudXErrorCode.INSTANCE.getAD_NOT_READY(), "render() called with a stale or mismatched ad object", null, 2, null);
            CloudXLogger.DefaultImpls.e$default(this.logger, cloudXError$default2.getFormattedMessage(), null, 2, null);
            CloudXNativeAdListener cloudXNativeAdListener2 = this.nativeAdListener;
            if (cloudXNativeAdListener2 != null) {
                cloudXNativeAdListener2.onNativeAdLoadFailed(this.adUnitId, cloudXError$default2);
                return;
            }
            return;
        }
        CloudXNativeAd loadedNativeAd = nativeAdapterDelegate.getLoadedNativeAd();
        if (loadedNativeAd == null || !loadedNativeAd.isExpired()) {
            i(nativeAdapterDelegate, adView);
            return;
        }
        CloudXLogger.DefaultImpls.e$default(this.logger, CloudXErrorKt.toCloudXError$default(CloudXErrorCode.INSTANCE.getADAPTER_AD_EXPIRED(), "Native ad is expired and cannot be rendered", null, 2, null).getFormattedMessage(), null, 2, null);
        CloudXNativeAdListener cloudXNativeAdListener3 = this.nativeAdListener;
        if (cloudXNativeAdListener3 != null) {
            cloudXNativeAdListener3.onNativeAdExpired(dto);
        }
    }

    public final void setNativeAdListener(@Nullable CloudXNativeAdListener cloudXNativeAdListener) {
        this.nativeAdListener = cloudXNativeAdListener;
    }

    public final void setRevenueListener(@Nullable CloudXAdRevenueListener cloudXAdRevenueListener) {
        this.revenueListener = cloudXAdRevenueListener;
    }

    public /* synthetic */ NativeManager(String str, AdLoader adLoader, TimeProviderService timeProviderService, Flow flow, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, adLoader, (i & 4) != 0 ? TimeProviderServiceKt.TimeProviderService() : timeProviderService, (i & 8) != 0 ? AppLifecycleEventsKt.processLifecycleEvents() : flow);
    }
}
