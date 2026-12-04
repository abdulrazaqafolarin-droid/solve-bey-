package com.mathsolvenow.panda.data.model.bean;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: BuyDiamondsResultBean.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Parcelize
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0006\u0010\u0017\u001a\u00020\u0006J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006#"}, d2 = {"Lcom/mathsolvenow/panda/data/model/bean/BuyDiamondsResultBean;", "Landroid/os/Parcelable;", "environment", "", "purchaseType", "gems", "", BidResponsed.KEY_PRICE, "", "<init>", "(Ljava/lang/String;Ljava/lang/String;ID)V", "getEnvironment", "()Ljava/lang/String;", "getPurchaseType", "getGems", "()I", "getPrice", "()D", "component1", "component2", "component3", "component4", "copy", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SuppressLint({"ParcelCreator"})
public final /* data */ class BuyDiamondsResultBean implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<BuyDiamondsResultBean> CREATOR = new Creator();

    @NotNull
    private final String environment;
    private final int gems;
    private final double price;

    @NotNull
    private final String purchaseType;

    /* JADX INFO: compiled from: BuyDiamondsResultBean.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<BuyDiamondsResultBean> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final BuyDiamondsResultBean createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new BuyDiamondsResultBean(parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readDouble());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final BuyDiamondsResultBean[] newArray(int i) {
            return new BuyDiamondsResultBean[i];
        }
    }

    public BuyDiamondsResultBean(@NotNull String str, @NotNull String str2, int i, double d) {
        Intrinsics.checkNotNullParameter(str, "environment");
        Intrinsics.checkNotNullParameter(str2, "purchaseType");
        this.environment = str;
        this.purchaseType = str2;
        this.gems = i;
        this.price = d;
    }

    public static /* synthetic */ BuyDiamondsResultBean copy$default(BuyDiamondsResultBean buyDiamondsResultBean, String str, String str2, int i, double d, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = buyDiamondsResultBean.environment;
        }
        if ((i2 & 2) != 0) {
            str2 = buyDiamondsResultBean.purchaseType;
        }
        String str3 = str2;
        if ((i2 & 4) != 0) {
            i = buyDiamondsResultBean.gems;
        }
        int i3 = i;
        if ((i2 & 8) != 0) {
            d = buyDiamondsResultBean.price;
        }
        return buyDiamondsResultBean.copy(str, str3, i3, d);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEnvironment() {
        return this.environment;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPurchaseType() {
        return this.purchaseType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getGems() {
        return this.gems;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final double getPrice() {
        return this.price;
    }

    @NotNull
    public final BuyDiamondsResultBean copy(@NotNull String environment, @NotNull String purchaseType, int gems, double price) {
        Intrinsics.checkNotNullParameter(environment, "environment");
        Intrinsics.checkNotNullParameter(purchaseType, "purchaseType");
        return new BuyDiamondsResultBean(environment, purchaseType, gems, price);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BuyDiamondsResultBean)) {
            return false;
        }
        BuyDiamondsResultBean buyDiamondsResultBean = (BuyDiamondsResultBean) other;
        return Intrinsics.areEqual(this.environment, buyDiamondsResultBean.environment) && Intrinsics.areEqual(this.purchaseType, buyDiamondsResultBean.purchaseType) && this.gems == buyDiamondsResultBean.gems && Double.compare(this.price, buyDiamondsResultBean.price) == 0;
    }

    @NotNull
    public final String getEnvironment() {
        return this.environment;
    }

    public final int getGems() {
        return this.gems;
    }

    public final double getPrice() {
        return this.price;
    }

    @NotNull
    public final String getPurchaseType() {
        return this.purchaseType;
    }

    public int hashCode() {
        return (((((this.environment.hashCode() * 31) + this.purchaseType.hashCode()) * 31) + Integer.hashCode(this.gems)) * 31) + Double.hashCode(this.price);
    }

    @NotNull
    public String toString() {
        return "BuyDiamondsResultBean(environment=" + this.environment + ", purchaseType=" + this.purchaseType + ", gems=" + this.gems + ", price=" + this.price + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.environment);
        dest.writeString(this.purchaseType);
        dest.writeInt(this.gems);
        dest.writeDouble(this.price);
    }
}
