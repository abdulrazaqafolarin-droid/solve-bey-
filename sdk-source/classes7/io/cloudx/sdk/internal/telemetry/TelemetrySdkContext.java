package io.cloudx.sdk.internal.telemetry;

import io.cloudx.sdk.internal.CXConstantsKt;
import io.cloudx.sdk.internal.appinfo.AppInfo;
import io.cloudx.sdk.internal.deviceinfo.DeviceInfo;
import io.cloudx.sdk.internal.geo.GeoInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: TelemetrySdkContext.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\bE\b\u0080\b\u0018\u0000 ]2\u00020\u0001:\u0001]B\u0099\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001dJ\u0010\u0010 \u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b \u0010\u001dJ\u0012\u0010!\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b!\u0010\u001dJ\u0010\u0010\"\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010\u001dJ\u0012\u0010#\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b#\u0010\u001dJ\u0010\u0010$\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b$\u0010\u001dJ\u0010\u0010%\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b%\u0010\u001dJ\u0010\u0010&\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b&\u0010\u001dJ\u0010\u0010'\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b'\u0010\u001dJ\u0012\u0010(\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b(\u0010\u001dJ\u0012\u0010)\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b)\u0010\u001dJ\u0010\u0010*\u001a\u00020\u0010HÆ\u0003¢\u0006\u0004\b*\u0010+J\u0010\u0010,\u001a\u00020\u0012HÆ\u0003¢\u0006\u0004\b,\u0010-J\u0010\u0010.\u001a\u00020\u0014HÆ\u0003¢\u0006\u0004\b.\u0010/J\u0012\u00100\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b0\u0010\u001dJÄ\u0001\u00101\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\u00022\b\b\u0002\u0010\r\u001a\u00020\u00022\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b1\u00102J\u0010\u00103\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b3\u0010\u001dJ\u0010\u00104\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b4\u0010/J\u001a\u00106\u001a\u00020\u00122\b\u00105\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b6\u00107R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010\u001dR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b;\u00109\u001a\u0004\b<\u0010\u001dR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b=\u00109\u001a\u0004\b>\u0010\u001dR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b?\u00109\u001a\u0004\b@\u0010\u001dR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bA\u00109\u001a\u0004\bB\u0010\u001dR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bC\u00109\u001a\u0004\bD\u0010\u001dR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bE\u00109\u001a\u0004\bF\u0010\u001dR\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bG\u00109\u001a\u0004\bH\u0010\u001dR\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bI\u00109\u001a\u0004\bJ\u0010\u001dR\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bK\u00109\u001a\u0004\bL\u0010\u001dR\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bM\u00109\u001a\u0004\bN\u0010\u001dR\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bO\u00109\u001a\u0004\bP\u0010\u001dR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bQ\u00109\u001a\u0004\bR\u0010\u001dR\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\bS\u0010T\u001a\u0004\bU\u0010+R\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\bV\u0010W\u001a\u0004\b\u0013\u0010-R\u0017\u0010\u0015\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010/R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b[\u00109\u001a\u0004\b\\\u0010\u001d¨\u0006^"}, d2 = {"Lio/cloudx/sdk/internal/telemetry/TelemetrySdkContext;", "", "", "appBundle", "appVersion", "appBuildNumber", "sdkVersion", "pluginVersion", "deviceOS", "deviceCountry", "deviceName", "deviceType", "osVersion", "deviceIFA", "deviceIFV", "deviceLanguage", "", "screenScale", "", "isVirtualDevice", "", "androidApiLevel", "appDistribution", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;FZILjava/lang/String;)V", "Lorg/json/JSONObject;", "toJson", "()Lorg/json/JSONObject;", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "()F", "component15", "()Z", "component16", "()I", "component17", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;FZILjava/lang/String;)Lio/cloudx/sdk/internal/telemetry/TelemetrySdkContext;", "toString", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getAppBundle", "b", "getAppVersion", "c", "getAppBuildNumber", "d", "getSdkVersion", "e", "getPluginVersion", "f", "getDeviceOS", "g", "getDeviceCountry", "h", "getDeviceName", "i", "getDeviceType", "j", "getOsVersion", "k", "getDeviceIFA", "l", "getDeviceIFV", "m", "getDeviceLanguage", "n", "F", "getScreenScale", "o", "Z", "p", "I", "getAndroidApiLevel", "q", "getAppDistribution", "Companion", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTelemetrySdkContext.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TelemetrySdkContext.kt\nio/cloudx/sdk/internal/telemetry/TelemetrySdkContext\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,89:1\n1#2:90\n*E\n"})
public final /* data */ class TelemetrySdkContext {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String appBundle;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String appVersion;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String appBuildNumber;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String sdkVersion;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    @Nullable
    public final String pluginVersion;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String deviceOS;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    @Nullable
    public final String deviceCountry;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final String deviceName;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final String deviceType;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final String osVersion;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    public final String deviceIFA;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
    @Nullable
    public final String deviceIFV;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
    @Nullable
    public final String deviceLanguage;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
    public final float screenScale;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata and from toString */
    public final boolean isVirtualDevice;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata and from toString */
    public final int androidApiLevel;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata and from toString */
    @Nullable
    public final String appDistribution;

    /* JADX INFO: compiled from: TelemetrySdkContext.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JT\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\r¨\u0006\u0014"}, d2 = {"Lio/cloudx/sdk/internal/telemetry/TelemetrySdkContext$Companion;", "", "<init>", "()V", "create", "Lio/cloudx/sdk/internal/telemetry/TelemetrySdkContext;", "appInfo", "Lio/cloudx/sdk/internal/appinfo/AppInfo;", "deviceInfo", "Lio/cloudx/sdk/internal/deviceinfo/DeviceInfo;", "geoInfo", "Lio/cloudx/sdk/internal/geo/GeoInfo;", "advertisingId", "", "sdkVersion", "pluginVersion", "appSetId", "isVirtualDevice", "", "appDistribution", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final TelemetrySdkContext create(@NotNull AppInfo appInfo, @NotNull DeviceInfo deviceInfo, @NotNull GeoInfo geoInfo, @NotNull String advertisingId, @NotNull String sdkVersion, @Nullable String pluginVersion, @Nullable String appSetId, boolean isVirtualDevice, @Nullable String appDistribution) {
            Intrinsics.checkNotNullParameter(appInfo, "appInfo");
            Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
            Intrinsics.checkNotNullParameter(geoInfo, "geoInfo");
            Intrinsics.checkNotNullParameter(advertisingId, "advertisingId");
            Intrinsics.checkNotNullParameter(sdkVersion, "sdkVersion");
            return new TelemetrySdkContext(appInfo.getPackageName(), appInfo.getAppVersion(), appInfo.getVersionCode(), sdkVersion, pluginVersion, CXConstantsKt.DEVICE_OS, geoInfo.getCountry(), deviceInfo.getManufacturer() + ' ' + deviceInfo.getModel(), deviceInfo.isTablet() ? "tablet" : "phone", deviceInfo.getOsVersion(), advertisingId, appSetId, deviceInfo.getLanguage(), deviceInfo.getScreenDensity(), isVirtualDevice, deviceInfo.getApiLevel(), appDistribution);
        }

        public Companion() {
        }
    }

    public TelemetrySdkContext(@NotNull String appBundle, @NotNull String appVersion, @NotNull String appBuildNumber, @NotNull String sdkVersion, @Nullable String str, @NotNull String deviceOS, @Nullable String str2, @NotNull String deviceName, @NotNull String deviceType, @NotNull String osVersion, @NotNull String deviceIFA, @Nullable String str3, @Nullable String str4, float f, boolean z, int i, @Nullable String str5) {
        Intrinsics.checkNotNullParameter(appBundle, "appBundle");
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        Intrinsics.checkNotNullParameter(appBuildNumber, "appBuildNumber");
        Intrinsics.checkNotNullParameter(sdkVersion, "sdkVersion");
        Intrinsics.checkNotNullParameter(deviceOS, "deviceOS");
        Intrinsics.checkNotNullParameter(deviceName, "deviceName");
        Intrinsics.checkNotNullParameter(deviceType, "deviceType");
        Intrinsics.checkNotNullParameter(osVersion, "osVersion");
        Intrinsics.checkNotNullParameter(deviceIFA, "deviceIFA");
        this.appBundle = appBundle;
        this.appVersion = appVersion;
        this.appBuildNumber = appBuildNumber;
        this.sdkVersion = sdkVersion;
        this.pluginVersion = str;
        this.deviceOS = deviceOS;
        this.deviceCountry = str2;
        this.deviceName = deviceName;
        this.deviceType = deviceType;
        this.osVersion = osVersion;
        this.deviceIFA = deviceIFA;
        this.deviceIFV = str3;
        this.deviceLanguage = str4;
        this.screenScale = f;
        this.isVirtualDevice = z;
        this.androidApiLevel = i;
        this.appDistribution = str5;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAppBundle() {
        return this.appBundle;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getOsVersion() {
        return this.osVersion;
    }

    @NotNull
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getDeviceIFA() {
        return this.deviceIFA;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getDeviceIFV() {
        return this.deviceIFV;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getDeviceLanguage() {
        return this.deviceLanguage;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final float getScreenScale() {
        return this.screenScale;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final boolean getIsVirtualDevice() {
        return this.isVirtualDevice;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final int getAndroidApiLevel() {
        return this.androidApiLevel;
    }

    @Nullable
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getAppDistribution() {
        return this.appDistribution;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAppVersion() {
        return this.appVersion;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAppBuildNumber() {
        return this.appBuildNumber;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSdkVersion() {
        return this.sdkVersion;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPluginVersion() {
        return this.pluginVersion;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getDeviceOS() {
        return this.deviceOS;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getDeviceCountry() {
        return this.deviceCountry;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getDeviceName() {
        return this.deviceName;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getDeviceType() {
        return this.deviceType;
    }

    @NotNull
    public final TelemetrySdkContext copy(@NotNull String appBundle, @NotNull String appVersion, @NotNull String appBuildNumber, @NotNull String sdkVersion, @Nullable String pluginVersion, @NotNull String deviceOS, @Nullable String deviceCountry, @NotNull String deviceName, @NotNull String deviceType, @NotNull String osVersion, @NotNull String deviceIFA, @Nullable String deviceIFV, @Nullable String deviceLanguage, float screenScale, boolean isVirtualDevice, int androidApiLevel, @Nullable String appDistribution) {
        Intrinsics.checkNotNullParameter(appBundle, "appBundle");
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        Intrinsics.checkNotNullParameter(appBuildNumber, "appBuildNumber");
        Intrinsics.checkNotNullParameter(sdkVersion, "sdkVersion");
        Intrinsics.checkNotNullParameter(deviceOS, "deviceOS");
        Intrinsics.checkNotNullParameter(deviceName, "deviceName");
        Intrinsics.checkNotNullParameter(deviceType, "deviceType");
        Intrinsics.checkNotNullParameter(osVersion, "osVersion");
        Intrinsics.checkNotNullParameter(deviceIFA, "deviceIFA");
        return new TelemetrySdkContext(appBundle, appVersion, appBuildNumber, sdkVersion, pluginVersion, deviceOS, deviceCountry, deviceName, deviceType, osVersion, deviceIFA, deviceIFV, deviceLanguage, screenScale, isVirtualDevice, androidApiLevel, appDistribution);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TelemetrySdkContext)) {
            return false;
        }
        TelemetrySdkContext telemetrySdkContext = (TelemetrySdkContext) other;
        return Intrinsics.areEqual(this.appBundle, telemetrySdkContext.appBundle) && Intrinsics.areEqual(this.appVersion, telemetrySdkContext.appVersion) && Intrinsics.areEqual(this.appBuildNumber, telemetrySdkContext.appBuildNumber) && Intrinsics.areEqual(this.sdkVersion, telemetrySdkContext.sdkVersion) && Intrinsics.areEqual(this.pluginVersion, telemetrySdkContext.pluginVersion) && Intrinsics.areEqual(this.deviceOS, telemetrySdkContext.deviceOS) && Intrinsics.areEqual(this.deviceCountry, telemetrySdkContext.deviceCountry) && Intrinsics.areEqual(this.deviceName, telemetrySdkContext.deviceName) && Intrinsics.areEqual(this.deviceType, telemetrySdkContext.deviceType) && Intrinsics.areEqual(this.osVersion, telemetrySdkContext.osVersion) && Intrinsics.areEqual(this.deviceIFA, telemetrySdkContext.deviceIFA) && Intrinsics.areEqual(this.deviceIFV, telemetrySdkContext.deviceIFV) && Intrinsics.areEqual(this.deviceLanguage, telemetrySdkContext.deviceLanguage) && Float.compare(this.screenScale, telemetrySdkContext.screenScale) == 0 && this.isVirtualDevice == telemetrySdkContext.isVirtualDevice && this.androidApiLevel == telemetrySdkContext.androidApiLevel && Intrinsics.areEqual(this.appDistribution, telemetrySdkContext.appDistribution);
    }

    public final int getAndroidApiLevel() {
        return this.androidApiLevel;
    }

    @NotNull
    public final String getAppBuildNumber() {
        return this.appBuildNumber;
    }

    @NotNull
    public final String getAppBundle() {
        return this.appBundle;
    }

    @Nullable
    public final String getAppDistribution() {
        return this.appDistribution;
    }

    @NotNull
    public final String getAppVersion() {
        return this.appVersion;
    }

    @Nullable
    public final String getDeviceCountry() {
        return this.deviceCountry;
    }

    @NotNull
    public final String getDeviceIFA() {
        return this.deviceIFA;
    }

    @Nullable
    public final String getDeviceIFV() {
        return this.deviceIFV;
    }

    @Nullable
    public final String getDeviceLanguage() {
        return this.deviceLanguage;
    }

    @NotNull
    public final String getDeviceName() {
        return this.deviceName;
    }

    @NotNull
    public final String getDeviceOS() {
        return this.deviceOS;
    }

    @NotNull
    public final String getDeviceType() {
        return this.deviceType;
    }

    @NotNull
    public final String getOsVersion() {
        return this.osVersion;
    }

    @Nullable
    public final String getPluginVersion() {
        return this.pluginVersion;
    }

    public final float getScreenScale() {
        return this.screenScale;
    }

    @NotNull
    public final String getSdkVersion() {
        return this.sdkVersion;
    }

    public int hashCode() {
        int iHashCode = ((((((this.appBundle.hashCode() * 31) + this.appVersion.hashCode()) * 31) + this.appBuildNumber.hashCode()) * 31) + this.sdkVersion.hashCode()) * 31;
        String str = this.pluginVersion;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.deviceOS.hashCode()) * 31;
        String str2 = this.deviceCountry;
        int iHashCode3 = (((((((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.deviceName.hashCode()) * 31) + this.deviceType.hashCode()) * 31) + this.osVersion.hashCode()) * 31) + this.deviceIFA.hashCode()) * 31;
        String str3 = this.deviceIFV;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.deviceLanguage;
        int iHashCode5 = (((((((iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31) + Float.hashCode(this.screenScale)) * 31) + Boolean.hashCode(this.isVirtualDevice)) * 31) + Integer.hashCode(this.androidApiLevel)) * 31;
        String str5 = this.appDistribution;
        return iHashCode5 + (str5 != null ? str5.hashCode() : 0);
    }

    public final boolean isVirtualDevice() {
        return this.isVirtualDevice;
    }

    @NotNull
    public final JSONObject toJson() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("appBundle", this.appBundle);
        String str = this.appVersion;
        if (StringsKt.isBlank(str)) {
            str = null;
        }
        if (str != null) {
            jSONObject.put("appVersion", str);
        }
        String str2 = this.appBuildNumber;
        if (StringsKt.isBlank(str2)) {
            str2 = null;
        }
        if (str2 != null) {
            jSONObject.put("appBuildNumber", str2);
        }
        jSONObject.put("sdkVersion", this.sdkVersion);
        String str3 = this.pluginVersion;
        if (str3 != null) {
            if (StringsKt.isBlank(str3)) {
                str3 = null;
            }
            if (str3 != null) {
                jSONObject.put("pluginVersion", str3);
            }
        }
        jSONObject.put("deviceOS", this.deviceOS);
        String str4 = this.deviceCountry;
        if (str4 != null) {
            if (StringsKt.isBlank(str4)) {
                str4 = null;
            }
            if (str4 != null) {
                jSONObject.put("deviceCountry", str4);
            }
        }
        jSONObject.put("deviceName", this.deviceName);
        jSONObject.put("deviceType", this.deviceType);
        jSONObject.put("osVersion", this.osVersion);
        jSONObject.put("deviceIFA", this.deviceIFA);
        String str5 = this.deviceIFV;
        if (str5 != null) {
            if (StringsKt.isBlank(str5)) {
                str5 = null;
            }
            if (str5 != null) {
                jSONObject.put("deviceIFV", str5);
            }
        }
        String str6 = this.deviceLanguage;
        if (str6 != null) {
            if (StringsKt.isBlank(str6)) {
                str6 = null;
            }
            if (str6 != null) {
                jSONObject.put("deviceLanguage", str6);
            }
        }
        float f = this.screenScale;
        if (f > 0.0f) {
            jSONObject.put("screenScale", f);
        }
        jSONObject.put("isVirtualDevice", this.isVirtualDevice);
        int i = this.androidApiLevel;
        if (i > 0) {
            jSONObject.put("androidApiLevel", i);
        }
        String str7 = this.appDistribution;
        if (str7 != null) {
            String str8 = StringsKt.isBlank(str7) ? null : str7;
            if (str8 != null) {
                jSONObject.put("appDistribution", str8);
            }
        }
        return jSONObject;
    }

    @NotNull
    public String toString() {
        return "TelemetrySdkContext(appBundle=" + this.appBundle + ", appVersion=" + this.appVersion + ", appBuildNumber=" + this.appBuildNumber + ", sdkVersion=" + this.sdkVersion + ", pluginVersion=" + this.pluginVersion + ", deviceOS=" + this.deviceOS + ", deviceCountry=" + this.deviceCountry + ", deviceName=" + this.deviceName + ", deviceType=" + this.deviceType + ", osVersion=" + this.osVersion + ", deviceIFA=" + this.deviceIFA + ", deviceIFV=" + this.deviceIFV + ", deviceLanguage=" + this.deviceLanguage + ", screenScale=" + this.screenScale + ", isVirtualDevice=" + this.isVirtualDevice + ", androidApiLevel=" + this.androidApiLevel + ", appDistribution=" + this.appDistribution + ')';
    }
}
