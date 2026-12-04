package com.mathsolvenow.panda.data.model.bean;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: UserPurch.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Parcelize
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\tHÆ\u0003J\t\u0010\u001d\u001a\u00020\tHÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003JO\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\u0003HÆ\u0001J\u0006\u0010 \u001a\u00020\tJ\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$HÖ\u0003J\t\u0010%\u001a\u00020\tHÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001J\u0016\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000f¨\u0006,"}, d2 = {"Lcom/mathsolvenow/panda/data/model/bean/UserPurch;", "Landroid/os/Parcelable;", "productId", "", "discount", BidResponsed.KEY_PRICE, "", "currency", "oneTimeOnly", "", "diamond", "adjustEvent", "<init>", "(Ljava/lang/String;Ljava/lang/String;DLjava/lang/String;IILjava/lang/String;)V", "getProductId", "()Ljava/lang/String;", "getDiscount", "getPrice", "()D", "getCurrency", "getOneTimeOnly", "()I", "getDiamond", "getAdjustEvent", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SuppressLint({"ParcelCreator"})
public final /* data */ class UserPurch implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<UserPurch> CREATOR = new Creator();

    @NotNull
    private final String adjustEvent;

    @NotNull
    private final String currency;
    private final int diamond;

    @NotNull
    private final String discount;
    private final int oneTimeOnly;
    private final double price;

    @NotNull
    private final String productId;

    /* JADX INFO: compiled from: UserPurch.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<UserPurch> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final UserPurch createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new UserPurch(parcel.readString(), parcel.readString(), parcel.readDouble(), parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final UserPurch[] newArray(int i) {
            return new UserPurch[i];
        }
    }

    public UserPurch() {
        this(null, null, 0.0d, null, 0, 0, null, 127, null);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDiscount() {
        return this.discount;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final double getPrice() {
        return this.price;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCurrency() {
        return this.currency;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getOneTimeOnly() {
        return this.oneTimeOnly;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getDiamond() {
        return this.diamond;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getAdjustEvent() {
        return this.adjustEvent;
    }

    @NotNull
    public final UserPurch copy(@NotNull String productId, @NotNull String discount, double price, @NotNull String currency, int oneTimeOnly, int diamond, @NotNull String adjustEvent) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(discount, "discount");
        Intrinsics.checkNotNullParameter(currency, "currency");
        Intrinsics.checkNotNullParameter(adjustEvent, "adjustEvent");
        return new UserPurch(productId, discount, price, currency, oneTimeOnly, diamond, adjustEvent);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserPurch)) {
            return false;
        }
        UserPurch userPurch = (UserPurch) other;
        return Intrinsics.areEqual(this.productId, userPurch.productId) && Intrinsics.areEqual(this.discount, userPurch.discount) && Double.compare(this.price, userPurch.price) == 0 && Intrinsics.areEqual(this.currency, userPurch.currency) && this.oneTimeOnly == userPurch.oneTimeOnly && this.diamond == userPurch.diamond && Intrinsics.areEqual(this.adjustEvent, userPurch.adjustEvent);
    }

    @NotNull
    public final String getAdjustEvent() {
        return this.adjustEvent;
    }

    @NotNull
    public final String getCurrency() {
        return this.currency;
    }

    public final int getDiamond() {
        return this.diamond;
    }

    @NotNull
    public final String getDiscount() {
        return this.discount;
    }

    public final int getOneTimeOnly() {
        return this.oneTimeOnly;
    }

    public final double getPrice() {
        return this.price;
    }

    @NotNull
    public final String getProductId() {
        return this.productId;
    }

    public int hashCode() {
        return (((((((((((this.productId.hashCode() * 31) + this.discount.hashCode()) * 31) + Double.hashCode(this.price)) * 31) + this.currency.hashCode()) * 31) + Integer.hashCode(this.oneTimeOnly)) * 31) + Integer.hashCode(this.diamond)) * 31) + this.adjustEvent.hashCode();
    }

    @NotNull
    public String toString() {
        return "UserPurch(productId=" + this.productId + ", discount=" + this.discount + ", price=" + this.price + ", currency=" + this.currency + ", oneTimeOnly=" + this.oneTimeOnly + ", diamond=" + this.diamond + ", adjustEvent=" + this.adjustEvent + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.productId);
        dest.writeString(this.discount);
        dest.writeDouble(this.price);
        dest.writeString(this.currency);
        dest.writeInt(this.oneTimeOnly);
        dest.writeInt(this.diamond);
        dest.writeString(this.adjustEvent);
    }

    public UserPurch(@NotNull String str, @NotNull String str2, double d, @NotNull String str3, int i, int i2, @NotNull String str4) {
        Intrinsics.checkNotNullParameter(str, "productId");
        Intrinsics.checkNotNullParameter(str2, "discount");
        Intrinsics.checkNotNullParameter(str3, "currency");
        Intrinsics.checkNotNullParameter(str4, "adjustEvent");
        this.productId = str;
        this.discount = str2;
        this.price = d;
        this.currency = str3;
        this.oneTimeOnly = i;
        this.diamond = i2;
        this.adjustEvent = str4;
    }

    public /* synthetic */ UserPurch(String str, String str2, double d, String str3, int i, int i2, String str4, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? "" : str2, (i3 & 4) != 0 ? 0.0d : d, (i3 & 8) != 0 ? "USD" : str3, (i3 & 16) != 0 ? 0 : i, (i3 & 32) == 0 ? i2 : 0, (i3 & 64) == 0 ? str4 : "");
    }
}
