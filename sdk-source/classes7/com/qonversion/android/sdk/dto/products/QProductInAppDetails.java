package com.qonversion.android.sdk.dto.products;

import com.android.billingclient.api.ProductDetails;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: QProductInAppDetails.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0006HÖ\u0001R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\b¨\u0006\u0019"}, d2 = {"Lcom/qonversion/android/sdk/dto/products/QProductInAppDetails;", "", "originalOneTimePurchaseOfferDetails", "Lcom/android/billingclient/api/ProductDetails$OneTimePurchaseOfferDetails;", "(Lcom/android/billingclient/api/ProductDetails$OneTimePurchaseOfferDetails;)V", "offerToken", "", "getOfferToken", "()Ljava/lang/String;", "getOriginalOneTimePurchaseOfferDetails", "()Lcom/android/billingclient/api/ProductDetails$OneTimePurchaseOfferDetails;", InAppPurchaseMetaData.KEY_PRICE, "Lcom/qonversion/android/sdk/dto/products/QProductPrice;", "getPrice", "()Lcom/qonversion/android/sdk/dto/products/QProductPrice;", "purchaseOptionId", "getPurchaseOptionId", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class QProductInAppDetails {

    @Nullable
    private final String offerToken;

    @NotNull
    private final ProductDetails.OneTimePurchaseOfferDetails originalOneTimePurchaseOfferDetails;

    @NotNull
    private final QProductPrice price;

    @Nullable
    private final String purchaseOptionId;

    public QProductInAppDetails(@NotNull ProductDetails.OneTimePurchaseOfferDetails originalOneTimePurchaseOfferDetails) {
        Intrinsics.checkNotNullParameter(originalOneTimePurchaseOfferDetails, "originalOneTimePurchaseOfferDetails");
        this.originalOneTimePurchaseOfferDetails = originalOneTimePurchaseOfferDetails;
        long priceAmountMicros = originalOneTimePurchaseOfferDetails.getPriceAmountMicros();
        String priceCurrencyCode = originalOneTimePurchaseOfferDetails.getPriceCurrencyCode();
        Intrinsics.checkNotNullExpressionValue(priceCurrencyCode, "getPriceCurrencyCode(...)");
        String formattedPrice = originalOneTimePurchaseOfferDetails.getFormattedPrice();
        Intrinsics.checkNotNullExpressionValue(formattedPrice, "getFormattedPrice(...)");
        this.price = new QProductPrice(priceAmountMicros, priceCurrencyCode, formattedPrice);
        this.purchaseOptionId = originalOneTimePurchaseOfferDetails.getPurchaseOptionId();
        this.offerToken = originalOneTimePurchaseOfferDetails.getOfferToken();
    }

    public static /* synthetic */ QProductInAppDetails copy$default(QProductInAppDetails qProductInAppDetails, ProductDetails.OneTimePurchaseOfferDetails oneTimePurchaseOfferDetails, int i, Object obj) {
        if ((i & 1) != 0) {
            oneTimePurchaseOfferDetails = qProductInAppDetails.originalOneTimePurchaseOfferDetails;
        }
        return qProductInAppDetails.copy(oneTimePurchaseOfferDetails);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ProductDetails.OneTimePurchaseOfferDetails getOriginalOneTimePurchaseOfferDetails() {
        return this.originalOneTimePurchaseOfferDetails;
    }

    @NotNull
    public final QProductInAppDetails copy(@NotNull ProductDetails.OneTimePurchaseOfferDetails originalOneTimePurchaseOfferDetails) {
        Intrinsics.checkNotNullParameter(originalOneTimePurchaseOfferDetails, "originalOneTimePurchaseOfferDetails");
        return new QProductInAppDetails(originalOneTimePurchaseOfferDetails);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof QProductInAppDetails) && Intrinsics.areEqual(this.originalOneTimePurchaseOfferDetails, ((QProductInAppDetails) other).originalOneTimePurchaseOfferDetails);
    }

    @Nullable
    public final String getOfferToken() {
        return this.offerToken;
    }

    @NotNull
    public final ProductDetails.OneTimePurchaseOfferDetails getOriginalOneTimePurchaseOfferDetails() {
        return this.originalOneTimePurchaseOfferDetails;
    }

    @NotNull
    public final QProductPrice getPrice() {
        return this.price;
    }

    @Nullable
    public final String getPurchaseOptionId() {
        return this.purchaseOptionId;
    }

    public int hashCode() {
        return this.originalOneTimePurchaseOfferDetails.hashCode();
    }

    @NotNull
    public String toString() {
        return "QProductInAppDetails(originalOneTimePurchaseOfferDetails=" + this.originalOneTimePurchaseOfferDetails + ")";
    }
}
