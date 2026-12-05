package io.cloudx.sdk.internal.httpclient;

import android.content.Context;
import android.webkit.WebSettings;
import io.cloudx.sdk.CloudXLogger;
import io.cloudx.sdk.internal.CXConstantsKt;
import io.cloudx.sdk.internal.CXLogger;
import io.cloudx.sdk.internal.deviceinfo.DeviceInfo;
import io.cloudx.sdk.internal.deviceinfo.DeviceInfoProvider;
import io.cloudx.sdk.internal.util.ContextSingleton;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: UserAgentProvider.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0010R\u001b\u0010\u0015\u001a\u00020\b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\n¨\u0006\u0017"}, d2 = {"Lio/cloudx/sdk/internal/httpclient/UserAgentProvider;", "", "Landroid/content/Context;", "context", "Lio/cloudx/sdk/internal/deviceinfo/DeviceInfoProvider;", "deviceInfoProvider", "<init>", "(Landroid/content/Context;Lio/cloudx/sdk/internal/deviceinfo/DeviceInfoProvider;)V", "", "c", "()Ljava/lang/String;", "a", "Landroid/content/Context;", "b", "Lio/cloudx/sdk/internal/deviceinfo/DeviceInfoProvider;", "Lio/cloudx/sdk/CloudXLogger;", "Lio/cloudx/sdk/CloudXLogger;", "logger", "d", "Lkotlin/Lazy;", "getUserAgent", "userAgent", "Companion", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nUserAgentProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UserAgentProvider.kt\nio/cloudx/sdk/internal/httpclient/UserAgentProvider\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,87:1\n1#2:88\n*E\n"})
public final class UserAgentProvider {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final ContextSingleton<UserAgentProvider> e = new ContextSingleton<>(new Function1() { // from class: io.cloudx.sdk.internal.httpclient.g
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return UserAgentProvider.d((Context) obj);
        }
    });

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final DeviceInfoProvider deviceInfoProvider;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final CloudXLogger logger;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Lazy userAgent;

    /* JADX INFO: compiled from: UserAgentProvider.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\tR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lio/cloudx/sdk/internal/httpclient/UserAgentProvider$Companion;", "", "<init>", "()V", "singleton", "Lio/cloudx/sdk/internal/util/ContextSingleton;", "Lio/cloudx/sdk/internal/httpclient/UserAgentProvider;", "instance", "context", "Landroid/content/Context;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final UserAgentProvider instance(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return (UserAgentProvider) UserAgentProvider.e.get(context);
        }

        public Companion() {
        }
    }

    public UserAgentProvider(@NotNull Context context, @NotNull DeviceInfoProvider deviceInfoProvider) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deviceInfoProvider, "deviceInfoProvider");
        this.context = context;
        this.deviceInfoProvider = deviceInfoProvider;
        this.logger = CXLogger.INSTANCE.forComponent("UserAgentProvider");
        this.userAgent = LazyKt.lazy(new Function0() { // from class: io.cloudx.sdk.internal.httpclient.f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return UserAgentProvider.e(this.a);
            }
        });
    }

    public static final UserAgentProvider d(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new UserAgentProvider(context, DeviceInfoProvider.INSTANCE.instance(context));
    }

    public static final String e(UserAgentProvider userAgentProvider) {
        try {
            return WebSettings.getDefaultUserAgent(userAgentProvider.context);
        } catch (Exception e2) {
            userAgentProvider.logger.w("Failed to get WebView user agent, using fallback", e2);
            return userAgentProvider.c();
        }
    }

    public final String c() {
        DeviceInfo deviceInfo = this.deviceInfoProvider.getDeviceInfo();
        String osVersion = deviceInfo.getOsVersion();
        if (StringsKt.isBlank(osVersion)) {
            osVersion = null;
        }
        if (osVersion == null) {
            osVersion = "10";
        }
        String model = deviceInfo.getModel();
        String str = StringsKt.isBlank(model) ? null : model;
        if (str == null) {
            str = CXConstantsKt.DEVICE_OS;
        }
        return "Mozilla/5.0 (Linux; Android " + osVersion + "; " + str + ") AppleWebKit/537.36 (KHTML, like Gecko) Chrome/131.0.0.0 " + (deviceInfo.isTablet() ? "" : "Mobile ") + "Safari/537.36";
    }

    @NotNull
    public final String getUserAgent() {
        Object value = this.userAgent.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (String) value;
    }
}
