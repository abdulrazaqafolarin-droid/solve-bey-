package com.mathsolvenow.panda.data.model.bean;

import com.google.gson.annotations.JsonAdapter;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PurchaseInfoV2.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bc\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0001\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0005¢\u0006\u0004\b\u000f\u0010\u0010J\u0006\u0010\b\u001a\u00020\u0005J\u0006\u0010\u001b\u001a\u00020\u001cJ\u0006\u0010\u001d\u001a\u00020\u001cJ\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0007HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\nHÆ\u0003J\u0011\u0010#\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\fHÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003J\t\u0010%\u001a\u00020\u0005HÆ\u0003Je\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\f2\b\b\u0002\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u0005HÆ\u0001J\u0013\u0010'\u001a\u00020\u00052\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020*HÖ\u0001J\t\u0010+\u001a\u00020\nHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0016R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\r\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0013R\u0011\u0010\u000e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u0013¨\u0006,"}, d2 = {"Lcom/mathsolvenow/panda/data/model/bean/PurchaseUnlimitedInfo;", "", "expiresTime", "", "isCancelled", "", "period", "", "isPauseNoSub", "paymentMethod", "", "spSubscriptionIds", "", "isEnjoyedSpFreeTrial", "isEnjoyedSpDiscount", "<init>", "(JZDLjava/lang/Object;Ljava/lang/String;Ljava/util/List;ZZ)V", "getExpiresTime", "()J", "()Z", "getPeriod", "()D", "()Ljava/lang/Object;", "getPaymentMethod", "()Ljava/lang/String;", "getSpSubscriptionIds", "()Ljava/util/List;", "toSubscriptionInfo", "Lcom/mathsolvenow/panda/data/model/bean/SubscriptionInfo;", "toExpiredEligibilityInfo", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "", "toString", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PurchaseUnlimitedInfo {
    private final long expiresTime;

    @JsonAdapter(PurchaseCancellationAdapter.class)
    private final boolean isCancelled;
    private final boolean isEnjoyedSpDiscount;
    private final boolean isEnjoyedSpFreeTrial;

    @Nullable
    private final Object isPauseNoSub;

    @Nullable
    private final String paymentMethod;
    private final double period;

    @Nullable
    private final List<String> spSubscriptionIds;

    public PurchaseUnlimitedInfo() {
        this(0L, false, 0.0d, null, null, null, false, false, 255, null);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getExpiresTime() {
        return this.expiresTime;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsCancelled() {
        return this.isCancelled;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final double getPeriod() {
        return this.period;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Object getIsPauseNoSub() {
        return this.isPauseNoSub;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPaymentMethod() {
        return this.paymentMethod;
    }

    @Nullable
    public final List<String> component6() {
        return this.spSubscriptionIds;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getIsEnjoyedSpFreeTrial() {
        return this.isEnjoyedSpFreeTrial;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getIsEnjoyedSpDiscount() {
        return this.isEnjoyedSpDiscount;
    }

    @NotNull
    public final PurchaseUnlimitedInfo copy(long expiresTime, boolean isCancelled, double period, @Nullable Object isPauseNoSub, @Nullable String paymentMethod, @Nullable List<String> spSubscriptionIds, boolean isEnjoyedSpFreeTrial, boolean isEnjoyedSpDiscount) {
        return new PurchaseUnlimitedInfo(expiresTime, isCancelled, period, isPauseNoSub, paymentMethod, spSubscriptionIds, isEnjoyedSpFreeTrial, isEnjoyedSpDiscount);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PurchaseUnlimitedInfo)) {
            return false;
        }
        PurchaseUnlimitedInfo purchaseUnlimitedInfo = (PurchaseUnlimitedInfo) other;
        return this.expiresTime == purchaseUnlimitedInfo.expiresTime && this.isCancelled == purchaseUnlimitedInfo.isCancelled && Double.compare(this.period, purchaseUnlimitedInfo.period) == 0 && Intrinsics.areEqual(this.isPauseNoSub, purchaseUnlimitedInfo.isPauseNoSub) && Intrinsics.areEqual(this.paymentMethod, purchaseUnlimitedInfo.paymentMethod) && Intrinsics.areEqual(this.spSubscriptionIds, purchaseUnlimitedInfo.spSubscriptionIds) && this.isEnjoyedSpFreeTrial == purchaseUnlimitedInfo.isEnjoyedSpFreeTrial && this.isEnjoyedSpDiscount == purchaseUnlimitedInfo.isEnjoyedSpDiscount;
    }

    public final long getExpiresTime() {
        return this.expiresTime;
    }

    @Nullable
    public final String getPaymentMethod() {
        return this.paymentMethod;
    }

    public final double getPeriod() {
        return this.period;
    }

    @Nullable
    public final List<String> getSpSubscriptionIds() {
        return this.spSubscriptionIds;
    }

    public int hashCode() {
        int iHashCode = ((((Long.hashCode(this.expiresTime) * 31) + Boolean.hashCode(this.isCancelled)) * 31) + Double.hashCode(this.period)) * 31;
        Object obj = this.isPauseNoSub;
        int iHashCode2 = (iHashCode + (obj == null ? 0 : obj.hashCode())) * 31;
        String str = this.paymentMethod;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        List<String> list = this.spSubscriptionIds;
        return ((((iHashCode3 + (list != null ? list.hashCode() : 0)) * 31) + Boolean.hashCode(this.isEnjoyedSpFreeTrial)) * 31) + Boolean.hashCode(this.isEnjoyedSpDiscount);
    }

    public final boolean isCancelled() {
        return this.isCancelled;
    }

    public final boolean isEnjoyedSpDiscount() {
        return this.isEnjoyedSpDiscount;
    }

    public final boolean isEnjoyedSpFreeTrial() {
        return this.isEnjoyedSpFreeTrial;
    }

    @Nullable
    public final Object isPauseNoSub() {
        return this.isPauseNoSub;
    }

    @NotNull
    public final SubscriptionInfo toExpiredEligibilityInfo() {
        return new SubscriptionInfo(true, false, 0.0d, PurchaseInfoV2Kt.normalizeToMillis(this.expiresTime), null, null, this.isEnjoyedSpFreeTrial, this.isEnjoyedSpDiscount, 54, null);
    }

    @NotNull
    public String toString() {
        return "PurchaseUnlimitedInfo(expiresTime=" + this.expiresTime + ", isCancelled=" + this.isCancelled + ", period=" + this.period + ", isPauseNoSub=" + this.isPauseNoSub + ", paymentMethod=" + this.paymentMethod + ", spSubscriptionIds=" + this.spSubscriptionIds + ", isEnjoyedSpFreeTrial=" + this.isEnjoyedSpFreeTrial + ", isEnjoyedSpDiscount=" + this.isEnjoyedSpDiscount + ")";
    }

    @NotNull
    public final SubscriptionInfo toSubscriptionInfo() {
        long jNormalizeToMillis = PurchaseInfoV2Kt.normalizeToMillis(this.expiresTime);
        boolean z = jNormalizeToMillis <= System.currentTimeMillis();
        double dNormalizeUnlimitedPeriod = PurchaseInfoV2Kt.normalizeUnlimitedPeriod(this.period);
        String str = this.paymentMethod;
        boolean z2 = this.isCancelled;
        List<String> list = this.spSubscriptionIds;
        return new SubscriptionInfo(z, z2, dNormalizeUnlimitedPeriod, jNormalizeToMillis, str, list != null ? (String) CollectionsKt.firstOrNull(list) : null, this.isEnjoyedSpFreeTrial, this.isEnjoyedSpDiscount);
    }

    public PurchaseUnlimitedInfo(long j, boolean z, double d, @Nullable Object obj, @Nullable String str, @Nullable List<String> list, boolean z2, boolean z3) {
        this.expiresTime = j;
        this.isCancelled = z;
        this.period = d;
        this.isPauseNoSub = obj;
        this.paymentMethod = str;
        this.spSubscriptionIds = list;
        this.isEnjoyedSpFreeTrial = z2;
        this.isEnjoyedSpDiscount = z3;
    }

    /* JADX INFO: renamed from: isPauseNoSub, reason: collision with other method in class */
    public final boolean m19isPauseNoSub() {
        Object obj = this.isPauseNoSub;
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue();
        }
        return !(obj instanceof Number) ? !((obj instanceof String) && (StringsKt.equals((String) obj, "true", true) || Intrinsics.areEqual(this.isPauseNoSub, "1"))) : ((Number) obj).intValue() == 0;
    }

    public /* synthetic */ PurchaseUnlimitedInfo(long j, boolean z, double d, Object obj, String str, List list, boolean z2, boolean z3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0L : j, (i & 2) != 0 ? false : z, (i & 4) != 0 ? 0.0d : d, (i & 8) != 0 ? null : obj, (i & 16) != 0 ? null : str, (i & 32) == 0 ? list : null, (i & 64) != 0 ? false : z2, (i & 128) == 0 ? z3 : false);
    }
}
