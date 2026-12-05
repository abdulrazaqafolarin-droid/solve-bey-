package io.cloudx.sdk.internal.deviceinfo;

import android.content.Context;
import android.telephony.TelephonyManager;
import androidx.core.content.ContextCompat;
import io.cloudx.sdk.CloudXLogger;
import io.cloudx.sdk.R;
import io.cloudx.sdk.internal.CXLogger;
import io.cloudx.sdk.internal.buildinfo.BuildInfoProvider;
import io.cloudx.sdk.internal.buildinfo.BuildInfoProviderKt;
import io.cloudx.sdk.internal.deviceinfo.DeviceInfoProvider;
import io.cloudx.sdk.internal.util.ContextSingleton;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: DeviceInfoProvider.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0010R\u001b\u0010\u0015\u001a\u00020\b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\n¨\u0006\u0017"}, d2 = {"Lio/cloudx/sdk/internal/deviceinfo/DeviceInfoProvider;", "", "Landroid/content/Context;", "appContext", "Lio/cloudx/sdk/internal/buildinfo/BuildInfoProvider;", "buildInfo", "<init>", "(Landroid/content/Context;Lio/cloudx/sdk/internal/buildinfo/BuildInfoProvider;)V", "Lio/cloudx/sdk/internal/deviceinfo/DeviceInfo;", "c", "()Lio/cloudx/sdk/internal/deviceinfo/DeviceInfo;", "a", "Landroid/content/Context;", "b", "Lio/cloudx/sdk/internal/buildinfo/BuildInfoProvider;", "Lio/cloudx/sdk/CloudXLogger;", "Lio/cloudx/sdk/CloudXLogger;", "logger", "d", "Lkotlin/Lazy;", "getDeviceInfo", "deviceInfo", "Companion", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DeviceInfoProvider {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final ContextSingleton<DeviceInfoProvider> e = new ContextSingleton<>(new Function1() { // from class: z1.d
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return DeviceInfoProvider.e((Context) obj);
        }
    });

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context appContext;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final BuildInfoProvider buildInfo;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final CloudXLogger logger;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Lazy deviceInfo;

    /* JADX INFO: compiled from: DeviceInfoProvider.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\tR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lio/cloudx/sdk/internal/deviceinfo/DeviceInfoProvider$Companion;", "", "<init>", "()V", "singleton", "Lio/cloudx/sdk/internal/util/ContextSingleton;", "Lio/cloudx/sdk/internal/deviceinfo/DeviceInfoProvider;", "instance", "context", "Landroid/content/Context;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final DeviceInfoProvider instance(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return (DeviceInfoProvider) DeviceInfoProvider.e.get(context);
        }

        public Companion() {
        }
    }

    public DeviceInfoProvider(@NotNull Context appContext, @NotNull BuildInfoProvider buildInfo) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(buildInfo, "buildInfo");
        this.appContext = appContext;
        this.buildInfo = buildInfo;
        this.logger = CXLogger.INSTANCE.forComponent("DeviceInfoProvider");
        this.deviceInfo = LazyKt.lazy(new Function0() { // from class: z1.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DeviceInfoProvider.d(this.a);
            }
        });
    }

    public static final DeviceInfo d(DeviceInfoProvider deviceInfoProvider) {
        return deviceInfoProvider.c();
    }

    public static final DeviceInfoProvider e(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new DeviceInfoProvider(context, BuildInfoProviderKt.BuildInfoProvider());
    }

    public final DeviceInfo c() {
        String networkOperatorName;
        String str = "";
        try {
            TelephonyManager telephonyManager = (TelephonyManager) ContextCompat.getSystemService(this.appContext, TelephonyManager.class);
            if (telephonyManager != null && (networkOperatorName = telephonyManager.getNetworkOperatorName()) != null) {
                str = networkOperatorName;
            }
        } catch (Exception e2) {
            this.logger.w("Failed to get mobile carrier", e2);
        }
        String str2 = str;
        String manufacturer = this.buildInfo.getManufacturer();
        String model = this.buildInfo.getModel();
        String hardware = this.buildInfo.getHardware();
        boolean z = this.appContext.getResources().getBoolean(R.bool.isTablet);
        String versionRelease = this.buildInfo.getVersionRelease();
        int sdkInt = this.buildInfo.getSdkInt();
        String languageTag = Locale.getDefault().toLanguageTag();
        Intrinsics.checkNotNullExpressionValue(languageTag, "toLanguageTag(...)");
        return new DeviceInfo(manufacturer, model, hardware, z, "android", versionRelease, sdkInt, languageTag, str2, this.appContext.getResources().getDisplayMetrics().density);
    }

    @NotNull
    public final DeviceInfo getDeviceInfo() {
        return (DeviceInfo) this.deviceInfo.getValue();
    }
}
