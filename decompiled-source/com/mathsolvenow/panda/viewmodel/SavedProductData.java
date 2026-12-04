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
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0014J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J`\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u001fJ\u0006\u0010 \u001a\u00020\tJ\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$HÖ\u0003J\t\u0010%\u001a\u00020\tHÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001J\u0016\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\tR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000e¨\u0006,"}, d2 = {"Lcom/mathsolvenow/panda/viewmodel/SavedProductData;", "Landroid/os/Parcelable;", "basePlanID", "", "qonversionID", "storeID", "storeDetailsJson", "subscriptionPeriodUnit", "subscriptionPeriodUnitCount", "", "prettyPrice", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "getBasePlanID", "()Ljava/lang/String;", "getQonversionID", "getStoreID", "getStoreDetailsJson", "getSubscriptionPeriodUnit", "getSubscriptionPeriodUnitCount", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getPrettyPrice", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Lcom/mathsolvenow/panda/viewmodel/SavedProductData;", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SavedProductData implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<SavedProductData> CREATOR = new Creator();

    @Nullable
    private final String basePlanID;

    @Nullable
    private final String prettyPrice;

    @Nullable
    private final String qonversionID;

    @NotNull
    private final String storeDetailsJson;

    @Nullable
    private final String storeID;

    @Nullable
    private final String subscriptionPeriodUnit;

    @Nullable
    private final Integer subscriptionPeriodUnitCount;

    /* JADX INFO: compiled from: QSViewModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<SavedProductData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final SavedProductData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new SavedProductData(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final SavedProductData[] newArray(int i) {
            return new SavedProductData[i];
        }
    }

    public SavedProductData(@Nullable String str, @Nullable String str2, @Nullable String str3, @NotNull String str4, @Nullable String str5, @Nullable Integer num, @Nullable String str6) {
        Intrinsics.checkNotNullParameter(str4, "storeDetailsJson");
        this.basePlanID = str;
        this.qonversionID = str2;
        this.storeID = str3;
        this.storeDetailsJson = str4;
        this.subscriptionPeriodUnit = str5;
        this.subscriptionPeriodUnitCount = num;
        this.prettyPrice = str6;
    }

    public static /* synthetic */ SavedProductData copy$default(SavedProductData savedProductData, String str, String str2, String str3, String str4, String str5, Integer num, String str6, int i, Object obj) {
        if ((i & 1) != 0) {
            str = savedProductData.basePlanID;
        }
        if ((i & 2) != 0) {
            str2 = savedProductData.qonversionID;
        }
        String str7 = str2;
        if ((i & 4) != 0) {
            str3 = savedProductData.storeID;
        }
        String str8 = str3;
        if ((i & 8) != 0) {
            str4 = savedProductData.storeDetailsJson;
        }
        String str9 = str4;
        if ((i & 16) != 0) {
            str5 = savedProductData.subscriptionPeriodUnit;
        }
        String str10 = str5;
        if ((i & 32) != 0) {
            num = savedProductData.subscriptionPeriodUnitCount;
        }
        Integer num2 = num;
        if ((i & 64) != 0) {
            str6 = savedProductData.prettyPrice;
        }
        return savedProductData.copy(str, str7, str8, str9, str10, num2, str6);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBasePlanID() {
        return this.basePlanID;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getQonversionID() {
        return this.qonversionID;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getStoreID() {
        return this.storeID;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getStoreDetailsJson() {
        return this.storeDetailsJson;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSubscriptionPeriodUnit() {
        return this.subscriptionPeriodUnit;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getSubscriptionPeriodUnitCount() {
        return this.subscriptionPeriodUnitCount;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getPrettyPrice() {
        return this.prettyPrice;
    }

    @NotNull
    public final SavedProductData copy(@Nullable String basePlanID, @Nullable String qonversionID, @Nullable String storeID, @NotNull String storeDetailsJson, @Nullable String subscriptionPeriodUnit, @Nullable Integer subscriptionPeriodUnitCount, @Nullable String prettyPrice) {
        Intrinsics.checkNotNullParameter(storeDetailsJson, "storeDetailsJson");
        return new SavedProductData(basePlanID, qonversionID, storeID, storeDetailsJson, subscriptionPeriodUnit, subscriptionPeriodUnitCount, prettyPrice);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SavedProductData)) {
            return false;
        }
        SavedProductData savedProductData = (SavedProductData) other;
        return Intrinsics.areEqual(this.basePlanID, savedProductData.basePlanID) && Intrinsics.areEqual(this.qonversionID, savedProductData.qonversionID) && Intrinsics.areEqual(this.storeID, savedProductData.storeID) && Intrinsics.areEqual(this.storeDetailsJson, savedProductData.storeDetailsJson) && Intrinsics.areEqual(this.subscriptionPeriodUnit, savedProductData.subscriptionPeriodUnit) && Intrinsics.areEqual(this.subscriptionPeriodUnitCount, savedProductData.subscriptionPeriodUnitCount) && Intrinsics.areEqual(this.prettyPrice, savedProductData.prettyPrice);
    }

    @Nullable
    public final String getBasePlanID() {
        return this.basePlanID;
    }

    @Nullable
    public final String getPrettyPrice() {
        return this.prettyPrice;
    }

    @Nullable
    public final String getQonversionID() {
        return this.qonversionID;
    }

    @NotNull
    public final String getStoreDetailsJson() {
        return this.storeDetailsJson;
    }

    @Nullable
    public final String getStoreID() {
        return this.storeID;
    }

    @Nullable
    public final String getSubscriptionPeriodUnit() {
        return this.subscriptionPeriodUnit;
    }

    @Nullable
    public final Integer getSubscriptionPeriodUnitCount() {
        return this.subscriptionPeriodUnitCount;
    }

    public int hashCode() {
        String str = this.basePlanID;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.qonversionID;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.storeID;
        int iHashCode3 = (((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.storeDetailsJson.hashCode()) * 31;
        String str4 = this.subscriptionPeriodUnit;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.subscriptionPeriodUnitCount;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        String str5 = this.prettyPrice;
        return iHashCode5 + (str5 != null ? str5.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SavedProductData(basePlanID=" + this.basePlanID + ", qonversionID=" + this.qonversionID + ", storeID=" + this.storeID + ", storeDetailsJson=" + this.storeDetailsJson + ", subscriptionPeriodUnit=" + this.subscriptionPeriodUnit + ", subscriptionPeriodUnitCount=" + this.subscriptionPeriodUnitCount + ", prettyPrice=" + this.prettyPrice + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.basePlanID);
        dest.writeString(this.qonversionID);
        dest.writeString(this.storeID);
        dest.writeString(this.storeDetailsJson);
        dest.writeString(this.subscriptionPeriodUnit);
        Integer num = this.subscriptionPeriodUnitCount;
        if (num == null) {
            iIntValue = 0;
        } else {
            dest.writeInt(1);
            iIntValue = num.intValue();
        }
        dest.writeInt(iIntValue);
        dest.writeString(this.prettyPrice);
    }
}
