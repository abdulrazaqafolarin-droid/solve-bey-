package io.cloudx.sdk.internal.initialization;

import android.content.Context;
import com.unity3d.services.UnityAdsConstants;
import com.unity3d.services.ads.gmascar.bridges.mobileads.MobileAdsBridgeBase;
import com.vungle.ads.internal.Constants;
import com.vungle.ads.internal.protos.Sdk;
import io.cloudx.sdk.CloudXError;
import io.cloudx.sdk.CloudXErrorCode;
import io.cloudx.sdk.CloudXLogLevel;
import io.cloudx.sdk.CloudXLogger;
import io.cloudx.sdk.internal.AdNetwork;
import io.cloudx.sdk.internal.CXLogger;
import io.cloudx.sdk.internal.CXSdkContext;
import io.cloudx.sdk.internal.LogcatHandler;
import io.cloudx.sdk.internal.ads.AdLoader;
import io.cloudx.sdk.internal.ads.banner.BannerManagerFactory;
import io.cloudx.sdk.internal.ads.fullscreen.interstitial.InterstitialManagerFactory;
import io.cloudx.sdk.internal.ads.fullscreen.rewarded.RewardedManagerFactory;
import io.cloudx.sdk.internal.ads.nativead.NativeManagerFactory;
import io.cloudx.sdk.internal.advertisingid.AdvertisingIdProvider;
import io.cloudx.sdk.internal.appinfo.AppInfoProvider;
import io.cloudx.sdk.internal.bid.BidRequestProvider;
import io.cloudx.sdk.internal.config.Config;
import io.cloudx.sdk.internal.config.ConfigApi;
import io.cloudx.sdk.internal.config.ConfigRequest;
import io.cloudx.sdk.internal.config.ConfigRequestKt;
import io.cloudx.sdk.internal.deviceinfo.AndroidIdProvider;
import io.cloudx.sdk.internal.deviceinfo.DeviceInfo;
import io.cloudx.sdk.internal.deviceinfo.DeviceInfoProvider;
import io.cloudx.sdk.internal.geo.GeoApi;
import io.cloudx.sdk.internal.geo.GeoInfo;
import io.cloudx.sdk.internal.geo.GeoService;
import io.cloudx.sdk.internal.httpclient.CloudXHttpClient;
import io.cloudx.sdk.internal.ilrd.IlrdService;
import io.cloudx.sdk.internal.ilrd.IlrdTracker;
import io.cloudx.sdk.internal.ilrd.IlrdTrackerApiImpl;
import io.cloudx.sdk.internal.ilrd.provider.ApplovinIlrd;
import io.cloudx.sdk.internal.ilrd.provider.IlrdProvider;
import io.cloudx.sdk.internal.privacy.AdapterPrivacyForwarder;
import io.cloudx.sdk.internal.privacy.LocationSharingState;
import io.cloudx.sdk.internal.privacy.PrivacyService;
import io.cloudx.sdk.internal.remotelog.RemoteLogHandler;
import io.cloudx.sdk.internal.store.CXPendingEventStore;
import io.cloudx.sdk.internal.telemetry.CrashTelemetryApi;
import io.cloudx.sdk.internal.telemetry.CrashTelemetryTracker;
import io.cloudx.sdk.internal.telemetry.EventTelemetryApi;
import io.cloudx.sdk.internal.telemetry.EventTelemetryEndpoints;
import io.cloudx.sdk.internal.telemetry.EventTelemetryTracker;
import io.cloudx.sdk.internal.telemetry.MetricsTelemetryApi;
import io.cloudx.sdk.internal.telemetry.MetricsTelemetryTracker;
import io.cloudx.sdk.internal.telemetry.PendingTelemetryEvent;
import io.cloudx.sdk.internal.telemetry.RemoteLogTelemetryApi;
import io.cloudx.sdk.internal.telemetry.RemoteLogTelemetryTracker;
import io.cloudx.sdk.internal.telemetry.TelemetryEventsConfig;
import io.cloudx.sdk.internal.telemetry.TelemetryMetricsCollector;
import io.cloudx.sdk.internal.telemetry.TelemetrySdkContext;
import io.cloudx.sdk.internal.testing.CXDebugConfig;
import io.cloudx.sdk.internal.time.TrustedClock;
import io.cloudx.sdk.internal.tracker.EventTracker;
import io.cloudx.sdk.internal.tracker.EventTrackerApi;
import io.cloudx.sdk.internal.tracker.PayloadBuilder;
import io.cloudx.sdk.internal.tracker.SessionMetricsTracker;
import io.cloudx.sdk.internal.tracker.TrackingFieldResolver;
import io.cloudx.sdk.internal.tracker.bulk.EventAM;
import io.cloudx.sdk.internal.tracker.bulk.EventTrackerBulkApi;
import io.cloudx.sdk.internal.tracker.crash.CrashReportingService;
import io.cloudx.sdk.internal.tracker.crash.CrashTracker;
import io.cloudx.sdk.internal.tracker.metrics.MetricsCollector;
import io.cloudx.sdk.internal.tracker.metrics.MetricsTracker;
import io.cloudx.sdk.internal.tracker.winloss.WinLossTracker;
import io.cloudx.sdk.internal.util.CXResult;
import io.cloudx.sdk.internal.util.CXResultKt;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScopeKt;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: InitializationService.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u00013B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J2\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\bH\u0086@¢\u0006\u0004\b\r\u0010\u000eJB\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\bH\u0082@¢\u0006\u0004\b\u0014\u0010\u0015Jo\u0010+\u001a\u00020*2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"2\u0006\u0010%\u001a\u00020$2\u0006\u0010'\u001a\u00020&2\u0006\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b+\u0010,R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u00102\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101¨\u00064"}, d2 = {"Lio/cloudx/sdk/internal/initialization/InitializationService;", "", "Lio/cloudx/sdk/internal/initialization/AdapterInitializerService;", "adapterService", "<init>", "(Lio/cloudx/sdk/internal/initialization/AdapterInitializerService;)V", "Landroid/content/Context;", "context", "", "appKey", "pluginVersion", "Lio/cloudx/sdk/internal/util/CXResult;", "Lio/cloudx/sdk/internal/CXSdkContext;", MobileAdsBridgeBase.initializeMethodName, "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "appContext", "Lio/cloudx/sdk/internal/deviceinfo/DeviceInfoProvider;", "deviceInfoProvider", "Lio/cloudx/sdk/internal/appinfo/AppInfoProvider;", "appInfoProvider", "f", "(Landroid/content/Context;Lio/cloudx/sdk/internal/deviceinfo/DeviceInfoProvider;Lio/cloudx/sdk/internal/appinfo/AppInfoProvider;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/cloudx/sdk/internal/config/Config;", "config", "Lio/cloudx/sdk/internal/initialization/AdapterFactories;", "adapterFactories", "Lio/cloudx/sdk/internal/tracker/SessionMetricsTracker;", "sessionMetricsTracker", "Lio/cloudx/sdk/internal/tracker/metrics/MetricsTracker;", "metricsTracker", "Lio/cloudx/sdk/internal/tracker/EventTracker;", "eventTracker", "Lio/cloudx/sdk/internal/tracker/winloss/WinLossTracker;", "winLossTracker", "Lio/cloudx/sdk/internal/telemetry/EventTelemetryTracker;", "eventTelemetryTracker", "Lio/cloudx/sdk/internal/telemetry/MetricsTelemetryTracker;", "metricsTelemetryTracker", "Lio/cloudx/sdk/internal/tracker/TrackingFieldResolver;", "trackingFieldResolver", "Lio/cloudx/sdk/internal/bid/BidRequestProvider;", "bidRequestProvider", "Lio/cloudx/sdk/internal/initialization/InitializationService$AdManagerFactories;", "e", "(Landroid/content/Context;Ljava/lang/String;Lio/cloudx/sdk/internal/config/Config;Lio/cloudx/sdk/internal/initialization/AdapterFactories;Lio/cloudx/sdk/internal/tracker/SessionMetricsTracker;Lio/cloudx/sdk/internal/tracker/metrics/MetricsTracker;Lio/cloudx/sdk/internal/tracker/EventTracker;Lio/cloudx/sdk/internal/tracker/winloss/WinLossTracker;Lio/cloudx/sdk/internal/telemetry/EventTelemetryTracker;Lio/cloudx/sdk/internal/telemetry/MetricsTelemetryTracker;Lio/cloudx/sdk/internal/tracker/TrackingFieldResolver;Lio/cloudx/sdk/internal/bid/BidRequestProvider;)Lio/cloudx/sdk/internal/initialization/InitializationService$AdManagerFactories;", "a", "Lio/cloudx/sdk/internal/initialization/AdapterInitializerService;", "Lio/cloudx/sdk/CloudXLogger;", "b", "Lio/cloudx/sdk/CloudXLogger;", "logger", "AdManagerFactories", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInitializationService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InitializationService.kt\nio/cloudx/sdk/internal/initialization/InitializationService\n+ 2 CXResult.kt\nio/cloudx/sdk/internal/util/CXResult\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,542:1\n46#2,4:543\n1#3:547\n1193#4,2:548\n1267#4,4:550\n*S KotlinDebug\n*F\n+ 1 InitializationService.kt\nio/cloudx/sdk/internal/initialization/InitializationService\n*L\n123#1:543,4\n163#1:548,2\n163#1:550,4\n*E\n"})
public final class InitializationService {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final AdapterInitializerService adapterService;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final CloudXLogger logger;

    /* JADX INFO: compiled from: InitializationService.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0082\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001e\u0010 \u001a\u0004\b\u001c\u0010!¨\u0006\""}, d2 = {"Lio/cloudx/sdk/internal/initialization/InitializationService$AdManagerFactories;", "", "Lio/cloudx/sdk/internal/ads/banner/BannerManagerFactory;", "banner", "Lio/cloudx/sdk/internal/ads/fullscreen/interstitial/InterstitialManagerFactory;", Constants.PLACEMENT_TYPE_INTERSTITIAL, "Lio/cloudx/sdk/internal/ads/fullscreen/rewarded/RewardedManagerFactory;", Constants.PLACEMENT_TYPE_REWARDED, "Lio/cloudx/sdk/internal/ads/nativead/NativeManagerFactory;", "native", "<init>", "(Lio/cloudx/sdk/internal/ads/banner/BannerManagerFactory;Lio/cloudx/sdk/internal/ads/fullscreen/interstitial/InterstitialManagerFactory;Lio/cloudx/sdk/internal/ads/fullscreen/rewarded/RewardedManagerFactory;Lio/cloudx/sdk/internal/ads/nativead/NativeManagerFactory;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lio/cloudx/sdk/internal/ads/banner/BannerManagerFactory;", "()Lio/cloudx/sdk/internal/ads/banner/BannerManagerFactory;", "b", "Lio/cloudx/sdk/internal/ads/fullscreen/interstitial/InterstitialManagerFactory;", "()Lio/cloudx/sdk/internal/ads/fullscreen/interstitial/InterstitialManagerFactory;", "c", "Lio/cloudx/sdk/internal/ads/fullscreen/rewarded/RewardedManagerFactory;", "d", "()Lio/cloudx/sdk/internal/ads/fullscreen/rewarded/RewardedManagerFactory;", "Lio/cloudx/sdk/internal/ads/nativead/NativeManagerFactory;", "()Lio/cloudx/sdk/internal/ads/nativead/NativeManagerFactory;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class AdManagerFactories {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final BannerManagerFactory banner;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterstitialManagerFactory interstitial;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final RewardedManagerFactory rewarded;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final NativeManagerFactory native;

        public AdManagerFactories(@NotNull BannerManagerFactory banner, @NotNull InterstitialManagerFactory interstitial, @NotNull RewardedManagerFactory rewarded, @NotNull NativeManagerFactory nativeManagerFactory) {
            Intrinsics.checkNotNullParameter(banner, "banner");
            Intrinsics.checkNotNullParameter(interstitial, "interstitial");
            Intrinsics.checkNotNullParameter(rewarded, "rewarded");
            Intrinsics.checkNotNullParameter(nativeManagerFactory, "native");
            this.banner = banner;
            this.interstitial = interstitial;
            this.rewarded = rewarded;
            this.native = nativeManagerFactory;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final BannerManagerFactory getBanner() {
            return this.banner;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final InterstitialManagerFactory getInterstitial() {
            return this.interstitial;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final NativeManagerFactory getNative() {
            return this.native;
        }

        @NotNull
        /* JADX INFO: renamed from: d, reason: from getter */
        public final RewardedManagerFactory getRewarded() {
            return this.rewarded;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AdManagerFactories)) {
                return false;
            }
            AdManagerFactories adManagerFactories = (AdManagerFactories) other;
            return Intrinsics.areEqual(this.banner, adManagerFactories.banner) && Intrinsics.areEqual(this.interstitial, adManagerFactories.interstitial) && Intrinsics.areEqual(this.rewarded, adManagerFactories.rewarded) && Intrinsics.areEqual(this.native, adManagerFactories.native);
        }

        public int hashCode() {
            return (((((this.banner.hashCode() * 31) + this.interstitial.hashCode()) * 31) + this.rewarded.hashCode()) * 31) + this.native.hashCode();
        }

        @NotNull
        public String toString() {
            return "AdManagerFactories(banner=" + this.banner + ", interstitial=" + this.interstitial + ", rewarded=" + this.rewarded + ", native=" + this.native + ')';
        }
    }

    /* JADX INFO: renamed from: io.cloudx.sdk.internal.initialization.InitializationService$initialize$3, reason: invalid class name */
    /* JADX INFO: compiled from: InitializationService.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.cloudx.sdk.internal.initialization.InitializationService", f = "InitializationService.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5}, l = {118, 116, 169, 192, 233, 382}, m = MobileAdsBridgeBase.initializeMethodName, n = {"appContext", "deviceInfoProvider", "appInfoProvider", "appKey", "pluginVersion", "appContext", "deviceInfoProvider", "appInfoProvider", "appKey", "pluginVersion", "appContext", "deviceInfoProvider", "appInfoProvider", "appKey", "pluginVersion", "config", "trustedClock", "testModeValue", "testModeEnabled", "appContext", "appKey", "pluginVersion", "config", "trustedClock", "geoInfo", "privacyService", "trackingFieldResolver", "testModeValue", "testModeEnabled", "appContext", "appKey", "pluginVersion", "config", "trustedClock", "geoInfo", "privacyService", "trackingFieldResolver", "telemetrySdkContext", "eventTelemetryTracker", "sessionMetricsTracker", "testModeValue", "testModeEnabled", "appContext", "appKey", "pluginVersion", "config", "geoInfo", "privacyService", "trackingFieldResolver", "eventTelemetryTracker", "sessionMetricsTracker", "eventTracker", "metricsTracker", "metricsTelemetryTracker", "winLossTracker", "adapterPrivacyForwarder", "testModeValue"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "I$0"})
    public static final class AnonymousClass3 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$11;
        Object L$12;
        Object L$13;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return InitializationService.this.f(null, null, null, null, null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public InitializationService() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public static final String g(AppInfoProvider appInfoProvider) {
        return AppInfoProvider.effectivePackageName$sdk_release$default(appInfoProvider, null, 1, null);
    }

    public static final PendingTelemetryEvent h(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return PendingTelemetryEvent.INSTANCE.fromJsonLine(it);
    }

    public static final String i(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* synthetic */ Object initialize$default(InitializationService initializationService, Context context, String str, String str2, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = null;
        }
        return initializationService.initialize(context, str, str2, continuation);
    }

    public static final String j(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public final AdManagerFactories e(Context context, String appKey, Config config, AdapterFactories adapterFactories, SessionMetricsTracker sessionMetricsTracker, MetricsTracker metricsTracker, EventTracker eventTracker, WinLossTracker winLossTracker, EventTelemetryTracker eventTelemetryTracker, MetricsTelemetryTracker metricsTelemetryTracker, TrackingFieldResolver trackingFieldResolver, BidRequestProvider bidRequestProvider) {
        return new AdManagerFactories(new BannerManagerFactory(appKey, config, adapterFactories, sessionMetricsTracker, metricsTracker, eventTracker, winLossTracker, eventTelemetryTracker, metricsTelemetryTracker, trackingFieldResolver, bidRequestProvider), new InterstitialManagerFactory(context, appKey, config, adapterFactories, sessionMetricsTracker, metricsTracker, eventTracker, winLossTracker, eventTelemetryTracker, metricsTelemetryTracker, trackingFieldResolver, bidRequestProvider), new RewardedManagerFactory(context, appKey, config, adapterFactories, sessionMetricsTracker, metricsTracker, eventTracker, winLossTracker, eventTelemetryTracker, metricsTelemetryTracker, trackingFieldResolver, bidRequestProvider), new NativeManagerFactory(context, appKey, config, adapterFactories, sessionMetricsTracker, metricsTracker, eventTracker, winLossTracker, eventTelemetryTracker, metricsTelemetryTracker, trackingFieldResolver, bidRequestProvider));
    }

    /* JADX WARN: Code duplicated, block: B:100:0x07f6  */
    /* JADX WARN: Code duplicated, block: B:102:0x0864  */
    /* JADX WARN: Code duplicated, block: B:25:0x0211 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:26:0x0212  */
    /* JADX WARN: Code duplicated, block: B:29:0x021c  */
    /* JADX WARN: Code duplicated, block: B:31:0x0232  */
    /* JADX WARN: Code duplicated, block: B:34:0x023e  */
    /* JADX WARN: Code duplicated, block: B:36:0x0250  */
    /* JADX WARN: Code duplicated, block: B:37:0x025c  */
    /* JADX WARN: Code duplicated, block: B:40:0x026d  */
    /* JADX WARN: Code duplicated, block: B:43:0x0281  */
    /* JADX WARN: Code duplicated, block: B:44:0x0286  */
    /* JADX WARN: Code duplicated, block: B:46:0x0290  */
    /* JADX WARN: Code duplicated, block: B:47:0x0292  */
    /* JADX WARN: Code duplicated, block: B:49:0x0296 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x0298  */
    /* JADX WARN: Code duplicated, block: B:51:0x029b  */
    /* JADX WARN: Code duplicated, block: B:56:0x0311 A[LOOP:0: B:54:0x030b->B:56:0x0311, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:59:0x036a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:60:0x036b  */
    /* JADX WARN: Code duplicated, block: B:63:0x039c  */
    /* JADX WARN: Code duplicated, block: B:65:0x03a1  */
    /* JADX WARN: Code duplicated, block: B:68:0x03ab  */
    /* JADX WARN: Code duplicated, block: B:69:0x03ae  */
    /* JADX WARN: Code duplicated, block: B:72:0x03fd A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:73:0x03fe  */
    /* JADX WARN: Code duplicated, block: B:76:0x04e3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:77:0x04e4  */
    /* JADX WARN: Code duplicated, block: B:80:0x063d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:82:0x0695  */
    /* JADX WARN: Code duplicated, block: B:85:0x06e1  */
    /* JADX WARN: Code duplicated, block: B:88:0x0764  */
    /* JADX WARN: Code duplicated, block: B:89:0x0766  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code duplicated, block: B:92:0x07bd A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:93:0x07be  */
    /* JADX WARN: Code duplicated, block: B:96:0x07e0  */
    /* JADX WARN: Code duplicated, block: B:98:0x07e9  */
    /* JADX WARN: Instruction removed from duplicated block: B:100:0x07f6, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:85:0x06e1, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v8, types: [int] */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r1v10, types: [io.cloudx.sdk.internal.common.service.TimeProviderService, java.lang.Object, java.lang.Throwable, kotlin.jvm.internal.DefaultConstructorMarker] */
    /* JADX WARN: Type inference failed for: r1v20, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r20v7 */
    /* JADX WARN: Type inference failed for: r2v14, types: [int] */
    /* JADX WARN: Type inference failed for: r2v39 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r5v10, types: [int] */
    /* JADX WARN: Type inference failed for: r5v54 */
    /* JADX WARN: Type inference failed for: r5v55 */
    public final Object f(Context context, DeviceInfoProvider deviceInfoProvider, AppInfoProvider appInfoProvider, String str, String str2, Continuation<? super CXResult<CXSdkContext>> continuation) {
        AnonymousClass3 anonymousClass3;
        Context context2;
        DeviceInfoProvider deviceInfoProvider2;
        AppInfoProvider appInfoProvider2;
        String str3;
        String str4;
        ConfigApi configApi;
        ?? r1;
        int i;
        DeviceInfoProvider deviceInfoProvider3;
        Context context3;
        String str5;
        AppInfoProvider appInfoProvider3;
        CXResult cXResult;
        Config config;
        TrustedClock trustedClock;
        Boolean forceTestMode;
        int test;
        ?? r5;
        int i2;
        LinkedHashMap linkedHashMap;
        Object objFetchAndProcessGeo;
        final AppInfoProvider appInfoProvider4;
        Config config2;
        int i3;
        TrustedClock trustedClock2;
        ?? r2;
        String str6;
        String str7;
        boolean zBooleanValue;
        CloudXError error;
        GeoInfo geoInfo;
        PrivacyService privacyService;
        DeviceInfo deviceInfo;
        TrackingFieldResolver trackingFieldResolver;
        String str8;
        int i4;
        Object objCoroutineScope;
        ?? r12;
        Context context4;
        PrivacyService privacyService2;
        int i5;
        GeoInfo geoInfo2;
        String str9;
        String str10;
        Config config3;
        TrackingFieldResolver trackingFieldResolver2;
        TelemetrySdkContext telemetrySdkContext;
        EventTelemetryTracker eventTelemetryTracker;
        TrustedClock trustedClock3;
        String str11;
        Config config4;
        String str12;
        TrackingFieldResolver trackingFieldResolver3;
        GeoInfo geoInfo3;
        PrivacyService privacyService3;
        SessionMetricsTracker sessionMetricsTracker;
        Object obj;
        AnonymousClass3 anonymousClass4;
        Object objCreate;
        SessionMetricsTracker sessionMetricsTracker2;
        TrustedClock trustedClock4;
        int i6;
        ?? r14;
        PrivacyService privacyService4;
        TelemetrySdkContext telemetrySdkContext2;
        TrackingFieldResolver trackingFieldResolver4;
        String str13;
        Context context5;
        String str14;
        Config config5;
        EventTelemetryTracker eventTelemetryTracker2;
        GeoInfo geoInfo4;
        GeoInfo geoInfo5;
        PrivacyService privacyService5;
        EventTracker eventTracker;
        TrackingFieldResolver trackingFieldResolver5;
        Object obj2;
        ?? r20;
        EventTelemetryTracker eventTelemetryTracker3;
        String str15;
        SessionMetricsTracker sessionMetricsTracker3;
        String str16;
        MetricsTracker metricsTracker;
        MetricsTelemetryTracker metricsTelemetryTracker;
        Config config6;
        WinLossTracker winLossTrackerCreate;
        File databasePath;
        AdapterPrivacyForwarder adapterPrivacyForwarder;
        InitializationService initializationService;
        boolean z;
        Config config7;
        int i7;
        Object objResolveAndInitialize;
        AdapterPrivacyForwarder adapterPrivacyForwarder2;
        int i8;
        String str17;
        PrivacyService privacyService6;
        SessionMetricsTracker sessionMetricsTracker4;
        TrackingFieldResolver trackingFieldResolver6;
        GeoInfo geoInfo6;
        String str18;
        Config config8;
        MetricsTracker metricsTracker2;
        WinLossTracker winLossTracker;
        EventTelemetryTracker eventTelemetryTracker4;
        MetricsTelemetryTracker metricsTelemetryTracker2;
        EventTracker eventTracker2;
        CXResult cXResult2;
        String ilrdEndpointUrl;
        IlrdTracker ilrdTracker;
        String str19 = str;
        if (continuation instanceof AnonymousClass3) {
            anonymousClass3 = (AnonymousClass3) continuation;
            int i9 = anonymousClass3.label;
            if ((i9 & IntCompanionObject.MIN_VALUE) != 0) {
                anonymousClass3.label = i9 - IntCompanionObject.MIN_VALUE;
            } else {
                anonymousClass3 = new AnonymousClass3(continuation);
            }
        } else {
            anonymousClass3 = new AnonymousClass3(continuation);
        }
        AnonymousClass3 anonymousClass5 = anonymousClass3;
        Object objCreateConfigRequest = anonymousClass5.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (anonymousClass5.label) {
            case 0:
                ResultKt.throwOnFailure(objCreateConfigRequest);
                CXLogger.INSTANCE.resetHandlers();
                OkHttpClient okHttpClient = null;
                CloudXLogger.DefaultImpls.i$default(this.logger, "Starting SDK initialization with appKey: " + str19, null, 2, null);
                ConfigApi configApi2 = new ConfigApi(context, okHttpClient, 2, okHttpClient);
                anonymousClass5.L$0 = context;
                anonymousClass5.L$1 = deviceInfoProvider;
                anonymousClass5.L$2 = appInfoProvider;
                anonymousClass5.L$3 = str19;
                anonymousClass5.L$4 = str2;
                anonymousClass5.L$5 = configApi2;
                anonymousClass5.L$6 = str19;
                anonymousClass5.label = 1;
                objCreateConfigRequest = ConfigRequestKt.createConfigRequest(context, (252 & 2) != 0 ? null : str2, (252 & 4) != 0 ? "3.2.0" : null, (252 & 8) != 0 ? AppInfoProvider.INSTANCE.instance(context) : null, (252 & 16) != 0 ? DeviceInfoProvider.INSTANCE.instance(context) : null, (252 & 32) != 0 ? AdvertisingIdProvider.INSTANCE.instance(context) : null, (252 & 64) != 0 ? AndroidIdProvider.INSTANCE.instance(context) : null, (252 & Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE) != 0 ? new AdapterMetadataResolver() : null, anonymousClass5);
                if (objCreateConfigRequest == coroutine_suspended) {
                    return coroutine_suspended;
                }
                context2 = context;
                deviceInfoProvider2 = deviceInfoProvider;
                appInfoProvider2 = appInfoProvider;
                str3 = str2;
                str4 = str19;
                configApi = configApi2;
                anonymousClass5.L$0 = context2;
                anonymousClass5.L$1 = deviceInfoProvider2;
                anonymousClass5.L$2 = appInfoProvider2;
                anonymousClass5.L$3 = str4;
                anonymousClass5.L$4 = str3;
                r1 = 0;
                anonymousClass5.L$5 = null;
                anonymousClass5.L$6 = null;
                i = 2;
                anonymousClass5.label = 2;
                objCreateConfigRequest = configApi.fetchConfig(str19, (ConfigRequest) objCreateConfigRequest, anonymousClass5);
                if (objCreateConfigRequest == coroutine_suspended) {
                    return coroutine_suspended;
                }
                deviceInfoProvider3 = deviceInfoProvider2;
                context3 = context2;
                str5 = str4;
                appInfoProvider3 = appInfoProvider2;
                cXResult = (CXResult) objCreateConfigRequest;
                if (cXResult instanceof CXResult.Failure) {
                    error = ((CXResult.Failure) cXResult).getError();
                    if (Intrinsics.areEqual(error.getCode(), CloudXErrorCode.INSTANCE.getSDK_DISABLED())) {
                        CloudXLogger.DefaultImpls.w$default(this.logger, "SDK disabled by server via traffic control (0%). No ads this session.", r1, i, r1);
                    }
                    return CXResultKt.toFailure(error);
                }
                config = (Config) cXResult.requireSuccess();
                trustedClock = new TrustedClock(r1, 1, r1);
                if (config.getServerTimeMs() != null) {
                    trustedClock.sync(config.getServerTimeMs().longValue());
                } else {
                    CloudXLogger.DefaultImpls.w$default(this.logger, "TrustedClock not synced: init response missing serverTimeMs", r1, i, r1);
                }
                if (config.getDeviceConfig().getDebug()) {
                    LogcatHandler.INSTANCE.setMinLevel(CloudXLogLevel.VERBOSE);
                    CloudXLogger.DefaultImpls.d$default(this.logger, "Debug logging enabled via deviceConfig", r1, i, r1);
                }
                forceTestMode = CXDebugConfig.getForceTestMode();
                if (forceTestMode != null) {
                    zBooleanValue = forceTestMode.booleanValue();
                } else {
                    test = config.getDeviceConfig().getTest();
                }
                if (r5 != 0) {
                    r5 = test;
                    i2 = 1;
                } else {
                    r5 = test;
                    i2 = 0;
                }
                if (i2 != 0) {
                    if (forceTestMode != null) {
                        str7 = "CXDebugConfig";
                    } else {
                        str7 = "deviceConfig";
                    }
                    CloudXLogger.DefaultImpls.d$default(this.logger, "Test mode enabled via " + str7 + " (test=" + r5 + ')', null, 2, null);
                }
                r5 = zBooleanValue;
                r5 = zBooleanValue;
                CloudXLogger.DefaultImpls.i$default(this.logger, "locationSharingEnabled applied: " + config.getLocationSharingEnabled() + " (precise geo in bid requests when privacy allows)", null, 2, null);
                LocationSharingState.INSTANCE.setEnabled(config.getLocationSharingEnabled());
                List<Config.GeoHeader> geoHeaders = config.getGeoHeaders();
                linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(geoHeaders, 10)), 16));
                for (Config.GeoHeader geoHeader : geoHeaders) {
                    Pair pair = TuplesKt.to(geoHeader.getSource(), geoHeader.getTarget());
                    linkedHashMap.put(pair.getFirst(), pair.getSecond());
                }
                GeoService geoService = new GeoService(linkedHashMap, new GeoApi(context3, config.getGeoEndpointUrl(), null, 4, null));
                anonymousClass5.L$0 = context3;
                anonymousClass5.L$1 = deviceInfoProvider3;
                anonymousClass5.L$2 = appInfoProvider3;
                anonymousClass5.L$3 = str5;
                anonymousClass5.L$4 = str3;
                anonymousClass5.L$5 = config;
                anonymousClass5.L$6 = trustedClock;
                anonymousClass5.I$0 = r5;
                anonymousClass5.I$1 = i2;
                anonymousClass5.label = 3;
                objFetchAndProcessGeo = geoService.fetchAndProcessGeo(anonymousClass5);
                if (objFetchAndProcessGeo == coroutine_suspended) {
                    return coroutine_suspended;
                }
                appInfoProvider4 = appInfoProvider3;
                config2 = config;
                objCreateConfigRequest = objFetchAndProcessGeo;
                i3 = i2;
                String str20 = str3;
                trustedClock2 = trustedClock;
                r2 = r5;
                str6 = str20;
                geoInfo = (GeoInfo) objCreateConfigRequest;
                privacyService = new PrivacyService(context3, geoInfo, null, null, null, 28, null);
                deviceInfo = deviceInfoProvider3.getDeviceInfo();
                String sessionId = config2.getSessionId();
                if (deviceInfo.isTablet()) {
                    str8 = "tablet";
                } else {
                    str8 = "phone";
                }
                String str21 = str8;
                if (deviceInfo.isTablet()) {
                    i4 = 5;
                } else {
                    i4 = 4;
                }
                trackingFieldResolver = new TrackingFieldResolver(sessionId, "3.2.0", str6, str21, i4, "", new Function0() { // from class: io.cloudx.sdk.internal.initialization.a
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return InitializationService.g(appInfoProvider4);
                    }
                }, config2.getTrackers(), config2.getRawJson(), geoInfo.getHashedGeoIp(), privacyService);
                InitializationService$initialize$telemetrySdkContext$1 initializationService$initialize$telemetrySdkContext$1 = new InitializationService$initialize$telemetrySdkContext$1(appInfoProvider4, deviceInfo, geoInfo, str6, context3, null);
                anonymousClass5.L$0 = context3;
                anonymousClass5.L$1 = str5;
                anonymousClass5.L$2 = str6;
                anonymousClass5.L$3 = config2;
                anonymousClass5.L$4 = trustedClock2;
                anonymousClass5.L$5 = geoInfo;
                anonymousClass5.L$6 = privacyService;
                anonymousClass5.L$7 = trackingFieldResolver;
                anonymousClass5.I$0 = r2;
                anonymousClass5.I$1 = i3;
                anonymousClass5.label = 4;
                objCoroutineScope = CoroutineScopeKt.coroutineScope(initializationService$initialize$telemetrySdkContext$1, anonymousClass5);
                if (objCoroutineScope == coroutine_suspended) {
                    return coroutine_suspended;
                }
                r12 = r2;
                context4 = context3;
                privacyService2 = privacyService;
                i5 = i3;
                geoInfo2 = geoInfo;
                objCreateConfigRequest = objCoroutineScope;
                str9 = str5;
                str10 = str6;
                config3 = config2;
                trackingFieldResolver2 = trackingFieldResolver;
                telemetrySdkContext = (TelemetrySdkContext) objCreateConfigRequest;
                TelemetryEventsConfig telemetryEventsConfig = config3.getTelemetryEventsConfig();
                Context context6 = context4;
                trustedClock3 = trustedClock2;
                String str22 = str9;
                str11 = str9;
                config4 = config3;
                str12 = str10;
                trackingFieldResolver3 = trackingFieldResolver2;
                geoInfo3 = geoInfo2;
                privacyService3 = privacyService2;
                eventTelemetryTracker = new EventTelemetryTracker(telemetrySdkContext, config3.getConfigTelemetryPayload(), EventTelemetryEndpoints.INSTANCE.create(config3), new EventTelemetryApi(context6, str22, telemetryEventsConfig.getMaxRetries(), (long) (((double) UnityAdsConstants.SafeGuards.InitRequestTimeoutPolicy.MIN_TIMEOUT) * telemetryEventsConfig.getRetryBaseDelaySeconds()), null, 16, null), new CXPendingEventStore(new File(context4.getFilesDir(), "cloudx_pending_telemetry_events.jsonl"), InitializationService$initialize$eventTelemetryTracker$1.a, new Function1() { // from class: io.cloudx.sdk.internal.initialization.b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return InitializationService.h((String) obj3);
                    }
                }, telemetryEventsConfig.getMaxPendingStoreSizeBytes()), trustedClock3, telemetryEventsConfig.getOncePerAuctionEvents(), null, Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE, null);
                sessionMetricsTracker = new SessionMetricsTracker();
                PayloadBuilder.Companion companion = PayloadBuilder.INSTANCE;
                String accountId = config4.getAccountId();
                String appId = config4.getAppId();
                String sessionId2 = config4.getSessionId();
                anonymousClass5.L$0 = context4;
                anonymousClass5.L$1 = str11;
                anonymousClass5.L$2 = str12;
                anonymousClass5.L$3 = config4;
                anonymousClass5.L$4 = trustedClock3;
                anonymousClass5.L$5 = geoInfo3;
                anonymousClass5.L$6 = privacyService3;
                anonymousClass5.L$7 = trackingFieldResolver3;
                anonymousClass5.L$8 = telemetrySdkContext;
                anonymousClass5.L$9 = eventTelemetryTracker;
                anonymousClass5.L$10 = sessionMetricsTracker;
                anonymousClass5.I$0 = r12;
                anonymousClass5.I$1 = i5;
                anonymousClass5.label = 5;
                obj = coroutine_suspended;
                anonymousClass4 = anonymousClass5;
                objCreate = companion.create(context4, accountId, appId, str11, sessionId2, sessionMetricsTracker, trackingFieldResolver3, geoInfo3, privacyService3, str12, anonymousClass4);
                if (objCreate == obj) {
                    return obj;
                }
                sessionMetricsTracker2 = sessionMetricsTracker;
                trustedClock4 = trustedClock3;
                i6 = i5;
                r14 = r12;
                privacyService4 = privacyService3;
                telemetrySdkContext2 = telemetrySdkContext;
                trackingFieldResolver4 = trackingFieldResolver3;
                str13 = str11;
                context5 = context4;
                str14 = str12;
                config5 = config4;
                eventTelemetryTracker2 = eventTelemetryTracker;
                geoInfo4 = geoInfo3;
                PayloadBuilder payloadBuilder = (PayloadBuilder) objCreate;
                Context context7 = context5;
                EventTrackerApi eventTrackerApi = new EventTrackerApi(context7, config5.getTrackingEndpointUrl(), null, 4, null);
                EventTrackerBulkApi eventTrackerBulkApi = new EventTrackerBulkApi(context7, config5.getTrackingEndpointUrl() + "/bulk", null, 4, null);
                geoInfo5 = geoInfo4;
                privacyService5 = privacyService4;
                TrackingFieldResolver trackingFieldResolver7 = trackingFieldResolver4;
                eventTracker = new EventTracker(config5.getAccountId(), trackingFieldResolver7, payloadBuilder, eventTrackerApi, eventTrackerBulkApi, null, new CXPendingEventStore(new File(context5.getFilesDir(), "cloudx_pending_tracking.jsonl"), InitializationService$initialize$trackingEventStore$1.a, new InitializationService$initialize$trackingEventStore$2(EventAM.INSTANCE), 0L, 8, null), 32, null);
                eventTracker.retryPendingEvents();
                eventTelemetryTracker2.retryPendingEvents();
                eventTracker.trackSdkInit();
                eventTelemetryTracker2.trackInit();
                trackingFieldResolver5 = trackingFieldResolver4;
                obj2 = obj;
                r20 = r14;
                eventTelemetryTracker3 = eventTelemetryTracker2;
                str15 = str13;
                sessionMetricsTracker3 = sessionMetricsTracker2;
                str16 = str14;
                CrashReportingService crashReportingService = new CrashReportingService(CrashTracker.INSTANCE.create(context5, config5.getAccountId(), eventTracker, payloadBuilder), CrashTelemetryTracker.INSTANCE.create(context5, telemetrySdkContext2, config5.getConfigTelemetryPayload(), config5.getSdkCrashEndpointUrl(), new CrashTelemetryApi(context7, str13, null, 4, null), trustedClock4));
                crashReportingService.registerSdkCrashHandler();
                crashReportingService.sendPendingCrash();
                metricsTracker = new MetricsTracker(config5.getAccountId(), config5.getMetrics(), payloadBuilder, eventTrackerBulkApi, null, null, 48, null);
                MetricsCollector.INSTANCE.getInstance().attachTracker(metricsTracker);
                metricsTelemetryTracker = new MetricsTelemetryTracker(telemetrySdkContext2, config5.getConfigTelemetryPayload(), config5.getSdkMetricsEndpointUrl(), new MetricsTelemetryApi(context7, str15, null, 4, null), config5.getTelemetryMetricsConfig(), trustedClock4, null, null, 192, null);
                TelemetryMetricsCollector.INSTANCE.getInstance().attachTracker(metricsTelemetryTracker);
                String sdkLogEndpointUrl = config5.getSdkLogEndpointUrl();
                if (config5.getRemoteLogConfig() != null || sdkLogEndpointUrl == null) {
                    config6 = config5;
                } else {
                    TelemetrySdkContext telemetrySdkContext3 = telemetrySdkContext2;
                    TrustedClock trustedClock5 = trustedClock4;
                    config6 = config5;
                    CXLogger.INSTANCE.addHandler(new RemoteLogHandler(config6.getRemoteLogConfig(), new RemoteLogTelemetryTracker(telemetrySdkContext3, config5.getConfigTelemetryPayload(), sdkLogEndpointUrl, new RemoteLogTelemetryApi(context5, str15, null, 4, null), config5.getTelemetryLogsConfig(), trustedClock5, null, 64, null), null, 4, null));
                }
                winLossTrackerCreate = WinLossTracker.INSTANCE.create(context5, str15, config6.getWinLossEndpointUrl(), config6.getWinLossNotificationPayloadConfig(), trackingFieldResolver5, new CXPendingEventStore<>(new File(context5.getFilesDir(), "cloudx_pending_winloss.jsonl"), new Function1() { // from class: io.cloudx.sdk.internal.initialization.c
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return InitializationService.i((String) obj3);
                    }
                }, new Function1() { // from class: io.cloudx.sdk.internal.initialization.d
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return InitializationService.j((String) obj3);
                    }
                }, 0L, 8, null));
                winLossTrackerCreate.sendPendingEvents();
                databasePath = context5.getDatabasePath("cloudx");
                if (databasePath.exists()) {
                    databasePath.delete();
                    new File(databasePath.getPath() + "-shm").delete();
                    new File(databasePath.getPath() + "-wal").delete();
                    new File(databasePath.getPath() + "-journal").delete();
                }
                adapterPrivacyForwarder = new AdapterPrivacyForwarder(context5, null, null, null, null, metricsTelemetryTracker, null, 94, null);
                adapterPrivacyForwarder.startListening();
                adapterPrivacyForwarder.pushToAdapters();
                initializationService = this;
                AdapterInitializerService adapterInitializerService = initializationService.adapterService;
                Map<AdNetwork, Config.Bidder> bidders = config6.getBidders();
                if (i6 != 0) {
                    z = true;
                } else {
                    z = false;
                }
                anonymousClass4.L$0 = context5;
                anonymousClass4.L$1 = str15;
                anonymousClass4.L$2 = str16;
                config7 = config6;
                anonymousClass4.L$3 = config7;
                anonymousClass4.L$4 = geoInfo5;
                anonymousClass4.L$5 = privacyService5;
                anonymousClass4.L$6 = trackingFieldResolver5;
                anonymousClass4.L$7 = eventTelemetryTracker3;
                anonymousClass4.L$8 = sessionMetricsTracker3;
                anonymousClass4.L$9 = eventTracker;
                anonymousClass4.L$10 = metricsTracker;
                anonymousClass4.L$11 = metricsTelemetryTracker;
                anonymousClass4.L$12 = winLossTrackerCreate;
                anonymousClass4.L$13 = adapterPrivacyForwarder;
                anonymousClass4.I$0 = r20 == true ? 1 : 0;
                anonymousClass4.label = 6;
                i7 = 2;
                objResolveAndInitialize = adapterInitializerService.resolveAndInitialize(context5, bidders, eventTracker, eventTelemetryTracker3, metricsTracker, metricsTelemetryTracker, z, anonymousClass4);
                if (objResolveAndInitialize == obj2) {
                    return obj2;
                }
                adapterPrivacyForwarder2 = adapterPrivacyForwarder;
                i8 = r20 == true ? 1 : 0;
                str17 = str16;
                privacyService6 = privacyService5;
                sessionMetricsTracker4 = sessionMetricsTracker3;
                trackingFieldResolver6 = trackingFieldResolver5;
                geoInfo6 = geoInfo5;
                str18 = str15;
                config8 = config7;
                metricsTracker2 = metricsTracker;
                winLossTracker = winLossTrackerCreate;
                eventTelemetryTracker4 = eventTelemetryTracker3;
                metricsTelemetryTracker2 = metricsTelemetryTracker;
                eventTracker2 = eventTracker;
                cXResult2 = (CXResult) objResolveAndInitialize;
                if (cXResult2 instanceof CXResult.Failure) {
                    adapterPrivacyForwarder2.stopListening();
                    CXLogger.INSTANCE.resetHandlers();
                    return cXResult2;
                }
                AdapterFactories adapterFactories = (AdapterFactories) cXResult2.requireSuccess();
                ilrdEndpointUrl = config8.getIlrdEndpointUrl();
                if (ilrdEndpointUrl != null) {
                    CloudXLogger.DefaultImpls.i$default(initializationService.logger, "ILRD tracking enabled: " + ilrdEndpointUrl, null, i7, null);
                    ilrdTracker = new IlrdTracker(config8.getAccountId(), config8.getSessionId(), "3.2.0", new IlrdService(MapsKt.mapOf(TuplesKt.to(IlrdProvider.Platform.AppLovin, new ApplovinIlrd(context5, config8.getAccountName(), null, 4, null))), null, i7, null), new IlrdTrackerApiImpl(str18, ilrdEndpointUrl, CloudXHttpClient.INSTANCE.instance(context5)), AdLoader.INSTANCE.getAuctionResults(), null, 64, null);
                } else {
                    ilrdTracker = null;
                }
                IlrdTracker ilrdTracker2 = ilrdTracker;
                Context context8 = context5;
                Config config9 = config8;
                MetricsTracker metricsTracker3 = metricsTracker2;
                EventTracker eventTracker3 = eventTracker2;
                EventTelemetryTracker eventTelemetryTracker5 = eventTelemetryTracker4;
                MetricsTelemetryTracker metricsTelemetryTracker3 = metricsTelemetryTracker2;
                AdManagerFactories adManagerFactoriesE = e(context8, str18, config9, adapterFactories, sessionMetricsTracker4, metricsTracker3, eventTracker3, winLossTracker, eventTelemetryTracker5, metricsTelemetryTracker3, trackingFieldResolver6, new BidRequestProvider(context5, sessionMetricsTracker4, adapterFactories.getAdapterBidRequestExtrasProviders(), geoInfo6, privacyService6, config8.getSessionId(), metricsTracker2, metricsTelemetryTracker2, null, str17, i8, null, null, null, null, null, null, null, null, 522496, null));
                return CXResultKt.toSuccess(new CXSdkContext(config8, metricsTracker2, adManagerFactoriesE.getBanner(), adManagerFactoriesE.getInterstitial(), adManagerFactoriesE.getRewarded(), adManagerFactoriesE.getNative(), eventTracker2, eventTelemetryTracker4, metricsTelemetryTracker2, adapterPrivacyForwarder2, ilrdTracker2));
            case 1:
                String str23 = (String) anonymousClass5.L$6;
                configApi = (ConfigApi) anonymousClass5.L$5;
                str3 = (String) anonymousClass5.L$4;
                str4 = (String) anonymousClass5.L$3;
                appInfoProvider2 = (AppInfoProvider) anonymousClass5.L$2;
                deviceInfoProvider2 = (DeviceInfoProvider) anonymousClass5.L$1;
                context2 = (Context) anonymousClass5.L$0;
                ResultKt.throwOnFailure(objCreateConfigRequest);
                str19 = str23;
                anonymousClass5.L$0 = context2;
                anonymousClass5.L$1 = deviceInfoProvider2;
                anonymousClass5.L$2 = appInfoProvider2;
                anonymousClass5.L$3 = str4;
                anonymousClass5.L$4 = str3;
                r1 = 0;
                anonymousClass5.L$5 = null;
                anonymousClass5.L$6 = null;
                i = 2;
                anonymousClass5.label = 2;
                objCreateConfigRequest = configApi.fetchConfig(str19, (ConfigRequest) objCreateConfigRequest, anonymousClass5);
                if (objCreateConfigRequest == coroutine_suspended) {
                    return coroutine_suspended;
                }
                deviceInfoProvider3 = deviceInfoProvider2;
                context3 = context2;
                str5 = str4;
                appInfoProvider3 = appInfoProvider2;
                cXResult = (CXResult) objCreateConfigRequest;
                if (cXResult instanceof CXResult.Failure) {
                    error = ((CXResult.Failure) cXResult).getError();
                    if (Intrinsics.areEqual(error.getCode(), CloudXErrorCode.INSTANCE.getSDK_DISABLED())) {
                        CloudXLogger.DefaultImpls.w$default(this.logger, "SDK disabled by server via traffic control (0%). No ads this session.", r1, i, r1);
                    }
                    return CXResultKt.toFailure(error);
                }
                config = (Config) cXResult.requireSuccess();
                trustedClock = new TrustedClock(r1, 1, r1);
                if (config.getServerTimeMs() != null) {
                    trustedClock.sync(config.getServerTimeMs().longValue());
                } else {
                    CloudXLogger.DefaultImpls.w$default(this.logger, "TrustedClock not synced: init response missing serverTimeMs", r1, i, r1);
                }
                if (config.getDeviceConfig().getDebug()) {
                    LogcatHandler.INSTANCE.setMinLevel(CloudXLogLevel.VERBOSE);
                    CloudXLogger.DefaultImpls.d$default(this.logger, "Debug logging enabled via deviceConfig", r1, i, r1);
                }
                forceTestMode = CXDebugConfig.getForceTestMode();
                if (forceTestMode != null) {
                    zBooleanValue = forceTestMode.booleanValue();
                } else {
                    test = config.getDeviceConfig().getTest();
                }
                if (r5 != 0) {
                    r5 = test;
                    i2 = 1;
                } else {
                    r5 = test;
                    i2 = 0;
                }
                if (i2 != 0) {
                    if (forceTestMode != null) {
                        str7 = "CXDebugConfig";
                    } else {
                        str7 = "deviceConfig";
                    }
                    CloudXLogger.DefaultImpls.d$default(this.logger, "Test mode enabled via " + str7 + " (test=" + r5 + ')', null, 2, null);
                }
                r5 = zBooleanValue;
                r5 = zBooleanValue;
                CloudXLogger.DefaultImpls.i$default(this.logger, "locationSharingEnabled applied: " + config.getLocationSharingEnabled() + " (precise geo in bid requests when privacy allows)", null, 2, null);
                LocationSharingState.INSTANCE.setEnabled(config.getLocationSharingEnabled());
                List<Config.GeoHeader> geoHeaders2 = config.getGeoHeaders();
                linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(geoHeaders2, 10)), 16));
                while (r1.hasNext()) {
                    Pair pair2 = TuplesKt.to(geoHeader.getSource(), geoHeader.getTarget());
                    linkedHashMap.put(pair2.getFirst(), pair2.getSecond());
                }
                GeoService geoService2 = new GeoService(linkedHashMap, new GeoApi(context3, config.getGeoEndpointUrl(), null, 4, null));
                anonymousClass5.L$0 = context3;
                anonymousClass5.L$1 = deviceInfoProvider3;
                anonymousClass5.L$2 = appInfoProvider3;
                anonymousClass5.L$3 = str5;
                anonymousClass5.L$4 = str3;
                anonymousClass5.L$5 = config;
                anonymousClass5.L$6 = trustedClock;
                anonymousClass5.I$0 = r5;
                anonymousClass5.I$1 = i2;
                anonymousClass5.label = 3;
                objFetchAndProcessGeo = geoService2.fetchAndProcessGeo(anonymousClass5);
                if (objFetchAndProcessGeo == coroutine_suspended) {
                    return coroutine_suspended;
                }
                appInfoProvider4 = appInfoProvider3;
                config2 = config;
                objCreateConfigRequest = objFetchAndProcessGeo;
                i3 = i2;
                String str24 = str3;
                trustedClock2 = trustedClock;
                r2 = r5;
                str6 = str24;
                geoInfo = (GeoInfo) objCreateConfigRequest;
                privacyService = new PrivacyService(context3, geoInfo, null, null, null, 28, null);
                deviceInfo = deviceInfoProvider3.getDeviceInfo();
                String sessionId3 = config2.getSessionId();
                if (deviceInfo.isTablet()) {
                    str8 = "tablet";
                } else {
                    str8 = "phone";
                }
                String str25 = str8;
                if (deviceInfo.isTablet()) {
                    i4 = 5;
                } else {
                    i4 = 4;
                }
                trackingFieldResolver = new TrackingFieldResolver(sessionId3, "3.2.0", str6, str25, i4, "", new Function0() { // from class: io.cloudx.sdk.internal.initialization.a
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return InitializationService.g(appInfoProvider4);
                    }
                }, config2.getTrackers(), config2.getRawJson(), geoInfo.getHashedGeoIp(), privacyService);
                InitializationService$initialize$telemetrySdkContext$1 initializationService$initialize$telemetrySdkContext$2 = new InitializationService$initialize$telemetrySdkContext$1(appInfoProvider4, deviceInfo, geoInfo, str6, context3, null);
                anonymousClass5.L$0 = context3;
                anonymousClass5.L$1 = str5;
                anonymousClass5.L$2 = str6;
                anonymousClass5.L$3 = config2;
                anonymousClass5.L$4 = trustedClock2;
                anonymousClass5.L$5 = geoInfo;
                anonymousClass5.L$6 = privacyService;
                anonymousClass5.L$7 = trackingFieldResolver;
                anonymousClass5.I$0 = r2;
                anonymousClass5.I$1 = i3;
                anonymousClass5.label = 4;
                objCoroutineScope = CoroutineScopeKt.coroutineScope(initializationService$initialize$telemetrySdkContext$2, anonymousClass5);
                if (objCoroutineScope == coroutine_suspended) {
                    return coroutine_suspended;
                }
                r12 = r2;
                context4 = context3;
                privacyService2 = privacyService;
                i5 = i3;
                geoInfo2 = geoInfo;
                objCreateConfigRequest = objCoroutineScope;
                str9 = str5;
                str10 = str6;
                config3 = config2;
                trackingFieldResolver2 = trackingFieldResolver;
                telemetrySdkContext = (TelemetrySdkContext) objCreateConfigRequest;
                TelemetryEventsConfig telemetryEventsConfig2 = config3.getTelemetryEventsConfig();
                Context context9 = context4;
                trustedClock3 = trustedClock2;
                String str26 = str9;
                str11 = str9;
                config4 = config3;
                str12 = str10;
                trackingFieldResolver3 = trackingFieldResolver2;
                geoInfo3 = geoInfo2;
                privacyService3 = privacyService2;
                eventTelemetryTracker = new EventTelemetryTracker(telemetrySdkContext, config3.getConfigTelemetryPayload(), EventTelemetryEndpoints.INSTANCE.create(config3), new EventTelemetryApi(context9, str26, telemetryEventsConfig2.getMaxRetries(), (long) (((double) UnityAdsConstants.SafeGuards.InitRequestTimeoutPolicy.MIN_TIMEOUT) * telemetryEventsConfig2.getRetryBaseDelaySeconds()), null, 16, null), new CXPendingEventStore(new File(context4.getFilesDir(), "cloudx_pending_telemetry_events.jsonl"), InitializationService$initialize$eventTelemetryTracker$1.a, new Function1() { // from class: io.cloudx.sdk.internal.initialization.b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return InitializationService.h((String) obj3);
                    }
                }, telemetryEventsConfig2.getMaxPendingStoreSizeBytes()), trustedClock3, telemetryEventsConfig2.getOncePerAuctionEvents(), null, Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE, null);
                sessionMetricsTracker = new SessionMetricsTracker();
                PayloadBuilder.Companion companion2 = PayloadBuilder.INSTANCE;
                String accountId2 = config4.getAccountId();
                String appId2 = config4.getAppId();
                String sessionId4 = config4.getSessionId();
                anonymousClass5.L$0 = context4;
                anonymousClass5.L$1 = str11;
                anonymousClass5.L$2 = str12;
                anonymousClass5.L$3 = config4;
                anonymousClass5.L$4 = trustedClock3;
                anonymousClass5.L$5 = geoInfo3;
                anonymousClass5.L$6 = privacyService3;
                anonymousClass5.L$7 = trackingFieldResolver3;
                anonymousClass5.L$8 = telemetrySdkContext;
                anonymousClass5.L$9 = eventTelemetryTracker;
                anonymousClass5.L$10 = sessionMetricsTracker;
                anonymousClass5.I$0 = r12;
                anonymousClass5.I$1 = i5;
                anonymousClass5.label = 5;
                obj = coroutine_suspended;
                anonymousClass4 = anonymousClass5;
                objCreate = companion2.create(context4, accountId2, appId2, str11, sessionId4, sessionMetricsTracker, trackingFieldResolver3, geoInfo3, privacyService3, str12, anonymousClass4);
                if (objCreate == obj) {
                    return obj;
                }
                sessionMetricsTracker2 = sessionMetricsTracker;
                trustedClock4 = trustedClock3;
                i6 = i5;
                r14 = r12;
                privacyService4 = privacyService3;
                telemetrySdkContext2 = telemetrySdkContext;
                trackingFieldResolver4 = trackingFieldResolver3;
                str13 = str11;
                context5 = context4;
                str14 = str12;
                config5 = config4;
                eventTelemetryTracker2 = eventTelemetryTracker;
                geoInfo4 = geoInfo3;
                PayloadBuilder payloadBuilder2 = (PayloadBuilder) objCreate;
                Context context10 = context5;
                EventTrackerApi eventTrackerApi2 = new EventTrackerApi(context10, config5.getTrackingEndpointUrl(), null, 4, null);
                EventTrackerBulkApi eventTrackerBulkApi2 = new EventTrackerBulkApi(context10, config5.getTrackingEndpointUrl() + "/bulk", null, 4, null);
                geoInfo5 = geoInfo4;
                privacyService5 = privacyService4;
                TrackingFieldResolver trackingFieldResolver8 = trackingFieldResolver4;
                eventTracker = new EventTracker(config5.getAccountId(), trackingFieldResolver8, payloadBuilder2, eventTrackerApi2, eventTrackerBulkApi2, null, new CXPendingEventStore(new File(context5.getFilesDir(), "cloudx_pending_tracking.jsonl"), InitializationService$initialize$trackingEventStore$1.a, new InitializationService$initialize$trackingEventStore$2(EventAM.INSTANCE), 0L, 8, null), 32, null);
                eventTracker.retryPendingEvents();
                eventTelemetryTracker2.retryPendingEvents();
                eventTracker.trackSdkInit();
                eventTelemetryTracker2.trackInit();
                trackingFieldResolver5 = trackingFieldResolver4;
                obj2 = obj;
                r20 = r14;
                eventTelemetryTracker3 = eventTelemetryTracker2;
                str15 = str13;
                sessionMetricsTracker3 = sessionMetricsTracker2;
                str16 = str14;
                CrashReportingService crashReportingService2 = new CrashReportingService(CrashTracker.INSTANCE.create(context5, config5.getAccountId(), eventTracker, payloadBuilder2), CrashTelemetryTracker.INSTANCE.create(context5, telemetrySdkContext2, config5.getConfigTelemetryPayload(), config5.getSdkCrashEndpointUrl(), new CrashTelemetryApi(context10, str13, null, 4, null), trustedClock4));
                crashReportingService2.registerSdkCrashHandler();
                crashReportingService2.sendPendingCrash();
                metricsTracker = new MetricsTracker(config5.getAccountId(), config5.getMetrics(), payloadBuilder2, eventTrackerBulkApi2, null, null, 48, null);
                MetricsCollector.INSTANCE.getInstance().attachTracker(metricsTracker);
                metricsTelemetryTracker = new MetricsTelemetryTracker(telemetrySdkContext2, config5.getConfigTelemetryPayload(), config5.getSdkMetricsEndpointUrl(), new MetricsTelemetryApi(context10, str15, null, 4, null), config5.getTelemetryMetricsConfig(), trustedClock4, null, null, 192, null);
                TelemetryMetricsCollector.INSTANCE.getInstance().attachTracker(metricsTelemetryTracker);
                String sdkLogEndpointUrl2 = config5.getSdkLogEndpointUrl();
                if (config5.getRemoteLogConfig() != null) {
                    config6 = config5;
                } else {
                    config6 = config5;
                }
                winLossTrackerCreate = WinLossTracker.INSTANCE.create(context5, str15, config6.getWinLossEndpointUrl(), config6.getWinLossNotificationPayloadConfig(), trackingFieldResolver5, new CXPendingEventStore<>(new File(context5.getFilesDir(), "cloudx_pending_winloss.jsonl"), new Function1() { // from class: io.cloudx.sdk.internal.initialization.c
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return InitializationService.i((String) obj3);
                    }
                }, new Function1() { // from class: io.cloudx.sdk.internal.initialization.d
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return InitializationService.j((String) obj3);
                    }
                }, 0L, 8, null));
                winLossTrackerCreate.sendPendingEvents();
                databasePath = context5.getDatabasePath("cloudx");
                if (databasePath.exists()) {
                    databasePath.delete();
                    new File(databasePath.getPath() + "-shm").delete();
                    new File(databasePath.getPath() + "-wal").delete();
                    new File(databasePath.getPath() + "-journal").delete();
                }
                adapterPrivacyForwarder = new AdapterPrivacyForwarder(context5, null, null, null, null, metricsTelemetryTracker, null, 94, null);
                adapterPrivacyForwarder.startListening();
                adapterPrivacyForwarder.pushToAdapters();
                initializationService = this;
                AdapterInitializerService adapterInitializerService2 = initializationService.adapterService;
                Map<AdNetwork, Config.Bidder> bidders2 = config6.getBidders();
                if (i6 != 0) {
                    z = true;
                } else {
                    z = false;
                }
                anonymousClass4.L$0 = context5;
                anonymousClass4.L$1 = str15;
                anonymousClass4.L$2 = str16;
                config7 = config6;
                anonymousClass4.L$3 = config7;
                anonymousClass4.L$4 = geoInfo5;
                anonymousClass4.L$5 = privacyService5;
                anonymousClass4.L$6 = trackingFieldResolver5;
                anonymousClass4.L$7 = eventTelemetryTracker3;
                anonymousClass4.L$8 = sessionMetricsTracker3;
                anonymousClass4.L$9 = eventTracker;
                anonymousClass4.L$10 = metricsTracker;
                anonymousClass4.L$11 = metricsTelemetryTracker;
                anonymousClass4.L$12 = winLossTrackerCreate;
                anonymousClass4.L$13 = adapterPrivacyForwarder;
                anonymousClass4.I$0 = r20 == true ? 1 : 0;
                anonymousClass4.label = 6;
                i7 = 2;
                objResolveAndInitialize = adapterInitializerService2.resolveAndInitialize(context5, bidders2, eventTracker, eventTelemetryTracker3, metricsTracker, metricsTelemetryTracker, z, anonymousClass4);
                if (objResolveAndInitialize == obj2) {
                    return obj2;
                }
                adapterPrivacyForwarder2 = adapterPrivacyForwarder;
                i8 = r20 == true ? 1 : 0;
                str17 = str16;
                privacyService6 = privacyService5;
                sessionMetricsTracker4 = sessionMetricsTracker3;
                trackingFieldResolver6 = trackingFieldResolver5;
                geoInfo6 = geoInfo5;
                str18 = str15;
                config8 = config7;
                metricsTracker2 = metricsTracker;
                winLossTracker = winLossTrackerCreate;
                eventTelemetryTracker4 = eventTelemetryTracker3;
                metricsTelemetryTracker2 = metricsTelemetryTracker;
                eventTracker2 = eventTracker;
                cXResult2 = (CXResult) objResolveAndInitialize;
                if (cXResult2 instanceof CXResult.Failure) {
                    adapterPrivacyForwarder2.stopListening();
                    CXLogger.INSTANCE.resetHandlers();
                    return cXResult2;
                }
                AdapterFactories adapterFactories2 = (AdapterFactories) cXResult2.requireSuccess();
                ilrdEndpointUrl = config8.getIlrdEndpointUrl();
                if (ilrdEndpointUrl != null) {
                    CloudXLogger.DefaultImpls.i$default(initializationService.logger, "ILRD tracking enabled: " + ilrdEndpointUrl, null, i7, null);
                    ilrdTracker = new IlrdTracker(config8.getAccountId(), config8.getSessionId(), "3.2.0", new IlrdService(MapsKt.mapOf(TuplesKt.to(IlrdProvider.Platform.AppLovin, new ApplovinIlrd(context5, config8.getAccountName(), null, 4, null))), null, i7, null), new IlrdTrackerApiImpl(str18, ilrdEndpointUrl, CloudXHttpClient.INSTANCE.instance(context5)), AdLoader.INSTANCE.getAuctionResults(), null, 64, null);
                } else {
                    ilrdTracker = null;
                }
                IlrdTracker ilrdTracker3 = ilrdTracker;
                Context context11 = context5;
                Config config10 = config8;
                MetricsTracker metricsTracker4 = metricsTracker2;
                EventTracker eventTracker4 = eventTracker2;
                EventTelemetryTracker eventTelemetryTracker6 = eventTelemetryTracker4;
                MetricsTelemetryTracker metricsTelemetryTracker4 = metricsTelemetryTracker2;
                AdManagerFactories adManagerFactoriesE2 = e(context11, str18, config10, adapterFactories2, sessionMetricsTracker4, metricsTracker4, eventTracker4, winLossTracker, eventTelemetryTracker6, metricsTelemetryTracker4, trackingFieldResolver6, new BidRequestProvider(context5, sessionMetricsTracker4, adapterFactories2.getAdapterBidRequestExtrasProviders(), geoInfo6, privacyService6, config8.getSessionId(), metricsTracker2, metricsTelemetryTracker2, null, str17, i8, null, null, null, null, null, null, null, null, 522496, null));
                return CXResultKt.toSuccess(new CXSdkContext(config8, metricsTracker2, adManagerFactoriesE2.getBanner(), adManagerFactoriesE2.getInterstitial(), adManagerFactoriesE2.getRewarded(), adManagerFactoriesE2.getNative(), eventTracker2, eventTelemetryTracker4, metricsTelemetryTracker2, adapterPrivacyForwarder2, ilrdTracker3));
            case 2:
                String str27 = (String) anonymousClass5.L$4;
                String str28 = (String) anonymousClass5.L$3;
                AppInfoProvider appInfoProvider5 = (AppInfoProvider) anonymousClass5.L$2;
                DeviceInfoProvider deviceInfoProvider4 = (DeviceInfoProvider) anonymousClass5.L$1;
                Context context12 = (Context) anonymousClass5.L$0;
                ResultKt.throwOnFailure(objCreateConfigRequest);
                str5 = str28;
                appInfoProvider3 = appInfoProvider5;
                deviceInfoProvider3 = deviceInfoProvider4;
                context3 = context12;
                i = 2;
                str3 = str27;
                r1 = 0;
                cXResult = (CXResult) objCreateConfigRequest;
                if (cXResult instanceof CXResult.Failure) {
                    error = ((CXResult.Failure) cXResult).getError();
                    if (Intrinsics.areEqual(error.getCode(), CloudXErrorCode.INSTANCE.getSDK_DISABLED())) {
                        CloudXLogger.DefaultImpls.w$default(this.logger, "SDK disabled by server via traffic control (0%). No ads this session.", r1, i, r1);
                    }
                    return CXResultKt.toFailure(error);
                }
                config = (Config) cXResult.requireSuccess();
                trustedClock = new TrustedClock(r1, 1, r1);
                if (config.getServerTimeMs() != null) {
                    trustedClock.sync(config.getServerTimeMs().longValue());
                } else {
                    CloudXLogger.DefaultImpls.w$default(this.logger, "TrustedClock not synced: init response missing serverTimeMs", r1, i, r1);
                }
                if (config.getDeviceConfig().getDebug()) {
                    LogcatHandler.INSTANCE.setMinLevel(CloudXLogLevel.VERBOSE);
                    CloudXLogger.DefaultImpls.d$default(this.logger, "Debug logging enabled via deviceConfig", r1, i, r1);
                }
                forceTestMode = CXDebugConfig.getForceTestMode();
                if (forceTestMode != null) {
                    zBooleanValue = forceTestMode.booleanValue();
                } else {
                    test = config.getDeviceConfig().getTest();
                }
                if (r5 != 0) {
                    r5 = test;
                    i2 = 1;
                } else {
                    r5 = test;
                    i2 = 0;
                }
                if (i2 != 0) {
                    if (forceTestMode != null) {
                        str7 = "CXDebugConfig";
                    } else {
                        str7 = "deviceConfig";
                    }
                    CloudXLogger.DefaultImpls.d$default(this.logger, "Test mode enabled via " + str7 + " (test=" + r5 + ')', null, 2, null);
                }
                r5 = zBooleanValue;
                r5 = zBooleanValue;
                CloudXLogger.DefaultImpls.i$default(this.logger, "locationSharingEnabled applied: " + config.getLocationSharingEnabled() + " (precise geo in bid requests when privacy allows)", null, 2, null);
                LocationSharingState.INSTANCE.setEnabled(config.getLocationSharingEnabled());
                List<Config.GeoHeader> geoHeaders3 = config.getGeoHeaders();
                linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(geoHeaders3, 10)), 16));
                while (r1.hasNext()) {
                    Pair pair3 = TuplesKt.to(geoHeader.getSource(), geoHeader.getTarget());
                    linkedHashMap.put(pair3.getFirst(), pair3.getSecond());
                }
                GeoService geoService3 = new GeoService(linkedHashMap, new GeoApi(context3, config.getGeoEndpointUrl(), null, 4, null));
                anonymousClass5.L$0 = context3;
                anonymousClass5.L$1 = deviceInfoProvider3;
                anonymousClass5.L$2 = appInfoProvider3;
                anonymousClass5.L$3 = str5;
                anonymousClass5.L$4 = str3;
                anonymousClass5.L$5 = config;
                anonymousClass5.L$6 = trustedClock;
                anonymousClass5.I$0 = r5;
                anonymousClass5.I$1 = i2;
                anonymousClass5.label = 3;
                objFetchAndProcessGeo = geoService3.fetchAndProcessGeo(anonymousClass5);
                if (objFetchAndProcessGeo == coroutine_suspended) {
                    return coroutine_suspended;
                }
                appInfoProvider4 = appInfoProvider3;
                config2 = config;
                objCreateConfigRequest = objFetchAndProcessGeo;
                i3 = i2;
                String str29 = str3;
                trustedClock2 = trustedClock;
                r2 = r5;
                str6 = str29;
                geoInfo = (GeoInfo) objCreateConfigRequest;
                privacyService = new PrivacyService(context3, geoInfo, null, null, null, 28, null);
                deviceInfo = deviceInfoProvider3.getDeviceInfo();
                String sessionId5 = config2.getSessionId();
                if (deviceInfo.isTablet()) {
                    str8 = "tablet";
                } else {
                    str8 = "phone";
                }
                String str210 = str8;
                if (deviceInfo.isTablet()) {
                    i4 = 5;
                } else {
                    i4 = 4;
                }
                trackingFieldResolver = new TrackingFieldResolver(sessionId5, "3.2.0", str6, str210, i4, "", new Function0() { // from class: io.cloudx.sdk.internal.initialization.a
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return InitializationService.g(appInfoProvider4);
                    }
                }, config2.getTrackers(), config2.getRawJson(), geoInfo.getHashedGeoIp(), privacyService);
                InitializationService$initialize$telemetrySdkContext$1 initializationService$initialize$telemetrySdkContext$3 = new InitializationService$initialize$telemetrySdkContext$1(appInfoProvider4, deviceInfo, geoInfo, str6, context3, null);
                anonymousClass5.L$0 = context3;
                anonymousClass5.L$1 = str5;
                anonymousClass5.L$2 = str6;
                anonymousClass5.L$3 = config2;
                anonymousClass5.L$4 = trustedClock2;
                anonymousClass5.L$5 = geoInfo;
                anonymousClass5.L$6 = privacyService;
                anonymousClass5.L$7 = trackingFieldResolver;
                anonymousClass5.I$0 = r2;
                anonymousClass5.I$1 = i3;
                anonymousClass5.label = 4;
                objCoroutineScope = CoroutineScopeKt.coroutineScope(initializationService$initialize$telemetrySdkContext$3, anonymousClass5);
                if (objCoroutineScope == coroutine_suspended) {
                    return coroutine_suspended;
                }
                r12 = r2;
                context4 = context3;
                privacyService2 = privacyService;
                i5 = i3;
                geoInfo2 = geoInfo;
                objCreateConfigRequest = objCoroutineScope;
                str9 = str5;
                str10 = str6;
                config3 = config2;
                trackingFieldResolver2 = trackingFieldResolver;
                telemetrySdkContext = (TelemetrySdkContext) objCreateConfigRequest;
                TelemetryEventsConfig telemetryEventsConfig3 = config3.getTelemetryEventsConfig();
                Context context13 = context4;
                trustedClock3 = trustedClock2;
                String str211 = str9;
                str11 = str9;
                config4 = config3;
                str12 = str10;
                trackingFieldResolver3 = trackingFieldResolver2;
                geoInfo3 = geoInfo2;
                privacyService3 = privacyService2;
                eventTelemetryTracker = new EventTelemetryTracker(telemetrySdkContext, config3.getConfigTelemetryPayload(), EventTelemetryEndpoints.INSTANCE.create(config3), new EventTelemetryApi(context13, str211, telemetryEventsConfig3.getMaxRetries(), (long) (((double) UnityAdsConstants.SafeGuards.InitRequestTimeoutPolicy.MIN_TIMEOUT) * telemetryEventsConfig3.getRetryBaseDelaySeconds()), null, 16, null), new CXPendingEventStore(new File(context4.getFilesDir(), "cloudx_pending_telemetry_events.jsonl"), InitializationService$initialize$eventTelemetryTracker$1.a, new Function1() { // from class: io.cloudx.sdk.internal.initialization.b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return InitializationService.h((String) obj3);
                    }
                }, telemetryEventsConfig3.getMaxPendingStoreSizeBytes()), trustedClock3, telemetryEventsConfig3.getOncePerAuctionEvents(), null, Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE, null);
                sessionMetricsTracker = new SessionMetricsTracker();
                PayloadBuilder.Companion companion3 = PayloadBuilder.INSTANCE;
                String accountId3 = config4.getAccountId();
                String appId3 = config4.getAppId();
                String sessionId6 = config4.getSessionId();
                anonymousClass5.L$0 = context4;
                anonymousClass5.L$1 = str11;
                anonymousClass5.L$2 = str12;
                anonymousClass5.L$3 = config4;
                anonymousClass5.L$4 = trustedClock3;
                anonymousClass5.L$5 = geoInfo3;
                anonymousClass5.L$6 = privacyService3;
                anonymousClass5.L$7 = trackingFieldResolver3;
                anonymousClass5.L$8 = telemetrySdkContext;
                anonymousClass5.L$9 = eventTelemetryTracker;
                anonymousClass5.L$10 = sessionMetricsTracker;
                anonymousClass5.I$0 = r12;
                anonymousClass5.I$1 = i5;
                anonymousClass5.label = 5;
                obj = coroutine_suspended;
                anonymousClass4 = anonymousClass5;
                objCreate = companion3.create(context4, accountId3, appId3, str11, sessionId6, sessionMetricsTracker, trackingFieldResolver3, geoInfo3, privacyService3, str12, anonymousClass4);
                if (objCreate == obj) {
                    return obj;
                }
                sessionMetricsTracker2 = sessionMetricsTracker;
                trustedClock4 = trustedClock3;
                i6 = i5;
                r14 = r12;
                privacyService4 = privacyService3;
                telemetrySdkContext2 = telemetrySdkContext;
                trackingFieldResolver4 = trackingFieldResolver3;
                str13 = str11;
                context5 = context4;
                str14 = str12;
                config5 = config4;
                eventTelemetryTracker2 = eventTelemetryTracker;
                geoInfo4 = geoInfo3;
                PayloadBuilder payloadBuilder3 = (PayloadBuilder) objCreate;
                Context context14 = context5;
                EventTrackerApi eventTrackerApi3 = new EventTrackerApi(context14, config5.getTrackingEndpointUrl(), null, 4, null);
                EventTrackerBulkApi eventTrackerBulkApi3 = new EventTrackerBulkApi(context14, config5.getTrackingEndpointUrl() + "/bulk", null, 4, null);
                geoInfo5 = geoInfo4;
                privacyService5 = privacyService4;
                TrackingFieldResolver trackingFieldResolver9 = trackingFieldResolver4;
                eventTracker = new EventTracker(config5.getAccountId(), trackingFieldResolver9, payloadBuilder3, eventTrackerApi3, eventTrackerBulkApi3, null, new CXPendingEventStore(new File(context5.getFilesDir(), "cloudx_pending_tracking.jsonl"), InitializationService$initialize$trackingEventStore$1.a, new InitializationService$initialize$trackingEventStore$2(EventAM.INSTANCE), 0L, 8, null), 32, null);
                eventTracker.retryPendingEvents();
                eventTelemetryTracker2.retryPendingEvents();
                eventTracker.trackSdkInit();
                eventTelemetryTracker2.trackInit();
                trackingFieldResolver5 = trackingFieldResolver4;
                obj2 = obj;
                r20 = r14;
                eventTelemetryTracker3 = eventTelemetryTracker2;
                str15 = str13;
                sessionMetricsTracker3 = sessionMetricsTracker2;
                str16 = str14;
                CrashReportingService crashReportingService3 = new CrashReportingService(CrashTracker.INSTANCE.create(context5, config5.getAccountId(), eventTracker, payloadBuilder3), CrashTelemetryTracker.INSTANCE.create(context5, telemetrySdkContext2, config5.getConfigTelemetryPayload(), config5.getSdkCrashEndpointUrl(), new CrashTelemetryApi(context14, str13, null, 4, null), trustedClock4));
                crashReportingService3.registerSdkCrashHandler();
                crashReportingService3.sendPendingCrash();
                metricsTracker = new MetricsTracker(config5.getAccountId(), config5.getMetrics(), payloadBuilder3, eventTrackerBulkApi3, null, null, 48, null);
                MetricsCollector.INSTANCE.getInstance().attachTracker(metricsTracker);
                metricsTelemetryTracker = new MetricsTelemetryTracker(telemetrySdkContext2, config5.getConfigTelemetryPayload(), config5.getSdkMetricsEndpointUrl(), new MetricsTelemetryApi(context14, str15, null, 4, null), config5.getTelemetryMetricsConfig(), trustedClock4, null, null, 192, null);
                TelemetryMetricsCollector.INSTANCE.getInstance().attachTracker(metricsTelemetryTracker);
                String sdkLogEndpointUrl3 = config5.getSdkLogEndpointUrl();
                if (config5.getRemoteLogConfig() != null) {
                    config6 = config5;
                } else {
                    config6 = config5;
                }
                winLossTrackerCreate = WinLossTracker.INSTANCE.create(context5, str15, config6.getWinLossEndpointUrl(), config6.getWinLossNotificationPayloadConfig(), trackingFieldResolver5, new CXPendingEventStore<>(new File(context5.getFilesDir(), "cloudx_pending_winloss.jsonl"), new Function1() { // from class: io.cloudx.sdk.internal.initialization.c
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return InitializationService.i((String) obj3);
                    }
                }, new Function1() { // from class: io.cloudx.sdk.internal.initialization.d
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return InitializationService.j((String) obj3);
                    }
                }, 0L, 8, null));
                winLossTrackerCreate.sendPendingEvents();
                databasePath = context5.getDatabasePath("cloudx");
                if (databasePath.exists()) {
                    databasePath.delete();
                    new File(databasePath.getPath() + "-shm").delete();
                    new File(databasePath.getPath() + "-wal").delete();
                    new File(databasePath.getPath() + "-journal").delete();
                }
                adapterPrivacyForwarder = new AdapterPrivacyForwarder(context5, null, null, null, null, metricsTelemetryTracker, null, 94, null);
                adapterPrivacyForwarder.startListening();
                adapterPrivacyForwarder.pushToAdapters();
                initializationService = this;
                AdapterInitializerService adapterInitializerService3 = initializationService.adapterService;
                Map<AdNetwork, Config.Bidder> bidders3 = config6.getBidders();
                if (i6 != 0) {
                    z = true;
                } else {
                    z = false;
                }
                anonymousClass4.L$0 = context5;
                anonymousClass4.L$1 = str15;
                anonymousClass4.L$2 = str16;
                config7 = config6;
                anonymousClass4.L$3 = config7;
                anonymousClass4.L$4 = geoInfo5;
                anonymousClass4.L$5 = privacyService5;
                anonymousClass4.L$6 = trackingFieldResolver5;
                anonymousClass4.L$7 = eventTelemetryTracker3;
                anonymousClass4.L$8 = sessionMetricsTracker3;
                anonymousClass4.L$9 = eventTracker;
                anonymousClass4.L$10 = metricsTracker;
                anonymousClass4.L$11 = metricsTelemetryTracker;
                anonymousClass4.L$12 = winLossTrackerCreate;
                anonymousClass4.L$13 = adapterPrivacyForwarder;
                anonymousClass4.I$0 = r20 == true ? 1 : 0;
                anonymousClass4.label = 6;
                i7 = 2;
                objResolveAndInitialize = adapterInitializerService3.resolveAndInitialize(context5, bidders3, eventTracker, eventTelemetryTracker3, metricsTracker, metricsTelemetryTracker, z, anonymousClass4);
                if (objResolveAndInitialize == obj2) {
                    return obj2;
                }
                adapterPrivacyForwarder2 = adapterPrivacyForwarder;
                i8 = r20 == true ? 1 : 0;
                str17 = str16;
                privacyService6 = privacyService5;
                sessionMetricsTracker4 = sessionMetricsTracker3;
                trackingFieldResolver6 = trackingFieldResolver5;
                geoInfo6 = geoInfo5;
                str18 = str15;
                config8 = config7;
                metricsTracker2 = metricsTracker;
                winLossTracker = winLossTrackerCreate;
                eventTelemetryTracker4 = eventTelemetryTracker3;
                metricsTelemetryTracker2 = metricsTelemetryTracker;
                eventTracker2 = eventTracker;
                cXResult2 = (CXResult) objResolveAndInitialize;
                if (cXResult2 instanceof CXResult.Failure) {
                    adapterPrivacyForwarder2.stopListening();
                    CXLogger.INSTANCE.resetHandlers();
                    return cXResult2;
                }
                AdapterFactories adapterFactories3 = (AdapterFactories) cXResult2.requireSuccess();
                ilrdEndpointUrl = config8.getIlrdEndpointUrl();
                if (ilrdEndpointUrl != null) {
                    CloudXLogger.DefaultImpls.i$default(initializationService.logger, "ILRD tracking enabled: " + ilrdEndpointUrl, null, i7, null);
                    ilrdTracker = new IlrdTracker(config8.getAccountId(), config8.getSessionId(), "3.2.0", new IlrdService(MapsKt.mapOf(TuplesKt.to(IlrdProvider.Platform.AppLovin, new ApplovinIlrd(context5, config8.getAccountName(), null, 4, null))), null, i7, null), new IlrdTrackerApiImpl(str18, ilrdEndpointUrl, CloudXHttpClient.INSTANCE.instance(context5)), AdLoader.INSTANCE.getAuctionResults(), null, 64, null);
                } else {
                    ilrdTracker = null;
                }
                IlrdTracker ilrdTracker4 = ilrdTracker;
                Context context15 = context5;
                Config config11 = config8;
                MetricsTracker metricsTracker5 = metricsTracker2;
                EventTracker eventTracker5 = eventTracker2;
                EventTelemetryTracker eventTelemetryTracker7 = eventTelemetryTracker4;
                MetricsTelemetryTracker metricsTelemetryTracker5 = metricsTelemetryTracker2;
                AdManagerFactories adManagerFactoriesE3 = e(context15, str18, config11, adapterFactories3, sessionMetricsTracker4, metricsTracker5, eventTracker5, winLossTracker, eventTelemetryTracker7, metricsTelemetryTracker5, trackingFieldResolver6, new BidRequestProvider(context5, sessionMetricsTracker4, adapterFactories3.getAdapterBidRequestExtrasProviders(), geoInfo6, privacyService6, config8.getSessionId(), metricsTracker2, metricsTelemetryTracker2, null, str17, i8, null, null, null, null, null, null, null, null, 522496, null));
                return CXResultKt.toSuccess(new CXSdkContext(config8, metricsTracker2, adManagerFactoriesE3.getBanner(), adManagerFactoriesE3.getInterstitial(), adManagerFactoriesE3.getRewarded(), adManagerFactoriesE3.getNative(), eventTracker2, eventTelemetryTracker4, metricsTelemetryTracker2, adapterPrivacyForwarder2, ilrdTracker4));
            case 3:
                i3 = anonymousClass5.I$1;
                int i10 = anonymousClass5.I$0;
                trustedClock2 = (TrustedClock) anonymousClass5.L$6;
                Config config12 = (Config) anonymousClass5.L$5;
                str6 = (String) anonymousClass5.L$4;
                str5 = (String) anonymousClass5.L$3;
                AppInfoProvider appInfoProvider6 = (AppInfoProvider) anonymousClass5.L$2;
                deviceInfoProvider3 = (DeviceInfoProvider) anonymousClass5.L$1;
                context3 = (Context) anonymousClass5.L$0;
                ResultKt.throwOnFailure(objCreateConfigRequest);
                config2 = config12;
                appInfoProvider4 = appInfoProvider6;
                r2 = i10;
                geoInfo = (GeoInfo) objCreateConfigRequest;
                privacyService = new PrivacyService(context3, geoInfo, null, null, null, 28, null);
                deviceInfo = deviceInfoProvider3.getDeviceInfo();
                String sessionId7 = config2.getSessionId();
                if (deviceInfo.isTablet()) {
                    str8 = "tablet";
                } else {
                    str8 = "phone";
                }
                String str212 = str8;
                if (deviceInfo.isTablet()) {
                    i4 = 5;
                } else {
                    i4 = 4;
                }
                trackingFieldResolver = new TrackingFieldResolver(sessionId7, "3.2.0", str6, str212, i4, "", new Function0() { // from class: io.cloudx.sdk.internal.initialization.a
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return InitializationService.g(appInfoProvider4);
                    }
                }, config2.getTrackers(), config2.getRawJson(), geoInfo.getHashedGeoIp(), privacyService);
                InitializationService$initialize$telemetrySdkContext$1 initializationService$initialize$telemetrySdkContext$4 = new InitializationService$initialize$telemetrySdkContext$1(appInfoProvider4, deviceInfo, geoInfo, str6, context3, null);
                anonymousClass5.L$0 = context3;
                anonymousClass5.L$1 = str5;
                anonymousClass5.L$2 = str6;
                anonymousClass5.L$3 = config2;
                anonymousClass5.L$4 = trustedClock2;
                anonymousClass5.L$5 = geoInfo;
                anonymousClass5.L$6 = privacyService;
                anonymousClass5.L$7 = trackingFieldResolver;
                anonymousClass5.I$0 = r2;
                anonymousClass5.I$1 = i3;
                anonymousClass5.label = 4;
                objCoroutineScope = CoroutineScopeKt.coroutineScope(initializationService$initialize$telemetrySdkContext$4, anonymousClass5);
                if (objCoroutineScope == coroutine_suspended) {
                    return coroutine_suspended;
                }
                r12 = r2;
                context4 = context3;
                privacyService2 = privacyService;
                i5 = i3;
                geoInfo2 = geoInfo;
                objCreateConfigRequest = objCoroutineScope;
                str9 = str5;
                str10 = str6;
                config3 = config2;
                trackingFieldResolver2 = trackingFieldResolver;
                telemetrySdkContext = (TelemetrySdkContext) objCreateConfigRequest;
                TelemetryEventsConfig telemetryEventsConfig4 = config3.getTelemetryEventsConfig();
                Context context16 = context4;
                trustedClock3 = trustedClock2;
                String str213 = str9;
                str11 = str9;
                config4 = config3;
                str12 = str10;
                trackingFieldResolver3 = trackingFieldResolver2;
                geoInfo3 = geoInfo2;
                privacyService3 = privacyService2;
                eventTelemetryTracker = new EventTelemetryTracker(telemetrySdkContext, config3.getConfigTelemetryPayload(), EventTelemetryEndpoints.INSTANCE.create(config3), new EventTelemetryApi(context16, str213, telemetryEventsConfig4.getMaxRetries(), (long) (((double) UnityAdsConstants.SafeGuards.InitRequestTimeoutPolicy.MIN_TIMEOUT) * telemetryEventsConfig4.getRetryBaseDelaySeconds()), null, 16, null), new CXPendingEventStore(new File(context4.getFilesDir(), "cloudx_pending_telemetry_events.jsonl"), InitializationService$initialize$eventTelemetryTracker$1.a, new Function1() { // from class: io.cloudx.sdk.internal.initialization.b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return InitializationService.h((String) obj3);
                    }
                }, telemetryEventsConfig4.getMaxPendingStoreSizeBytes()), trustedClock3, telemetryEventsConfig4.getOncePerAuctionEvents(), null, Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE, null);
                sessionMetricsTracker = new SessionMetricsTracker();
                PayloadBuilder.Companion companion4 = PayloadBuilder.INSTANCE;
                String accountId4 = config4.getAccountId();
                String appId4 = config4.getAppId();
                String sessionId8 = config4.getSessionId();
                anonymousClass5.L$0 = context4;
                anonymousClass5.L$1 = str11;
                anonymousClass5.L$2 = str12;
                anonymousClass5.L$3 = config4;
                anonymousClass5.L$4 = trustedClock3;
                anonymousClass5.L$5 = geoInfo3;
                anonymousClass5.L$6 = privacyService3;
                anonymousClass5.L$7 = trackingFieldResolver3;
                anonymousClass5.L$8 = telemetrySdkContext;
                anonymousClass5.L$9 = eventTelemetryTracker;
                anonymousClass5.L$10 = sessionMetricsTracker;
                anonymousClass5.I$0 = r12;
                anonymousClass5.I$1 = i5;
                anonymousClass5.label = 5;
                obj = coroutine_suspended;
                anonymousClass4 = anonymousClass5;
                objCreate = companion4.create(context4, accountId4, appId4, str11, sessionId8, sessionMetricsTracker, trackingFieldResolver3, geoInfo3, privacyService3, str12, anonymousClass4);
                if (objCreate == obj) {
                    return obj;
                }
                sessionMetricsTracker2 = sessionMetricsTracker;
                trustedClock4 = trustedClock3;
                i6 = i5;
                r14 = r12;
                privacyService4 = privacyService3;
                telemetrySdkContext2 = telemetrySdkContext;
                trackingFieldResolver4 = trackingFieldResolver3;
                str13 = str11;
                context5 = context4;
                str14 = str12;
                config5 = config4;
                eventTelemetryTracker2 = eventTelemetryTracker;
                geoInfo4 = geoInfo3;
                PayloadBuilder payloadBuilder4 = (PayloadBuilder) objCreate;
                Context context17 = context5;
                EventTrackerApi eventTrackerApi4 = new EventTrackerApi(context17, config5.getTrackingEndpointUrl(), null, 4, null);
                EventTrackerBulkApi eventTrackerBulkApi4 = new EventTrackerBulkApi(context17, config5.getTrackingEndpointUrl() + "/bulk", null, 4, null);
                geoInfo5 = geoInfo4;
                privacyService5 = privacyService4;
                TrackingFieldResolver trackingFieldResolver10 = trackingFieldResolver4;
                eventTracker = new EventTracker(config5.getAccountId(), trackingFieldResolver10, payloadBuilder4, eventTrackerApi4, eventTrackerBulkApi4, null, new CXPendingEventStore(new File(context5.getFilesDir(), "cloudx_pending_tracking.jsonl"), InitializationService$initialize$trackingEventStore$1.a, new InitializationService$initialize$trackingEventStore$2(EventAM.INSTANCE), 0L, 8, null), 32, null);
                eventTracker.retryPendingEvents();
                eventTelemetryTracker2.retryPendingEvents();
                eventTracker.trackSdkInit();
                eventTelemetryTracker2.trackInit();
                trackingFieldResolver5 = trackingFieldResolver4;
                obj2 = obj;
                r20 = r14;
                eventTelemetryTracker3 = eventTelemetryTracker2;
                str15 = str13;
                sessionMetricsTracker3 = sessionMetricsTracker2;
                str16 = str14;
                CrashReportingService crashReportingService4 = new CrashReportingService(CrashTracker.INSTANCE.create(context5, config5.getAccountId(), eventTracker, payloadBuilder4), CrashTelemetryTracker.INSTANCE.create(context5, telemetrySdkContext2, config5.getConfigTelemetryPayload(), config5.getSdkCrashEndpointUrl(), new CrashTelemetryApi(context17, str13, null, 4, null), trustedClock4));
                crashReportingService4.registerSdkCrashHandler();
                crashReportingService4.sendPendingCrash();
                metricsTracker = new MetricsTracker(config5.getAccountId(), config5.getMetrics(), payloadBuilder4, eventTrackerBulkApi4, null, null, 48, null);
                MetricsCollector.INSTANCE.getInstance().attachTracker(metricsTracker);
                metricsTelemetryTracker = new MetricsTelemetryTracker(telemetrySdkContext2, config5.getConfigTelemetryPayload(), config5.getSdkMetricsEndpointUrl(), new MetricsTelemetryApi(context17, str15, null, 4, null), config5.getTelemetryMetricsConfig(), trustedClock4, null, null, 192, null);
                TelemetryMetricsCollector.INSTANCE.getInstance().attachTracker(metricsTelemetryTracker);
                String sdkLogEndpointUrl4 = config5.getSdkLogEndpointUrl();
                if (config5.getRemoteLogConfig() != null) {
                    config6 = config5;
                } else {
                    config6 = config5;
                }
                winLossTrackerCreate = WinLossTracker.INSTANCE.create(context5, str15, config6.getWinLossEndpointUrl(), config6.getWinLossNotificationPayloadConfig(), trackingFieldResolver5, new CXPendingEventStore<>(new File(context5.getFilesDir(), "cloudx_pending_winloss.jsonl"), new Function1() { // from class: io.cloudx.sdk.internal.initialization.c
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return InitializationService.i((String) obj3);
                    }
                }, new Function1() { // from class: io.cloudx.sdk.internal.initialization.d
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return InitializationService.j((String) obj3);
                    }
                }, 0L, 8, null));
                winLossTrackerCreate.sendPendingEvents();
                databasePath = context5.getDatabasePath("cloudx");
                if (databasePath.exists()) {
                    databasePath.delete();
                    new File(databasePath.getPath() + "-shm").delete();
                    new File(databasePath.getPath() + "-wal").delete();
                    new File(databasePath.getPath() + "-journal").delete();
                }
                adapterPrivacyForwarder = new AdapterPrivacyForwarder(context5, null, null, null, null, metricsTelemetryTracker, null, 94, null);
                adapterPrivacyForwarder.startListening();
                adapterPrivacyForwarder.pushToAdapters();
                initializationService = this;
                AdapterInitializerService adapterInitializerService4 = initializationService.adapterService;
                Map<AdNetwork, Config.Bidder> bidders4 = config6.getBidders();
                if (i6 != 0) {
                    z = true;
                } else {
                    z = false;
                }
                anonymousClass4.L$0 = context5;
                anonymousClass4.L$1 = str15;
                anonymousClass4.L$2 = str16;
                config7 = config6;
                anonymousClass4.L$3 = config7;
                anonymousClass4.L$4 = geoInfo5;
                anonymousClass4.L$5 = privacyService5;
                anonymousClass4.L$6 = trackingFieldResolver5;
                anonymousClass4.L$7 = eventTelemetryTracker3;
                anonymousClass4.L$8 = sessionMetricsTracker3;
                anonymousClass4.L$9 = eventTracker;
                anonymousClass4.L$10 = metricsTracker;
                anonymousClass4.L$11 = metricsTelemetryTracker;
                anonymousClass4.L$12 = winLossTrackerCreate;
                anonymousClass4.L$13 = adapterPrivacyForwarder;
                anonymousClass4.I$0 = r20 == true ? 1 : 0;
                anonymousClass4.label = 6;
                i7 = 2;
                objResolveAndInitialize = adapterInitializerService4.resolveAndInitialize(context5, bidders4, eventTracker, eventTelemetryTracker3, metricsTracker, metricsTelemetryTracker, z, anonymousClass4);
                if (objResolveAndInitialize == obj2) {
                    return obj2;
                }
                adapterPrivacyForwarder2 = adapterPrivacyForwarder;
                i8 = r20 == true ? 1 : 0;
                str17 = str16;
                privacyService6 = privacyService5;
                sessionMetricsTracker4 = sessionMetricsTracker3;
                trackingFieldResolver6 = trackingFieldResolver5;
                geoInfo6 = geoInfo5;
                str18 = str15;
                config8 = config7;
                metricsTracker2 = metricsTracker;
                winLossTracker = winLossTrackerCreate;
                eventTelemetryTracker4 = eventTelemetryTracker3;
                metricsTelemetryTracker2 = metricsTelemetryTracker;
                eventTracker2 = eventTracker;
                cXResult2 = (CXResult) objResolveAndInitialize;
                if (cXResult2 instanceof CXResult.Failure) {
                    adapterPrivacyForwarder2.stopListening();
                    CXLogger.INSTANCE.resetHandlers();
                    return cXResult2;
                }
                AdapterFactories adapterFactories4 = (AdapterFactories) cXResult2.requireSuccess();
                ilrdEndpointUrl = config8.getIlrdEndpointUrl();
                if (ilrdEndpointUrl != null) {
                    CloudXLogger.DefaultImpls.i$default(initializationService.logger, "ILRD tracking enabled: " + ilrdEndpointUrl, null, i7, null);
                    ilrdTracker = new IlrdTracker(config8.getAccountId(), config8.getSessionId(), "3.2.0", new IlrdService(MapsKt.mapOf(TuplesKt.to(IlrdProvider.Platform.AppLovin, new ApplovinIlrd(context5, config8.getAccountName(), null, 4, null))), null, i7, null), new IlrdTrackerApiImpl(str18, ilrdEndpointUrl, CloudXHttpClient.INSTANCE.instance(context5)), AdLoader.INSTANCE.getAuctionResults(), null, 64, null);
                } else {
                    ilrdTracker = null;
                }
                IlrdTracker ilrdTracker5 = ilrdTracker;
                Context context18 = context5;
                Config config13 = config8;
                MetricsTracker metricsTracker6 = metricsTracker2;
                EventTracker eventTracker6 = eventTracker2;
                EventTelemetryTracker eventTelemetryTracker8 = eventTelemetryTracker4;
                MetricsTelemetryTracker metricsTelemetryTracker6 = metricsTelemetryTracker2;
                AdManagerFactories adManagerFactoriesE4 = e(context18, str18, config13, adapterFactories4, sessionMetricsTracker4, metricsTracker6, eventTracker6, winLossTracker, eventTelemetryTracker8, metricsTelemetryTracker6, trackingFieldResolver6, new BidRequestProvider(context5, sessionMetricsTracker4, adapterFactories4.getAdapterBidRequestExtrasProviders(), geoInfo6, privacyService6, config8.getSessionId(), metricsTracker2, metricsTelemetryTracker2, null, str17, i8, null, null, null, null, null, null, null, null, 522496, null));
                return CXResultKt.toSuccess(new CXSdkContext(config8, metricsTracker2, adManagerFactoriesE4.getBanner(), adManagerFactoriesE4.getInterstitial(), adManagerFactoriesE4.getRewarded(), adManagerFactoriesE4.getNative(), eventTracker2, eventTelemetryTracker4, metricsTelemetryTracker2, adapterPrivacyForwarder2, ilrdTracker5));
            case 4:
                int i11 = anonymousClass5.I$1;
                int i12 = anonymousClass5.I$0;
                TrackingFieldResolver trackingFieldResolver11 = (TrackingFieldResolver) anonymousClass5.L$7;
                PrivacyService privacyService7 = (PrivacyService) anonymousClass5.L$6;
                GeoInfo geoInfo7 = (GeoInfo) anonymousClass5.L$5;
                TrustedClock trustedClock6 = (TrustedClock) anonymousClass5.L$4;
                Config config14 = (Config) anonymousClass5.L$3;
                String str30 = (String) anonymousClass5.L$2;
                String str31 = (String) anonymousClass5.L$1;
                context4 = (Context) anonymousClass5.L$0;
                ResultKt.throwOnFailure(objCreateConfigRequest);
                i5 = i11;
                r12 = i12;
                trackingFieldResolver2 = trackingFieldResolver11;
                trustedClock2 = trustedClock6;
                str10 = str30;
                geoInfo2 = geoInfo7;
                config3 = config14;
                privacyService2 = privacyService7;
                str9 = str31;
                telemetrySdkContext = (TelemetrySdkContext) objCreateConfigRequest;
                TelemetryEventsConfig telemetryEventsConfig5 = config3.getTelemetryEventsConfig();
                Context context19 = context4;
                trustedClock3 = trustedClock2;
                String str214 = str9;
                str11 = str9;
                config4 = config3;
                str12 = str10;
                trackingFieldResolver3 = trackingFieldResolver2;
                geoInfo3 = geoInfo2;
                privacyService3 = privacyService2;
                eventTelemetryTracker = new EventTelemetryTracker(telemetrySdkContext, config3.getConfigTelemetryPayload(), EventTelemetryEndpoints.INSTANCE.create(config3), new EventTelemetryApi(context19, str214, telemetryEventsConfig5.getMaxRetries(), (long) (((double) UnityAdsConstants.SafeGuards.InitRequestTimeoutPolicy.MIN_TIMEOUT) * telemetryEventsConfig5.getRetryBaseDelaySeconds()), null, 16, null), new CXPendingEventStore(new File(context4.getFilesDir(), "cloudx_pending_telemetry_events.jsonl"), InitializationService$initialize$eventTelemetryTracker$1.a, new Function1() { // from class: io.cloudx.sdk.internal.initialization.b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return InitializationService.h((String) obj3);
                    }
                }, telemetryEventsConfig5.getMaxPendingStoreSizeBytes()), trustedClock3, telemetryEventsConfig5.getOncePerAuctionEvents(), null, Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE, null);
                sessionMetricsTracker = new SessionMetricsTracker();
                PayloadBuilder.Companion companion5 = PayloadBuilder.INSTANCE;
                String accountId5 = config4.getAccountId();
                String appId5 = config4.getAppId();
                String sessionId9 = config4.getSessionId();
                anonymousClass5.L$0 = context4;
                anonymousClass5.L$1 = str11;
                anonymousClass5.L$2 = str12;
                anonymousClass5.L$3 = config4;
                anonymousClass5.L$4 = trustedClock3;
                anonymousClass5.L$5 = geoInfo3;
                anonymousClass5.L$6 = privacyService3;
                anonymousClass5.L$7 = trackingFieldResolver3;
                anonymousClass5.L$8 = telemetrySdkContext;
                anonymousClass5.L$9 = eventTelemetryTracker;
                anonymousClass5.L$10 = sessionMetricsTracker;
                anonymousClass5.I$0 = r12;
                anonymousClass5.I$1 = i5;
                anonymousClass5.label = 5;
                obj = coroutine_suspended;
                anonymousClass4 = anonymousClass5;
                objCreate = companion5.create(context4, accountId5, appId5, str11, sessionId9, sessionMetricsTracker, trackingFieldResolver3, geoInfo3, privacyService3, str12, anonymousClass4);
                if (objCreate == obj) {
                    return obj;
                }
                sessionMetricsTracker2 = sessionMetricsTracker;
                trustedClock4 = trustedClock3;
                i6 = i5;
                r14 = r12;
                privacyService4 = privacyService3;
                telemetrySdkContext2 = telemetrySdkContext;
                trackingFieldResolver4 = trackingFieldResolver3;
                str13 = str11;
                context5 = context4;
                str14 = str12;
                config5 = config4;
                eventTelemetryTracker2 = eventTelemetryTracker;
                geoInfo4 = geoInfo3;
                PayloadBuilder payloadBuilder5 = (PayloadBuilder) objCreate;
                Context context110 = context5;
                EventTrackerApi eventTrackerApi5 = new EventTrackerApi(context110, config5.getTrackingEndpointUrl(), null, 4, null);
                EventTrackerBulkApi eventTrackerBulkApi5 = new EventTrackerBulkApi(context110, config5.getTrackingEndpointUrl() + "/bulk", null, 4, null);
                geoInfo5 = geoInfo4;
                privacyService5 = privacyService4;
                TrackingFieldResolver trackingFieldResolver12 = trackingFieldResolver4;
                eventTracker = new EventTracker(config5.getAccountId(), trackingFieldResolver12, payloadBuilder5, eventTrackerApi5, eventTrackerBulkApi5, null, new CXPendingEventStore(new File(context5.getFilesDir(), "cloudx_pending_tracking.jsonl"), InitializationService$initialize$trackingEventStore$1.a, new InitializationService$initialize$trackingEventStore$2(EventAM.INSTANCE), 0L, 8, null), 32, null);
                eventTracker.retryPendingEvents();
                eventTelemetryTracker2.retryPendingEvents();
                eventTracker.trackSdkInit();
                eventTelemetryTracker2.trackInit();
                trackingFieldResolver5 = trackingFieldResolver4;
                obj2 = obj;
                r20 = r14;
                eventTelemetryTracker3 = eventTelemetryTracker2;
                str15 = str13;
                sessionMetricsTracker3 = sessionMetricsTracker2;
                str16 = str14;
                CrashReportingService crashReportingService5 = new CrashReportingService(CrashTracker.INSTANCE.create(context5, config5.getAccountId(), eventTracker, payloadBuilder5), CrashTelemetryTracker.INSTANCE.create(context5, telemetrySdkContext2, config5.getConfigTelemetryPayload(), config5.getSdkCrashEndpointUrl(), new CrashTelemetryApi(context110, str13, null, 4, null), trustedClock4));
                crashReportingService5.registerSdkCrashHandler();
                crashReportingService5.sendPendingCrash();
                metricsTracker = new MetricsTracker(config5.getAccountId(), config5.getMetrics(), payloadBuilder5, eventTrackerBulkApi5, null, null, 48, null);
                MetricsCollector.INSTANCE.getInstance().attachTracker(metricsTracker);
                metricsTelemetryTracker = new MetricsTelemetryTracker(telemetrySdkContext2, config5.getConfigTelemetryPayload(), config5.getSdkMetricsEndpointUrl(), new MetricsTelemetryApi(context110, str15, null, 4, null), config5.getTelemetryMetricsConfig(), trustedClock4, null, null, 192, null);
                TelemetryMetricsCollector.INSTANCE.getInstance().attachTracker(metricsTelemetryTracker);
                String sdkLogEndpointUrl5 = config5.getSdkLogEndpointUrl();
                if (config5.getRemoteLogConfig() != null) {
                    config6 = config5;
                } else {
                    config6 = config5;
                }
                winLossTrackerCreate = WinLossTracker.INSTANCE.create(context5, str15, config6.getWinLossEndpointUrl(), config6.getWinLossNotificationPayloadConfig(), trackingFieldResolver5, new CXPendingEventStore<>(new File(context5.getFilesDir(), "cloudx_pending_winloss.jsonl"), new Function1() { // from class: io.cloudx.sdk.internal.initialization.c
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return InitializationService.i((String) obj3);
                    }
                }, new Function1() { // from class: io.cloudx.sdk.internal.initialization.d
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return InitializationService.j((String) obj3);
                    }
                }, 0L, 8, null));
                winLossTrackerCreate.sendPendingEvents();
                databasePath = context5.getDatabasePath("cloudx");
                if (databasePath.exists()) {
                    databasePath.delete();
                    new File(databasePath.getPath() + "-shm").delete();
                    new File(databasePath.getPath() + "-wal").delete();
                    new File(databasePath.getPath() + "-journal").delete();
                }
                adapterPrivacyForwarder = new AdapterPrivacyForwarder(context5, null, null, null, null, metricsTelemetryTracker, null, 94, null);
                adapterPrivacyForwarder.startListening();
                adapterPrivacyForwarder.pushToAdapters();
                initializationService = this;
                AdapterInitializerService adapterInitializerService5 = initializationService.adapterService;
                Map<AdNetwork, Config.Bidder> bidders5 = config6.getBidders();
                if (i6 != 0) {
                    z = true;
                } else {
                    z = false;
                }
                anonymousClass4.L$0 = context5;
                anonymousClass4.L$1 = str15;
                anonymousClass4.L$2 = str16;
                config7 = config6;
                anonymousClass4.L$3 = config7;
                anonymousClass4.L$4 = geoInfo5;
                anonymousClass4.L$5 = privacyService5;
                anonymousClass4.L$6 = trackingFieldResolver5;
                anonymousClass4.L$7 = eventTelemetryTracker3;
                anonymousClass4.L$8 = sessionMetricsTracker3;
                anonymousClass4.L$9 = eventTracker;
                anonymousClass4.L$10 = metricsTracker;
                anonymousClass4.L$11 = metricsTelemetryTracker;
                anonymousClass4.L$12 = winLossTrackerCreate;
                anonymousClass4.L$13 = adapterPrivacyForwarder;
                anonymousClass4.I$0 = r20 == true ? 1 : 0;
                anonymousClass4.label = 6;
                i7 = 2;
                objResolveAndInitialize = adapterInitializerService5.resolveAndInitialize(context5, bidders5, eventTracker, eventTelemetryTracker3, metricsTracker, metricsTelemetryTracker, z, anonymousClass4);
                if (objResolveAndInitialize == obj2) {
                    return obj2;
                }
                adapterPrivacyForwarder2 = adapterPrivacyForwarder;
                i8 = r20 == true ? 1 : 0;
                str17 = str16;
                privacyService6 = privacyService5;
                sessionMetricsTracker4 = sessionMetricsTracker3;
                trackingFieldResolver6 = trackingFieldResolver5;
                geoInfo6 = geoInfo5;
                str18 = str15;
                config8 = config7;
                metricsTracker2 = metricsTracker;
                winLossTracker = winLossTrackerCreate;
                eventTelemetryTracker4 = eventTelemetryTracker3;
                metricsTelemetryTracker2 = metricsTelemetryTracker;
                eventTracker2 = eventTracker;
                cXResult2 = (CXResult) objResolveAndInitialize;
                if (cXResult2 instanceof CXResult.Failure) {
                    adapterPrivacyForwarder2.stopListening();
                    CXLogger.INSTANCE.resetHandlers();
                    return cXResult2;
                }
                AdapterFactories adapterFactories5 = (AdapterFactories) cXResult2.requireSuccess();
                ilrdEndpointUrl = config8.getIlrdEndpointUrl();
                if (ilrdEndpointUrl != null) {
                    CloudXLogger.DefaultImpls.i$default(initializationService.logger, "ILRD tracking enabled: " + ilrdEndpointUrl, null, i7, null);
                    ilrdTracker = new IlrdTracker(config8.getAccountId(), config8.getSessionId(), "3.2.0", new IlrdService(MapsKt.mapOf(TuplesKt.to(IlrdProvider.Platform.AppLovin, new ApplovinIlrd(context5, config8.getAccountName(), null, 4, null))), null, i7, null), new IlrdTrackerApiImpl(str18, ilrdEndpointUrl, CloudXHttpClient.INSTANCE.instance(context5)), AdLoader.INSTANCE.getAuctionResults(), null, 64, null);
                } else {
                    ilrdTracker = null;
                }
                IlrdTracker ilrdTracker6 = ilrdTracker;
                Context context111 = context5;
                Config config15 = config8;
                MetricsTracker metricsTracker7 = metricsTracker2;
                EventTracker eventTracker7 = eventTracker2;
                EventTelemetryTracker eventTelemetryTracker9 = eventTelemetryTracker4;
                MetricsTelemetryTracker metricsTelemetryTracker7 = metricsTelemetryTracker2;
                AdManagerFactories adManagerFactoriesE5 = e(context111, str18, config15, adapterFactories5, sessionMetricsTracker4, metricsTracker7, eventTracker7, winLossTracker, eventTelemetryTracker9, metricsTelemetryTracker7, trackingFieldResolver6, new BidRequestProvider(context5, sessionMetricsTracker4, adapterFactories5.getAdapterBidRequestExtrasProviders(), geoInfo6, privacyService6, config8.getSessionId(), metricsTracker2, metricsTelemetryTracker2, null, str17, i8, null, null, null, null, null, null, null, null, 522496, null));
                return CXResultKt.toSuccess(new CXSdkContext(config8, metricsTracker2, adManagerFactoriesE5.getBanner(), adManagerFactoriesE5.getInterstitial(), adManagerFactoriesE5.getRewarded(), adManagerFactoriesE5.getNative(), eventTracker2, eventTelemetryTracker4, metricsTelemetryTracker2, adapterPrivacyForwarder2, ilrdTracker6));
            case 5:
                int i13 = anonymousClass5.I$1;
                int i14 = anonymousClass5.I$0;
                SessionMetricsTracker sessionMetricsTracker5 = (SessionMetricsTracker) anonymousClass5.L$10;
                EventTelemetryTracker eventTelemetryTracker10 = (EventTelemetryTracker) anonymousClass5.L$9;
                TelemetrySdkContext telemetrySdkContext4 = (TelemetrySdkContext) anonymousClass5.L$8;
                TrackingFieldResolver trackingFieldResolver13 = (TrackingFieldResolver) anonymousClass5.L$7;
                PrivacyService privacyService8 = (PrivacyService) anonymousClass5.L$6;
                GeoInfo geoInfo8 = (GeoInfo) anonymousClass5.L$5;
                TrustedClock trustedClock7 = (TrustedClock) anonymousClass5.L$4;
                config5 = (Config) anonymousClass5.L$3;
                String str32 = (String) anonymousClass5.L$2;
                String str33 = (String) anonymousClass5.L$1;
                i6 = i13;
                Context context20 = (Context) anonymousClass5.L$0;
                ResultKt.throwOnFailure(objCreateConfigRequest);
                context5 = context20;
                trustedClock4 = trustedClock7;
                anonymousClass4 = anonymousClass5;
                sessionMetricsTracker2 = sessionMetricsTracker5;
                telemetrySdkContext2 = telemetrySdkContext4;
                geoInfo4 = geoInfo8;
                str13 = str33;
                str14 = str32;
                trackingFieldResolver4 = trackingFieldResolver13;
                privacyService4 = privacyService8;
                eventTelemetryTracker2 = eventTelemetryTracker10;
                objCreate = objCreateConfigRequest;
                obj = coroutine_suspended;
                r14 = i14;
                PayloadBuilder payloadBuilder6 = (PayloadBuilder) objCreate;
                Context context112 = context5;
                EventTrackerApi eventTrackerApi6 = new EventTrackerApi(context112, config5.getTrackingEndpointUrl(), null, 4, null);
                EventTrackerBulkApi eventTrackerBulkApi6 = new EventTrackerBulkApi(context112, config5.getTrackingEndpointUrl() + "/bulk", null, 4, null);
                geoInfo5 = geoInfo4;
                privacyService5 = privacyService4;
                TrackingFieldResolver trackingFieldResolver14 = trackingFieldResolver4;
                eventTracker = new EventTracker(config5.getAccountId(), trackingFieldResolver14, payloadBuilder6, eventTrackerApi6, eventTrackerBulkApi6, null, new CXPendingEventStore(new File(context5.getFilesDir(), "cloudx_pending_tracking.jsonl"), InitializationService$initialize$trackingEventStore$1.a, new InitializationService$initialize$trackingEventStore$2(EventAM.INSTANCE), 0L, 8, null), 32, null);
                eventTracker.retryPendingEvents();
                eventTelemetryTracker2.retryPendingEvents();
                eventTracker.trackSdkInit();
                eventTelemetryTracker2.trackInit();
                trackingFieldResolver5 = trackingFieldResolver4;
                obj2 = obj;
                r20 = r14;
                eventTelemetryTracker3 = eventTelemetryTracker2;
                str15 = str13;
                sessionMetricsTracker3 = sessionMetricsTracker2;
                str16 = str14;
                CrashReportingService crashReportingService6 = new CrashReportingService(CrashTracker.INSTANCE.create(context5, config5.getAccountId(), eventTracker, payloadBuilder6), CrashTelemetryTracker.INSTANCE.create(context5, telemetrySdkContext2, config5.getConfigTelemetryPayload(), config5.getSdkCrashEndpointUrl(), new CrashTelemetryApi(context112, str13, null, 4, null), trustedClock4));
                crashReportingService6.registerSdkCrashHandler();
                crashReportingService6.sendPendingCrash();
                metricsTracker = new MetricsTracker(config5.getAccountId(), config5.getMetrics(), payloadBuilder6, eventTrackerBulkApi6, null, null, 48, null);
                MetricsCollector.INSTANCE.getInstance().attachTracker(metricsTracker);
                metricsTelemetryTracker = new MetricsTelemetryTracker(telemetrySdkContext2, config5.getConfigTelemetryPayload(), config5.getSdkMetricsEndpointUrl(), new MetricsTelemetryApi(context112, str15, null, 4, null), config5.getTelemetryMetricsConfig(), trustedClock4, null, null, 192, null);
                TelemetryMetricsCollector.INSTANCE.getInstance().attachTracker(metricsTelemetryTracker);
                String sdkLogEndpointUrl6 = config5.getSdkLogEndpointUrl();
                if (config5.getRemoteLogConfig() != null) {
                    config6 = config5;
                } else {
                    config6 = config5;
                }
                winLossTrackerCreate = WinLossTracker.INSTANCE.create(context5, str15, config6.getWinLossEndpointUrl(), config6.getWinLossNotificationPayloadConfig(), trackingFieldResolver5, new CXPendingEventStore<>(new File(context5.getFilesDir(), "cloudx_pending_winloss.jsonl"), new Function1() { // from class: io.cloudx.sdk.internal.initialization.c
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return InitializationService.i((String) obj3);
                    }
                }, new Function1() { // from class: io.cloudx.sdk.internal.initialization.d
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return InitializationService.j((String) obj3);
                    }
                }, 0L, 8, null));
                winLossTrackerCreate.sendPendingEvents();
                databasePath = context5.getDatabasePath("cloudx");
                if (databasePath.exists()) {
                    databasePath.delete();
                    new File(databasePath.getPath() + "-shm").delete();
                    new File(databasePath.getPath() + "-wal").delete();
                    new File(databasePath.getPath() + "-journal").delete();
                }
                adapterPrivacyForwarder = new AdapterPrivacyForwarder(context5, null, null, null, null, metricsTelemetryTracker, null, 94, null);
                adapterPrivacyForwarder.startListening();
                adapterPrivacyForwarder.pushToAdapters();
                initializationService = this;
                AdapterInitializerService adapterInitializerService6 = initializationService.adapterService;
                Map<AdNetwork, Config.Bidder> bidders6 = config6.getBidders();
                if (i6 != 0) {
                    z = true;
                } else {
                    z = false;
                }
                anonymousClass4.L$0 = context5;
                anonymousClass4.L$1 = str15;
                anonymousClass4.L$2 = str16;
                config7 = config6;
                anonymousClass4.L$3 = config7;
                anonymousClass4.L$4 = geoInfo5;
                anonymousClass4.L$5 = privacyService5;
                anonymousClass4.L$6 = trackingFieldResolver5;
                anonymousClass4.L$7 = eventTelemetryTracker3;
                anonymousClass4.L$8 = sessionMetricsTracker3;
                anonymousClass4.L$9 = eventTracker;
                anonymousClass4.L$10 = metricsTracker;
                anonymousClass4.L$11 = metricsTelemetryTracker;
                anonymousClass4.L$12 = winLossTrackerCreate;
                anonymousClass4.L$13 = adapterPrivacyForwarder;
                anonymousClass4.I$0 = r20 == true ? 1 : 0;
                anonymousClass4.label = 6;
                i7 = 2;
                objResolveAndInitialize = adapterInitializerService6.resolveAndInitialize(context5, bidders6, eventTracker, eventTelemetryTracker3, metricsTracker, metricsTelemetryTracker, z, anonymousClass4);
                if (objResolveAndInitialize == obj2) {
                    return obj2;
                }
                adapterPrivacyForwarder2 = adapterPrivacyForwarder;
                i8 = r20 == true ? 1 : 0;
                str17 = str16;
                privacyService6 = privacyService5;
                sessionMetricsTracker4 = sessionMetricsTracker3;
                trackingFieldResolver6 = trackingFieldResolver5;
                geoInfo6 = geoInfo5;
                str18 = str15;
                config8 = config7;
                metricsTracker2 = metricsTracker;
                winLossTracker = winLossTrackerCreate;
                eventTelemetryTracker4 = eventTelemetryTracker3;
                metricsTelemetryTracker2 = metricsTelemetryTracker;
                eventTracker2 = eventTracker;
                cXResult2 = (CXResult) objResolveAndInitialize;
                if (cXResult2 instanceof CXResult.Failure) {
                    adapterPrivacyForwarder2.stopListening();
                    CXLogger.INSTANCE.resetHandlers();
                    return cXResult2;
                }
                AdapterFactories adapterFactories6 = (AdapterFactories) cXResult2.requireSuccess();
                ilrdEndpointUrl = config8.getIlrdEndpointUrl();
                if (ilrdEndpointUrl != null) {
                    CloudXLogger.DefaultImpls.i$default(initializationService.logger, "ILRD tracking enabled: " + ilrdEndpointUrl, null, i7, null);
                    ilrdTracker = new IlrdTracker(config8.getAccountId(), config8.getSessionId(), "3.2.0", new IlrdService(MapsKt.mapOf(TuplesKt.to(IlrdProvider.Platform.AppLovin, new ApplovinIlrd(context5, config8.getAccountName(), null, 4, null))), null, i7, null), new IlrdTrackerApiImpl(str18, ilrdEndpointUrl, CloudXHttpClient.INSTANCE.instance(context5)), AdLoader.INSTANCE.getAuctionResults(), null, 64, null);
                } else {
                    ilrdTracker = null;
                }
                IlrdTracker ilrdTracker7 = ilrdTracker;
                Context context113 = context5;
                Config config16 = config8;
                MetricsTracker metricsTracker8 = metricsTracker2;
                EventTracker eventTracker8 = eventTracker2;
                EventTelemetryTracker eventTelemetryTracker11 = eventTelemetryTracker4;
                MetricsTelemetryTracker metricsTelemetryTracker8 = metricsTelemetryTracker2;
                AdManagerFactories adManagerFactoriesE6 = e(context113, str18, config16, adapterFactories6, sessionMetricsTracker4, metricsTracker8, eventTracker8, winLossTracker, eventTelemetryTracker11, metricsTelemetryTracker8, trackingFieldResolver6, new BidRequestProvider(context5, sessionMetricsTracker4, adapterFactories6.getAdapterBidRequestExtrasProviders(), geoInfo6, privacyService6, config8.getSessionId(), metricsTracker2, metricsTelemetryTracker2, null, str17, i8, null, null, null, null, null, null, null, null, 522496, null));
                return CXResultKt.toSuccess(new CXSdkContext(config8, metricsTracker2, adManagerFactoriesE6.getBanner(), adManagerFactoriesE6.getInterstitial(), adManagerFactoriesE6.getRewarded(), adManagerFactoriesE6.getNative(), eventTracker2, eventTelemetryTracker4, metricsTelemetryTracker2, adapterPrivacyForwarder2, ilrdTracker7));
            case 6:
                int i15 = anonymousClass5.I$0;
                AdapterPrivacyForwarder adapterPrivacyForwarder3 = (AdapterPrivacyForwarder) anonymousClass5.L$13;
                WinLossTracker winLossTracker2 = (WinLossTracker) anonymousClass5.L$12;
                MetricsTelemetryTracker metricsTelemetryTracker9 = (MetricsTelemetryTracker) anonymousClass5.L$11;
                MetricsTracker metricsTracker9 = (MetricsTracker) anonymousClass5.L$10;
                EventTracker eventTracker9 = (EventTracker) anonymousClass5.L$9;
                SessionMetricsTracker sessionMetricsTracker6 = (SessionMetricsTracker) anonymousClass5.L$8;
                EventTelemetryTracker eventTelemetryTracker12 = (EventTelemetryTracker) anonymousClass5.L$7;
                trackingFieldResolver6 = (TrackingFieldResolver) anonymousClass5.L$6;
                PrivacyService privacyService9 = (PrivacyService) anonymousClass5.L$5;
                GeoInfo geoInfo9 = (GeoInfo) anonymousClass5.L$4;
                Config config17 = (Config) anonymousClass5.L$3;
                String str34 = (String) anonymousClass5.L$2;
                String str35 = (String) anonymousClass5.L$1;
                Context context21 = (Context) anonymousClass5.L$0;
                ResultKt.throwOnFailure(objCreateConfigRequest);
                adapterPrivacyForwarder2 = adapterPrivacyForwarder3;
                metricsTelemetryTracker2 = metricsTelemetryTracker9;
                metricsTracker2 = metricsTracker9;
                eventTracker2 = eventTracker9;
                str17 = str34;
                sessionMetricsTracker4 = sessionMetricsTracker6;
                eventTelemetryTracker4 = eventTelemetryTracker12;
                privacyService6 = privacyService9;
                initializationService = this;
                geoInfo6 = geoInfo9;
                context5 = context21;
                i8 = i15;
                str18 = str35;
                winLossTracker = winLossTracker2;
                config8 = config17;
                objResolveAndInitialize = objCreateConfigRequest;
                i7 = 2;
                cXResult2 = (CXResult) objResolveAndInitialize;
                if (cXResult2 instanceof CXResult.Failure) {
                    adapterPrivacyForwarder2.stopListening();
                    CXLogger.INSTANCE.resetHandlers();
                    return cXResult2;
                }
                AdapterFactories adapterFactories7 = (AdapterFactories) cXResult2.requireSuccess();
                ilrdEndpointUrl = config8.getIlrdEndpointUrl();
                if (ilrdEndpointUrl != null) {
                    CloudXLogger.DefaultImpls.i$default(initializationService.logger, "ILRD tracking enabled: " + ilrdEndpointUrl, null, i7, null);
                    ilrdTracker = new IlrdTracker(config8.getAccountId(), config8.getSessionId(), "3.2.0", new IlrdService(MapsKt.mapOf(TuplesKt.to(IlrdProvider.Platform.AppLovin, new ApplovinIlrd(context5, config8.getAccountName(), null, 4, null))), null, i7, null), new IlrdTrackerApiImpl(str18, ilrdEndpointUrl, CloudXHttpClient.INSTANCE.instance(context5)), AdLoader.INSTANCE.getAuctionResults(), null, 64, null);
                } else {
                    ilrdTracker = null;
                }
                IlrdTracker ilrdTracker8 = ilrdTracker;
                Context context114 = context5;
                Config config18 = config8;
                MetricsTracker metricsTracker10 = metricsTracker2;
                EventTracker eventTracker10 = eventTracker2;
                EventTelemetryTracker eventTelemetryTracker13 = eventTelemetryTracker4;
                MetricsTelemetryTracker metricsTelemetryTracker10 = metricsTelemetryTracker2;
                AdManagerFactories adManagerFactoriesE7 = e(context114, str18, config18, adapterFactories7, sessionMetricsTracker4, metricsTracker10, eventTracker10, winLossTracker, eventTelemetryTracker13, metricsTelemetryTracker10, trackingFieldResolver6, new BidRequestProvider(context5, sessionMetricsTracker4, adapterFactories7.getAdapterBidRequestExtrasProviders(), geoInfo6, privacyService6, config8.getSessionId(), metricsTracker2, metricsTelemetryTracker2, null, str17, i8, null, null, null, null, null, null, null, null, 522496, null));
                return CXResultKt.toSuccess(new CXSdkContext(config8, metricsTracker2, adManagerFactoriesE7.getBanner(), adManagerFactoriesE7.getInterstitial(), adManagerFactoriesE7.getRewarded(), adManagerFactoriesE7.getNative(), eventTracker2, eventTelemetryTracker4, metricsTelemetryTracker2, adapterPrivacyForwarder2, ilrdTracker8));
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Nullable
    public final Object initialize(@NotNull Context context, @NotNull String str, @Nullable String str2, @NotNull Continuation<? super CXResult<CXSdkContext>> continuation) {
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext);
        Object objF = f(applicationContext, DeviceInfoProvider.INSTANCE.instance(applicationContext), AppInfoProvider.INSTANCE.instance(applicationContext), str, str2, continuation);
        return objF == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objF : (CXResult) objF;
    }

    public InitializationService(@NotNull AdapterInitializerService adapterService) {
        Intrinsics.checkNotNullParameter(adapterService, "adapterService");
        this.adapterService = adapterService;
        this.logger = CXLogger.INSTANCE.forComponent("InitializationService");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ InitializationService(AdapterInitializerService adapterInitializerService, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new AdapterInitializerService(null, 1, 0 == true ? 1 : 0) : adapterInitializerService);
    }
}
