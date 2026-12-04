package com.mathsolvenow.panda.data.model.bean;

import com.google.gson.annotations.JsonAdapter;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PurchaseInfoV2.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0006\u0010\u0010\u001a\u00020\u0011J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001d"}, d2 = {"Lcom/mathsolvenow/panda/data/model/bean/PurchaseSubscriptionInfo;", "", "isExpired", "", "period", "", "isCancelled", "expiresTime", "", "<init>", "(ZDZJ)V", "()Z", "getPeriod", "()D", "getExpiresTime", "()J", "toSubscriptionInfo", "Lcom/mathsolvenow/panda/data/model/bean/SubscriptionInfo;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PurchaseSubscriptionInfo {
    private final long expiresTime;

    @JsonAdapter(PurchaseCancellationAdapter.class)
    private final boolean isCancelled;
    private final boolean isExpired;
    private final double period;

    public PurchaseSubscriptionInfo() {
        this(false, 0.0d, false, 0L, 15, null);
    }

    public static /* synthetic */ PurchaseSubscriptionInfo copy$default(PurchaseSubscriptionInfo purchaseSubscriptionInfo, boolean z, double d, boolean z2, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            z = purchaseSubscriptionInfo.isExpired;
        }
        if ((i & 2) != 0) {
            d = purchaseSubscriptionInfo.period;
        }
        double d2 = d;
        if ((i & 4) != 0) {
            z2 = purchaseSubscriptionInfo.isCancelled;
        }
        boolean z3 = z2;
        if ((i & 8) != 0) {
            j = purchaseSubscriptionInfo.expiresTime;
        }
        return purchaseSubscriptionInfo.copy(z, d2, z3, j);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsExpired() {
        return this.isExpired;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final double getPeriod() {
        return this.period;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsCancelled() {
        return this.isCancelled;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getExpiresTime() {
        return this.expiresTime;
    }

    @NotNull
    public final PurchaseSubscriptionInfo copy(boolean isExpired, double period, boolean isCancelled, long expiresTime) {
        return new PurchaseSubscriptionInfo(isExpired, period, isCancelled, expiresTime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PurchaseSubscriptionInfo)) {
            return false;
        }
        PurchaseSubscriptionInfo purchaseSubscriptionInfo = (PurchaseSubscriptionInfo) other;
        return this.isExpired == purchaseSubscriptionInfo.isExpired && Double.compare(this.period, purchaseSubscriptionInfo.period) == 0 && this.isCancelled == purchaseSubscriptionInfo.isCancelled && this.expiresTime == purchaseSubscriptionInfo.expiresTime;
    }

    public final long getExpiresTime() {
        return this.expiresTime;
    }

    public final double getPeriod() {
        return this.period;
    }

    public int hashCode() {
        return (((((Boolean.hashCode(this.isExpired) * 31) + Double.hashCode(this.period)) * 31) + Boolean.hashCode(this.isCancelled)) * 31) + Long.hashCode(this.expiresTime);
    }

    public final boolean isCancelled() {
        return this.isCancelled;
    }

    public final boolean isExpired() {
        return this.isExpired;
    }

    @NotNull
    public String toString() {
        return "PurchaseSubscriptionInfo(isExpired=" + this.isExpired + ", period=" + this.period + ", isCancelled=" + this.isCancelled + ", expiresTime=" + this.expiresTime + ")";
    }

    @NotNull
    public final SubscriptionInfo toSubscriptionInfo() {
        long jNormalizeToMillis = PurchaseInfoV2Kt.normalizeToMillis(this.expiresTime);
        return new SubscriptionInfo(this.isExpired || jNormalizeToMillis <= System.currentTimeMillis(), this.isCancelled, this.period, jNormalizeToMillis, null, null, false, false, PsExtractor.VIDEO_STREAM_MASK, null);
    }

    public PurchaseSubscriptionInfo(boolean z, double d, boolean z2, long j) {
        this.isExpired = z;
        this.period = d;
        this.isCancelled = z2;
        this.expiresTime = j;
    }

    public /* synthetic */ PurchaseSubscriptionInfo(boolean z, double d, boolean z2, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? true : z, (i & 2) != 0 ? 0.0d : d, (i & 4) != 0 ? false : z2, (i & 8) != 0 ? 0L : j);
    }
}
