package io.cloudx.sdk.internal.testing;

import io.cloudx.sdk.CloudXLogger;
import io.cloudx.sdk.internal.CXLogger;
import io.cloudx.sdk.internal.CXSdk;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CXDebugConfig.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Deprecated(message = "Internal use only. Do not use.")
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u000e\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0003R\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR(\u0010\u0012\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u000b\u0010\f\u0012\u0004\b\u0011\u0010\u0003\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R*\u0010\u001b\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0014\u0010\u0015\u0012\u0004\b\u001a\u0010\u0003\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R*\u0010$\u001a\u0004\u0018\u00010\u001c8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u001d\u0010\u001e\u0012\u0004\b#\u0010\u0003\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R*\u0010)\u001a\u0004\u0018\u00010\u001c8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b%\u0010\u001e\u0012\u0004\b(\u0010\u0003\u001a\u0004\b&\u0010 \"\u0004\b'\u0010\"¨\u0006*"}, d2 = {"Lio/cloudx/sdk/internal/testing/CXDebugConfig;", "", "<init>", "()V", "", "deinitialize", "Lio/cloudx/sdk/CloudXLogger;", "a", "Lio/cloudx/sdk/CloudXLogger;", "logger", "Lio/cloudx/sdk/internal/testing/CXInitServer;", "b", "Lio/cloudx/sdk/internal/testing/CXInitServer;", "getInitServer", "()Lio/cloudx/sdk/internal/testing/CXInitServer;", "setInitServer", "(Lio/cloudx/sdk/internal/testing/CXInitServer;)V", "getInitServer$annotations", "initServer", "", "c", "Ljava/lang/Boolean;", "getForceTestMode", "()Ljava/lang/Boolean;", "setForceTestMode", "(Ljava/lang/Boolean;)V", "getForceTestMode$annotations", "forceTestMode", "", "d", "Ljava/lang/String;", "getPackageNameOverride", "()Ljava/lang/String;", "setPackageNameOverride", "(Ljava/lang/String;)V", "getPackageNameOverride$annotations", "packageNameOverride", "e", "getSyntheticBidResponseAssetPath", "setSyntheticBidResponseAssetPath", "getSyntheticBidResponseAssetPath$annotations", "syntheticBidResponseAssetPath", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@CXInternalTestingApi
public final class CXDebugConfig {

    @NotNull
    public static final CXDebugConfig INSTANCE = new CXDebugConfig();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final CloudXLogger logger = CXLogger.INSTANCE.forComponent("CXDebugConfig");

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static CXInitServer initServer = CXInitServer.Production.INSTANCE;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    public static Boolean forceTestMode;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    public static String packageNameOverride;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    public static String syntheticBidResponseAssetPath;

    @Deprecated(message = "Internal use only. Do not use.")
    @JvmStatic
    public static final void deinitialize() {
        CloudXLogger.DefaultImpls.i$default(logger, "deinitialize()", null, 2, null);
        CXSdk.INSTANCE.getInstance().deinitialize();
    }

    @Nullable
    public static final Boolean getForceTestMode() {
        return forceTestMode;
    }

    @NotNull
    public static final CXInitServer getInitServer() {
        return initServer;
    }

    @Nullable
    public static final String getPackageNameOverride() {
        return packageNameOverride;
    }

    @Nullable
    public static final String getSyntheticBidResponseAssetPath() {
        return syntheticBidResponseAssetPath;
    }

    public static final void setForceTestMode(@Nullable Boolean bool) {
        forceTestMode = bool;
    }

    public static final void setInitServer(@NotNull CXInitServer cXInitServer) {
        Intrinsics.checkNotNullParameter(cXInitServer, "<set-?>");
        initServer = cXInitServer;
    }

    public static final void setPackageNameOverride(@Nullable String str) {
        packageNameOverride = str;
    }

    public static final void setSyntheticBidResponseAssetPath(@Nullable String str) {
        syntheticBidResponseAssetPath = str;
    }

    @Deprecated(message = "Internal use only. Do not use.")
    @JvmStatic
    public static /* synthetic */ void getForceTestMode$annotations() {
    }

    @Deprecated(message = "Internal use only. Do not use.")
    @JvmStatic
    public static /* synthetic */ void getInitServer$annotations() {
    }

    @Deprecated(message = "Internal use only. Do not use.")
    @JvmStatic
    public static /* synthetic */ void getPackageNameOverride$annotations() {
    }

    @Deprecated(message = "Internal use only. Do not use.")
    @JvmStatic
    public static /* synthetic */ void getSyntheticBidResponseAssetPath$annotations() {
    }
}
