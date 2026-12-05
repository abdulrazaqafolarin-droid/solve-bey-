package io.cloudx.sdk.internal.buildinfo;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: BuildInfoProvider.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u0011H\u0016J\b\u0010\u0013\u001a\u00020\u0011H\u0016R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0012\u0010\n\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\tR\u0012\u0010\f\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\tR\u0012\u0010\u000e\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\t¨\u0006\u0014"}, d2 = {"Lio/cloudx/sdk/internal/buildinfo/BuildInfoProvider;", "", "sdkInt", "", "getSdkInt", "()I", "manufacturer", "", "getManufacturer", "()Ljava/lang/String;", "model", "getModel", "hardware", "getHardware", "versionRelease", "getVersionRelease", "isAtLeastNougat", "", "isAtLeastR", "isAtLeastTiramisu", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface BuildInfoProvider {

    /* JADX INFO: compiled from: BuildInfoProvider.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static boolean isAtLeastNougat(@NotNull BuildInfoProvider buildInfoProvider) {
            return buildInfoProvider.getSdkInt() >= 24;
        }

        public static boolean isAtLeastR(@NotNull BuildInfoProvider buildInfoProvider) {
            return buildInfoProvider.getSdkInt() >= 30;
        }

        public static boolean isAtLeastTiramisu(@NotNull BuildInfoProvider buildInfoProvider) {
            return buildInfoProvider.getSdkInt() >= 33;
        }
    }

    @NotNull
    String getHardware();

    @NotNull
    String getManufacturer();

    @NotNull
    String getModel();

    int getSdkInt();

    @NotNull
    String getVersionRelease();

    boolean isAtLeastNougat();

    boolean isAtLeastR();

    boolean isAtLeastTiramisu();
}
