package com.mathsolvenow.panda.data.model.bean;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ClaimableBean.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Parcelize
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0019\u001a\u00020\nHÆ\u0003JE\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0006\u0010\u001b\u001a\u00020\u0003J\u0013\u0010\u001c\u001a\u00020\u00072\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001J\t\u0010 \u001a\u00020\nHÖ\u0001J\u0016\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0011R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006&"}, d2 = {"Lcom/mathsolvenow/panda/data/model/bean/ClaimableBean;", "Landroid/os/Parcelable;", "gems", "", "nextGrantGemsTime", "nextGrantGems", "isCancel", "", "isClaimable", "expireTimeStamp", "", "<init>", "(IIIZZLjava/lang/String;)V", "getGems", "()I", "getNextGrantGemsTime", "getNextGrantGems", "()Z", "getExpireTimeStamp", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "describeContents", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SuppressLint({"ParcelCreator"})
public final /* data */ class ClaimableBean implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<ClaimableBean> CREATOR = new Creator();

    @NotNull
    private final String expireTimeStamp;
    private final int gems;
    private final boolean isCancel;
    private final boolean isClaimable;
    private final int nextGrantGems;
    private final int nextGrantGemsTime;

    /* JADX INFO: compiled from: ClaimableBean.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<ClaimableBean> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ClaimableBean createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ClaimableBean(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt() != 0, parcel.readInt() != 0, parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ClaimableBean[] newArray(int i) {
            return new ClaimableBean[i];
        }
    }

    public ClaimableBean(int i, int i2, int i3, boolean z, boolean z2, @NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "expireTimeStamp");
        this.gems = i;
        this.nextGrantGemsTime = i2;
        this.nextGrantGems = i3;
        this.isCancel = z;
        this.isClaimable = z2;
        this.expireTimeStamp = str;
    }

    public static /* synthetic */ ClaimableBean copy$default(ClaimableBean claimableBean, int i, int i2, int i3, boolean z, boolean z2, String str, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = claimableBean.gems;
        }
        if ((i4 & 2) != 0) {
            i2 = claimableBean.nextGrantGemsTime;
        }
        int i5 = i2;
        if ((i4 & 4) != 0) {
            i3 = claimableBean.nextGrantGems;
        }
        int i6 = i3;
        if ((i4 & 8) != 0) {
            z = claimableBean.isCancel;
        }
        boolean z3 = z;
        if ((i4 & 16) != 0) {
            z2 = claimableBean.isClaimable;
        }
        boolean z4 = z2;
        if ((i4 & 32) != 0) {
            str = claimableBean.expireTimeStamp;
        }
        return claimableBean.copy(i, i5, i6, z3, z4, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getGems() {
        return this.gems;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getNextGrantGemsTime() {
        return this.nextGrantGemsTime;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getNextGrantGems() {
        return this.nextGrantGems;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsCancel() {
        return this.isCancel;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsClaimable() {
        return this.isClaimable;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getExpireTimeStamp() {
        return this.expireTimeStamp;
    }

    @NotNull
    public final ClaimableBean copy(int gems, int nextGrantGemsTime, int nextGrantGems, boolean isCancel, boolean isClaimable, @NotNull String expireTimeStamp) {
        Intrinsics.checkNotNullParameter(expireTimeStamp, "expireTimeStamp");
        return new ClaimableBean(gems, nextGrantGemsTime, nextGrantGems, isCancel, isClaimable, expireTimeStamp);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ClaimableBean)) {
            return false;
        }
        ClaimableBean claimableBean = (ClaimableBean) other;
        return this.gems == claimableBean.gems && this.nextGrantGemsTime == claimableBean.nextGrantGemsTime && this.nextGrantGems == claimableBean.nextGrantGems && this.isCancel == claimableBean.isCancel && this.isClaimable == claimableBean.isClaimable && Intrinsics.areEqual(this.expireTimeStamp, claimableBean.expireTimeStamp);
    }

    @NotNull
    public final String getExpireTimeStamp() {
        return this.expireTimeStamp;
    }

    public final int getGems() {
        return this.gems;
    }

    public final int getNextGrantGems() {
        return this.nextGrantGems;
    }

    public final int getNextGrantGemsTime() {
        return this.nextGrantGemsTime;
    }

    public int hashCode() {
        return (((((((((Integer.hashCode(this.gems) * 31) + Integer.hashCode(this.nextGrantGemsTime)) * 31) + Integer.hashCode(this.nextGrantGems)) * 31) + Boolean.hashCode(this.isCancel)) * 31) + Boolean.hashCode(this.isClaimable)) * 31) + this.expireTimeStamp.hashCode();
    }

    public final boolean isCancel() {
        return this.isCancel;
    }

    public final boolean isClaimable() {
        return this.isClaimable;
    }

    @NotNull
    public String toString() {
        return "ClaimableBean(gems=" + this.gems + ", nextGrantGemsTime=" + this.nextGrantGemsTime + ", nextGrantGems=" + this.nextGrantGems + ", isCancel=" + this.isCancel + ", isClaimable=" + this.isClaimable + ", expireTimeStamp=" + this.expireTimeStamp + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.gems);
        dest.writeInt(this.nextGrantGemsTime);
        dest.writeInt(this.nextGrantGems);
        dest.writeInt(this.isCancel ? 1 : 0);
        dest.writeInt(this.isClaimable ? 1 : 0);
        dest.writeString(this.expireTimeStamp);
    }
}
