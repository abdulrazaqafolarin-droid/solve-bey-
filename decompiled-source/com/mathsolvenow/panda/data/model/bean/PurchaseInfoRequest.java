package com.mathsolvenow.panda.data.model.bean;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PurchaseInfoV2.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/mathsolvenow/panda/data/model/bean/PurchaseInfoRequest;", "", "deviceId", "", "hardwareId", "experimental", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDeviceId", "()Ljava/lang/String;", "getHardwareId", "getExperimental", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PurchaseInfoRequest {

    @NotNull
    private final String deviceId;

    @NotNull
    private final String experimental;

    @NotNull
    private final String hardwareId;

    public PurchaseInfoRequest(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        Intrinsics.checkNotNullParameter(str, "deviceId");
        Intrinsics.checkNotNullParameter(str2, "hardwareId");
        Intrinsics.checkNotNullParameter(str3, "experimental");
        this.deviceId = str;
        this.hardwareId = str2;
        this.experimental = str3;
    }

    public static /* synthetic */ PurchaseInfoRequest copy$default(PurchaseInfoRequest purchaseInfoRequest, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = purchaseInfoRequest.deviceId;
        }
        if ((i & 2) != 0) {
            str2 = purchaseInfoRequest.hardwareId;
        }
        if ((i & 4) != 0) {
            str3 = purchaseInfoRequest.experimental;
        }
        return purchaseInfoRequest.copy(str, str2, str3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDeviceId() {
        return this.deviceId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getHardwareId() {
        return this.hardwareId;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getExperimental() {
        return this.experimental;
    }

    @NotNull
    public final PurchaseInfoRequest copy(@NotNull String deviceId, @NotNull String hardwareId, @NotNull String experimental) {
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(hardwareId, "hardwareId");
        Intrinsics.checkNotNullParameter(experimental, "experimental");
        return new PurchaseInfoRequest(deviceId, hardwareId, experimental);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PurchaseInfoRequest)) {
            return false;
        }
        PurchaseInfoRequest purchaseInfoRequest = (PurchaseInfoRequest) other;
        return Intrinsics.areEqual(this.deviceId, purchaseInfoRequest.deviceId) && Intrinsics.areEqual(this.hardwareId, purchaseInfoRequest.hardwareId) && Intrinsics.areEqual(this.experimental, purchaseInfoRequest.experimental);
    }

    @NotNull
    public final String getDeviceId() {
        return this.deviceId;
    }

    @NotNull
    public final String getExperimental() {
        return this.experimental;
    }

    @NotNull
    public final String getHardwareId() {
        return this.hardwareId;
    }

    public int hashCode() {
        return (((this.deviceId.hashCode() * 31) + this.hardwareId.hashCode()) * 31) + this.experimental.hashCode();
    }

    @NotNull
    public String toString() {
        return "PurchaseInfoRequest(deviceId=" + this.deviceId + ", hardwareId=" + this.hardwareId + ", experimental=" + this.experimental + ")";
    }
}
