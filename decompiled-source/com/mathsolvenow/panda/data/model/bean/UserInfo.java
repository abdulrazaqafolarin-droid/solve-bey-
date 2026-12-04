package com.mathsolvenow.panda.data.model.bean;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import com.mathsolvenow.panda.analytics.MetaAppDataContract;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: UserInfo.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Parcelize
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b(\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u007f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0005¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0005HÆ\u0003J\t\u0010(\u001a\u00020\u0005HÆ\u0003J\t\u0010)\u001a\u00020\u0005HÆ\u0003J\t\u0010*\u001a\u00020\u0005HÆ\u0003J\t\u0010+\u001a\u00020\u0005HÆ\u0003J\t\u0010,\u001a\u00020\u0005HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\rHÆ\u0003J\t\u0010/\u001a\u00020\u0005HÆ\u0003J\t\u00100\u001a\u00020\u0005HÆ\u0003J\t\u00101\u001a\u00020\u0005HÆ\u0003J\u0081\u0001\u00102\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u0005HÆ\u0001J\u0006\u00103\u001a\u00020\u0003J\u0013\u00104\u001a\u00020\r2\b\u00105\u001a\u0004\u0018\u000106HÖ\u0003J\t\u00107\u001a\u00020\u0003HÖ\u0001J\t\u00108\u001a\u00020\u0005HÖ\u0001J\u0016\u00109\u001a\u00020:2\u0006\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u001a\u0010\t\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0015\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0015\"\u0004\b\u001d\u0010\u001bR\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0013R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u001fR\u001a\u0010\u000e\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0015\"\u0004\b!\u0010\u001bR\u001a\u0010\u000f\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0015\"\u0004\b#\u0010\u001bR\u001a\u0010\u0010\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0015\"\u0004\b%\u0010\u001b¨\u0006>"}, d2 = {"Lcom/mathsolvenow/panda/data/model/bean/UserInfo;", "Landroid/os/Parcelable;", "isSignedIn", "", "userID", "", "userName", "email", "loginType", "balance", "countryCode", "role", "isAnonymous", "", "subject", "grade", "identity", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "()I", "getUserID", "()Ljava/lang/String;", "getUserName", "getEmail", "getLoginType", "getBalance", "setBalance", "(Ljava/lang/String;)V", "getCountryCode", "setCountryCode", "getRole", "()Z", "getSubject", "setSubject", "getGrade", "setGrade", "getIdentity", "setIdentity", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "describeContents", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SuppressLint({"ParcelCreator"})
public final /* data */ class UserInfo implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<UserInfo> CREATOR = new Creator();

    @NotNull
    private String balance;

    @NotNull
    private String countryCode;

    @NotNull
    private final String email;

    @NotNull
    private String grade;

    @NotNull
    private String identity;
    private final boolean isAnonymous;
    private final int isSignedIn;

    @NotNull
    private final String loginType;
    private final int role;

    @NotNull
    private String subject;

    @NotNull
    private final String userID;

    @NotNull
    private final String userName;

    /* JADX INFO: compiled from: UserInfo.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<UserInfo> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final UserInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new UserInfo(parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readInt() != 0, parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final UserInfo[] newArray(int i) {
            return new UserInfo[i];
        }
    }

    public UserInfo() {
        this(0, null, null, null, null, null, null, 0, false, null, null, null, 4095, null);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getIsSignedIn() {
        return this.isSignedIn;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getSubject() {
        return this.subject;
    }

    @NotNull
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getGrade() {
        return this.grade;
    }

    @NotNull
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getIdentity() {
        return this.identity;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUserID() {
        return this.userID;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getUserName() {
        return this.userName;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getEmail() {
        return this.email;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getLoginType() {
        return this.loginType;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getBalance() {
        return this.balance;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getCountryCode() {
        return this.countryCode;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getRole() {
        return this.role;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getIsAnonymous() {
        return this.isAnonymous;
    }

    @NotNull
    public final UserInfo copy(int isSignedIn, @NotNull String userID, @NotNull String userName, @NotNull String email, @NotNull String loginType, @NotNull String balance, @NotNull String countryCode, int role, boolean isAnonymous, @NotNull String subject, @NotNull String grade, @NotNull String identity) {
        Intrinsics.checkNotNullParameter(userID, "userID");
        Intrinsics.checkNotNullParameter(userName, "userName");
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(loginType, "loginType");
        Intrinsics.checkNotNullParameter(balance, "balance");
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        Intrinsics.checkNotNullParameter(subject, "subject");
        Intrinsics.checkNotNullParameter(grade, "grade");
        Intrinsics.checkNotNullParameter(identity, "identity");
        return new UserInfo(isSignedIn, userID, userName, email, loginType, balance, countryCode, role, isAnonymous, subject, grade, identity);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserInfo)) {
            return false;
        }
        UserInfo userInfo = (UserInfo) other;
        return this.isSignedIn == userInfo.isSignedIn && Intrinsics.areEqual(this.userID, userInfo.userID) && Intrinsics.areEqual(this.userName, userInfo.userName) && Intrinsics.areEqual(this.email, userInfo.email) && Intrinsics.areEqual(this.loginType, userInfo.loginType) && Intrinsics.areEqual(this.balance, userInfo.balance) && Intrinsics.areEqual(this.countryCode, userInfo.countryCode) && this.role == userInfo.role && this.isAnonymous == userInfo.isAnonymous && Intrinsics.areEqual(this.subject, userInfo.subject) && Intrinsics.areEqual(this.grade, userInfo.grade) && Intrinsics.areEqual(this.identity, userInfo.identity);
    }

    @NotNull
    public final String getBalance() {
        return this.balance;
    }

    @NotNull
    public final String getCountryCode() {
        return this.countryCode;
    }

    @NotNull
    public final String getEmail() {
        return this.email;
    }

    @NotNull
    public final String getGrade() {
        return this.grade;
    }

    @NotNull
    public final String getIdentity() {
        return this.identity;
    }

    @NotNull
    public final String getLoginType() {
        return this.loginType;
    }

    public final int getRole() {
        return this.role;
    }

    @NotNull
    public final String getSubject() {
        return this.subject;
    }

    @NotNull
    public final String getUserID() {
        return this.userID;
    }

    @NotNull
    public final String getUserName() {
        return this.userName;
    }

    public int hashCode() {
        return (((((((((((((((((((((Integer.hashCode(this.isSignedIn) * 31) + this.userID.hashCode()) * 31) + this.userName.hashCode()) * 31) + this.email.hashCode()) * 31) + this.loginType.hashCode()) * 31) + this.balance.hashCode()) * 31) + this.countryCode.hashCode()) * 31) + Integer.hashCode(this.role)) * 31) + Boolean.hashCode(this.isAnonymous)) * 31) + this.subject.hashCode()) * 31) + this.grade.hashCode()) * 31) + this.identity.hashCode();
    }

    public final boolean isAnonymous() {
        return this.isAnonymous;
    }

    public final int isSignedIn() {
        return this.isSignedIn;
    }

    public final void setBalance(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.balance = str;
    }

    public final void setCountryCode(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.countryCode = str;
    }

    public final void setGrade(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.grade = str;
    }

    public final void setIdentity(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.identity = str;
    }

    public final void setSubject(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.subject = str;
    }

    @NotNull
    public String toString() {
        return "UserInfo(isSignedIn=" + this.isSignedIn + ", userID=" + this.userID + ", userName=" + this.userName + ", email=" + this.email + ", loginType=" + this.loginType + ", balance=" + this.balance + ", countryCode=" + this.countryCode + ", role=" + this.role + ", isAnonymous=" + this.isAnonymous + ", subject=" + this.subject + ", grade=" + this.grade + ", identity=" + this.identity + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.isSignedIn);
        dest.writeString(this.userID);
        dest.writeString(this.userName);
        dest.writeString(this.email);
        dest.writeString(this.loginType);
        dest.writeString(this.balance);
        dest.writeString(this.countryCode);
        dest.writeInt(this.role);
        dest.writeInt(this.isAnonymous ? 1 : 0);
        dest.writeString(this.subject);
        dest.writeString(this.grade);
        dest.writeString(this.identity);
    }

    public UserInfo(int i, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, int i2, boolean z, @NotNull String str7, @NotNull String str8, @NotNull String str9) {
        Intrinsics.checkNotNullParameter(str, "userID");
        Intrinsics.checkNotNullParameter(str2, "userName");
        Intrinsics.checkNotNullParameter(str3, "email");
        Intrinsics.checkNotNullParameter(str4, "loginType");
        Intrinsics.checkNotNullParameter(str5, "balance");
        Intrinsics.checkNotNullParameter(str6, "countryCode");
        Intrinsics.checkNotNullParameter(str7, "subject");
        Intrinsics.checkNotNullParameter(str8, "grade");
        Intrinsics.checkNotNullParameter(str9, "identity");
        this.isSignedIn = i;
        this.userID = str;
        this.userName = str2;
        this.email = str3;
        this.loginType = str4;
        this.balance = str5;
        this.countryCode = str6;
        this.role = i2;
        this.isAnonymous = z;
        this.subject = str7;
        this.grade = str8;
        this.identity = str9;
    }

    public /* synthetic */ UserInfo(int i, String str, String str2, String str3, String str4, String str5, String str6, int i2, boolean z, String str7, String str8, String str9, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? UUID.randomUUID().toString() : str, (i3 & 4) != 0 ? "" : str2, (i3 & 8) != 0 ? "" : str3, (i3 & 16) != 0 ? "" : str4, (i3 & 32) != 0 ? "" : str5, (i3 & 64) != 0 ? "" : str6, (i3 & 128) != 0 ? 0 : i2, (i3 & 256) == 0 ? z : false, (i3 & 512) != 0 ? "" : str7, (i3 & 1024) != 0 ? "" : str8, (i3 & MetaAppDataContract.PROPERTY_MAX_LENGTH) == 0 ? str9 : "");
    }
}
