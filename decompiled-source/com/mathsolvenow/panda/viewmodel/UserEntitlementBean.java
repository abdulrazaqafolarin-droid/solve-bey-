package com.mathsolvenow.panda.viewmodel;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: QSViewModel.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Parcelize
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0006\u0010\u0015\u001a\u00020\u0003J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0005HÖ\u0001J\u0016\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006!"}, d2 = {"Lcom/mathsolvenow/panda/viewmodel/UserEntitlementBean;", "Landroid/os/Parcelable;", "month", "", "trialStartDate", "", "expirationDate", "userExpirationDate", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getMonth", "()I", "getTrialStartDate", "()Ljava/lang/String;", "getExpirationDate", "getUserExpirationDate", "component1", "component2", "component3", "component4", "copy", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UserEntitlementBean implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<UserEntitlementBean> CREATOR = new Creator();

    @NotNull
    private final String expirationDate;
    private final int month;

    @NotNull
    private final String trialStartDate;

    @NotNull
    private final String userExpirationDate;

    /* JADX INFO: compiled from: QSViewModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<UserEntitlementBean> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final UserEntitlementBean createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new UserEntitlementBean(parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final UserEntitlementBean[] newArray(int i) {
            return new UserEntitlementBean[i];
        }
    }

    public UserEntitlementBean(int i, @NotNull String str, @NotNull String str2, @NotNull String str3) {
        Intrinsics.checkNotNullParameter(str, "trialStartDate");
        Intrinsics.checkNotNullParameter(str2, "expirationDate");
        Intrinsics.checkNotNullParameter(str3, "userExpirationDate");
        this.month = i;
        this.trialStartDate = str;
        this.expirationDate = str2;
        this.userExpirationDate = str3;
    }

    public static /* synthetic */ UserEntitlementBean copy$default(UserEntitlementBean userEntitlementBean, int i, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = userEntitlementBean.month;
        }
        if ((i2 & 2) != 0) {
            str = userEntitlementBean.trialStartDate;
        }
        if ((i2 & 4) != 0) {
            str2 = userEntitlementBean.expirationDate;
        }
        if ((i2 & 8) != 0) {
            str3 = userEntitlementBean.userExpirationDate;
        }
        return userEntitlementBean.copy(i, str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getMonth() {
        return this.month;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTrialStartDate() {
        return this.trialStartDate;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getExpirationDate() {
        return this.expirationDate;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getUserExpirationDate() {
        return this.userExpirationDate;
    }

    @NotNull
    public final UserEntitlementBean copy(int month, @NotNull String trialStartDate, @NotNull String expirationDate, @NotNull String userExpirationDate) {
        Intrinsics.checkNotNullParameter(trialStartDate, "trialStartDate");
        Intrinsics.checkNotNullParameter(expirationDate, "expirationDate");
        Intrinsics.checkNotNullParameter(userExpirationDate, "userExpirationDate");
        return new UserEntitlementBean(month, trialStartDate, expirationDate, userExpirationDate);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserEntitlementBean)) {
            return false;
        }
        UserEntitlementBean userEntitlementBean = (UserEntitlementBean) other;
        return this.month == userEntitlementBean.month && Intrinsics.areEqual(this.trialStartDate, userEntitlementBean.trialStartDate) && Intrinsics.areEqual(this.expirationDate, userEntitlementBean.expirationDate) && Intrinsics.areEqual(this.userExpirationDate, userEntitlementBean.userExpirationDate);
    }

    @NotNull
    public final String getExpirationDate() {
        return this.expirationDate;
    }

    public final int getMonth() {
        return this.month;
    }

    @NotNull
    public final String getTrialStartDate() {
        return this.trialStartDate;
    }

    @NotNull
    public final String getUserExpirationDate() {
        return this.userExpirationDate;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.month) * 31) + this.trialStartDate.hashCode()) * 31) + this.expirationDate.hashCode()) * 31) + this.userExpirationDate.hashCode();
    }

    @NotNull
    public String toString() {
        return "UserEntitlementBean(month=" + this.month + ", trialStartDate=" + this.trialStartDate + ", expirationDate=" + this.expirationDate + ", userExpirationDate=" + this.userExpirationDate + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.month);
        dest.writeString(this.trialStartDate);
        dest.writeString(this.expirationDate);
        dest.writeString(this.userExpirationDate);
    }
}
