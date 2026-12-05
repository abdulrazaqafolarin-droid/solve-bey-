package io.cloudx.sdk;

import android.content.Context;
import com.tiktok.appevents.contents.TTContentsEventConstants;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.services.ads.gmascar.bridges.mobileads.MobileAdsBridge;
import com.unity3d.services.ads.gmascar.bridges.mobileads.MobileAdsBridgeBase;
import io.cloudx.sdk.internal.AdType;
import io.cloudx.sdk.internal.CXLogger;
import io.cloudx.sdk.internal.CXSdk;
import io.cloudx.sdk.internal.LogcatHandler;
import io.cloudx.sdk.internal.ads.banner.CXAdView;
import io.cloudx.sdk.internal.ads.fullscreen.interstitial.CXInterstitialAd;
import io.cloudx.sdk.internal.ads.fullscreen.rewarded.CXRewardedAd;
import io.cloudx.sdk.internal.ads.nativead.CXNativeAdLoader;
import io.cloudx.sdk.internal.initialization.InitializationState;
import io.cloudx.sdk.internal.privacy.ManualPrivacyState;
import io.cloudx.sdk.internal.state.SdkKeyValueState;
import io.cloudx.sdk.internal.telemetry.TelemetryMetric;
import io.cloudx.sdk.internal.telemetry.TelemetryMetricsCollector;
import io.cloudx.sdk.internal.tracker.metrics.MetricsCollector;
import io.cloudx.sdk.internal.tracker.metrics.MetricsData;
import io.cloudx.sdk.internal.tracker.metrics.MetricsTracking;
import io.cloudx.sdk.internal.tracker.metrics.MetricsType;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.time.Duration;
import kotlin.time.TimeSource;
import kotlin.time.TimedValue;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CloudX.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\b\u0010\tJ)\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0017\u0010\u0016J\u001f\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020!H\u0007¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020\u00102\u0006\u0010%\u001a\u00020\u0004H\u0007¢\u0006\u0004\b&\u0010'J\u001f\u0010*\u001a\u00020\u00102\u0006\u0010(\u001a\u00020\u00042\u0006\u0010)\u001a\u00020\u0004H\u0007¢\u0006\u0004\b*\u0010+J\u001f\u0010,\u001a\u00020\u00102\u0006\u0010(\u001a\u00020\u00042\u0006\u0010)\u001a\u00020\u0004H\u0007¢\u0006\u0004\b,\u0010+J\u000f\u0010-\u001a\u00020\u0010H\u0007¢\u0006\u0004\b-\u0010\u0003J\u0019\u0010/\u001a\u00020\u00102\b\u0010.\u001a\u0004\u0018\u00010\u0007H\u0007¢\u0006\u0004\b/\u00100J\u0019\u00102\u001a\u00020\u00102\b\u00101\u001a\u0004\u0018\u00010\u0007H\u0007¢\u0006\u0004\b2\u00100J \u0010\u0011\u001a\u0002032\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0086@¢\u0006\u0004\b\u0011\u00104R\u0014\u00108\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107¨\u00069"}, d2 = {"Lio/cloudx/sdk/CloudX;", "", "<init>", "()V", "", MobileAdsBridge.versionMethodName, "()Ljava/lang/String;", "", "isInitialized", "()Z", "Landroid/content/Context;", "context", "Lio/cloudx/sdk/CloudXInitializationConfiguration;", "configuration", "Lio/cloudx/sdk/CloudXInitializationListener;", "listener", "", MobileAdsBridgeBase.initializeMethodName, "(Landroid/content/Context;Lio/cloudx/sdk/CloudXInitializationConfiguration;Lio/cloudx/sdk/CloudXInitializationListener;)V", HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID, "Lio/cloudx/sdk/CloudXAdView;", "createBanner", "(Landroid/content/Context;Ljava/lang/String;)Lio/cloudx/sdk/CloudXAdView;", "createMREC", "Lio/cloudx/sdk/CloudXInterstitialAd;", "createInterstitial", "(Landroid/content/Context;Ljava/lang/String;)Lio/cloudx/sdk/CloudXInterstitialAd;", "Lio/cloudx/sdk/CloudXRewardedAd;", "createRewarded", "(Landroid/content/Context;Ljava/lang/String;)Lio/cloudx/sdk/CloudXRewardedAd;", "Lio/cloudx/sdk/CloudXNativeAdLoader;", "createNativeAdLoader", "(Landroid/content/Context;Ljava/lang/String;)Lio/cloudx/sdk/CloudXNativeAdLoader;", "Lio/cloudx/sdk/CloudXLogLevel;", "minLogLevel", "setMinLogLevel", "(Lio/cloudx/sdk/CloudXLogLevel;)V", "hashedUserId", "setHashedUserId", "(Ljava/lang/String;)V", "key", TTContentsEventConstants.Params.EVENT_PROPERTY_VALUE, "setUserKeyValue", "(Ljava/lang/String;Ljava/lang/String;)V", "setAppKeyValue", "clearAllKeyValues", "hasUserConsent", "setHasUserConsent", "(Ljava/lang/Boolean;)V", "isDoNotSell", "setDoNotSell", "Lio/cloudx/sdk/CloudXInitializationResult;", "(Landroid/content/Context;Lio/cloudx/sdk/CloudXInitializationConfiguration;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/cloudx/sdk/CloudXLogger;", "a", "Lio/cloudx/sdk/CloudXLogger;", "logger", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCloudX.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CloudX.kt\nio/cloudx/sdk/CloudX\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 3 measureTime.kt\nkotlin/time/MeasureTimeKt\n*L\n1#1,307:1\n426#2,11:308\n95#3:319\n135#3,3:320\n95#3:323\n135#3,3:324\n95#3:327\n135#3,3:328\n95#3:331\n135#3,3:332\n95#3:335\n135#3,3:336\n*S KotlinDebug\n*F\n+ 1 CloudX.kt\nio/cloudx/sdk/CloudX\n*L\n73#1:308,11\n97#1:319\n97#1:320,3\n120#1:323\n120#1:324,3\n145#1:327\n145#1:328,3\n170#1:331\n170#1:332,3\n195#1:335\n195#1:336,3\n*E\n"})
public final class CloudX {

    @NotNull
    public static final CloudX INSTANCE = new CloudX();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final CloudXLogger logger = CXLogger.INSTANCE.forComponent("CloudX");

    @JvmStatic
    public static final void clearAllKeyValues() {
        CloudXLogger.DefaultImpls.i$default(logger, "clearAllKeyValues()", null, 2, null);
        SdkKeyValueState.INSTANCE.clear();
    }

    @JvmStatic
    @NotNull
    public static final CloudXAdView createBanner(@NotNull Context context, @NotNull String adUnitId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        CloudXLogger.DefaultImpls.i$default(logger, "createBanner(adUnitId=" + adUnitId + ')', null, 2, null);
        TimedValue timedValue = new TimedValue(new CXAdView(context, adUnitId, AdType.Banner.Standard.INSTANCE), TimeSource.Monotonic.ValueTimeMark.elapsedNow-UwyO8pc(TimeSource.Monotonic.INSTANCE.markNow-z9LOYto()), (DefaultConstructorMarker) null);
        CXAdView cXAdView = (CXAdView) timedValue.component1();
        long j = timedValue.component2-UwyO8pc();
        MetricsCollector.INSTANCE.getInstance().trackMethodCall(MetricsType.Method.CreateBanner.INSTANCE, new MetricsData().durationMs(Duration.getInWholeMilliseconds-impl(j)));
        TelemetryMetricsCollector.INSTANCE.getInstance().track(new TelemetryMetric.CreateBanner(Duration.getInWholeMilliseconds-impl(j)));
        return cXAdView;
    }

    @JvmStatic
    @NotNull
    public static final CloudXInterstitialAd createInterstitial(@NotNull Context context, @NotNull String adUnitId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        CloudXLogger.DefaultImpls.i$default(logger, "createInterstitial(adUnitId=" + adUnitId + ')', null, 2, null);
        TimedValue timedValue = new TimedValue(new CXInterstitialAd(adUnitId), TimeSource.Monotonic.ValueTimeMark.elapsedNow-UwyO8pc(TimeSource.Monotonic.INSTANCE.markNow-z9LOYto()), (DefaultConstructorMarker) null);
        CXInterstitialAd cXInterstitialAd = (CXInterstitialAd) timedValue.component1();
        long j = timedValue.component2-UwyO8pc();
        MetricsCollector.INSTANCE.getInstance().trackMethodCall(MetricsType.Method.CreateInterstitial.INSTANCE, new MetricsData().durationMs(Duration.getInWholeMilliseconds-impl(j)));
        TelemetryMetricsCollector.INSTANCE.getInstance().track(new TelemetryMetric.CreateInterstitial(Duration.getInWholeMilliseconds-impl(j)));
        return cXInterstitialAd;
    }

    @JvmStatic
    @NotNull
    public static final CloudXAdView createMREC(@NotNull Context context, @NotNull String adUnitId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        CloudXLogger.DefaultImpls.i$default(logger, "createMREC(adUnitId=" + adUnitId + ')', null, 2, null);
        TimedValue timedValue = new TimedValue(new CXAdView(context, adUnitId, AdType.Banner.MREC.INSTANCE), TimeSource.Monotonic.ValueTimeMark.elapsedNow-UwyO8pc(TimeSource.Monotonic.INSTANCE.markNow-z9LOYto()), (DefaultConstructorMarker) null);
        CXAdView cXAdView = (CXAdView) timedValue.component1();
        long j = timedValue.component2-UwyO8pc();
        MetricsCollector.INSTANCE.getInstance().trackMethodCall(MetricsType.Method.CreateMrec.INSTANCE, new MetricsData().durationMs(Duration.getInWholeMilliseconds-impl(j)));
        TelemetryMetricsCollector.INSTANCE.getInstance().track(new TelemetryMetric.CreateMrec(Duration.getInWholeMilliseconds-impl(j)));
        return cXAdView;
    }

    @JvmStatic
    @NotNull
    public static final CloudXNativeAdLoader createNativeAdLoader(@NotNull Context context, @NotNull String adUnitId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        CloudXLogger.DefaultImpls.i$default(logger, "createNativeAdLoader(adUnitId=" + adUnitId + ')', null, 2, null);
        TimedValue timedValue = new TimedValue(new CXNativeAdLoader(adUnitId), TimeSource.Monotonic.ValueTimeMark.elapsedNow-UwyO8pc(TimeSource.Monotonic.INSTANCE.markNow-z9LOYto()), (DefaultConstructorMarker) null);
        CXNativeAdLoader cXNativeAdLoader = (CXNativeAdLoader) timedValue.component1();
        long j = timedValue.component2-UwyO8pc();
        MetricsCollector.INSTANCE.getInstance().trackMethodCall(MetricsType.Method.CreateNative.INSTANCE, new MetricsData().durationMs(Duration.getInWholeMilliseconds-impl(j)));
        TelemetryMetricsCollector.INSTANCE.getInstance().track(new TelemetryMetric.CreateNative(Duration.getInWholeMilliseconds-impl(j)));
        return cXNativeAdLoader;
    }

    @JvmStatic
    @NotNull
    public static final CloudXRewardedAd createRewarded(@NotNull Context context, @NotNull String adUnitId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        CloudXLogger.DefaultImpls.i$default(logger, "createRewarded(adUnitId=" + adUnitId + ')', null, 2, null);
        TimedValue timedValue = new TimedValue(new CXRewardedAd(adUnitId), TimeSource.Monotonic.ValueTimeMark.elapsedNow-UwyO8pc(TimeSource.Monotonic.INSTANCE.markNow-z9LOYto()), (DefaultConstructorMarker) null);
        CXRewardedAd cXRewardedAd = (CXRewardedAd) timedValue.component1();
        long j = timedValue.component2-UwyO8pc();
        MetricsCollector.INSTANCE.getInstance().trackMethodCall(MetricsType.Method.CreateRewarded.INSTANCE, new MetricsData().durationMs(Duration.getInWholeMilliseconds-impl(j)));
        TelemetryMetricsCollector.INSTANCE.getInstance().track(new TelemetryMetric.CreateRewarded(Duration.getInWholeMilliseconds-impl(j)));
        return cXRewardedAd;
    }

    @JvmStatic
    @NotNull
    public static final String getVersion() {
        return "3.2.0";
    }

    @JvmStatic
    public static final void initialize(@NotNull Context context, @NotNull CloudXInitializationConfiguration configuration, @Nullable CloudXInitializationListener listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        CloudXLogger.DefaultImpls.i$default(logger, "initialize(appKey=" + configuration.getAppKey() + ')', null, 2, null);
        CXSdk.INSTANCE.getInstance().initialize(context, configuration, listener);
    }

    @JvmStatic
    public static final boolean isInitialized() {
        StateFlow<InitializationState> initState;
        CXSdk instanceOrNull$sdk_release = CXSdk.INSTANCE.getInstanceOrNull$sdk_release();
        return ((instanceOrNull$sdk_release == null || (initState = instanceOrNull$sdk_release.getInitState()) == null) ? null : (InitializationState) initState.getValue()) instanceof InitializationState.Initialized;
    }

    @JvmStatic
    public static final void setAppKeyValue(@NotNull String key, @NotNull String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        CloudXLogger.DefaultImpls.i$default(logger, "setAppKeyValue(key=" + key + ", value=" + value + ')', null, 2, null);
        SdkKeyValueState.INSTANCE.getAppKeyValues().put(key, value);
        MetricsTracking.DefaultImpls.trackMethodCall$default(MetricsCollector.INSTANCE.getInstance(), MetricsType.Method.SetAppKeyValues.INSTANCE, null, 2, null);
        TelemetryMetricsCollector.INSTANCE.getInstance().track(TelemetryMetric.SetAppKeyValues.INSTANCE);
    }

    @JvmStatic
    public static final void setDoNotSell(@Nullable Boolean isDoNotSell) {
        CloudXLogger.DefaultImpls.i$default(logger, "setDoNotSell(isDoNotSell=" + isDoNotSell + ')', null, 2, null);
        ManualPrivacyState.INSTANCE.setDoNotSell(isDoNotSell);
        MetricsTracking.DefaultImpls.trackMethodCall$default(MetricsCollector.INSTANCE.getInstance(), MetricsType.Method.SetDoNotSell.INSTANCE, null, 2, null);
        TelemetryMetricsCollector.INSTANCE.getInstance().track(TelemetryMetric.SetDoNotSell.INSTANCE);
    }

    @JvmStatic
    public static final void setHasUserConsent(@Nullable Boolean hasUserConsent) {
        CloudXLogger.DefaultImpls.i$default(logger, "setHasUserConsent(hasUserConsent=" + hasUserConsent + ')', null, 2, null);
        ManualPrivacyState.INSTANCE.setHasUserConsent(hasUserConsent);
        MetricsTracking.DefaultImpls.trackMethodCall$default(MetricsCollector.INSTANCE.getInstance(), MetricsType.Method.SetHasUserConsent.INSTANCE, null, 2, null);
        TelemetryMetricsCollector.INSTANCE.getInstance().track(TelemetryMetric.SetHasUserConsent.INSTANCE);
    }

    @JvmStatic
    public static final void setHashedUserId(@NotNull String hashedUserId) {
        Intrinsics.checkNotNullParameter(hashedUserId, "hashedUserId");
        CloudXLogger.DefaultImpls.i$default(logger, "setHashedUserId(hashedUserId=" + hashedUserId + ')', null, 2, null);
        SdkKeyValueState.INSTANCE.setHashedUserId(hashedUserId);
        MetricsTracking.DefaultImpls.trackMethodCall$default(MetricsCollector.INSTANCE.getInstance(), MetricsType.Method.SetHashedUserId.INSTANCE, null, 2, null);
        TelemetryMetricsCollector.INSTANCE.getInstance().track(TelemetryMetric.SetHashedUserId.INSTANCE);
    }

    @JvmStatic
    public static final void setMinLogLevel(@NotNull CloudXLogLevel minLogLevel) {
        Intrinsics.checkNotNullParameter(minLogLevel, "minLogLevel");
        CloudXLogger.DefaultImpls.i$default(logger, "setMinLogLevel(minLogLevel=" + minLogLevel + ')', null, 2, null);
        LogcatHandler.INSTANCE.setMinLevel(minLogLevel);
    }

    @JvmStatic
    public static final void setUserKeyValue(@NotNull String key, @NotNull String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        CloudXLogger.DefaultImpls.i$default(logger, "setUserKeyValue(key=" + key + ", value=" + value + ')', null, 2, null);
        SdkKeyValueState.INSTANCE.getUserKeyValues().put(key, value);
        MetricsTracking.DefaultImpls.trackMethodCall$default(MetricsCollector.INSTANCE.getInstance(), MetricsType.Method.SetUserKeyValues.INSTANCE, null, 2, null);
        TelemetryMetricsCollector.INSTANCE.getInstance().track(TelemetryMetric.SetUserKeyValues.INSTANCE);
    }

    public final /* synthetic */ Object initialize(Context context, CloudXInitializationConfiguration cloudXInitializationConfiguration, Continuation continuation) {
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        initialize(context, cloudXInitializationConfiguration, new CloudXInitializationListener() { // from class: io.cloudx.sdk.CloudX$initialize$2$1
            @Override // io.cloudx.sdk.CloudXInitializationListener
            public void onInitializationFailed(CloudXError cloudXError) {
                Intrinsics.checkNotNullParameter(cloudXError, "cloudXError");
                CancellableContinuation<CloudXInitializationResult> cancellableContinuation = cancellableContinuationImpl;
                Result.Companion companion = Result.INSTANCE;
                cancellableContinuation.resumeWith(Result.m282constructorimpl(new CloudXInitializationResult.Failure(cloudXError)));
            }

            @Override // io.cloudx.sdk.CloudXInitializationListener
            public void onInitialized(CloudXSdkConfiguration configuration) {
                Intrinsics.checkNotNullParameter(configuration, "configuration");
                CancellableContinuation<CloudXInitializationResult> cancellableContinuation = cancellableContinuationImpl;
                Result.Companion companion = Result.INSTANCE;
                cancellableContinuation.resumeWith(Result.m282constructorimpl(new CloudXInitializationResult.Success(configuration)));
            }
        });
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }
}
