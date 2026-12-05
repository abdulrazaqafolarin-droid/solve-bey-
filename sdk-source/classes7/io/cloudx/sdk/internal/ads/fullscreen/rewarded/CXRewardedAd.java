package io.cloudx.sdk.internal.ads.fullscreen.rewarded;

import android.app.Activity;
import com.tiktok.appevents.contents.TTContentsEventConstants;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import io.cloudx.sdk.CloudXAdFormat;
import io.cloudx.sdk.CloudXAdRevenueListener;
import io.cloudx.sdk.CloudXError;
import io.cloudx.sdk.CloudXErrorCode;
import io.cloudx.sdk.CloudXErrorKt;
import io.cloudx.sdk.CloudXLogger;
import io.cloudx.sdk.CloudXRewardedAd;
import io.cloudx.sdk.CloudXRewardedListener;
import io.cloudx.sdk.internal.CXLogger;
import io.cloudx.sdk.internal.CXSdk;
import io.cloudx.sdk.internal.CXSdkContext;
import io.cloudx.sdk.internal.UnloadedErrorCloudXAd;
import io.cloudx.sdk.internal.ads.PubBidRequestExtras;
import io.cloudx.sdk.internal.config.AdUnitValidatorKt;
import io.cloudx.sdk.internal.config.Config;
import io.cloudx.sdk.internal.initialization.InitializationState;
import io.cloudx.sdk.internal.util.CXResult;
import io.cloudx.sdk.internal.util.ThreadUtils;
import io.cloudx.sdk.internal.util.UtilsKt;
import java.util.concurrent.CancellationException;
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
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;

/* JADX INFO: compiled from: CXRewardedAd.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ+\u0010\u0012\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0014\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010&\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010*\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010.\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u00102\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R.\u0010:\u001a\u0004\u0018\u0001032\b\u0010\b\u001a\u0004\u0018\u0001038\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R.\u0010B\u001a\u0004\u0018\u00010;2\b\u0010\b\u001a\u0004\u0018\u00010;8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\u0014\u0010C\u001a\u00020'8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bC\u0010D¨\u0006E"}, d2 = {"Lio/cloudx/sdk/internal/ads/fullscreen/rewarded/CXRewardedAd;", "Lio/cloudx/sdk/CloudXRewardedAd;", "", HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID, "<init>", "(Ljava/lang/String;)V", "key", "", TTContentsEventConstants.Params.EVENT_PROPERTY_VALUE, "", "setExtraParameter", "(Ljava/lang/String;Ljava/lang/Object;)V", "load", "()V", "Landroid/app/Activity;", "activity", "placement", "customData", "show", "(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;)V", "destroy", "a", "Ljava/lang/String;", "Lio/cloudx/sdk/CloudXLogger;", "b", "Lio/cloudx/sdk/CloudXLogger;", "logger", "Lkotlinx/coroutines/CoroutineScope;", "c", "Lkotlinx/coroutines/CoroutineScope;", "scope", "Lkotlinx/coroutines/Job;", "d", "Lkotlinx/coroutines/Job;", "initJob", "Lio/cloudx/sdk/internal/ads/fullscreen/rewarded/RewardedManager;", "e", "Lio/cloudx/sdk/internal/ads/fullscreen/rewarded/RewardedManager;", "rewardedManager", "", "f", "Z", "isDestroyed", "Lio/cloudx/sdk/CloudXError;", "g", "Lio/cloudx/sdk/CloudXError;", "adUnitError", "Lio/cloudx/sdk/internal/ads/PubBidRequestExtras;", "h", "Lio/cloudx/sdk/internal/ads/PubBidRequestExtras;", "pubBidRequestExtras", "Lio/cloudx/sdk/CloudXRewardedListener;", "i", "Lio/cloudx/sdk/CloudXRewardedListener;", "getListener", "()Lio/cloudx/sdk/CloudXRewardedListener;", "setListener", "(Lio/cloudx/sdk/CloudXRewardedListener;)V", "listener", "Lio/cloudx/sdk/CloudXAdRevenueListener;", "j", "Lio/cloudx/sdk/CloudXAdRevenueListener;", "getRevenueListener", "()Lio/cloudx/sdk/CloudXAdRevenueListener;", "setRevenueListener", "(Lio/cloudx/sdk/CloudXAdRevenueListener;)V", "revenueListener", "isAdReady", "()Z", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CXRewardedAd implements CloudXRewardedAd {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String adUnitId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final CloudXLogger logger;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final CoroutineScope scope;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Job initJob;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    public RewardedManager rewardedManager;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public volatile boolean isDestroyed;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @Nullable
    public CloudXError adUnitError;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final PubBidRequestExtras pubBidRequestExtras;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @Nullable
    public CloudXRewardedListener listener;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @Nullable
    public CloudXAdRevenueListener revenueListener;

    /* JADX INFO: renamed from: io.cloudx.sdk.internal.ads.fullscreen.rewarded.CXRewardedAd$1, reason: invalid class name */
    /* JADX INFO: compiled from: CXRewardedAd.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.cloudx.sdk.internal.ads.fullscreen.rewarded.CXRewardedAd$1", f = "CXRewardedAd.kt", i = {}, l = {42}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nCXRewardedAd.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CXRewardedAd.kt\nio/cloudx/sdk/internal/ads/fullscreen/rewarded/CXRewardedAd$1\n+ 2 CXResult.kt\nio/cloudx/sdk/internal/util/CXResult\n*L\n1#1,163:1\n24#2,5:164\n*S KotlinDebug\n*F\n+ 1 CXRewardedAd.kt\nio/cloudx/sdk/internal/ads/fullscreen/rewarded/CXRewardedAd$1\n*L\n47#1:164,5\n*E\n"})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CXRewardedAd.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<InitializationState> initState = CXSdk.INSTANCE.getInstance().getInitState();
                CXRewardedAd$1$initState$1 cXRewardedAd$1$initState$1 = new CXRewardedAd$1$initState$1(null);
                this.label = 1;
                obj = FlowKt.first(initState, cXRewardedAd$1$initState$1, this);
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
            CXResult<Config.AdUnit.Rewarded> cXResultValidateRewardedAdUnit = AdUnitValidatorKt.validateRewardedAdUnit(sdkContext.getConfig(), CXRewardedAd.this.adUnitId);
            CXRewardedAd cXRewardedAd = CXRewardedAd.this;
            if (cXResultValidateRewardedAdUnit instanceof CXResult.Success) {
                RewardedManager rewardedManagerCreateRewardedManager = sdkContext.getRewardedManagerFactory().createRewardedManager((Config.AdUnit.Rewarded) ((CXResult.Success) cXResultValidateRewardedAdUnit).getValue(), new CXRewardedAd$1$1$1(cXRewardedAd.pubBidRequestExtras));
                rewardedManagerCreateRewardedManager.setListener(cXRewardedAd.getListener());
                rewardedManagerCreateRewardedManager.setRevenueListener(cXRewardedAd.getRevenueListener());
                cXRewardedAd.rewardedManager = rewardedManagerCreateRewardedManager;
            } else {
                if (!(cXResultValidateRewardedAdUnit instanceof CXResult.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                CloudXError error = ((CXResult.Failure) cXResultValidateRewardedAdUnit).getError();
                cXRewardedAd.adUnitError = error;
                CloudXLogger.DefaultImpls.e$default(cXRewardedAd.logger, error.getFormattedMessage(), null, 2, null);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: io.cloudx.sdk.internal.ads.fullscreen.rewarded.CXRewardedAd$load$2, reason: invalid class name */
    /* JADX INFO: compiled from: CXRewardedAd.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.cloudx.sdk.internal.ads.fullscreen.rewarded.CXRewardedAd$load$2", f = "CXRewardedAd.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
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
            return CXRewardedAd.this.new AnonymousClass2(this.$error, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            CloudXRewardedListener listener = CXRewardedAd.this.getListener();
            if (listener != null) {
                listener.onAdLoadFailed(CXRewardedAd.this.adUnitId, this.$error);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: io.cloudx.sdk.internal.ads.fullscreen.rewarded.CXRewardedAd$load$3, reason: invalid class name */
    /* JADX INFO: compiled from: CXRewardedAd.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.cloudx.sdk.internal.ads.fullscreen.rewarded.CXRewardedAd$load$3", f = "CXRewardedAd.kt", i = {}, l = {109}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CXRewardedAd.this.new AnonymousClass3(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Job job = CXRewardedAd.this.initJob;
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
            if (CXRewardedAd.this.isDestroyed) {
                return Unit.INSTANCE;
            }
            CloudXError cloudXError = CXRewardedAd.this.adUnitError;
            if (cloudXError != null) {
                CXRewardedAd cXRewardedAd = CXRewardedAd.this;
                CloudXRewardedListener listener = cXRewardedAd.getListener();
                if (listener != null) {
                    listener.onAdLoadFailed(cXRewardedAd.adUnitId, cloudXError);
                }
                return Unit.INSTANCE;
            }
            RewardedManager rewardedManager = CXRewardedAd.this.rewardedManager;
            if (rewardedManager != null) {
                rewardedManager.load();
            } else {
                CloudXError cloudXError$default = CloudXErrorKt.toCloudXError$default(CloudXErrorCode.INSTANCE.getINTERNAL_ERROR(), "RewardedManager unavailable after initialization", null, 2, null);
                CloudXLogger.DefaultImpls.e$default(CXRewardedAd.this.logger, cloudXError$default.getFormattedMessage(), null, 2, null);
                CloudXRewardedListener listener2 = CXRewardedAd.this.getListener();
                if (listener2 != null) {
                    listener2.onAdLoadFailed(CXRewardedAd.this.adUnitId, cloudXError$default);
                }
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: io.cloudx.sdk.internal.ads.fullscreen.rewarded.CXRewardedAd$show$2, reason: invalid class name */
    /* JADX INFO: compiled from: CXRewardedAd.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.cloudx.sdk.internal.ads.fullscreen.rewarded.CXRewardedAd$show$2", f = "CXRewardedAd.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ CloudXAdFormat $adFormat;
        final /* synthetic */ CloudXError $error;
        final /* synthetic */ String $placement;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(CloudXAdFormat cloudXAdFormat, String str, CloudXError cloudXError, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$adFormat = cloudXAdFormat;
            this.$placement = str;
            this.$error = cloudXError;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CXRewardedAd.this.new AnonymousClass2(this.$adFormat, this.$placement, this.$error, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            CloudXRewardedListener listener = CXRewardedAd.this.getListener();
            if (listener != null) {
                listener.onAdDisplayFailed(new UnloadedErrorCloudXAd(this.$adFormat, CXRewardedAd.this.adUnitId, this.$placement, null, null, 0.0d, 56, null), this.$error);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public CXRewardedAd(@NotNull String adUnitId) {
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        this.adUnitId = adUnitId;
        this.logger = CXLogger.INSTANCE.forAdUnit("CXRewardedAd", adUnitId);
        CoroutineScope coroutineScopeCreateMainScope = ThreadUtils.INSTANCE.createMainScope("CXRewardedAd");
        this.scope = coroutineScopeCreateMainScope;
        this.pubBidRequestExtras = new PubBidRequestExtras();
        this.initJob = BuildersKt.launch$default(coroutineScopeCreateMainScope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(null), 3, (Object) null);
    }

    @Override // io.cloudx.sdk.CloudXDestroyable
    public void destroy() {
        CloudXLogger.DefaultImpls.i$default(this.logger, "destroy()", null, 2, null);
        if (UtilsKt.guardDestroyed(this.isDestroyed, this.logger, "destroy")) {
            return;
        }
        this.isDestroyed = true;
        Job.DefaultImpls.cancel$default(this.initJob, (CancellationException) null, 1, (Object) null);
        CoroutineScopeKt.cancel$default(this.scope, (CancellationException) null, 1, (Object) null);
        setListener((CloudXRewardedListener) null);
        setRevenueListener(null);
        RewardedManager rewardedManager = this.rewardedManager;
        if (rewardedManager != null) {
            rewardedManager.destroy();
        }
        this.rewardedManager = null;
    }

    @Override // io.cloudx.sdk.CloudXFullscreenAd
    @Nullable
    public CloudXAdRevenueListener getRevenueListener() {
        return this.revenueListener;
    }

    @Override // io.cloudx.sdk.CloudXFullscreenAd
    public boolean isAdReady() {
        RewardedManager rewardedManager = this.rewardedManager;
        if (rewardedManager != null) {
            return rewardedManager.isAdReady();
        }
        return false;
    }

    @Override // io.cloudx.sdk.CloudXFullscreenAd
    public void load() {
        CloudXLogger.DefaultImpls.i$default(this.logger, "load()", null, 2, null);
        if (UtilsKt.guardDestroyed(this.isDestroyed, this.logger, "load")) {
            return;
        }
        CloudXError cloudXError = this.adUnitError;
        if (cloudXError != null) {
            BuildersKt.launch$default(this.scope, (CoroutineContext) null, (CoroutineStart) null, new CXRewardedAd$load$1$1(this, cloudXError, null), 3, (Object) null);
            return;
        }
        RewardedManager rewardedManager = this.rewardedManager;
        if (rewardedManager != null) {
            if (rewardedManager != null) {
                rewardedManager.load();
            }
        } else {
            if (!(CXSdk.INSTANCE.getInstance().getInitState().getValue() instanceof InitializationState.Uninitialized)) {
                BuildersKt.launch$default(this.scope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass3(null), 3, (Object) null);
                return;
            }
            CloudXError cloudXError$default = CloudXErrorKt.toCloudXError$default(CloudXErrorCode.INSTANCE.getNOT_INITIALIZED(), null, null, 3, null);
            CloudXLogger.DefaultImpls.e$default(this.logger, cloudXError$default.getFormattedMessage(), null, 2, null);
            BuildersKt.launch$default(this.scope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass2(cloudXError$default, null), 3, (Object) null);
        }
    }

    @Override // io.cloudx.sdk.CloudXFullscreenAd
    public void setExtraParameter(@NotNull String key, @Nullable Object value) throws JSONException {
        Intrinsics.checkNotNullParameter(key, "key");
        this.pubBidRequestExtras.set(key, value);
    }

    @Override // io.cloudx.sdk.CloudXFullscreenAd
    public void setRevenueListener(@Nullable CloudXAdRevenueListener cloudXAdRevenueListener) {
        this.revenueListener = cloudXAdRevenueListener;
        RewardedManager rewardedManager = this.rewardedManager;
        if (rewardedManager != null) {
            rewardedManager.setRevenueListener(cloudXAdRevenueListener);
        }
    }

    @Override // io.cloudx.sdk.CloudXFullscreenAd
    public void show(@NotNull Activity activity) {
        CloudXRewardedAd.DefaultImpls.show(this, activity);
    }

    @Override // io.cloudx.sdk.CloudXFullscreenAd
    @Nullable
    public CloudXRewardedListener getListener() {
        return this.listener;
    }

    @Override // io.cloudx.sdk.CloudXFullscreenAd
    public void setListener(@Nullable CloudXRewardedListener cloudXRewardedListener) {
        this.listener = cloudXRewardedListener;
        RewardedManager rewardedManager = this.rewardedManager;
        if (rewardedManager != null) {
            rewardedManager.setListener(cloudXRewardedListener);
        }
    }

    @Override // io.cloudx.sdk.CloudXFullscreenAd
    public void show(@NotNull Activity activity, @Nullable String str) {
        CloudXRewardedAd.DefaultImpls.show(this, activity, str);
    }

    @Override // io.cloudx.sdk.CloudXFullscreenAd
    public void show(@NotNull Activity activity, @Nullable String placement, @Nullable String customData) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        CloudXLogger.DefaultImpls.i$default(this.logger, "show(activity)", null, 2, null);
        CloudXAdFormat rewarded = CloudXAdFormat.INSTANCE.getREWARDED();
        if (UtilsKt.guardDestroyed(this.isDestroyed, this.logger, "show")) {
            return;
        }
        CloudXError cloudXError = this.adUnitError;
        if (cloudXError != null) {
            BuildersKt.launch$default(this.scope, (CoroutineContext) null, (CoroutineStart) null, new CXRewardedAd$show$1$1(this, rewarded, placement, cloudXError, null), 3, (Object) null);
            return;
        }
        RewardedManager rewardedManager = this.rewardedManager;
        if (rewardedManager != null) {
            if (rewardedManager != null) {
                rewardedManager.show(activity, placement, customData);
            }
        } else {
            if (CXSdk.INSTANCE.getInstance().getInitState().getValue() instanceof InitializationState.Initialized) {
                return;
            }
            CloudXError cloudXError$default = CloudXErrorKt.toCloudXError$default(CloudXErrorCode.INSTANCE.getNOT_INITIALIZED(), null, null, 3, null);
            CloudXLogger.DefaultImpls.e$default(this.logger, cloudXError$default.getFormattedMessage(), null, 2, null);
            BuildersKt.launch$default(this.scope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass2(rewarded, placement, cloudXError$default, null), 3, (Object) null);
        }
    }
}
