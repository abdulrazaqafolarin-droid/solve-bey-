package io.cloudx.sdk.internal.ads.fullscreen;

import android.app.Activity;
import com.tiktok.appevents.contents.TTContentsEventConstants;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.ads.metadata.MediationMetaData;
import com.vungle.ads.internal.presenter.MRAIDPresenter;
import com.vungle.ads.internal.protos.Sdk;
import io.cloudx.sdk.CloudXAd;
import io.cloudx.sdk.CloudXAdFormat;
import io.cloudx.sdk.CloudXAdRevenueListener;
import io.cloudx.sdk.CloudXError;
import io.cloudx.sdk.CloudXErrorCode;
import io.cloudx.sdk.CloudXErrorKt;
import io.cloudx.sdk.CloudXFullscreenAd;
import io.cloudx.sdk.CloudXFullscreenAdListener;
import io.cloudx.sdk.CloudXLogger;
import io.cloudx.sdk.internal.CXAdKt;
import io.cloudx.sdk.internal.CXLogger;
import io.cloudx.sdk.internal.ads.AdLoader;
import io.cloudx.sdk.internal.ads.fullscreen.FullscreenAdAdapterDelegate;
import io.cloudx.sdk.internal.telemetry.TelemetryErrorKt;
import io.cloudx.sdk.internal.telemetry.TelemetryMetric;
import io.cloudx.sdk.internal.telemetry.TelemetryMetricsCollector;
import io.cloudx.sdk.internal.util.CXResult;
import io.cloudx.sdk.internal.util.ThreadUtils;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: FullscreenAdManager.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0000\u0018\u0000*\u000e\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u00028\u00010\u0001*\u0004\b\u0001\u0010\u00032\b\u0012\u0004\u0012\u00020\u00050\u0004B]\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b\u0012.\u0010\u0014\u001a*\u0012\u0004\u0012\u00028\u0001\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00120\r¢\u0006\u0002\b\u0013¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0017\u001a\u00020\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ+\u0010#\u001a\u00020\u001a2\u0006\u0010 \u001a\u00020\u001f2\b\u0010!\u001a\u0004\u0018\u00010\u00062\b\u0010\"\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u001aH\u0016¢\u0006\u0004\b%\u0010\u001eJ:\u0010'\u001a\u00020\u001a2\f\u0010&\u001a\b\u0012\u0004\u0012\u00028\u00010\u00012\u0006\u0010 \u001a\u00020\u001f2\b\u0010!\u001a\u0004\u0018\u00010\u00062\b\u0010\"\u001a\u0004\u0018\u00010\u0006H\u0082@¢\u0006\u0004\b'\u0010(J\u001b\u0010+\u001a\u00020\u001a2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010)H\u0002¢\u0006\u0004\b+\u0010,J\u001b\u0010-\u001a\u00020\u001a2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010)H\u0002¢\u0006\u0004\b-\u0010,J\u000f\u0010.\u001a\u00020\u001aH\u0002¢\u0006\u0004\b.\u0010\u001eR\u0014\u0010\b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u00100R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R<\u0010\u0014\u001a*\u0012\u0004\u0012\u00028\u0001\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00120\r¢\u0006\u0002\b\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u00103R\u0014\u00107\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u0010:\u001a\u0002088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u00109R\u0018\u0010>\u001a\u0004\u0018\u00010;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u001e\u0010A\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0018\u0010C\u001a\u0004\u0018\u00010;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010=R\u0014\u0010G\u001a\u00020D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010K\u001a\u00020H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR$\u0010R\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR$\u0010Z\u001a\u0004\u0018\u00010S8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR\u0014\u0010\\\u001a\u00020[8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\\\u0010]¨\u0006^"}, d2 = {"Lio/cloudx/sdk/internal/ads/fullscreen/FullscreenAdManager;", "Lio/cloudx/sdk/internal/ads/fullscreen/FullscreenAdAdapterDelegate;", "Delegate", "DelegateEvent", "Lio/cloudx/sdk/CloudXFullscreenAd;", "Lio/cloudx/sdk/CloudXFullscreenAdListener;", "", "tag", HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID, "Lio/cloudx/sdk/CloudXAdFormat;", "adFormat", "Lio/cloudx/sdk/internal/ads/AdLoader;", "adLoader", "Lkotlin/Function2;", "Lio/cloudx/sdk/CloudXAd;", "Lkotlin/ParameterName;", MediationMetaData.KEY_NAME, "cloudXAd", "Lio/cloudx/sdk/internal/ads/fullscreen/FullscreenAdEvent;", "Lkotlin/ExtensionFunctionType;", "tryHandleCurrentEvent", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lio/cloudx/sdk/CloudXAdFormat;Lio/cloudx/sdk/internal/ads/AdLoader;Lkotlin/jvm/functions/Function2;)V", "key", "", TTContentsEventConstants.Params.EVENT_PROPERTY_VALUE, "", "setExtraParameter", "(Ljava/lang/String;Ljava/lang/Object;)V", "load", "()V", "Landroid/app/Activity;", "activity", "placement", "customData", "show", "(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;)V", "destroy", "ad", "f", "(Lio/cloudx/sdk/internal/ads/fullscreen/FullscreenAdAdapterDelegate;Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/cloudx/sdk/CloudXError;", MRAIDPresenter.ERROR, "b", "(Lio/cloudx/sdk/CloudXError;)V", "d", "a", "Ljava/lang/String;", "Lio/cloudx/sdk/CloudXAdFormat;", "c", "Lio/cloudx/sdk/internal/ads/AdLoader;", "Lkotlin/jvm/functions/Function2;", "Lio/cloudx/sdk/CloudXLogger;", "e", "Lio/cloudx/sdk/CloudXLogger;", "logger", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlinx/coroutines/CoroutineScope;", "scope", "Lkotlinx/coroutines/Job;", "g", "Lkotlinx/coroutines/Job;", "lastLoadJob", "h", "Lio/cloudx/sdk/internal/ads/fullscreen/FullscreenAdAdapterDelegate;", "lastLoadedAd", "i", "lastShowJob", "Ljava/util/concurrent/atomic/AtomicLong;", "j", "Ljava/util/concurrent/atomic/AtomicLong;", "loadStartTimeMs", "", "k", "J", "showStartTimeMs", "l", "Lio/cloudx/sdk/CloudXFullscreenAdListener;", "getListener", "()Lio/cloudx/sdk/CloudXFullscreenAdListener;", "setListener", "(Lio/cloudx/sdk/CloudXFullscreenAdListener;)V", "listener", "Lio/cloudx/sdk/CloudXAdRevenueListener;", "m", "Lio/cloudx/sdk/CloudXAdRevenueListener;", "getRevenueListener", "()Lio/cloudx/sdk/CloudXAdRevenueListener;", "setRevenueListener", "(Lio/cloudx/sdk/CloudXAdRevenueListener;)V", "revenueListener", "", "isAdReady", "()Z", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FullscreenAdManager<Delegate extends FullscreenAdAdapterDelegate<DelegateEvent>, DelegateEvent> implements CloudXFullscreenAd<CloudXFullscreenAdListener> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String adUnitId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final CloudXAdFormat adFormat;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final AdLoader<Delegate> adLoader;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Function2<DelegateEvent, CloudXAd, FullscreenAdEvent> tryHandleCurrentEvent;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final CloudXLogger logger;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final CoroutineScope scope;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @Nullable
    public Job lastLoadJob;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @Nullable
    public FullscreenAdAdapterDelegate<DelegateEvent> lastLoadedAd;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @Nullable
    public Job lastShowJob;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final AtomicLong loadStartTimeMs;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public long showStartTimeMs;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @Nullable
    public CloudXFullscreenAdListener listener;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @Nullable
    public CloudXAdRevenueListener revenueListener;

    /* JADX INFO: renamed from: io.cloudx.sdk.internal.ads.fullscreen.FullscreenAdManager$load$1, reason: invalid class name */
    /* JADX INFO: compiled from: FullscreenAdManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.cloudx.sdk.internal.ads.fullscreen.FullscreenAdManager$load$1", f = "FullscreenAdManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ FullscreenAdManager<Delegate, DelegateEvent> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(FullscreenAdManager<Delegate, DelegateEvent> fullscreenAdManager, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = fullscreenAdManager;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            CloudXFullscreenAdListener listener = this.this$0.getListener();
            if (listener != null) {
                listener.onAdLoadFailed(this.this$0.adUnitId, CloudXErrorKt.toCloudXError$default(CloudXErrorCode.INSTANCE.getLOAD_NOT_ALLOWED_WHILE_SHOWING(), null, null, 3, null));
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: io.cloudx.sdk.internal.ads.fullscreen.FullscreenAdManager$load$3, reason: invalid class name */
    /* JADX INFO: compiled from: FullscreenAdManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.cloudx.sdk.internal.ads.fullscreen.FullscreenAdManager$load$3", f = "FullscreenAdManager.kt", i = {}, l = {103}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nFullscreenAdManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FullscreenAdManager.kt\nio/cloudx/sdk/internal/ads/fullscreen/FullscreenAdManager$load$3\n+ 2 CXResult.kt\nio/cloudx/sdk/internal/util/CXResult\n*L\n1#1,284:1\n24#2,5:285\n*S KotlinDebug\n*F\n+ 1 FullscreenAdManager.kt\nio/cloudx/sdk/internal/ads/fullscreen/FullscreenAdManager$load$3\n*L\n103#1:285,5\n*E\n"})
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ FullscreenAdManager<Delegate, DelegateEvent> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(FullscreenAdManager<Delegate, DelegateEvent> fullscreenAdManager, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.this$0 = fullscreenAdManager;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    AdLoader adLoader = this.this$0.adLoader;
                    long j = this.this$0.loadStartTimeMs.get();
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
                FullscreenAdManager<Delegate, DelegateEvent> fullscreenAdManager = this.this$0;
                if (cXResult instanceof CXResult.Success) {
                    FullscreenAdAdapterDelegate fullscreenAdAdapterDelegate = (FullscreenAdAdapterDelegate) ((CXResult.Success) cXResult).getValue();
                    CloudXLogger.DefaultImpls.i$default(fullscreenAdManager.logger, "Ad loaded successfully", null, 2, null);
                    fullscreenAdManager.lastLoadedAd = fullscreenAdAdapterDelegate;
                    FullscreenAdManager.c(fullscreenAdManager, null, 1, null);
                    CloudXFullscreenAdListener listener = fullscreenAdManager.getListener();
                    if (listener != null) {
                        listener.onAdLoaded(CXAdKt.toDto(fullscreenAdAdapterDelegate));
                    }
                } else {
                    if (!(cXResult instanceof CXResult.Failure)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    CloudXError error = ((CXResult.Failure) cXResult).getError();
                    fullscreenAdManager.logger.e("Ad load failed: " + error.getFormattedMessage(), error.getCause());
                    fullscreenAdManager.b(error);
                    CloudXFullscreenAdListener listener2 = fullscreenAdManager.getListener();
                    if (listener2 != null) {
                        listener2.onAdLoadFailed(fullscreenAdManager.adUnitId, error);
                    }
                }
            } catch (CancellationException e) {
                throw e;
            } catch (Exception e2) {
                this.this$0.logger.e("Unexpected error during ad load", e2);
                CloudXError cloudXError = CloudXErrorKt.toCloudXError(e2);
                this.this$0.b(cloudXError);
                CloudXFullscreenAdListener listener3 = this.this$0.getListener();
                if (listener3 != null) {
                    listener3.onAdLoadFailed(this.this$0.adUnitId, cloudXError);
                }
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: io.cloudx.sdk.internal.ads.fullscreen.FullscreenAdManager$show$1, reason: invalid class name */
    /* JADX INFO: compiled from: FullscreenAdManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.cloudx.sdk.internal.ads.fullscreen.FullscreenAdManager$show$1", f = "FullscreenAdManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ FullscreenAdAdapterDelegate<DelegateEvent> $ad;
        int label;
        final /* synthetic */ FullscreenAdManager<Delegate, DelegateEvent> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(FullscreenAdManager<Delegate, DelegateEvent> fullscreenAdManager, FullscreenAdAdapterDelegate<DelegateEvent> fullscreenAdAdapterDelegate, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = fullscreenAdManager;
            this.$ad = fullscreenAdAdapterDelegate;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$ad, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            CloudXFullscreenAdListener listener = this.this$0.getListener();
            if (listener != null) {
                listener.onAdDisplayFailed(CXAdKt.toDto(this.$ad), CloudXErrorKt.toCloudXError$default(CloudXErrorCode.INSTANCE.getAD_ALREADY_SHOWING(), null, null, 3, null));
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: io.cloudx.sdk.internal.ads.fullscreen.FullscreenAdManager$show$2, reason: invalid class name */
    /* JADX INFO: compiled from: FullscreenAdManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.cloudx.sdk.internal.ads.fullscreen.FullscreenAdManager$show$2", f = "FullscreenAdManager.kt", i = {}, l = {159}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Activity $activity;
        final /* synthetic */ FullscreenAdAdapterDelegate<DelegateEvent> $ad;
        final /* synthetic */ String $customData;
        final /* synthetic */ String $placement;
        int label;
        final /* synthetic */ FullscreenAdManager<Delegate, DelegateEvent> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(FullscreenAdManager<Delegate, DelegateEvent> fullscreenAdManager, FullscreenAdAdapterDelegate<DelegateEvent> fullscreenAdAdapterDelegate, Activity activity, String str, String str2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = fullscreenAdManager;
            this.$ad = fullscreenAdAdapterDelegate;
            this.$activity = activity;
            this.$placement = str;
            this.$customData = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, this.$ad, this.$activity, this.$placement, this.$customData, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    FullscreenAdManager<Delegate, DelegateEvent> fullscreenAdManager = this.this$0;
                    FullscreenAdAdapterDelegate<DelegateEvent> fullscreenAdAdapterDelegate = this.$ad;
                    Activity activity = this.$activity;
                    String str = this.$placement;
                    String str2 = this.$customData;
                    this.label = 1;
                    if (fullscreenAdManager.f(fullscreenAdAdapterDelegate, activity, str, str2, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                this.this$0.a();
                return Unit.INSTANCE;
            } catch (Throwable th) {
                this.this$0.a();
                throw th;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: io.cloudx.sdk.internal.ads.fullscreen.FullscreenAdManager$show$4, reason: invalid class name */
    /* JADX INFO: compiled from: FullscreenAdManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.cloudx.sdk.internal.ads.fullscreen.FullscreenAdManager$show$4", f = "FullscreenAdManager.kt", i = {0, 0}, l = {Sdk.SDKError.Reason.STALE_CACHED_RESPONSE_VALUE}, m = "invokeSuspend", n = {"eventJob", "errorJob"}, s = {"L$0", "L$1"})
    public static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Activity $activity;
        final /* synthetic */ FullscreenAdAdapterDelegate<DelegateEvent> $ad;
        final /* synthetic */ String $customData;
        final /* synthetic */ String $placement;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ FullscreenAdManager<Delegate, DelegateEvent> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(FullscreenAdAdapterDelegate<DelegateEvent> fullscreenAdAdapterDelegate, Activity activity, String str, String str2, FullscreenAdManager<Delegate, DelegateEvent> fullscreenAdManager, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.$ad = fullscreenAdAdapterDelegate;
            this.$activity = activity;
            this.$placement = str;
            this.$customData = str2;
            this.this$0 = fullscreenAdManager;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass4 anonymousClass4 = new AnonymousClass4(this.$ad, this.$activity, this.$placement, this.$customData, this.this$0, continuation);
            anonymousClass4.L$0 = obj;
            return anonymousClass4;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Job job;
            Job job2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                CompletableDeferred completableDeferredCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default((Job) null, 1, (Object) null);
                Job jobLaunch$default = BuildersKt.launch$default(coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new FullscreenAdManager$show$4$eventJob$1(this.$ad, this.this$0, completableDeferredCompletableDeferred$default, null), 3, (Object) null);
                Job jobLaunch$default2 = BuildersKt.launch$default(coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new FullscreenAdManager$show$4$errorJob$1(this.$ad, this.this$0, completableDeferredCompletableDeferred$default, null), 3, (Object) null);
                try {
                    this.$ad.show(this.$activity, this.$placement, this.$customData);
                } catch (CancellationException e) {
                    throw e;
                } catch (Exception e2) {
                    this.this$0.logger.e("Unexpected exception from adapter show()", e2);
                    this.this$0.a();
                    CloudXError cloudXError = CloudXErrorKt.toCloudXError(e2);
                    this.this$0.d(cloudXError);
                    CloudXFullscreenAdListener listener = this.this$0.getListener();
                    if (listener != null) {
                        listener.onAdDisplayFailed(CXAdKt.toDto(this.$ad), cloudXError);
                    }
                    completableDeferredCompletableDeferred$default.complete(Unit.INSTANCE);
                }
                this.L$0 = jobLaunch$default;
                this.L$1 = jobLaunch$default2;
                this.label = 1;
                if (completableDeferredCompletableDeferred$default.await(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                job = jobLaunch$default2;
                job2 = jobLaunch$default;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                job = (Job) this.L$1;
                job2 = (Job) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FullscreenAdManager(@NotNull String tag, @NotNull String adUnitId, @NotNull CloudXAdFormat adFormat, @NotNull AdLoader<Delegate> adLoader, @NotNull Function2<? super DelegateEvent, ? super CloudXAd, ? extends FullscreenAdEvent> tryHandleCurrentEvent) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        Intrinsics.checkNotNullParameter(adFormat, "adFormat");
        Intrinsics.checkNotNullParameter(adLoader, "adLoader");
        Intrinsics.checkNotNullParameter(tryHandleCurrentEvent, "tryHandleCurrentEvent");
        this.adUnitId = adUnitId;
        this.adFormat = adFormat;
        this.adLoader = adLoader;
        this.tryHandleCurrentEvent = tryHandleCurrentEvent;
        this.logger = CXLogger.INSTANCE.forAdUnit(tag, adUnitId);
        this.scope = ThreadUtils.INSTANCE.createMainScope(tag);
        this.loadStartTimeMs = new AtomicLong(0L);
    }

    public static /* synthetic */ void c(FullscreenAdManager fullscreenAdManager, CloudXError cloudXError, int i, Object obj) {
        if ((i & 1) != 0) {
            cloudXError = null;
        }
        fullscreenAdManager.b(cloudXError);
    }

    public static /* synthetic */ void e(FullscreenAdManager fullscreenAdManager, CloudXError cloudXError, int i, Object obj) {
        if ((i & 1) != 0) {
            cloudXError = null;
        }
        fullscreenAdManager.d(cloudXError);
    }

    public final void a() {
        this.adLoader.clearAuctionDedup();
        FullscreenAdAdapterDelegate<DelegateEvent> fullscreenAdAdapterDelegate = this.lastLoadedAd;
        if (fullscreenAdAdapterDelegate != null) {
            fullscreenAdAdapterDelegate.destroy();
        }
        this.lastLoadedAd = null;
    }

    public final void b(CloudXError error) {
        long andSet = this.loadStartTimeMs.getAndSet(0L);
        if (andSet > 0) {
            AdLoader.AuctionSnapshot lastAuctionSnapshot = this.adLoader.getLastAuctionSnapshot();
            TelemetryMetricsCollector.INSTANCE.getInstance().track(new TelemetryMetric.MethodLoad(System.currentTimeMillis() - andSet, lastAuctionSnapshot.getContext(), lastAuctionSnapshot.getTelemetryPayload(), error != null ? TelemetryErrorKt.toTelemetryError(error) : null));
        }
    }

    public final void d(CloudXError error) {
        long j = this.showStartTimeMs;
        if (j > 0) {
            this.showStartTimeMs = 0L;
            AdLoader.AuctionSnapshot lastAuctionSnapshot = this.adLoader.getLastAuctionSnapshot();
            TelemetryMetricsCollector.INSTANCE.getInstance().track(new TelemetryMetric.MethodShow(System.currentTimeMillis() - j, lastAuctionSnapshot.getContext(), lastAuctionSnapshot.getTelemetryPayload(), error != null ? TelemetryErrorKt.toTelemetryError(error) : null));
        }
    }

    @Override // io.cloudx.sdk.CloudXDestroyable
    public void destroy() {
        a();
        setListener(null);
        setRevenueListener(null);
        CoroutineScopeKt.cancel$default(this.scope, (CancellationException) null, 1, (Object) null);
    }

    public final Object f(FullscreenAdAdapterDelegate<DelegateEvent> fullscreenAdAdapterDelegate, Activity activity, String str, String str2, Continuation<? super Unit> continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new AnonymousClass4(fullscreenAdAdapterDelegate, activity, str, str2, this, null), continuation);
        return objCoroutineScope == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
    }

    @Override // io.cloudx.sdk.CloudXFullscreenAd
    @Nullable
    public CloudXFullscreenAdListener getListener() {
        return this.listener;
    }

    @Override // io.cloudx.sdk.CloudXFullscreenAd
    @Nullable
    public CloudXAdRevenueListener getRevenueListener() {
        return this.revenueListener;
    }

    @Override // io.cloudx.sdk.CloudXFullscreenAd
    public boolean isAdReady() {
        FullscreenAdAdapterDelegate<DelegateEvent> fullscreenAdAdapterDelegate = this.lastLoadedAd;
        return (fullscreenAdAdapterDelegate == null || !fullscreenAdAdapterDelegate.isAdReady() || FullscreenAdManagerKt.a(this.lastShowJob)) ? false : true;
    }

    @Override // io.cloudx.sdk.CloudXFullscreenAd
    public void load() {
        this.loadStartTimeMs.compareAndSet(0L, System.currentTimeMillis());
        if (FullscreenAdManagerKt.a(this.lastLoadJob)) {
            CloudXLogger.DefaultImpls.w$default(this.logger, "Ad already loading", null, 2, null);
            return;
        }
        if (FullscreenAdManagerKt.a(this.lastShowJob)) {
            CloudXLogger.DefaultImpls.w$default(this.logger, "Cannot load while another ad is currently being displayed", null, 2, null);
            this.loadStartTimeMs.set(0L);
            BuildersKt.launch$default(this.scope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(this, null), 3, (Object) null);
            return;
        }
        FullscreenAdAdapterDelegate<DelegateEvent> fullscreenAdAdapterDelegate = this.lastLoadedAd;
        if (fullscreenAdAdapterDelegate != null) {
            if (fullscreenAdAdapterDelegate.isAdReady()) {
                CloudXLogger.DefaultImpls.w$default(this.logger, "Ad already loaded", null, 2, null);
                c(this, null, 1, null);
                BuildersKt.launch$default(this.scope, (CoroutineContext) null, (CoroutineStart) null, new FullscreenAdManager$load$2$1(this, fullscreenAdAdapterDelegate, null), 3, (Object) null);
                return;
            }
            CloudXLogger.DefaultImpls.i$default(this.logger, "Discarding stale loaded ad before reloading", null, 2, null);
            a();
        }
        CloudXLogger.DefaultImpls.i$default(this.logger, "Starting ad load", null, 2, null);
        this.lastLoadJob = BuildersKt.launch$default(this.scope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass3(this, null), 3, (Object) null);
    }

    @Override // io.cloudx.sdk.CloudXFullscreenAd
    public void setExtraParameter(@NotNull String key, @Nullable Object value) {
        Intrinsics.checkNotNullParameter(key, "key");
    }

    @Override // io.cloudx.sdk.CloudXFullscreenAd
    public void setListener(@Nullable CloudXFullscreenAdListener cloudXFullscreenAdListener) {
        this.listener = cloudXFullscreenAdListener;
    }

    @Override // io.cloudx.sdk.CloudXFullscreenAd
    public void setRevenueListener(@Nullable CloudXAdRevenueListener cloudXAdRevenueListener) {
        this.revenueListener = cloudXAdRevenueListener;
    }

    @Override // io.cloudx.sdk.CloudXFullscreenAd
    public void show(@NotNull Activity activity) {
        CloudXFullscreenAd.DefaultImpls.show(this, activity);
    }

    @Override // io.cloudx.sdk.CloudXFullscreenAd
    public void show(@NotNull Activity activity, @Nullable String str) {
        CloudXFullscreenAd.DefaultImpls.show(this, activity, str);
    }

    @Override // io.cloudx.sdk.CloudXFullscreenAd
    public void show(@NotNull Activity activity, @Nullable String placement, @Nullable String customData) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        FullscreenAdAdapterDelegate<DelegateEvent> fullscreenAdAdapterDelegate = this.lastLoadedAd;
        if (fullscreenAdAdapterDelegate != null) {
            if (FullscreenAdManagerKt.a(this.lastShowJob)) {
                CloudXLogger.DefaultImpls.w$default(this.logger, "Ad already displaying", null, 2, null);
                BuildersKt.launch$default(this.scope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(this, fullscreenAdAdapterDelegate, null), 3, (Object) null);
                return;
            } else {
                this.showStartTimeMs = System.currentTimeMillis();
                this.lastShowJob = BuildersKt.launch$default(this.scope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass2(this, fullscreenAdAdapterDelegate, activity, placement, customData, null), 3, (Object) null);
                return;
            }
        }
        CloudXLogger.DefaultImpls.w$default(this.logger, "Ad not loaded", null, 2, null);
        BuildersKt.launch$default(this.scope, (CoroutineContext) null, (CoroutineStart) null, new FullscreenAdManager$show$ad$1$1(this, placement, null), 3, (Object) null);
    }
}
