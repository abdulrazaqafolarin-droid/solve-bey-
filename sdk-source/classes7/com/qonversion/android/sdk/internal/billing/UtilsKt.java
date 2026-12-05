package com.qonversion.android.sdk.internal.billing;

import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.Purchase;
import com.android.billingclient.api.PurchaseHistoryRecord;
import com.qonversion.android.sdk.dto.products.QProductOfferDetails;
import com.qonversion.android.sdk.dto.products.QProductPricingPhase;
import com.qonversion.android.sdk.dto.products.QSubscriptionPeriod;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import java.util.Calendar;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: utils.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000T\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\u001a\b\u0010\u001c\u001a\u00020\u001dH\u0000\u001a\f\u0010\u001e\u001a\u00020\u0016*\u00020\u000eH\u0000\u001a\f\u0010\u001e\u001a\u00020\u0016*\u00020\u0017H\u0000\u001a\f\u0010\u001e\u001a\u00020\u0016*\u00020\u0001H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u0018\u0010\u0002\u001a\u00020\u0001*\u00020\u00038@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\"\u0018\u0010\u0002\u001a\u00020\u0001*\u00020\u00068@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0007\"\u0018\u0010\b\u001a\u00020\u0001*\u00020\t8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b\"\u0018\u0010\f\u001a\u00020\r*\u00020\u000e8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\u000f\"\u0018\u0010\u0010\u001a\u00020\u0011*\u00020\u00128@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014\"\u001a\u0010\u0015\u001a\u0004\u0018\u00010\u0016*\u00020\u00178@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019\"\u001a\u0010\u0015\u001a\u0004\u0018\u00010\u0016*\u00020\u001a8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u001b¨\u0006\u001f"}, d2 = {"MAX_BILLING_PHASES_DURATION_YEARS", "", "durationDays", "Lcom/qonversion/android/sdk/dto/products/QProductPricingPhase;", "getDurationDays", "(Lcom/qonversion/android/sdk/dto/products/QProductPricingPhase;)I", "Lcom/qonversion/android/sdk/dto/products/QSubscriptionPeriod;", "(Lcom/qonversion/android/sdk/dto/products/QSubscriptionPeriod;)I", "inDays", "Lcom/qonversion/android/sdk/dto/products/QSubscriptionPeriod$Unit;", "getInDays", "(Lcom/qonversion/android/sdk/dto/products/QSubscriptionPeriod$Unit;)I", "isOk", "", "Lcom/android/billingclient/api/BillingResult;", "(Lcom/android/billingclient/api/BillingResult;)Z", "pricePerMaxDuration", "", "Lcom/qonversion/android/sdk/dto/products/QProductOfferDetails;", "getPricePerMaxDuration", "(Lcom/qonversion/android/sdk/dto/products/QProductOfferDetails;)D", InAppPurchaseMetaData.KEY_PRODUCT_ID, "", "Lcom/android/billingclient/api/Purchase;", "getProductId", "(Lcom/android/billingclient/api/Purchase;)Ljava/lang/String;", "Lcom/android/billingclient/api/PurchaseHistoryRecord;", "(Lcom/android/billingclient/api/PurchaseHistoryRecord;)Ljava/lang/String;", "getCurrentTimeInMillis", "", "getDescription", "sdk_release"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class UtilsKt {
    private static final int MAX_BILLING_PHASES_DURATION_YEARS = 55;

    /* JADX INFO: compiled from: utils.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[QProductPricingPhase.Type.values().length];
            try {
                iArr[QProductPricingPhase.Type.FreeTrial.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[QProductPricingPhase.Type.DiscountedRecurringPayment.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[QProductPricingPhase.Type.DiscountedSinglePayment.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[QSubscriptionPeriod.Unit.values().length];
            try {
                iArr2[QSubscriptionPeriod.Unit.Day.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[QSubscriptionPeriod.Unit.Week.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[QSubscriptionPeriod.Unit.Month.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[QSubscriptionPeriod.Unit.Year.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[QSubscriptionPeriod.Unit.Unknown.ordinal()] = 5;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public static final long getCurrentTimeInMillis() {
        return Calendar.getInstance().getTimeInMillis();
    }

    @NotNull
    public static final String getDescription(@NotNull BillingResult billingResult) {
        Intrinsics.checkNotNullParameter(billingResult, "<this>");
        return "It is a proxy of the Google BillingClient error: " + getDescription(billingResult.getResponseCode());
    }

    public static final int getDurationDays(@NotNull QProductPricingPhase qProductPricingPhase) {
        Intrinsics.checkNotNullParameter(qProductPricingPhase, "<this>");
        int i = WhenMappings.$EnumSwitchMapping$0[qProductPricingPhase.getType().ordinal()];
        if (i != 1 && i != 2 && i != 3) {
            return 0;
        }
        return qProductPricingPhase.getBillingCycleCount() * getDurationDays(qProductPricingPhase.getBillingPeriod());
    }

    public static final int getInDays(@NotNull QSubscriptionPeriod.Unit unit) {
        Intrinsics.checkNotNullParameter(unit, "<this>");
        int i = WhenMappings.$EnumSwitchMapping$1[unit.ordinal()];
        if (i == 1) {
            return 1;
        }
        if (i == 2) {
            return 7;
        }
        if (i == 3) {
            return 30;
        }
        if (i == 4) {
            return 365;
        }
        if (i == 5) {
            return 0;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final double getPricePerMaxDuration(@NotNull QProductOfferDetails qProductOfferDetails) {
        Intrinsics.checkNotNullParameter(qProductOfferDetails, "<this>");
        int inDays = getInDays(QSubscriptionPeriod.Unit.Year) * 55;
        double priceAmountMicros = 0.0d;
        for (QProductPricingPhase qProductPricingPhase : qProductOfferDetails.getPricingPhases()) {
            if (qProductPricingPhase.getIsBasePlan()) {
                return priceAmountMicros + (qProductPricingPhase.getPrice().getPriceAmountMicros() * (getDurationDays(qProductPricingPhase.getBillingPeriod()) != 0 ? ((double) inDays) / ((double) getDurationDays(qProductPricingPhase.getBillingPeriod())) : Double.MAX_VALUE));
            }
            inDays -= getDurationDays(qProductPricingPhase);
            if (!qProductPricingPhase.getIsTrial()) {
                priceAmountMicros += qProductPricingPhase.getPrice().getPriceAmountMicros() * ((long) qProductPricingPhase.getBillingCycleCount());
            }
        }
        return priceAmountMicros;
    }

    @Nullable
    public static final String getProductId(@NotNull Purchase purchase) {
        Intrinsics.checkNotNullParameter(purchase, "<this>");
        List products = purchase.getProducts();
        Intrinsics.checkNotNullExpressionValue(products, "getProducts(...)");
        return (String) CollectionsKt.firstOrNull(products);
    }

    public static final boolean isOk(@NotNull BillingResult billingResult) {
        Intrinsics.checkNotNullParameter(billingResult, "<this>");
        return billingResult.getResponseCode() == 0;
    }

    @NotNull
    public static final String getDescription(@NotNull Purchase purchase) {
        Intrinsics.checkNotNullParameter(purchase, "<this>");
        return "ProductId: " + getProductId(purchase) + "; OrderId: " + purchase.getOrderId() + "; PurchaseToken: " + purchase.getPurchaseToken();
    }

    @Nullable
    public static final String getProductId(@NotNull PurchaseHistoryRecord purchaseHistoryRecord) {
        Intrinsics.checkNotNullParameter(purchaseHistoryRecord, "<this>");
        List products = purchaseHistoryRecord.getProducts();
        Intrinsics.checkNotNullExpressionValue(products, "getProducts(...)");
        return (String) CollectionsKt.firstOrNull(products);
    }

    private static final String getDescription(int i) {
        if (i != 12) {
            switch (i) {
                case -2:
                    return "FEATURE_NOT_SUPPORTED";
                case -1:
                    return "SERVICE_DISCONNECTED";
                case 0:
                    return "OK";
                case 1:
                    return "USER_CANCELED";
                case 2:
                    return "SERVICE_UNAVAILABLE";
                case 3:
                    return "BILLING_UNAVAILABLE";
                case 4:
                    return "ITEM_UNAVAILABLE";
                case 5:
                    return "DEVELOPER_ERROR";
                case 6:
                    return "ERROR";
                case 7:
                    return "ITEM_ALREADY_OWNED";
                case 8:
                    return "ITEM_NOT_OWNED";
                default:
                    return String.valueOf(i);
            }
        }
        return "NETWORK_ERROR";
    }

    public static final int getDurationDays(@NotNull QSubscriptionPeriod qSubscriptionPeriod) {
        Intrinsics.checkNotNullParameter(qSubscriptionPeriod, "<this>");
        return getInDays(qSubscriptionPeriod.getUnit()) * qSubscriptionPeriod.getUnitCount();
    }
}
