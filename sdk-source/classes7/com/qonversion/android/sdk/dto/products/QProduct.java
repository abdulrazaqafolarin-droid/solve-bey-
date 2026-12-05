package com.qonversion.android.sdk.dto.products;

import com.android.billingclient.api.ProductDetails;
import com.squareup.moshi.Json;
import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: QProduct.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 >2\u00020\u0001:\u0001>B1\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0003\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010.\u001a\u00020\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u00100\u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b1J\u000e\u00102\u001a\u00020\u0007HÀ\u0003¢\u0006\u0002\b3J5\u00104\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0003\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u00105\u001a\u00020\u000f2\b\u00106\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00107\u001a\u00020\u0007HÖ\u0001J\u0015\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020;H\u0000¢\u0006\u0002\b<J\t\u0010=\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0006\u001a\u00020\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u00038F¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000f8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u000f8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0011R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\r\"\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u00038F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\rR\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u00038F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\rR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\rR\"\u0010 \u001a\u0004\u0018\u00010\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\rR\u0013\u0010$\u001a\u0004\u0018\u00010%8F¢\u0006\u0006\u001a\u0004\b&\u0010'R\u0013\u0010(\u001a\u0004\u0018\u00010%8F¢\u0006\u0006\u001a\u0004\b)\u0010'R\u0011\u0010*\u001a\u00020+8F¢\u0006\u0006\u001a\u0004\b,\u0010-¨\u0006?"}, d2 = {"Lcom/qonversion/android/sdk/dto/products/QProduct;", "", "qonversionId", "", "storeId", "storeBasePlanId", "apiType", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "getApiType$sdk_release", "()I", "basePlanId", "getBasePlanId", "()Ljava/lang/String;", "isNonConsumable", "", "isNonConsumable$sdk_release", "()Z", "isOneTimeProduct", "isOneTimeProduct$sdk_release", "offeringId", "getOfferingId", "setOfferingId", "(Ljava/lang/String;)V", "prettyPrice", "getPrettyPrice", "purchaseOptionId", "getPurchaseOptionId", "getQonversionId", "getStoreBasePlanId$sdk_release", "<set-?>", "Lcom/qonversion/android/sdk/dto/products/QProductStoreDetails;", "storeDetails", "getStoreDetails", "()Lcom/qonversion/android/sdk/dto/products/QProductStoreDetails;", "getStoreId", "subscriptionPeriod", "Lcom/qonversion/android/sdk/dto/products/QSubscriptionPeriod;", "getSubscriptionPeriod", "()Lcom/qonversion/android/sdk/dto/products/QSubscriptionPeriod;", "trialPeriod", "getTrialPeriod", "type", "Lcom/qonversion/android/sdk/dto/products/QProductType;", "getType", "()Lcom/qonversion/android/sdk/dto/products/QProductType;", "component1", "component2", "component3", "component3$sdk_release", "component4", "component4$sdk_release", "copy", "equals", "other", "hashCode", "setStoreProductDetails", "", "productDetails", "Lcom/android/billingclient/api/ProductDetails;", "setStoreProductDetails$sdk_release", "toString", "Companion", "sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class QProduct {
    public static final int TYPE_CONSUMABLE = 2;
    public static final int TYPE_NON_CONSUMABLE = 3;
    private final int apiType;

    @Nullable
    private transient String offeringId;

    @NotNull
    private final String qonversionId;

    @Nullable
    private final String storeBasePlanId;

    @Nullable
    private transient QProductStoreDetails storeDetails;

    @Nullable
    private final String storeId;

    public QProduct(@Json(name = "id") @NotNull String qonversionId, @Json(name = "store_id") @Nullable String str, @Json(name = "base_plan_id") @Nullable String str2, @Json(name = "type") int i) {
        Intrinsics.checkNotNullParameter(qonversionId, "qonversionId");
        this.qonversionId = qonversionId;
        this.storeId = str;
        this.storeBasePlanId = str2;
        this.apiType = i;
    }

    public static /* synthetic */ QProduct copy$default(QProduct qProduct, String str, String str2, String str3, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = qProduct.qonversionId;
        }
        if ((i2 & 2) != 0) {
            str2 = qProduct.storeId;
        }
        if ((i2 & 4) != 0) {
            str3 = qProduct.storeBasePlanId;
        }
        if ((i2 & 8) != 0) {
            i = qProduct.apiType;
        }
        return qProduct.copy(str, str2, str3, i);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getQonversionId() {
        return this.qonversionId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStoreId() {
        return this.storeId;
    }

    @Nullable
    /* JADX INFO: renamed from: component3$sdk_release, reason: from getter */
    public final String getStoreBasePlanId() {
        return this.storeBasePlanId;
    }

    /* JADX INFO: renamed from: component4$sdk_release, reason: from getter */
    public final int getApiType() {
        return this.apiType;
    }

    @NotNull
    public final QProduct copy(@Json(name = "id") @NotNull String qonversionId, @Json(name = "store_id") @Nullable String storeId, @Json(name = "base_plan_id") @Nullable String storeBasePlanId, @Json(name = "type") int apiType) {
        Intrinsics.checkNotNullParameter(qonversionId, "qonversionId");
        return new QProduct(qonversionId, storeId, storeBasePlanId, apiType);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QProduct)) {
            return false;
        }
        QProduct qProduct = (QProduct) other;
        return Intrinsics.areEqual(this.qonversionId, qProduct.qonversionId) && Intrinsics.areEqual(this.storeId, qProduct.storeId) && Intrinsics.areEqual(this.storeBasePlanId, qProduct.storeBasePlanId) && this.apiType == qProduct.apiType;
    }

    public final int getApiType$sdk_release() {
        return this.apiType;
    }

    @Nullable
    public final String getBasePlanId() {
        if (isOneTimeProduct$sdk_release()) {
            return null;
        }
        return this.storeBasePlanId;
    }

    @Nullable
    public final String getOfferingId() {
        return this.offeringId;
    }

    @Nullable
    public final String getPrettyPrice() {
        QProductStoreDetails qProductStoreDetails;
        QProductOfferDetails basePlanSubscriptionOfferDetails;
        QProductPricingPhase basePlan;
        QProductPrice price;
        QProductInAppDetails inAppOfferDetails;
        QProductPrice price2;
        if (getType() == QProductType.InApp) {
            QProductStoreDetails qProductStoreDetails2 = this.storeDetails;
            if (qProductStoreDetails2 == null || (inAppOfferDetails = qProductStoreDetails2.getInAppOfferDetails()) == null || (price2 = inAppOfferDetails.getPrice()) == null) {
                return null;
            }
            return price2.getFormattedPrice();
        }
        QProductStoreDetails qProductStoreDetails3 = this.storeDetails;
        if ((qProductStoreDetails3 != null ? qProductStoreDetails3.getBasePlanSubscriptionOfferDetails() : null) == null || (qProductStoreDetails = this.storeDetails) == null || (basePlanSubscriptionOfferDetails = qProductStoreDetails.getBasePlanSubscriptionOfferDetails()) == null || (basePlan = basePlanSubscriptionOfferDetails.getBasePlan()) == null || (price = basePlan.getPrice()) == null) {
            return null;
        }
        return price.getFormattedPrice();
    }

    @Nullable
    public final String getPurchaseOptionId() {
        if (isOneTimeProduct$sdk_release()) {
            return this.storeBasePlanId;
        }
        return null;
    }

    @NotNull
    public final String getQonversionId() {
        return this.qonversionId;
    }

    @Nullable
    public final String getStoreBasePlanId$sdk_release() {
        return this.storeBasePlanId;
    }

    @Nullable
    public final QProductStoreDetails getStoreDetails() {
        return this.storeDetails;
    }

    @Nullable
    public final String getStoreId() {
        return this.storeId;
    }

    @Nullable
    public final QSubscriptionPeriod getSubscriptionPeriod() {
        QProductOfferDetails defaultSubscriptionOfferDetails;
        QProductPricingPhase basePlan;
        QProductStoreDetails qProductStoreDetails = this.storeDetails;
        if (qProductStoreDetails == null || (defaultSubscriptionOfferDetails = qProductStoreDetails.getDefaultSubscriptionOfferDetails()) == null || (basePlan = defaultSubscriptionOfferDetails.getBasePlan()) == null) {
            return null;
        }
        return basePlan.getBillingPeriod();
    }

    @Nullable
    public final QSubscriptionPeriod getTrialPeriod() {
        QProductOfferDetails defaultSubscriptionOfferDetails;
        QProductPricingPhase trialPhase;
        QProductStoreDetails qProductStoreDetails = this.storeDetails;
        if (qProductStoreDetails == null || (defaultSubscriptionOfferDetails = qProductStoreDetails.getDefaultSubscriptionOfferDetails()) == null || (trialPhase = defaultSubscriptionOfferDetails.getTrialPhase()) == null) {
            return null;
        }
        return trialPhase.getBillingPeriod();
    }

    @NotNull
    public final QProductType getType() {
        QProductType productType;
        QProductStoreDetails qProductStoreDetails = this.storeDetails;
        return (qProductStoreDetails == null || (productType = qProductStoreDetails.getProductType()) == null) ? QProductType.Unknown : productType;
    }

    public int hashCode() {
        int iHashCode = this.qonversionId.hashCode() * 31;
        String str = this.storeId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.storeBasePlanId;
        return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + Integer.hashCode(this.apiType);
    }

    public final boolean isNonConsumable$sdk_release() {
        return this.apiType == 3;
    }

    public final boolean isOneTimeProduct$sdk_release() {
        int i = this.apiType;
        return i == 2 || i == 3;
    }

    public final void setOfferingId(@Nullable String str) {
        this.offeringId = str;
    }

    public final void setStoreProductDetails$sdk_release(@NotNull ProductDetails productDetails) {
        Intrinsics.checkNotNullParameter(productDetails, "productDetails");
        this.storeDetails = new QProductStoreDetails(productDetails, this.storeBasePlanId);
    }

    @NotNull
    public String toString() {
        return "QProduct(qonversionId=" + this.qonversionId + ", storeId=" + this.storeId + ", storeBasePlanId=" + this.storeBasePlanId + ", apiType=" + this.apiType + ")";
    }

    public /* synthetic */ QProduct(String str, String str2, String str3, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i2 & 8) != 0 ? 2 : i);
    }
}
