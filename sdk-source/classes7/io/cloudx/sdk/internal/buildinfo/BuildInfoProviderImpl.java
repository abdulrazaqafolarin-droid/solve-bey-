package io.cloudx.sdk.internal.buildinfo;

import android.os.Build;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: BuildInfoProvider.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000b¨\u0006\u0012"}, d2 = {"Lio/cloudx/sdk/internal/buildinfo/BuildInfoProviderImpl;", "Lio/cloudx/sdk/internal/buildinfo/BuildInfoProvider;", "<init>", "()V", "sdkInt", "", "getSdkInt", "()I", "manufacturer", "", "getManufacturer", "()Ljava/lang/String;", "model", "getModel", "hardware", "getHardware", "versionRelease", "getVersionRelease", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class BuildInfoProviderImpl implements BuildInfoProvider {
    @Override // io.cloudx.sdk.internal.buildinfo.BuildInfoProvider
    @NotNull
    public String getHardware() {
        String HARDWARE = Build.HARDWARE;
        Intrinsics.checkNotNullExpressionValue(HARDWARE, "HARDWARE");
        return HARDWARE;
    }

    @Override // io.cloudx.sdk.internal.buildinfo.BuildInfoProvider
    @NotNull
    public String getManufacturer() {
        String MANUFACTURER = Build.MANUFACTURER;
        Intrinsics.checkNotNullExpressionValue(MANUFACTURER, "MANUFACTURER");
        return MANUFACTURER;
    }

    @Override // io.cloudx.sdk.internal.buildinfo.BuildInfoProvider
    @NotNull
    public String getModel() {
        String MODEL = Build.MODEL;
        Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
        return MODEL;
    }

    @Override // io.cloudx.sdk.internal.buildinfo.BuildInfoProvider
    public int getSdkInt() {
        return Build.VERSION.SDK_INT;
    }

    @Override // io.cloudx.sdk.internal.buildinfo.BuildInfoProvider
    @NotNull
    public String getVersionRelease() {
        String RELEASE = Build.VERSION.RELEASE;
        Intrinsics.checkNotNullExpressionValue(RELEASE, "RELEASE");
        return RELEASE;
    }

    @Override // io.cloudx.sdk.internal.buildinfo.BuildInfoProvider
    public boolean isAtLeastNougat() {
        return BuildInfoProvider.DefaultImpls.isAtLeastNougat(this);
    }

    @Override // io.cloudx.sdk.internal.buildinfo.BuildInfoProvider
    public boolean isAtLeastR() {
        return BuildInfoProvider.DefaultImpls.isAtLeastR(this);
    }

    @Override // io.cloudx.sdk.internal.buildinfo.BuildInfoProvider
    public boolean isAtLeastTiramisu() {
        return BuildInfoProvider.DefaultImpls.isAtLeastTiramisu(this);
    }
}
