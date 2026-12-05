package com.android.billingclient.api;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.1.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class ProductDetails {
    public final String a;
    public final JSONObject b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f639g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f640h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public final String f641i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public final List f642j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public final List f643k;

    /* JADX INFO: compiled from: com.android.billingclient:billing@@8.1.0 */
    @zzj
    public static final class InstallmentPlanDetails {
        public final int a;
        public final int b;

        public InstallmentPlanDetails(JSONObject jSONObject) throws JSONException {
            this.a = jSONObject.getInt("commitmentPaymentsCount");
            this.b = jSONObject.optInt("subsequentCommitmentPaymentsCount");
        }

        @zzj
        public int getInstallmentPlanCommitmentPaymentsCount() {
            return this.a;
        }

        @zzj
        public int getSubsequentInstallmentPlanCommitmentPaymentsCount() {
            return this.b;
        }
    }

    /* JADX INFO: compiled from: com.android.billingclient:billing@@8.1.0 */
    public static final class OneTimePurchaseOfferDetails {
        public final String a;
        public final long b;
        public final String c;

        @Nullable
        public final String d;

        @Nullable
        public final String e;

        @Nullable
        public final String f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final List f644g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @Nullable
        public final Long f645h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @Nullable
        public final DiscountDisplayInfo f646i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @Nullable
        public final ValidTimeWindow f647j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        @Nullable
        public final LimitedQuantityInfo f648k;

        @Nullable
        public final String l;

        @Nullable
        public final PreorderDetails m;

        @Nullable
        public final RentalDetails n;

        @Nullable
        public final zzcv o;

        /* JADX INFO: compiled from: com.android.billingclient:billing@@8.1.0 */
        @zzl
        public static final class DiscountDisplayInfo {

            @Nullable
            public final Integer a;

            @Nullable
            public final DiscountAmount b;

            /* JADX INFO: compiled from: com.android.billingclient:billing@@8.1.0 */
            @zzl
            public static final class DiscountAmount {
                public final String a;
                public final long b;
                public final String c;

                public DiscountAmount(JSONObject jSONObject) {
                    this.a = jSONObject.optString("formattedDiscountAmount");
                    this.b = jSONObject.optLong("discountAmountMicros");
                    this.c = jSONObject.optString("discountAmountCurrencyCode");
                }

                @NonNull
                public String getDiscountAmountCurrencyCode() {
                    return this.c;
                }

                public long getDiscountAmountMicros() {
                    return this.b;
                }

                @NonNull
                public String getFormattedDiscountAmount() {
                    return this.a;
                }
            }

            public DiscountDisplayInfo(JSONObject jSONObject) throws JSONException {
                this.a = jSONObject.has("percentageDiscount") ? Integer.valueOf(jSONObject.optInt("percentageDiscount")) : null;
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("discountAmount");
                this.b = jSONObjectOptJSONObject != null ? new DiscountAmount(jSONObjectOptJSONObject) : null;
            }

            @Nullable
            @zzl
            public DiscountAmount getDiscountAmount() {
                return this.b;
            }

            @Nullable
            @zzl
            public Integer getPercentageDiscount() {
                return this.a;
            }
        }

        /* JADX INFO: compiled from: com.android.billingclient:billing@@8.1.0 */
        @zzl
        public static final class LimitedQuantityInfo {
            public final int a;
            public final int b;

            public LimitedQuantityInfo(JSONObject jSONObject) throws JSONException {
                this.a = jSONObject.getInt("maximumQuantity");
                this.b = jSONObject.getInt("remainingQuantity");
            }

            @zzl
            public int getMaximumQuantity() {
                return this.a;
            }

            @zzl
            public int getRemainingQuantity() {
                return this.b;
            }
        }

        /* JADX INFO: compiled from: com.android.billingclient:billing@@8.1.0 */
        @zzm
        public static final class PreorderDetails {
            public final long a;
            public final long b;

            public PreorderDetails(JSONObject jSONObject) throws JSONException {
                this.a = jSONObject.getLong("preorderReleaseTimeMillis");
                this.b = jSONObject.getLong("preorderPresaleEndTimeMillis");
            }

            @zzm
            public long getPreorderPresaleEndTimeMillis() {
                return this.b;
            }

            @zzm
            public long getPreorderReleaseTimeMillis() {
                return this.a;
            }
        }

        /* JADX INFO: compiled from: com.android.billingclient:billing@@8.1.0 */
        @zzn
        public static final class RentalDetails {
            public final String a;

            @Nullable
            public final String b;

            public RentalDetails(JSONObject jSONObject) throws JSONException {
                this.a = jSONObject.getString("rentalPeriod");
                String strOptString = jSONObject.optString("rentalExpirationPeriod");
                this.b = true == strOptString.isEmpty() ? null : strOptString;
            }

            @Nullable
            @zzn
            public String getRentalExpirationPeriod() {
                return this.b;
            }

            @NonNull
            @zzn
            public String getRentalPeriod() {
                return this.a;
            }
        }

        /* JADX INFO: compiled from: com.android.billingclient:billing@@8.1.0 */
        @zzl
        public static final class ValidTimeWindow {

            @Nullable
            public final Long a;

            @Nullable
            public final Long b;

            public ValidTimeWindow(JSONObject jSONObject) throws JSONException {
                this.a = jSONObject.has("startTimeMillis") ? Long.valueOf(jSONObject.optLong("startTimeMillis")) : null;
                this.b = jSONObject.has("endTimeMillis") ? Long.valueOf(jSONObject.optLong("endTimeMillis")) : null;
            }

            @Nullable
            @zzl
            public Long getEndTimeMillis() {
                return this.b;
            }

            @Nullable
            @zzl
            public Long getStartTimeMillis() {
                return this.a;
            }
        }

        public OneTimePurchaseOfferDetails(JSONObject jSONObject) throws JSONException {
            this.a = jSONObject.optString("formattedPrice");
            this.b = jSONObject.optLong("priceAmountMicros");
            this.c = jSONObject.optString("priceCurrencyCode");
            String strOptString = jSONObject.optString("offerIdToken");
            this.d = true == strOptString.isEmpty() ? null : strOptString;
            String strOptString2 = jSONObject.optString("offerId");
            this.e = true == strOptString2.isEmpty() ? null : strOptString2;
            String strOptString3 = jSONObject.optString("purchaseOptionId");
            this.f = true == strOptString3.isEmpty() ? null : strOptString3;
            jSONObject.optInt("offerType");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("offerTags");
            this.f644g = new ArrayList();
            if (jSONArrayOptJSONArray != null) {
                for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                    this.f644g.add(jSONArrayOptJSONArray.getString(i2));
                }
            }
            this.f645h = jSONObject.has("fullPriceMicros") ? Long.valueOf(jSONObject.optLong("fullPriceMicros")) : null;
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("discountDisplayInfo");
            this.f646i = jSONObjectOptJSONObject == null ? null : new DiscountDisplayInfo(jSONObjectOptJSONObject);
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("validTimeWindow");
            this.f647j = jSONObjectOptJSONObject2 == null ? null : new ValidTimeWindow(jSONObjectOptJSONObject2);
            JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("limitedQuantityInfo");
            this.f648k = jSONObjectOptJSONObject3 == null ? null : new LimitedQuantityInfo(jSONObjectOptJSONObject3);
            this.l = jSONObject.optString("serializedDocid");
            JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("preorderDetails");
            this.m = jSONObjectOptJSONObject4 == null ? null : new PreorderDetails(jSONObjectOptJSONObject4);
            JSONObject jSONObjectOptJSONObject5 = jSONObject.optJSONObject("rentalDetails");
            this.n = jSONObjectOptJSONObject5 == null ? null : new RentalDetails(jSONObjectOptJSONObject5);
            JSONObject jSONObjectOptJSONObject6 = jSONObject.optJSONObject("autoPayDetails");
            this.o = jSONObjectOptJSONObject6 != null ? new zzcv(jSONObjectOptJSONObject6) : null;
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("pricingPhases");
            if (jSONArrayOptJSONArray2 == null) {
                return;
            }
            new PricingPhases(jSONArrayOptJSONArray2);
        }

        @Nullable
        public final String a() {
            return this.l;
        }

        @Nullable
        @zzl
        public DiscountDisplayInfo getDiscountDisplayInfo() {
            return this.f646i;
        }

        @NonNull
        public String getFormattedPrice() {
            return this.a;
        }

        @Nullable
        @zzl
        public Long getFullPriceMicros() {
            return this.f645h;
        }

        @Nullable
        @zzl
        public LimitedQuantityInfo getLimitedQuantityInfo() {
            return this.f648k;
        }

        @Nullable
        @zzn
        @zzl
        public String getOfferId() {
            return this.e;
        }

        @Nullable
        @zzl
        public List<String> getOfferTags() {
            return this.f644g;
        }

        @Nullable
        @zzn
        @zzl
        public String getOfferToken() {
            return this.d;
        }

        @Nullable
        @zzm
        public PreorderDetails getPreorderDetails() {
            return this.m;
        }

        public long getPriceAmountMicros() {
            return this.b;
        }

        @NonNull
        public String getPriceCurrencyCode() {
            return this.c;
        }

        @Nullable
        @zzn
        public String getPurchaseOptionId() {
            return this.f;
        }

        @Nullable
        @zzn
        public RentalDetails getRentalDetails() {
            return this.n;
        }

        @Nullable
        @zzl
        public ValidTimeWindow getValidTimeWindow() {
            return this.f647j;
        }

        @Nullable
        public final zzcv zza() {
            return this.o;
        }
    }

    /* JADX INFO: compiled from: com.android.billingclient:billing@@8.1.0 */
    public static final class PricingPhase {
        public final String a;
        public final long b;
        public final String c;
        public final String d;
        public final int e;
        public final int f;

        public PricingPhase(JSONObject jSONObject) {
            this.d = jSONObject.optString("billingPeriod");
            this.c = jSONObject.optString("priceCurrencyCode");
            this.a = jSONObject.optString("formattedPrice");
            this.b = jSONObject.optLong("priceAmountMicros");
            this.f = jSONObject.optInt("recurrenceMode");
            this.e = jSONObject.optInt("billingCycleCount");
        }

        public int getBillingCycleCount() {
            return this.e;
        }

        @NonNull
        public String getBillingPeriod() {
            return this.d;
        }

        @NonNull
        public String getFormattedPrice() {
            return this.a;
        }

        public long getPriceAmountMicros() {
            return this.b;
        }

        @NonNull
        public String getPriceCurrencyCode() {
            return this.c;
        }

        public int getRecurrenceMode() {
            return this.f;
        }
    }

    /* JADX INFO: compiled from: com.android.billingclient:billing@@8.1.0 */
    public static class PricingPhases {
        public final List a;

        public PricingPhases(JSONArray jSONArray) {
            ArrayList arrayList = new ArrayList();
            if (jSONArray != null) {
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i2);
                    if (jSONObjectOptJSONObject != null) {
                        arrayList.add(new PricingPhase(jSONObjectOptJSONObject));
                    }
                }
            }
            this.a = arrayList;
        }

        @NonNull
        public List<PricingPhase> getPricingPhaseList() {
            return this.a;
        }
    }

    /* JADX INFO: compiled from: com.android.billingclient:billing@@8.1.0 */
    @Retention(RetentionPolicy.SOURCE)
    public @interface RecurrenceMode {
        public static final int FINITE_RECURRING = 2;
        public static final int INFINITE_RECURRING = 1;
        public static final int NON_RECURRING = 3;
    }

    /* JADX INFO: compiled from: com.android.billingclient:billing@@8.1.0 */
    public static final class SubscriptionOfferDetails {
        public final String a;

        @Nullable
        public final String b;
        public final String c;
        public final PricingPhases d;
        public final List e;

        @Nullable
        public final InstallmentPlanDetails f;

        public SubscriptionOfferDetails(JSONObject jSONObject) throws JSONException {
            this.a = jSONObject.optString("basePlanId");
            String strOptString = jSONObject.optString("offerId");
            this.b = true == strOptString.isEmpty() ? null : strOptString;
            this.c = jSONObject.getString("offerIdToken");
            this.d = new PricingPhases(jSONObject.getJSONArray("pricingPhases"));
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("installmentPlanDetails");
            this.f = jSONObjectOptJSONObject != null ? new InstallmentPlanDetails(jSONObjectOptJSONObject) : null;
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("transitionPlanDetails");
            if (jSONObjectOptJSONObject2 != null) {
                jSONObjectOptJSONObject2.getString("productId");
                jSONObjectOptJSONObject2.optString("title");
                jSONObjectOptJSONObject2.optString("name");
                jSONObjectOptJSONObject2.optString("description");
                jSONObjectOptJSONObject2.optString("basePlanId");
                JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("pricingPhase");
                if (jSONObjectOptJSONObject3 != null) {
                    new PricingPhase(jSONObjectOptJSONObject3);
                }
            }
            ArrayList arrayList = new ArrayList();
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("offerTags");
            if (jSONArrayOptJSONArray != null) {
                for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                    arrayList.add(jSONArrayOptJSONArray.getString(i2));
                }
            }
            this.e = arrayList;
        }

        @NonNull
        public String getBasePlanId() {
            return this.a;
        }

        @Nullable
        @zzj
        public InstallmentPlanDetails getInstallmentPlanDetails() {
            return this.f;
        }

        @Nullable
        public String getOfferId() {
            return this.b;
        }

        @NonNull
        public List<String> getOfferTags() {
            return this.e;
        }

        @NonNull
        public String getOfferToken() {
            return this.c;
        }

        @NonNull
        public PricingPhases getPricingPhases() {
            return this.d;
        }
    }

    public ProductDetails(String str) throws JSONException {
        this.a = str;
        JSONObject jSONObject = new JSONObject(str);
        this.b = jSONObject;
        String strOptString = jSONObject.optString("productId");
        this.c = strOptString;
        String strOptString2 = jSONObject.optString("type");
        this.d = strOptString2;
        if (TextUtils.isEmpty(strOptString)) {
            throw new IllegalArgumentException("Product id cannot be empty.");
        }
        if (TextUtils.isEmpty(strOptString2)) {
            throw new IllegalArgumentException("Product type cannot be empty.");
        }
        this.e = jSONObject.optString("title");
        this.f = jSONObject.optString("name");
        this.f639g = jSONObject.optString("description");
        jSONObject.optString("packageDisplayName");
        jSONObject.optString("iconUrl");
        this.f640h = jSONObject.optString("skuDetailsToken");
        this.f641i = jSONObject.optString("serializedDocid");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("subscriptionOfferDetails");
        if (jSONArrayOptJSONArray != null) {
            ArrayList arrayList = new ArrayList();
            for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                arrayList.add(new SubscriptionOfferDetails(jSONArrayOptJSONArray.getJSONObject(i2)));
            }
            this.f642j = arrayList;
        } else {
            this.f642j = (strOptString2.equals("subs") || strOptString2.equals("play_pass_subs")) ? new ArrayList() : null;
        }
        JSONObject jSONObjectOptJSONObject = this.b.optJSONObject("oneTimePurchaseOfferDetails");
        JSONArray jSONArrayOptJSONArray2 = this.b.optJSONArray("oneTimePurchaseOfferDetailsList");
        ArrayList arrayList2 = new ArrayList();
        if (jSONArrayOptJSONArray2 != null) {
            for (int i3 = 0; i3 < jSONArrayOptJSONArray2.length(); i3++) {
                arrayList2.add(new OneTimePurchaseOfferDetails(jSONArrayOptJSONArray2.getJSONObject(i3)));
            }
            this.f643k = arrayList2;
            return;
        }
        if (jSONObjectOptJSONObject == null) {
            this.f643k = null;
        } else {
            arrayList2.add(new OneTimePurchaseOfferDetails(jSONObjectOptJSONObject));
            this.f643k = arrayList2;
        }
    }

    public final String a() {
        return this.f640h;
    }

    @Nullable
    public final String b(@Nullable String str) {
        List<OneTimePurchaseOfferDetails> list;
        if (!TextUtils.isEmpty(str) && (list = this.f643k) != null && !list.isEmpty()) {
            for (OneTimePurchaseOfferDetails oneTimePurchaseOfferDetails : list) {
                if (!TextUtils.isEmpty(oneTimePurchaseOfferDetails.a()) && Objects.equals(oneTimePurchaseOfferDetails.getOfferToken(), str)) {
                    return oneTimePurchaseOfferDetails.a();
                }
            }
        }
        return this.f641i;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ProductDetails) {
            return TextUtils.equals(this.a, ((ProductDetails) obj).a);
        }
        return false;
    }

    @NonNull
    public String getDescription() {
        return this.f639g;
    }

    @NonNull
    public String getName() {
        return this.f;
    }

    @Nullable
    public OneTimePurchaseOfferDetails getOneTimePurchaseOfferDetails() {
        List list = this.f643k;
        if (list == null || list.isEmpty()) {
            return null;
        }
        return (OneTimePurchaseOfferDetails) list.get(0);
    }

    @Nullable
    @zzn
    @zzl
    public List<OneTimePurchaseOfferDetails> getOneTimePurchaseOfferDetailsList() {
        return this.f643k;
    }

    @NonNull
    public String getProductId() {
        return this.c;
    }

    @NonNull
    public String getProductType() {
        return this.d;
    }

    @Nullable
    public List<SubscriptionOfferDetails> getSubscriptionOfferDetails() {
        return this.f642j;
    }

    @NonNull
    public String getTitle() {
        return this.e;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @NonNull
    public String toString() {
        List list = this.f642j;
        return "ProductDetails{jsonString='" + this.a + "', parsedJson=" + this.b.toString() + ", productId='" + this.c + "', productType='" + this.d + "', title='" + this.e + "', productDetailsToken='" + this.f640h + "', subscriptionOfferDetails=" + String.valueOf(list) + "}";
    }

    @NonNull
    public final String zza() {
        return this.b.optString("packageName");
    }
}
