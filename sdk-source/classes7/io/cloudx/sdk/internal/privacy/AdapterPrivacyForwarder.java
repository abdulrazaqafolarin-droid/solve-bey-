package io.cloudx.sdk.internal.privacy;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.VisibleForTesting;
import io.cloudx.sdk.CloudXLogger;
import io.cloudx.sdk.adapter.CloudXAdapterPrivacyHandler;
import io.cloudx.sdk.internal.AdNetwork;
import io.cloudx.sdk.internal.AdNetworkKt;
import io.cloudx.sdk.internal.CXLogger;
import io.cloudx.sdk.internal.adapter.AdapterParamsFactory;
import io.cloudx.sdk.internal.initialization.AdapterObjectLoader;
import io.cloudx.sdk.internal.telemetry.MetricsTelemetryTracker;
import io.cloudx.sdk.internal.util.UtilsKt;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AdapterPrivacyForwarder.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 72\u00020\u0001:\u00017BW\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0016\b\u0002\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000e¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0014¢\u0006\u0004\b\u0017\u0010\u0016J\r\u0010\u0018\u001a\u00020\u0014¢\u0006\u0004\b\u0018\u0010\u0016J\u0011\u0010\u001c\u001a\u0004\u0018\u00010\u0019H\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0011\u0010\u001e\u001a\u0004\u0018\u00010\u0019H\u0001¢\u0006\u0004\b\u001d\u0010\u001bJ\u001b\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000eH\u0002¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010'R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010/\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R'\u00102\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b(\u0010 R\u0014\u00106\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105¨\u00068"}, d2 = {"Lio/cloudx/sdk/internal/privacy/AdapterPrivacyForwarder;", "", "Landroid/content/Context;", "context", "Landroid/content/SharedPreferences;", "iabSharedPrefs", "Lio/cloudx/sdk/internal/privacy/TCFProvider;", "tcfProvider", "Lio/cloudx/sdk/internal/privacy/USPrivacyProvider;", "usPrivacyProvider", "Lio/cloudx/sdk/internal/privacy/GPPProvider;", "gppProvider", "Lio/cloudx/sdk/internal/telemetry/MetricsTelemetryTracker;", "tracker", "", "Lio/cloudx/sdk/internal/AdNetwork;", "Lio/cloudx/sdk/adapter/CloudXAdapterPrivacyHandler;", "overrideHandlers", "<init>", "(Landroid/content/Context;Landroid/content/SharedPreferences;Lio/cloudx/sdk/internal/privacy/TCFProvider;Lio/cloudx/sdk/internal/privacy/USPrivacyProvider;Lio/cloudx/sdk/internal/privacy/GPPProvider;Lio/cloudx/sdk/internal/telemetry/MetricsTelemetryTracker;Ljava/util/Map;)V", "", "pushToAdapters", "()V", "startListening", "stopListening", "", "resolveHasUserConsent$sdk_release", "()Ljava/lang/Boolean;", "resolveHasUserConsent", "resolveIsDoNotSell$sdk_release", "resolveIsDoNotSell", "d", "()Ljava/util/Map;", "a", "Landroid/content/Context;", "b", "Landroid/content/SharedPreferences;", "c", "Lio/cloudx/sdk/internal/privacy/TCFProvider;", "Lio/cloudx/sdk/internal/privacy/USPrivacyProvider;", "e", "Lio/cloudx/sdk/internal/privacy/GPPProvider;", "f", "Lio/cloudx/sdk/internal/telemetry/MetricsTelemetryTracker;", "Lio/cloudx/sdk/CloudXLogger;", "g", "Lio/cloudx/sdk/CloudXLogger;", "logger", "h", "Lkotlin/Lazy;", "handlers", "Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;", "i", "Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;", "spListener", "Companion", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAdapterPrivacyForwarder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdapterPrivacyForwarder.kt\nio/cloudx/sdk/internal/privacy/AdapterPrivacyForwarder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,144:1\n1617#2,9:145\n1869#2:154\n1870#2:156\n1626#2:157\n1#3:155\n*S KotlinDebug\n*F\n+ 1 AdapterPrivacyForwarder.kt\nio/cloudx/sdk/internal/privacy/AdapterPrivacyForwarder\n*L\n118#1:145,9\n118#1:154\n118#1:156\n118#1:157\n118#1:155\n*E\n"})
public final class AdapterPrivacyForwarder {

    @NotNull
    public static final Set<String> j = SetsKt.setOf((Object[]) new String[]{"IABTCF_TCString", "IABTCF_gdprApplies", USPrivacyProviderImplKt.IABUSPrivacy_String, GPPConstantsKt.IABGPP_GppString, GPPConstantsKt.IABGPP_GppSID});

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final SharedPreferences iabSharedPrefs;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final TCFProvider tcfProvider;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final USPrivacyProvider usPrivacyProvider;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final GPPProvider gppProvider;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final MetricsTelemetryTracker tracker;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final CloudXLogger logger;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final Lazy handlers;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final SharedPreferences.OnSharedPreferenceChangeListener spListener;

    public AdapterPrivacyForwarder(@NotNull Context context, @NotNull SharedPreferences iabSharedPrefs, @NotNull TCFProvider tcfProvider, @NotNull USPrivacyProvider usPrivacyProvider, @NotNull GPPProvider gppProvider, @NotNull MetricsTelemetryTracker tracker, @Nullable final Map<AdNetwork, ? extends CloudXAdapterPrivacyHandler> map) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(iabSharedPrefs, "iabSharedPrefs");
        Intrinsics.checkNotNullParameter(tcfProvider, "tcfProvider");
        Intrinsics.checkNotNullParameter(usPrivacyProvider, "usPrivacyProvider");
        Intrinsics.checkNotNullParameter(gppProvider, "gppProvider");
        Intrinsics.checkNotNullParameter(tracker, "tracker");
        this.context = context;
        this.iabSharedPrefs = iabSharedPrefs;
        this.tcfProvider = tcfProvider;
        this.usPrivacyProvider = usPrivacyProvider;
        this.gppProvider = gppProvider;
        this.tracker = tracker;
        this.logger = CXLogger.INSTANCE.forComponent("AdapterPrivacyForwarder");
        this.handlers = LazyKt.lazy(new Function0() { // from class: io.cloudx.sdk.internal.privacy.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AdapterPrivacyForwarder.f(map, this);
            }
        });
        this.spListener = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: io.cloudx.sdk.internal.privacy.c
            @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
            public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
                AdapterPrivacyForwarder.g(this.a, sharedPreferences, str);
            }
        };
    }

    public static final Map f(Map map, AdapterPrivacyForwarder adapterPrivacyForwarder) {
        return map == null ? adapterPrivacyForwarder.d() : map;
    }

    public static final void g(AdapterPrivacyForwarder adapterPrivacyForwarder, SharedPreferences sharedPreferences, String str) {
        if (CollectionsKt.contains(j, str)) {
            CloudXLogger.DefaultImpls.d$default(adapterPrivacyForwarder.logger, "IAB privacy key changed: " + str + " — pushing to adapters", null, 2, null);
            adapterPrivacyForwarder.pushToAdapters();
        }
    }

    public static final Unit h(AdapterPrivacyForwarder adapterPrivacyForwarder) {
        adapterPrivacyForwarder.pushToAdapters();
        return Unit.INSTANCE;
    }

    public final Map<AdNetwork, CloudXAdapterPrivacyHandler> d() {
        List<AdNetwork> entries = AdNetwork.INSTANCE.getEntries();
        ArrayList arrayList = new ArrayList();
        for (AdNetwork adNetwork : entries) {
            String adapterPackagePrefix = AdNetworkKt.toAdapterPackagePrefix(adNetwork);
            Pair pair = null;
            if (adapterPackagePrefix != null) {
                Object objLoad = AdapterObjectLoader.INSTANCE.load(adapterPackagePrefix + "PrivacyHandler", this.logger, this.tracker);
                CloudXAdapterPrivacyHandler cloudXAdapterPrivacyHandler = objLoad instanceof CloudXAdapterPrivacyHandler ? (CloudXAdapterPrivacyHandler) objLoad : null;
                if (cloudXAdapterPrivacyHandler != null) {
                    CloudXLogger.DefaultImpls.d$default(this.logger, "Discovered privacy handler for " + adNetwork.getNetworkName(), null, 2, null);
                    pair = TuplesKt.to(adNetwork, cloudXAdapterPrivacyHandler);
                }
            }
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        return MapsKt.toMap(arrayList);
    }

    public final Map<AdNetwork, CloudXAdapterPrivacyHandler> e() {
        return (Map) this.handlers.getValue();
    }

    public final void pushToAdapters() {
        Boolean boolResolveHasUserConsent$sdk_release = resolveHasUserConsent$sdk_release();
        Boolean boolResolveIsDoNotSell$sdk_release = resolveIsDoNotSell$sdk_release();
        ManualPrivacyState manualPrivacyState = ManualPrivacyState.INSTANCE;
        CXAdapterPrivacySettings cXAdapterPrivacySettings = new CXAdapterPrivacySettings(boolResolveHasUserConsent$sdk_release, boolResolveIsDoNotSell$sdk_release, manualPrivacyState.getHasUserConsent(), manualPrivacyState.isDoNotSell());
        CloudXLogger.DefaultImpls.d$default(this.logger, "Pushing privacy to " + e().size() + " adapters: " + cXAdapterPrivacySettings, null, 2, null);
        for (Map.Entry<AdNetwork, CloudXAdapterPrivacyHandler> entry : e().entrySet()) {
            AdNetwork key = entry.getKey();
            CloudXAdapterPrivacyHandler value = entry.getValue();
            try {
                value.updatePrivacySettings(AdapterParamsFactory.INSTANCE.createPrivacyParams(this.context, cXAdapterPrivacySettings, key + "PrivacyHandler"));
            } catch (Exception e) {
                this.logger.e("Failed to update privacy for " + key, e);
            }
        }
    }

    @VisibleForTesting
    @Nullable
    public final Boolean resolveHasUserConsent$sdk_release() {
        Boolean boolResolveIabGdprConsent = PrivacyConsentResolverKt.resolveIabGdprConsent(this.tcfProvider, this.gppProvider);
        return boolResolveIabGdprConsent == null ? ManualPrivacyState.INSTANCE.getHasUserConsent() : boolResolveIabGdprConsent;
    }

    @VisibleForTesting
    @Nullable
    public final Boolean resolveIsDoNotSell$sdk_release() {
        GppConsent gppConsentDecodeGpp = this.gppProvider.decodeGpp(GppTarget.US_CA);
        if (gppConsentDecodeGpp == null) {
            gppConsentDecodeGpp = this.gppProvider.decodeGpp(GppTarget.US_NATIONAL);
        }
        if (gppConsentDecodeGpp != null) {
            return Boolean.valueOf(gppConsentDecodeGpp.requiresPiiRemoval());
        }
        Boolean boolResolveIabUsPrivacyDoNotSell = PrivacyConsentResolverKt.resolveIabUsPrivacyDoNotSell(this.usPrivacyProvider);
        return boolResolveIabUsPrivacyDoNotSell == null ? ManualPrivacyState.INSTANCE.isDoNotSell() : boolResolveIabUsPrivacyDoNotSell;
    }

    public final void startListening() {
        this.iabSharedPrefs.registerOnSharedPreferenceChangeListener(this.spListener);
        ManualPrivacyState.INSTANCE.setOnChanged(new Function0() { // from class: io.cloudx.sdk.internal.privacy.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AdapterPrivacyForwarder.h(this.a);
            }
        });
        CloudXLogger.DefaultImpls.d$default(this.logger, "Started listening for privacy changes", null, 2, null);
    }

    public final void stopListening() {
        this.iabSharedPrefs.unregisterOnSharedPreferenceChangeListener(this.spListener);
        ManualPrivacyState.INSTANCE.setOnChanged(null);
        CloudXLogger.DefaultImpls.d$default(this.logger, "Stopped listening for privacy changes", null, 2, null);
    }

    public /* synthetic */ AdapterPrivacyForwarder(Context context, SharedPreferences sharedPreferences, TCFProvider tCFProvider, USPrivacyProvider uSPrivacyProvider, GPPProvider gPPProvider, MetricsTelemetryTracker metricsTelemetryTracker, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? UtilsKt.createIabSharedPreferences(context) : sharedPreferences, (i & 4) != 0 ? TCFProvider.INSTANCE.instance(context) : tCFProvider, (i & 8) != 0 ? USPrivacyProvider.INSTANCE.instance(context) : uSPrivacyProvider, (i & 16) != 0 ? GPPProvider.INSTANCE.instance(context) : gPPProvider, metricsTelemetryTracker, (i & 64) != 0 ? null : map);
    }
}
