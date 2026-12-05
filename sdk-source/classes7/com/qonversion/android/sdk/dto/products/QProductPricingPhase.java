package com.qonversion.android.sdk.dto.products;

import com.android.billingclient.api.ProductDetails;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: QProductPricingPhase.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0002'(B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\u0013\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\"\u001a\u00020\u000e2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020\u0006HÖ\u0001J\t\u0010%\u001a\u00020&HÖ\u0001R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0011\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0018\u001a\u00020\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u001c\u001a\u00020\u001d¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f¨\u0006)"}, d2 = {"Lcom/qonversion/android/sdk/dto/products/QProductPricingPhase;", "", "originalPricingPhase", "Lcom/android/billingclient/api/ProductDetails$PricingPhase;", "(Lcom/android/billingclient/api/ProductDetails$PricingPhase;)V", "billingCycleCount", "", "getBillingCycleCount", "()I", "billingPeriod", "Lcom/qonversion/android/sdk/dto/products/QSubscriptionPeriod;", "getBillingPeriod", "()Lcom/qonversion/android/sdk/dto/products/QSubscriptionPeriod;", "isBasePlan", "", "()Z", "isIntro", "isTrial", "getOriginalPricingPhase", "()Lcom/android/billingclient/api/ProductDetails$PricingPhase;", InAppPurchaseMetaData.KEY_PRICE, "Lcom/qonversion/android/sdk/dto/products/QProductPrice;", "getPrice", "()Lcom/qonversion/android/sdk/dto/products/QProductPrice;", "recurrenceMode", "Lcom/qonversion/android/sdk/dto/products/QProductPricingPhase$RecurrenceMode;", "getRecurrenceMode", "()Lcom/qonversion/android/sdk/dto/products/QProductPricingPhase$RecurrenceMode;", "type", "Lcom/qonversion/android/sdk/dto/products/QProductPricingPhase$Type;", "getType", "()Lcom/qonversion/android/sdk/dto/products/QProductPricingPhase$Type;", "component1", "copy", "equals", "other", "hashCode", "toString", "", "RecurrenceMode", "Type", "sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class QProductPricingPhase {
    private final int billingCycleCount;

    @NotNull
    private final QSubscriptionPeriod billingPeriod;
    private final boolean isBasePlan;
    private final boolean isIntro;
    private final boolean isTrial;

    @NotNull
    private final ProductDetails.PricingPhase originalPricingPhase;

    @NotNull
    private final QProductPrice price;

    @NotNull
    private final RecurrenceMode recurrenceMode;

    @NotNull
    private final Type type;

    /* JADX INFO: compiled from: QProductPricingPhase.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\n"}, d2 = {"Lcom/qonversion/android/sdk/dto/products/QProductPricingPhase$RecurrenceMode;", "", TTEDPEventConstants.EDP_EVENT_PROPERTY_PAY_CODE, "", "(Ljava/lang/String;II)V", "InfiniteRecurring", "FiniteRecurring", "NonRecurring", "Unknown", "Companion", "sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public enum RecurrenceMode {
        InfiniteRecurring(1),
        FiniteRecurring(2),
        NonRecurring(3),
        Unknown(-1);

        private final int code;
        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: compiled from: QProductPricingPhase.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/qonversion/android/sdk/dto/products/QProductPricingPhase$RecurrenceMode$Companion;", "", "()V", "from", "Lcom/qonversion/android/sdk/dto/products/QProductPricingPhase$RecurrenceMode;", TTEDPEventConstants.EDP_EVENT_PROPERTY_PAY_CODE, "", "sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nQProductPricingPhase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QProductPricingPhase.kt\ncom/qonversion/android/sdk/dto/products/QProductPricingPhase$RecurrenceMode$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,125:1\n1#2:126\n*E\n"})
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX WARN: Code duplicated, block: B:10:0x0017  */
            /* JADX WARN: Code duplicated, block: B:14:? A[RETURN, SYNTHETIC] */
            @NotNull
            public final RecurrenceMode from(int code) {
                for (RecurrenceMode recurrenceMode : RecurrenceMode.values()) {
                    if (recurrenceMode.code == code) {
                        if (recurrenceMode == null) {
                            return RecurrenceMode.Unknown;
                        }
                        return recurrenceMode;
                    }
                }
                recurrenceMode = null;
                if (recurrenceMode == null) {
                    return RecurrenceMode.Unknown;
                }
                return recurrenceMode;
            }

            private Companion() {
            }
        }

        RecurrenceMode(int i) {
            this.code = i;
        }

        @NotNull
        public static EnumEntries<RecurrenceMode> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: QProductPricingPhase.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/qonversion/android/sdk/dto/products/QProductPricingPhase$Type;", "", "(Ljava/lang/String;I)V", "Regular", "FreeTrial", "DiscountedSinglePayment", "DiscountedRecurringPayment", "Unknown", "sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public enum Type {
        Regular,
        FreeTrial,
        DiscountedSinglePayment,
        DiscountedRecurringPayment,
        Unknown;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }
    }

    public QProductPricingPhase(@NotNull ProductDetails.PricingPhase originalPricingPhase) {
        Type type;
        Intrinsics.checkNotNullParameter(originalPricingPhase, "originalPricingPhase");
        this.originalPricingPhase = originalPricingPhase;
        long priceAmountMicros = originalPricingPhase.getPriceAmountMicros();
        String priceCurrencyCode = originalPricingPhase.getPriceCurrencyCode();
        Intrinsics.checkNotNullExpressionValue(priceCurrencyCode, "getPriceCurrencyCode(...)");
        String formattedPrice = originalPricingPhase.getFormattedPrice();
        Intrinsics.checkNotNullExpressionValue(formattedPrice, "getFormattedPrice(...)");
        QProductPrice qProductPrice = new QProductPrice(priceAmountMicros, priceCurrencyCode, formattedPrice);
        this.price = qProductPrice;
        QSubscriptionPeriod.Companion companion = QSubscriptionPeriod.INSTANCE;
        String billingPeriod = originalPricingPhase.getBillingPeriod();
        Intrinsics.checkNotNullExpressionValue(billingPeriod, "getBillingPeriod(...)");
        this.billingPeriod = companion.from(billingPeriod);
        int billingCycleCount = originalPricingPhase.getBillingCycleCount();
        this.billingCycleCount = billingCycleCount;
        RecurrenceMode recurrenceModeFrom = RecurrenceMode.INSTANCE.from(originalPricingPhase.getRecurrenceMode());
        this.recurrenceMode = recurrenceModeFrom;
        if (recurrenceModeFrom != RecurrenceMode.FiniteRecurring) {
            type = Type.Regular;
        } else if (qProductPrice.getIsFree()) {
            type = Type.FreeTrial;
        } else if (billingCycleCount == 1) {
            type = Type.DiscountedSinglePayment;
        } else {
            type = billingCycleCount > 1 ? Type.DiscountedRecurringPayment : Type.Unknown;
        }
        this.type = type;
        this.isTrial = type == Type.FreeTrial;
        this.isIntro = type == Type.DiscountedSinglePayment || type == Type.DiscountedRecurringPayment;
        this.isBasePlan = type == Type.Regular;
    }

    public static /* synthetic */ QProductPricingPhase copy$default(QProductPricingPhase qProductPricingPhase, ProductDetails.PricingPhase pricingPhase, int i, Object obj) {
        if ((i & 1) != 0) {
            pricingPhase = qProductPricingPhase.originalPricingPhase;
        }
        return qProductPricingPhase.copy(pricingPhase);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ProductDetails.PricingPhase getOriginalPricingPhase() {
        return this.originalPricingPhase;
    }

    @NotNull
    public final QProductPricingPhase copy(@NotNull ProductDetails.PricingPhase originalPricingPhase) {
        Intrinsics.checkNotNullParameter(originalPricingPhase, "originalPricingPhase");
        return new QProductPricingPhase(originalPricingPhase);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof QProductPricingPhase) && Intrinsics.areEqual(this.originalPricingPhase, ((QProductPricingPhase) other).originalPricingPhase);
    }

    public final int getBillingCycleCount() {
        return this.billingCycleCount;
    }

    @NotNull
    public final QSubscriptionPeriod getBillingPeriod() {
        return this.billingPeriod;
    }

    @NotNull
    public final ProductDetails.PricingPhase getOriginalPricingPhase() {
        return this.originalPricingPhase;
    }

    @NotNull
    public final QProductPrice getPrice() {
        return this.price;
    }

    @NotNull
    public final RecurrenceMode getRecurrenceMode() {
        return this.recurrenceMode;
    }

    @NotNull
    public final Type getType() {
        return this.type;
    }

    public int hashCode() {
        return this.originalPricingPhase.hashCode();
    }

    /* JADX INFO: renamed from: isBasePlan, reason: from getter */
    public final boolean getIsBasePlan() {
        return this.isBasePlan;
    }

    /* JADX INFO: renamed from: isIntro, reason: from getter */
    public final boolean getIsIntro() {
        return this.isIntro;
    }

    /* JADX INFO: renamed from: isTrial, reason: from getter */
    public final boolean getIsTrial() {
        return this.isTrial;
    }

    @NotNull
    public String toString() {
        return "QProductPricingPhase(originalPricingPhase=" + this.originalPricingPhase + ")";
    }
}
