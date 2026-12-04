package com.mathsolvenow.panda.data.model.bean;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PurchaseInfoV2.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\b\u001a\u00020\tJ\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/mathsolvenow/panda/data/model/bean/PurchaseBlackFridayInfo;", "", "expiresTime", "", "<init>", "(J)V", "getExpiresTime", "()J", "toSubscriptionInfo", "Lcom/mathsolvenow/panda/data/model/bean/SubscriptionInfo;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PurchaseBlackFridayInfo {
    private final long expiresTime;

    public PurchaseBlackFridayInfo() {
        this(0L, 1, null);
    }

    public static /* synthetic */ PurchaseBlackFridayInfo copy$default(PurchaseBlackFridayInfo purchaseBlackFridayInfo, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = purchaseBlackFridayInfo.expiresTime;
        }
        return purchaseBlackFridayInfo.copy(j);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getExpiresTime() {
        return this.expiresTime;
    }

    @NotNull
    public final PurchaseBlackFridayInfo copy(long expiresTime) {
        return new PurchaseBlackFridayInfo(expiresTime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PurchaseBlackFridayInfo) && this.expiresTime == ((PurchaseBlackFridayInfo) other).expiresTime;
    }

    public final long getExpiresTime() {
        return this.expiresTime;
    }

    public int hashCode() {
        return Long.hashCode(this.expiresTime);
    }

    @NotNull
    public String toString() {
        return "PurchaseBlackFridayInfo(expiresTime=" + this.expiresTime + ")";
    }

    @NotNull
    public final SubscriptionInfo toSubscriptionInfo() {
        long jNormalizeToMillis = PurchaseInfoV2Kt.normalizeToMillis(this.expiresTime);
        return new SubscriptionInfo(jNormalizeToMillis <= System.currentTimeMillis(), false, 0.0d, jNormalizeToMillis, null, null, false, false, 242, null);
    }

    public PurchaseBlackFridayInfo(long j) {
        this.expiresTime = j;
    }

    public /* synthetic */ PurchaseBlackFridayInfo(long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0L : j);
    }
}
