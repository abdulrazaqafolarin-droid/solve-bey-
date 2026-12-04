package com.mathsolvenow.panda.app.util;

import com.mathsolvenow.panda.ui.detail.v9.V9EventType;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AppConstantInfo.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u000bJ\r\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u000e¢\u0006\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/mathsolvenow/panda/app/util/AppConstantInfo;", "", "<init>", "()V", "", "isDebug", "Lcom/mathsolvenow/panda/app/util/BuildType;", "buildType", "", V9EventType.Type.INIT, "(ZLcom/mathsolvenow/panda/app/util/BuildType;)V", "()Z", "getBuildType", "()Lcom/mathsolvenow/panda/app/util/BuildType;", "Lcom/mathsolvenow/panda/app/util/NetEnvironment;", "getNetEnvironment", "()Lcom/mathsolvenow/panda/app/util/NetEnvironment;", "net", "setNetEnvironment", "(Lcom/mathsolvenow/panda/app/util/NetEnvironment;)V", "a", "Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/mathsolvenow/panda/app/util/BuildType;", "c", "Lcom/mathsolvenow/panda/app/util/NetEnvironment;", "mNetEnvironment", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AppConstantInfo {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static boolean isDebug;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    public static NetEnvironment mNetEnvironment;

    @NotNull
    public static final AppConstantInfo INSTANCE = new AppConstantInfo();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static BuildType buildType = BuildType.RELEASE;

    /* JADX INFO: compiled from: AppConstantInfo.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[BuildType.values().length];
            try {
                iArr[BuildType.DEBUG.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[BuildType.STAGING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[BuildType.RELEASE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[BuildType.ONLINE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static /* synthetic */ void init$default(AppConstantInfo appConstantInfo, boolean z, BuildType buildType2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            buildType2 = BuildType.RELEASE;
        }
        appConstantInfo.init(z, buildType2);
    }

    @NotNull
    public final BuildType getBuildType() {
        return buildType;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final NetEnvironment getNetEnvironment() throws NoWhenBranchMatchedException {
        NetEnvironment netEnvironment;
        if (mNetEnvironment == null) {
            int i = WhenMappings.$EnumSwitchMapping$0[buildType.ordinal()];
            if (i == 1) {
                netEnvironment = NetEnvironment.LOCAL;
            } else if (i == 2) {
                netEnvironment = NetEnvironment.RELEASE_TEST;
            } else {
                if (i != 3 && i != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                netEnvironment = NetEnvironment.RELEASE;
            }
            mNetEnvironment = netEnvironment;
        }
        NetEnvironment netEnvironment2 = mNetEnvironment;
        Intrinsics.checkNotNull(netEnvironment2);
        return netEnvironment2;
    }

    public final void init(boolean isDebug2, @NotNull BuildType buildType2) {
        Intrinsics.checkNotNullParameter(buildType2, "buildType");
        isDebug = isDebug2;
        buildType = buildType2;
    }

    public final boolean isDebug() {
        return isDebug;
    }

    public final void setNetEnvironment(@NotNull NetEnvironment net) {
        Intrinsics.checkNotNullParameter(net, "net");
        mNetEnvironment = net;
    }
}
