package io.cloudx.sdk.internal.ads.nativead;

import com.tiktok.appevents.contents.TTContentsEventConstants;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import io.cloudx.sdk.CloudXAd;
import io.cloudx.sdk.CloudXAdRevenueListener;
import io.cloudx.sdk.CloudXError;
import io.cloudx.sdk.CloudXErrorCode;
import io.cloudx.sdk.CloudXErrorKt;
import io.cloudx.sdk.CloudXLogger;
import io.cloudx.sdk.CloudXNativeAdListener;
import io.cloudx.sdk.CloudXNativeAdLoader;
import io.cloudx.sdk.CloudXNativeAdView;
import io.cloudx.sdk.internal.CXLogger;
import io.cloudx.sdk.internal.CXSdk;
import io.cloudx.sdk.internal.CXSdkContext;
import io.cloudx.sdk.internal.ads.PubBidRequestExtras;
import io.cloudx.sdk.internal.config.AdUnitValidatorKt;
import io.cloudx.sdk.internal.config.Config;
import io.cloudx.sdk.internal.initialization.InitializationState;
import io.cloudx.sdk.internal.util.CXResult;
import io.cloudx.sdk.internal.util.ThreadUtils;
import io.cloudx.sdk.internal.util.UtilsKt;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;

/* JADX INFO: compiled from: CXNativeAdLoader.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u0000 _2\u00020\u0001:\u0001_B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u001f\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\fJ\u0019\u0010\u0014\u001a\u00020\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0014\u0010\u0005J\u0019\u0010\u0016\u001a\u00020\b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0016\u0010\u0005J!\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u001c\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u001c\u0010\u001bJ\u001b\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00180\u001dH\u0000¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010!R\u0014\u0010%\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010)\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010-\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u00101\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00105\u001a\u0002028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u00109\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010!R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010!R\u0014\u0010?\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R \u0010C\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00180@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\"\u0010E\u001a\u0002028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bD\u00104\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\"\u0010J\u001a\u0002028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bI\u00104\u001a\u0004\bJ\u0010F\"\u0004\bK\u0010HR\"\u0010M\u001a\u0002028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bL\u00104\u001a\u0004\bM\u0010F\"\u0004\bN\u0010HR.\u0010V\u001a\u0004\u0018\u00010O2\b\u0010\u0019\u001a\u0004\u0018\u00010O8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR.\u0010^\u001a\u0004\u0018\u00010W2\b\u0010\u0019\u001a\u0004\u0018\u00010W8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]¨\u0006`"}, d2 = {"Lio/cloudx/sdk/internal/ads/nativead/CXNativeAdLoader;", "Lio/cloudx/sdk/CloudXNativeAdLoader;", "", HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID, "<init>", "(Ljava/lang/String;)V", "Lio/cloudx/sdk/CloudXNativeAdView;", "adView", "", "a", "(Lio/cloudx/sdk/CloudXNativeAdView;)V", "loadAd", "()V", "Lio/cloudx/sdk/CloudXAd;", "ad", "render", "(Lio/cloudx/sdk/CloudXNativeAdView;Lio/cloudx/sdk/CloudXAd;)V", "destroy", "(Lio/cloudx/sdk/CloudXAd;)V", "placement", "setPlacement", "customData", "setCustomData", "key", "", TTContentsEventConstants.Params.EVENT_PROPERTY_VALUE, "setExtraParameter", "(Ljava/lang/String;Ljava/lang/Object;)V", "setLocalExtraParameter", "", "buildAdapterLocalExtras$sdk_release", "()Ljava/util/Map;", "buildAdapterLocalExtras", "Ljava/lang/String;", "Lio/cloudx/sdk/CloudXLogger;", "b", "Lio/cloudx/sdk/CloudXLogger;", "logger", "Lkotlinx/coroutines/CoroutineScope;", "c", "Lkotlinx/coroutines/CoroutineScope;", "scope", "Lkotlinx/coroutines/Job;", "d", "Lkotlinx/coroutines/Job;", "initJob", "Lio/cloudx/sdk/internal/ads/nativead/NativeManager;", "e", "Lio/cloudx/sdk/internal/ads/nativead/NativeManager;", "nativeManager", "", "f", "Z", "isDestroyed", "Lio/cloudx/sdk/CloudXError;", "g", "Lio/cloudx/sdk/CloudXError;", "adUnitError", "h", "i", "Lio/cloudx/sdk/internal/ads/PubBidRequestExtras;", "j", "Lio/cloudx/sdk/internal/ads/PubBidRequestExtras;", "pubBidRequestExtras", "Ljava/util/concurrent/ConcurrentHashMap;", "k", "Ljava/util/concurrent/ConcurrentHashMap;", "adapterLocalExtras", "l", "isVideoFullScreenDisabled", "()Z", "setVideoFullScreenDisabled", "(Z)V", "m", "isStartVideoUnmuted", "setStartVideoUnmuted", "n", "isVideoMediaControlsHidden", "setVideoMediaControlsHidden", "Lio/cloudx/sdk/CloudXNativeAdListener;", "o", "Lio/cloudx/sdk/CloudXNativeAdListener;", "getNativeAdListener", "()Lio/cloudx/sdk/CloudXNativeAdListener;", "setNativeAdListener", "(Lio/cloudx/sdk/CloudXNativeAdListener;)V", "nativeAdListener", "Lio/cloudx/sdk/CloudXAdRevenueListener;", "p", "Lio/cloudx/sdk/CloudXAdRevenueListener;", "getRevenueListener", "()Lio/cloudx/sdk/CloudXAdRevenueListener;", "setRevenueListener", "(Lio/cloudx/sdk/CloudXAdRevenueListener;)V", "revenueListener", "Companion", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CXNativeAdLoader implements CloudXNativeAdLoader {

    @NotNull
    public static final String KEY_START_VIDEO_UNMUTED = "video_start_unmuted";

    @NotNull
    public static final String KEY_VIDEO_FULLSCREEN_DISABLED = "video_disable_fullscreen";

    @NotNull
    public static final String KEY_VIDEO_MEDIA_CONTROLS_HIDDEN = "video_hide_media_controls";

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
    public NativeManager nativeManager;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public volatile boolean isDestroyed;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @Nullable
    public CloudXError adUnitError;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @Nullable
    public String placement;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @Nullable
    public String customData;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final PubBidRequestExtras pubBidRequestExtras;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final ConcurrentHashMap<String, Object> adapterLocalExtras;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public volatile boolean isVideoFullScreenDisabled;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public volatile boolean isStartVideoUnmuted;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public volatile boolean isVideoMediaControlsHidden;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @Nullable
    public CloudXNativeAdListener nativeAdListener;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    @Nullable
    public CloudXAdRevenueListener revenueListener;

    /* JADX INFO: renamed from: io.cloudx.sdk.internal.ads.nativead.CXNativeAdLoader$1, reason: invalid class name */
    /* JADX INFO: compiled from: CXNativeAdLoader.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.cloudx.sdk.internal.ads.nativead.CXNativeAdLoader$1", f = "CXNativeAdLoader.kt", i = {}, l = {65}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nCXNativeAdLoader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CXNativeAdLoader.kt\nio/cloudx/sdk/internal/ads/nativead/CXNativeAdLoader$1\n+ 2 CXResult.kt\nio/cloudx/sdk/internal/util/CXResult\n*L\n1#1,231:1\n24#2,5:232\n*S KotlinDebug\n*F\n+ 1 CXNativeAdLoader.kt\nio/cloudx/sdk/internal/ads/nativead/CXNativeAdLoader$1\n*L\n76#1:232,5\n*E\n"})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public static final String e(CXNativeAdLoader cXNativeAdLoader) {
            return cXNativeAdLoader.placement;
        }

        public static final String f(CXNativeAdLoader cXNativeAdLoader) {
            return cXNativeAdLoader.customData;
        }

        public static final Map g(CXNativeAdLoader cXNativeAdLoader) {
            return cXNativeAdLoader.buildAdapterLocalExtras$sdk_release();
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CXNativeAdLoader.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow flowDropWhile = FlowKt.dropWhile(CXSdk.INSTANCE.getInstance().getInitState(), new CXNativeAdLoader$1$terminalState$1(null));
                CXNativeAdLoader$1$terminalState$2 cXNativeAdLoader$1$terminalState$2 = new CXNativeAdLoader$1$terminalState$2(null);
                this.label = 1;
                obj = FlowKt.first(flowDropWhile, cXNativeAdLoader$1$terminalState$2, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            InitializationState initializationState = (InitializationState) obj;
            if (!(initializationState instanceof InitializationState.Initialized)) {
                CXNativeAdLoader.this.adUnitError = CloudXErrorKt.toCloudXError$default(CloudXErrorCode.INSTANCE.getNOT_INITIALIZED(), "SDK initialization failed — native ad loader cannot function", null, 2, null);
                CloudXLogger cloudXLogger = CXNativeAdLoader.this.logger;
                CloudXError cloudXError = CXNativeAdLoader.this.adUnitError;
                Intrinsics.checkNotNull(cloudXError);
                CloudXLogger.DefaultImpls.e$default(cloudXLogger, cloudXError.getFormattedMessage(), null, 2, null);
                return Unit.INSTANCE;
            }
            CXSdkContext sdkContext = ((InitializationState.Initialized) initializationState).getSdkContext();
            CXResult<Config.AdUnit.Native> cXResultValidateNativeAdUnit = AdUnitValidatorKt.validateNativeAdUnit(sdkContext.getConfig(), CXNativeAdLoader.this.adUnitId);
            final CXNativeAdLoader cXNativeAdLoader = CXNativeAdLoader.this;
            if (cXResultValidateNativeAdUnit instanceof CXResult.Success) {
                NativeManager nativeManagerCreateNativeManager = sdkContext.getNativeManagerFactory().createNativeManager((Config.AdUnit.Native) ((CXResult.Success) cXResultValidateNativeAdUnit).getValue(), new Function0() { // from class: io.cloudx.sdk.internal.ads.nativead.a
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CXNativeAdLoader.AnonymousClass1.e(cXNativeAdLoader);
                    }
                }, new Function0() { // from class: io.cloudx.sdk.internal.ads.nativead.b
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CXNativeAdLoader.AnonymousClass1.f(cXNativeAdLoader);
                    }
                }, new CXNativeAdLoader$1$1$3(cXNativeAdLoader.pubBidRequestExtras), new Function0() { // from class: io.cloudx.sdk.internal.ads.nativead.c
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CXNativeAdLoader.AnonymousClass1.g(cXNativeAdLoader);
                    }
                });
                nativeManagerCreateNativeManager.setNativeAdListener(cXNativeAdLoader.getNativeAdListener());
                nativeManagerCreateNativeManager.setRevenueListener(cXNativeAdLoader.getRevenueListener());
                cXNativeAdLoader.nativeManager = nativeManagerCreateNativeManager;
            } else {
                if (!(cXResultValidateNativeAdUnit instanceof CXResult.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                CloudXError error = ((CXResult.Failure) cXResultValidateNativeAdUnit).getError();
                cXNativeAdLoader.adUnitError = error;
                CloudXLogger.DefaultImpls.e$default(cXNativeAdLoader.logger, error.getFormattedMessage(), null, 2, null);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public CXNativeAdLoader(@NotNull String adUnitId) {
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        this.adUnitId = adUnitId;
        this.logger = CXLogger.INSTANCE.forAdUnit("CXNativeAdLoader", adUnitId);
        CoroutineScope coroutineScopeCreateMainScope = ThreadUtils.INSTANCE.createMainScope("CXNativeAdLoader");
        this.scope = coroutineScopeCreateMainScope;
        this.pubBidRequestExtras = new PubBidRequestExtras();
        this.adapterLocalExtras = new ConcurrentHashMap<>();
        this.initJob = BuildersKt.launch$default(coroutineScopeCreateMainScope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(null), 3, (Object) null);
    }

    public final void a(CloudXNativeAdView adView) {
        CloudXError cloudXError = this.adUnitError;
        if (cloudXError != null) {
            BuildersKt.launch$default(this.scope, (CoroutineContext) null, (CoroutineStart) null, new CXNativeAdLoader$loadInternal$1$1(this, cloudXError, null), 3, (Object) null);
            return;
        }
        NativeManager nativeManager = this.nativeManager;
        if (nativeManager != null) {
            if (nativeManager != null) {
                nativeManager.load(adView);
            }
        } else {
            if (!(CXSdk.INSTANCE.getInstance().getInitState().getValue() instanceof InitializationState.Uninitialized)) {
                BuildersKt.launch$default(this.scope, (CoroutineContext) null, (CoroutineStart) null, new CXNativeAdLoader$loadInternal$3(this, adView, null), 3, (Object) null);
                return;
            }
            CloudXError cloudXError$default = CloudXErrorKt.toCloudXError$default(CloudXErrorCode.INSTANCE.getNOT_INITIALIZED(), null, null, 3, null);
            CloudXLogger.DefaultImpls.e$default(this.logger, cloudXError$default.getFormattedMessage(), null, 2, null);
            BuildersKt.launch$default(this.scope, (CoroutineContext) null, (CoroutineStart) null, new CXNativeAdLoader$loadInternal$2(this, cloudXError$default, null), 3, (Object) null);
        }
    }

    @NotNull
    public final Map<String, Object> buildAdapterLocalExtras$sdk_release() {
        HashMap map = new HashMap(this.adapterLocalExtras);
        if (getIsVideoFullScreenDisabled()) {
            map.put(KEY_VIDEO_FULLSCREEN_DISABLED, Boolean.TRUE);
        }
        if (getIsStartVideoUnmuted()) {
            map.put(KEY_START_VIDEO_UNMUTED, Boolean.TRUE);
        }
        if (getIsVideoMediaControlsHidden()) {
            map.put(KEY_VIDEO_MEDIA_CONTROLS_HIDDEN, Boolean.TRUE);
        }
        return map;
    }

    @Override // io.cloudx.sdk.CloudXNativeAdLoader
    public void destroy(@NotNull CloudXAd ad) {
        Intrinsics.checkNotNullParameter(ad, "ad");
        CloudXLogger.DefaultImpls.i$default(this.logger, "destroy(ad)", null, 2, null);
        if (UtilsKt.guardDestroyed(this.isDestroyed, this.logger, "destroy(ad)")) {
            return;
        }
        NativeManager nativeManager = this.nativeManager;
        if (nativeManager != null) {
            nativeManager.destroyAd(ad);
        } else {
            CloudXLogger.DefaultImpls.w$default(this.logger, "destroy(ad) called but NativeManager not yet available — nothing to clean up", null, 2, null);
        }
    }

    @Override // io.cloudx.sdk.CloudXNativeAdLoader
    @Nullable
    public CloudXNativeAdListener getNativeAdListener() {
        return this.nativeAdListener;
    }

    @Override // io.cloudx.sdk.CloudXNativeAdLoader
    @Nullable
    public CloudXAdRevenueListener getRevenueListener() {
        return this.revenueListener;
    }

    @Override // io.cloudx.sdk.CloudXNativeAdLoader
    /* JADX INFO: renamed from: isStartVideoUnmuted, reason: from getter */
    public boolean getIsStartVideoUnmuted() {
        return this.isStartVideoUnmuted;
    }

    @Override // io.cloudx.sdk.CloudXNativeAdLoader
    /* JADX INFO: renamed from: isVideoFullScreenDisabled, reason: from getter */
    public boolean getIsVideoFullScreenDisabled() {
        return this.isVideoFullScreenDisabled;
    }

    @Override // io.cloudx.sdk.CloudXNativeAdLoader
    /* JADX INFO: renamed from: isVideoMediaControlsHidden, reason: from getter */
    public boolean getIsVideoMediaControlsHidden() {
        return this.isVideoMediaControlsHidden;
    }

    @Override // io.cloudx.sdk.CloudXNativeAdLoader
    public void loadAd() {
        CloudXLogger.DefaultImpls.i$default(this.logger, "loadAd()", null, 2, null);
        if (UtilsKt.guardDestroyed(this.isDestroyed, this.logger, "loadAd")) {
            return;
        }
        a(null);
    }

    @Override // io.cloudx.sdk.CloudXNativeAdLoader
    public void render(@NotNull CloudXNativeAdView adView, @NotNull CloudXAd ad) {
        Intrinsics.checkNotNullParameter(adView, "adView");
        Intrinsics.checkNotNullParameter(ad, "ad");
        CloudXLogger.DefaultImpls.i$default(this.logger, "render()", null, 2, null);
        if (UtilsKt.guardDestroyed(this.isDestroyed, this.logger, "render")) {
            return;
        }
        NativeManager nativeManager = this.nativeManager;
        if (nativeManager != null) {
            nativeManager.render(adView, ad);
            return;
        }
        CloudXError cloudXError$default = CloudXErrorKt.toCloudXError$default(CloudXErrorCode.INSTANCE.getAD_NOT_READY(), "render() called before ad loaded or SDK initialized", null, 2, null);
        CloudXLogger.DefaultImpls.e$default(this.logger, cloudXError$default.getFormattedMessage(), null, 2, null);
        CloudXNativeAdListener nativeAdListener = getNativeAdListener();
        if (nativeAdListener != null) {
            nativeAdListener.onNativeAdLoadFailed(this.adUnitId, cloudXError$default);
        }
    }

    @Override // io.cloudx.sdk.CloudXNativeAdLoader
    public void setCustomData(@Nullable String customData) {
        this.customData = customData;
    }

    @Override // io.cloudx.sdk.CloudXNativeAdLoader
    public void setExtraParameter(@NotNull String key, @Nullable Object value) throws JSONException {
        Intrinsics.checkNotNullParameter(key, "key");
        this.pubBidRequestExtras.set(key, value);
    }

    @Override // io.cloudx.sdk.CloudXNativeAdLoader
    public void setLocalExtraParameter(@NotNull String key, @Nullable Object value) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (StringsKt.isBlank(key)) {
            CloudXLogger.DefaultImpls.w$default(this.logger, "Ignoring local extra parameter with empty key", null, 2, null);
        } else if (value == null) {
            this.adapterLocalExtras.remove(key);
        } else {
            this.adapterLocalExtras.put(key, value);
        }
    }

    @Override // io.cloudx.sdk.CloudXNativeAdLoader
    public void setNativeAdListener(@Nullable CloudXNativeAdListener cloudXNativeAdListener) {
        this.nativeAdListener = cloudXNativeAdListener;
        NativeManager nativeManager = this.nativeManager;
        if (nativeManager != null) {
            nativeManager.setNativeAdListener(cloudXNativeAdListener);
        }
    }

    @Override // io.cloudx.sdk.CloudXNativeAdLoader
    public void setPlacement(@Nullable String placement) {
        this.placement = placement;
    }

    @Override // io.cloudx.sdk.CloudXNativeAdLoader
    public void setRevenueListener(@Nullable CloudXAdRevenueListener cloudXAdRevenueListener) {
        this.revenueListener = cloudXAdRevenueListener;
        NativeManager nativeManager = this.nativeManager;
        if (nativeManager != null) {
            nativeManager.setRevenueListener(cloudXAdRevenueListener);
        }
    }

    @Override // io.cloudx.sdk.CloudXNativeAdLoader
    public void setStartVideoUnmuted(boolean z) {
        this.isStartVideoUnmuted = z;
    }

    @Override // io.cloudx.sdk.CloudXNativeAdLoader
    public void setVideoFullScreenDisabled(boolean z) {
        this.isVideoFullScreenDisabled = z;
    }

    @Override // io.cloudx.sdk.CloudXNativeAdLoader
    public void setVideoMediaControlsHidden(boolean z) {
        this.isVideoMediaControlsHidden = z;
    }

    @Override // io.cloudx.sdk.CloudXNativeAdLoader
    public void loadAd(@NotNull CloudXNativeAdView adView) {
        Intrinsics.checkNotNullParameter(adView, "adView");
        CloudXLogger.DefaultImpls.i$default(this.logger, "loadAd(adView)", null, 2, null);
        if (UtilsKt.guardDestroyed(this.isDestroyed, this.logger, "loadAd")) {
            return;
        }
        a(adView);
    }

    @Override // io.cloudx.sdk.CloudXDestroyable
    public void destroy() {
        CloudXLogger.DefaultImpls.i$default(this.logger, "destroy()", null, 2, null);
        if (UtilsKt.guardDestroyed(this.isDestroyed, this.logger, "destroy")) {
            return;
        }
        this.isDestroyed = true;
        setNativeAdListener(null);
        setRevenueListener(null);
        NativeManager nativeManager = this.nativeManager;
        if (nativeManager != null) {
            nativeManager.destroy();
        }
        this.nativeManager = null;
        Job.DefaultImpls.cancel$default(this.initJob, (CancellationException) null, 1, (Object) null);
        CoroutineScopeKt.cancel$default(this.scope, (CancellationException) null, 1, (Object) null);
    }
}
