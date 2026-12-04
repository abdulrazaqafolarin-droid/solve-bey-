package com.mathsolvenow.panda.data.model.bean;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import com.mathsolvenow.panda.config.FirebaseConfigManager;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SubscriptionInfo.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Parcelize
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b%\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B[\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0006\u0010$\u001a\u00020\u0003J\u0006\u0010%\u001a\u00020\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0006HÆ\u0003J\t\u0010)\u001a\u00020\bHÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J]\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u0003HÆ\u0001J\u0006\u0010/\u001a\u000200J\u0013\u00101\u001a\u00020\u00032\b\u00102\u001a\u0004\u0018\u000103HÖ\u0003J\t\u00104\u001a\u000200HÖ\u0001J\t\u00105\u001a\u00020\nHÖ\u0001J\u0016\u00106\u001a\u0002072\u0006\u00108\u001a\u0002092\u0006\u0010:\u001a\u000200R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0002\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\u0010\"\u0004\b\u0013\u0010\u0012R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u001d\"\u0004\b!\u0010\u001fR\u001a\u0010\f\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\u0010\"\u0004\b\"\u0010\u0012R\u001a\u0010\r\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0010\"\u0004\b#\u0010\u0012¨\u0006;"}, d2 = {"Lcom/mathsolvenow/panda/data/model/bean/SubscriptionInfo;", "Landroid/os/Parcelable;", "isExpired", "", "isCancel", "period", "", "expiredTimestamp", "", "paymentMethod", "", "spSubscriptionId", "isEnjoyedSpFreeTrial", "isEnjoyedSpDiscount", "<init>", "(ZZDJLjava/lang/String;Ljava/lang/String;ZZ)V", "()Z", "setExpired", "(Z)V", "setCancel", "getPeriod", "()D", "setPeriod", "(D)V", "getExpiredTimestamp", "()J", "setExpiredTimestamp", "(J)V", "getPaymentMethod", "()Ljava/lang/String;", "setPaymentMethod", "(Ljava/lang/String;)V", "getSpSubscriptionId", "setSpSubscriptionId", "setEnjoyedSpFreeTrial", "setEnjoyedSpDiscount", "canCancelViaSp", "canReactivateViaSp", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SuppressLint({"ParcelCreator"})
public final /* data */ class SubscriptionInfo implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<SubscriptionInfo> CREATOR = new Creator();
    private long expiredTimestamp;
    private boolean isCancel;
    private boolean isEnjoyedSpDiscount;
    private boolean isEnjoyedSpFreeTrial;
    private boolean isExpired;

    @Nullable
    private String paymentMethod;
    private double period;

    @Nullable
    private String spSubscriptionId;

    /* JADX INFO: compiled from: SubscriptionInfo.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<SubscriptionInfo> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final SubscriptionInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new SubscriptionInfo(parcel.readInt() != 0, parcel.readInt() != 0, parcel.readDouble(), parcel.readLong(), parcel.readString(), parcel.readString(), parcel.readInt() != 0, parcel.readInt() != 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final SubscriptionInfo[] newArray(int i) {
            return new SubscriptionInfo[i];
        }
    }

    public SubscriptionInfo() {
        this(false, false, 0.0d, 0L, null, null, false, false, 255, null);
    }

    public final boolean canCancelViaSp() {
        String str;
        if (this.isCancel || (str = this.spSubscriptionId) == null || str.length() == 0) {
            return false;
        }
        if (Intrinsics.areEqual(this.paymentMethod, SubscriptionInfoKt.PAYMENT_ANDROID_SP)) {
            return true;
        }
        return FirebaseConfigManager.INSTANCE.getBoolean("canOtherCancelIAP");
    }

    public final boolean canReactivateViaSp() {
        String str;
        return this.isCancel && (str = this.spSubscriptionId) != null && str.length() != 0 && Intrinsics.areEqual(this.paymentMethod, SubscriptionInfoKt.PAYMENT_ANDROID_SP);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsExpired() {
        return this.isExpired;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsCancel() {
        return this.isCancel;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final double getPeriod() {
        return this.period;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getExpiredTimestamp() {
        return this.expiredTimestamp;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPaymentMethod() {
        return this.paymentMethod;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSpSubscriptionId() {
        return this.spSubscriptionId;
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
    public final SubscriptionInfo copy(boolean isExpired, boolean isCancel, double period, long expiredTimestamp, @Nullable String paymentMethod, @Nullable String spSubscriptionId, boolean isEnjoyedSpFreeTrial, boolean isEnjoyedSpDiscount) {
        return new SubscriptionInfo(isExpired, isCancel, period, expiredTimestamp, paymentMethod, spSubscriptionId, isEnjoyedSpFreeTrial, isEnjoyedSpDiscount);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SubscriptionInfo)) {
            return false;
        }
        SubscriptionInfo subscriptionInfo = (SubscriptionInfo) other;
        return this.isExpired == subscriptionInfo.isExpired && this.isCancel == subscriptionInfo.isCancel && Double.compare(this.period, subscriptionInfo.period) == 0 && this.expiredTimestamp == subscriptionInfo.expiredTimestamp && Intrinsics.areEqual(this.paymentMethod, subscriptionInfo.paymentMethod) && Intrinsics.areEqual(this.spSubscriptionId, subscriptionInfo.spSubscriptionId) && this.isEnjoyedSpFreeTrial == subscriptionInfo.isEnjoyedSpFreeTrial && this.isEnjoyedSpDiscount == subscriptionInfo.isEnjoyedSpDiscount;
    }

    public final long getExpiredTimestamp() {
        return this.expiredTimestamp;
    }

    @Nullable
    public final String getPaymentMethod() {
        return this.paymentMethod;
    }

    public final double getPeriod() {
        return this.period;
    }

    @Nullable
    public final String getSpSubscriptionId() {
        return this.spSubscriptionId;
    }

    public int hashCode() {
        int iHashCode = ((((((Boolean.hashCode(this.isExpired) * 31) + Boolean.hashCode(this.isCancel)) * 31) + Double.hashCode(this.period)) * 31) + Long.hashCode(this.expiredTimestamp)) * 31;
        String str = this.paymentMethod;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.spSubscriptionId;
        return ((((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + Boolean.hashCode(this.isEnjoyedSpFreeTrial)) * 31) + Boolean.hashCode(this.isEnjoyedSpDiscount);
    }

    public final boolean isCancel() {
        return this.isCancel;
    }

    public final boolean isEnjoyedSpDiscount() {
        return this.isEnjoyedSpDiscount;
    }

    public final boolean isEnjoyedSpFreeTrial() {
        return this.isEnjoyedSpFreeTrial;
    }

    public final boolean isExpired() {
        return this.isExpired;
    }

    public final void setCancel(boolean z) {
        this.isCancel = z;
    }

    public final void setEnjoyedSpDiscount(boolean z) {
        this.isEnjoyedSpDiscount = z;
    }

    public final void setEnjoyedSpFreeTrial(boolean z) {
        this.isEnjoyedSpFreeTrial = z;
    }

    public final void setExpired(boolean z) {
        this.isExpired = z;
    }

    public final void setExpiredTimestamp(long j) {
        this.expiredTimestamp = j;
    }

    public final void setPaymentMethod(@Nullable String str) {
        this.paymentMethod = str;
    }

    public final void setPeriod(double d) {
        this.period = d;
    }

    public final void setSpSubscriptionId(@Nullable String str) {
        this.spSubscriptionId = str;
    }

    @NotNull
    public String toString() {
        return "SubscriptionInfo(isExpired=" + this.isExpired + ", isCancel=" + this.isCancel + ", period=" + this.period + ", expiredTimestamp=" + this.expiredTimestamp + ", paymentMethod=" + this.paymentMethod + ", spSubscriptionId=" + this.spSubscriptionId + ", isEnjoyedSpFreeTrial=" + this.isEnjoyedSpFreeTrial + ", isEnjoyedSpDiscount=" + this.isEnjoyedSpDiscount + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.isExpired ? 1 : 0);
        dest.writeInt(this.isCancel ? 1 : 0);
        dest.writeDouble(this.period);
        dest.writeLong(this.expiredTimestamp);
        dest.writeString(this.paymentMethod);
        dest.writeString(this.spSubscriptionId);
        dest.writeInt(this.isEnjoyedSpFreeTrial ? 1 : 0);
        dest.writeInt(this.isEnjoyedSpDiscount ? 1 : 0);
    }

    public SubscriptionInfo(boolean z, boolean z2, double d, long j, @Nullable String str, @Nullable String str2, boolean z3, boolean z4) {
        this.isExpired = z;
        this.isCancel = z2;
        this.period = d;
        this.expiredTimestamp = j;
        this.paymentMethod = str;
        this.spSubscriptionId = str2;
        this.isEnjoyedSpFreeTrial = z3;
        this.isEnjoyedSpDiscount = z4;
    }

    public /* synthetic */ SubscriptionInfo(boolean z, boolean z2, double d, long j, String str, String str2, boolean z3, boolean z4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? true : z, (i & 2) != 0 ? false : z2, (i & 4) != 0 ? 0.0d : d, (i & 8) != 0 ? 0L : j, (i & 16) != 0 ? null : str, (i & 32) == 0 ? str2 : null, (i & 64) != 0 ? false : z3, (i & 128) == 0 ? z4 : false);
    }
}
