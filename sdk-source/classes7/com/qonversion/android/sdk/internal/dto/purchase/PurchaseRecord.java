package com.qonversion.android.sdk.internal.dto.purchase;

import com.qonversion.android.sdk.internal.ExtensionsKt;
import com.qonversion.android.sdk.internal.billing.UtilsKt;
import com.squareup.moshi.Json;
import com.squareup.moshi.JsonClass;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PurchaseRecord.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B#\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0012\u001a\u00020\tHÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0003\u0010\u0005\u001a\u00020\u00062\b\b\u0003\u0010\u0007\u001a\u00020\u00062\b\b\u0003\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\f¨\u0006\u001a"}, d2 = {"Lcom/qonversion/android/sdk/internal/dto/purchase/PurchaseRecord;", "", "purchase", "Lcom/android/billingclient/api/Purchase;", "(Lcom/android/billingclient/api/Purchase;)V", InAppPurchaseMetaData.KEY_PRODUCT_ID, "", "purchaseToken", "purchaseTime", "", "(Ljava/lang/String;Ljava/lang/String;J)V", "getProductId", "()Ljava/lang/String;", "getPurchaseTime", "()J", "getPurchaseToken", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class PurchaseRecord {

    @NotNull
    private final String productId;
    private final long purchaseTime;

    @NotNull
    private final String purchaseToken;

    public PurchaseRecord(@Json(name = "product") @NotNull String productId, @Json(name = "purchase_token") @NotNull String purchaseToken, @Json(name = "purchase_time") long j) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(purchaseToken, "purchaseToken");
        this.productId = productId;
        this.purchaseToken = purchaseToken;
        this.purchaseTime = j;
    }

    public static /* synthetic */ PurchaseRecord copy$default(PurchaseRecord purchaseRecord, String str, String str2, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            str = purchaseRecord.productId;
        }
        if ((i & 2) != 0) {
            str2 = purchaseRecord.purchaseToken;
        }
        if ((i & 4) != 0) {
            j = purchaseRecord.purchaseTime;
        }
        return purchaseRecord.copy(str, str2, j);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPurchaseToken() {
        return this.purchaseToken;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getPurchaseTime() {
        return this.purchaseTime;
    }

    @NotNull
    public final PurchaseRecord copy(@Json(name = "product") @NotNull String productId, @Json(name = "purchase_token") @NotNull String purchaseToken, @Json(name = "purchase_time") long purchaseTime) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(purchaseToken, "purchaseToken");
        return new PurchaseRecord(productId, purchaseToken, purchaseTime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PurchaseRecord)) {
            return false;
        }
        PurchaseRecord purchaseRecord = (PurchaseRecord) other;
        return Intrinsics.areEqual(this.productId, purchaseRecord.productId) && Intrinsics.areEqual(this.purchaseToken, purchaseRecord.purchaseToken) && this.purchaseTime == purchaseRecord.purchaseTime;
    }

    @NotNull
    public final String getProductId() {
        return this.productId;
    }

    public final long getPurchaseTime() {
        return this.purchaseTime;
    }

    @NotNull
    public final String getPurchaseToken() {
        return this.purchaseToken;
    }

    public int hashCode() {
        return (((this.productId.hashCode() * 31) + this.purchaseToken.hashCode()) * 31) + Long.hashCode(this.purchaseTime);
    }

    @NotNull
    public String toString() {
        return "PurchaseRecord(productId=" + this.productId + ", purchaseToken=" + this.purchaseToken + ", purchaseTime=" + this.purchaseTime + ")";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public PurchaseRecord(@NotNull com.android.billingclient.api.Purchase purchase) {
        Intrinsics.checkNotNullParameter(purchase, "purchase");
        String productId = UtilsKt.getProductId(purchase);
        productId = productId == null ? "" : productId;
        String purchaseToken = purchase.getPurchaseToken();
        Intrinsics.checkNotNullExpressionValue(purchaseToken, "getPurchaseToken(...)");
        this(productId, purchaseToken, ExtensionsKt.milliSecondsToSeconds(purchase.getPurchaseTime()));
    }
}
