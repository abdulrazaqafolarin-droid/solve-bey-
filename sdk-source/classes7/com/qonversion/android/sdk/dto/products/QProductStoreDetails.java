package com.qonversion.android.sdk.dto.products;

import com.android.billingclient.api.ProductDetails;
import com.qonversion.android.sdk.internal.billing.UtilsKt;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import com.unity3d.ads.metadata.MediationMetaData;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: QProductStoreDetails.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\t\u00106\u001a\u00020\u0003HÆ\u0003J\u0010\u00107\u001a\u0004\u0018\u00010\u0005HÀ\u0003¢\u0006\u0002\b8J\u001f\u00109\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010:\u001a\u00020\u00132\b\u0010;\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\u0010\u0010<\u001a\u0004\u0018\u00010\u000b2\u0006\u0010=\u001a\u00020\u0005J\t\u0010>\u001a\u00020?HÖ\u0001J\t\u0010@\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0010\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\tR\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0016\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0011\u0010\u0018\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u001b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u001e\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0015R\u0011\u0010\u001f\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0015R\u0011\u0010 \u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0015R\u0011\u0010!\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0015R\u0011\u0010\"\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0015R\u0011\u0010#\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010'\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\tR\u0011\u0010)\u001a\u00020*¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0013\u0010-\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\b.\u0010\tR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\tR\u0019\u00100\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u000101¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0011\u00104\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b5\u0010\t¨\u0006A"}, d2 = {"Lcom/qonversion/android/sdk/dto/products/QProductStoreDetails;", "", "originalProductDetails", "Lcom/android/billingclient/api/ProductDetails;", "storeBasePlanId", "", "(Lcom/android/billingclient/api/ProductDetails;Ljava/lang/String;)V", "basePlanId", "getBasePlanId", "()Ljava/lang/String;", "basePlanSubscriptionOfferDetails", "Lcom/qonversion/android/sdk/dto/products/QProductOfferDetails;", "getBasePlanSubscriptionOfferDetails", "()Lcom/qonversion/android/sdk/dto/products/QProductOfferDetails;", "defaultSubscriptionOfferDetails", "getDefaultSubscriptionOfferDetails", "description", "getDescription", "hasIntroOffer", "", "getHasIntroOffer", "()Z", "hasTrialOffer", "getHasTrialOffer", "hasTrialOrIntroOffer", "getHasTrialOrIntroOffer", "inAppOfferDetails", "Lcom/qonversion/android/sdk/dto/products/QProductInAppDetails;", "getInAppOfferDetails", "()Lcom/qonversion/android/sdk/dto/products/QProductInAppDetails;", "isInApp", "isInAppPurchaseOptionResolved", "isInstallment", "isPrepaid", "isSubscription", MediationMetaData.KEY_NAME, "getName", "getOriginalProductDetails", "()Lcom/android/billingclient/api/ProductDetails;", InAppPurchaseMetaData.KEY_PRODUCT_ID, "getProductId", "productType", "Lcom/qonversion/android/sdk/dto/products/QProductType;", "getProductType", "()Lcom/qonversion/android/sdk/dto/products/QProductType;", "purchaseOptionId", "getPurchaseOptionId", "getStoreBasePlanId$sdk_release", "subscriptionOfferDetails", "", "getSubscriptionOfferDetails", "()Ljava/util/List;", "title", "getTitle", "component1", "component2", "component2$sdk_release", "copy", "equals", "other", "findOffer", "offerId", "hashCode", "", "toString", "sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nQProductStoreDetails.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QProductStoreDetails.kt\ncom/qonversion/android/sdk/dto/products/QProductStoreDetails\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,181:1\n766#2:182\n857#2,2:183\n1549#2:185\n1620#2,3:186\n2333#2,14:189\n288#2,2:203\n288#2,2:205\n1747#2,3:208\n1747#2,3:211\n1747#2,3:214\n1747#2,3:217\n1#3:207\n*S KotlinDebug\n*F\n+ 1 QProductStoreDetails.kt\ncom/qonversion/android/sdk/dto/products/QProductStoreDetails\n*L\n66#1:182\n66#1:183,2\n67#1:185\n67#1:186,3\n75#1:189,14\n81#1:203,2\n96#1:205,2\n110#1:208,3\n117#1:211,3\n124#1:214,3\n131#1:217,3\n*E\n"})
public final /* data */ class QProductStoreDetails {

    @Nullable
    private final QProductOfferDetails basePlanSubscriptionOfferDetails;

    @Nullable
    private final QProductOfferDetails defaultSubscriptionOfferDetails;

    @NotNull
    private final String description;
    private final boolean hasIntroOffer;
    private final boolean hasTrialOffer;
    private final boolean hasTrialOrIntroOffer;

    @Nullable
    private final QProductInAppDetails inAppOfferDetails;
    private final boolean isInApp;
    private final boolean isInAppPurchaseOptionResolved;
    private final boolean isInstallment;
    private final boolean isPrepaid;
    private final boolean isSubscription;

    @NotNull
    private final String name;

    @NotNull
    private final ProductDetails originalProductDetails;

    @NotNull
    private final String productId;

    @NotNull
    private final QProductType productType;

    @Nullable
    private final String storeBasePlanId;

    @Nullable
    private final List<QProductOfferDetails> subscriptionOfferDetails;

    @NotNull
    private final String title;

    /* JADX WARN: Code duplicated, block: B:103:0x01d7 A[EDGE_INSN: B:103:0x01d7->B:104:0x01d8 BREAK  A[LOOP:6: B:98:0x01c3->B:194:?]] */
    /* JADX WARN: Code duplicated, block: B:117:0x0206 A[EDGE_INSN: B:117:0x0206->B:118:0x0207 BREAK  A[LOOP:7: B:112:0x01f2->B:197:?]] */
    /* JADX WARN: Code duplicated, block: B:140:0x024f  */
    /* JADX WARN: Code duplicated, block: B:163:0x0282  */
    /* JADX WARN: Code duplicated, block: B:171:0x0292  */
    /* JADX WARN: Code duplicated, block: B:75:0x0179 A[EDGE_INSN: B:75:0x0179->B:76:0x017a BREAK  A[LOOP:4: B:70:0x015f->B:188:?]] */
    /* JADX WARN: Code duplicated, block: B:89:0x01a8 A[EDGE_INSN: B:89:0x01a8->B:90:0x01a9 BREAK  A[LOOP:5: B:84:0x0194->B:191:?]] */
    public QProductStoreDetails(@NotNull ProductDetails originalProductDetails, @Nullable String str) {
        ArrayList arrayList;
        QProductOfferDetails qProductOfferDetails;
        QProductOfferDetails qProductOfferDetails2;
        ProductDetails.OneTimePurchaseOfferDetails oneTimePurchaseOfferDetails;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        QProductOfferDetails qProductOfferDetails3;
        QProductType qProductType;
        boolean z5;
        boolean z6;
        QProductPricingPhase basePlan;
        List oneTimePurchaseOfferDetailsList;
        List oneTimePurchaseOfferDetailsList2;
        Object next;
        Object next2;
        Object next3;
        Intrinsics.checkNotNullParameter(originalProductDetails, "originalProductDetails");
        this.originalProductDetails = originalProductDetails;
        this.storeBasePlanId = str;
        String productId = originalProductDetails.getProductId();
        Intrinsics.checkNotNullExpressionValue(productId, "getProductId(...)");
        this.productId = productId;
        String name = originalProductDetails.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        this.name = name;
        String title = originalProductDetails.getTitle();
        Intrinsics.checkNotNullExpressionValue(title, "getTitle(...)");
        this.title = title;
        String description = originalProductDetails.getDescription();
        Intrinsics.checkNotNullExpressionValue(description, "getDescription(...)");
        this.description = description;
        List subscriptionOfferDetails = originalProductDetails.getSubscriptionOfferDetails();
        if (subscriptionOfferDetails != null) {
            ArrayList<ProductDetails.SubscriptionOfferDetails> arrayList2 = new ArrayList();
            for (Object obj : subscriptionOfferDetails) {
                if (Intrinsics.areEqual(((ProductDetails.SubscriptionOfferDetails) obj).getBasePlanId(), this.storeBasePlanId)) {
                    arrayList2.add(obj);
                }
            }
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
            for (ProductDetails.SubscriptionOfferDetails subscriptionOfferDetails2 : arrayList2) {
                Intrinsics.checkNotNull(subscriptionOfferDetails2);
                arrayList.add(new QProductOfferDetails(subscriptionOfferDetails2));
            }
        } else {
            arrayList = null;
        }
        this.subscriptionOfferDetails = arrayList;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            if (it.hasNext()) {
                next3 = it.next();
                if (it.hasNext()) {
                    double pricePerMaxDuration = UtilsKt.getPricePerMaxDuration((QProductOfferDetails) next3);
                    do {
                        Object next4 = it.next();
                        double pricePerMaxDuration2 = UtilsKt.getPricePerMaxDuration((QProductOfferDetails) next4);
                        if (Double.compare(pricePerMaxDuration, pricePerMaxDuration2) > 0) {
                            next3 = next4;
                            pricePerMaxDuration = pricePerMaxDuration2;
                        }
                    } while (it.hasNext());
                }
            } else {
                next3 = null;
            }
            qProductOfferDetails = (QProductOfferDetails) next3;
        } else {
            qProductOfferDetails = null;
        }
        this.defaultSubscriptionOfferDetails = qProductOfferDetails;
        List<QProductOfferDetails> list = this.subscriptionOfferDetails;
        if (list != null) {
            Iterator<T> it2 = list.iterator();
            do {
                if (!it2.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it2.next();
            } while (((QProductOfferDetails) next2).getPricingPhases().size() != 1);
            qProductOfferDetails2 = (QProductOfferDetails) next2;
        } else {
            qProductOfferDetails2 = null;
        }
        this.basePlanSubscriptionOfferDetails = qProductOfferDetails2;
        String str2 = this.storeBasePlanId;
        if (str2 == null || (oneTimePurchaseOfferDetailsList2 = this.originalProductDetails.getOneTimePurchaseOfferDetailsList()) == null) {
            oneTimePurchaseOfferDetails = null;
        } else {
            Iterator it3 = oneTimePurchaseOfferDetailsList2.iterator();
            do {
                if (!it3.hasNext()) {
                    next = null;
                    break;
                }
                next = it3.next();
            } while (!Intrinsics.areEqual(((ProductDetails.OneTimePurchaseOfferDetails) next).getPurchaseOptionId(), str2));
            oneTimePurchaseOfferDetails = (ProductDetails.OneTimePurchaseOfferDetails) next;
        }
        oneTimePurchaseOfferDetails = oneTimePurchaseOfferDetails == null ? this.originalProductDetails.getOneTimePurchaseOfferDetails() : oneTimePurchaseOfferDetails;
        this.inAppOfferDetails = oneTimePurchaseOfferDetails != null ? new QProductInAppDetails(oneTimePurchaseOfferDetails) : null;
        if (this.storeBasePlanId != null && (oneTimePurchaseOfferDetailsList = this.originalProductDetails.getOneTimePurchaseOfferDetailsList()) != null) {
            List list2 = oneTimePurchaseOfferDetailsList;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator it4 = list2.iterator();
                while (true) {
                    if (it4.hasNext()) {
                        if (Intrinsics.areEqual(((ProductDetails.OneTimePurchaseOfferDetails) it4.next()).getPurchaseOptionId(), this.storeBasePlanId)) {
                            z = true;
                            break;
                        }
                    } else {
                        z = false;
                        break;
                    }
                }
            } else {
                z = false;
                break;
            }
        } else {
            z = false;
            break;
        }
        this.isInAppPurchaseOptionResolved = z;
        List<QProductOfferDetails> list3 = this.subscriptionOfferDetails;
        if (list3 == null) {
            z2 = false;
            break;
        }
        List<QProductOfferDetails> list4 = list3;
        if (!(list4 instanceof Collection) || !list4.isEmpty()) {
            Iterator<T> it5 = list4.iterator();
            while (true) {
                if (it5.hasNext()) {
                    if (((QProductOfferDetails) it5.next()).getHasTrial()) {
                        z2 = true;
                        break;
                    }
                } else {
                    z2 = false;
                    break;
                }
            }
        } else {
            z2 = false;
            break;
        }
        this.hasTrialOffer = z2;
        List<QProductOfferDetails> list5 = this.subscriptionOfferDetails;
        if (list5 == null) {
            z3 = false;
            break;
        }
        List<QProductOfferDetails> list6 = list5;
        if (!(list6 instanceof Collection) || !list6.isEmpty()) {
            Iterator<T> it6 = list6.iterator();
            while (true) {
                if (it6.hasNext()) {
                    if (((QProductOfferDetails) it6.next()).getHasIntro()) {
                        z3 = true;
                        break;
                    }
                } else {
                    z3 = false;
                    break;
                }
            }
        } else {
            z3 = false;
            break;
        }
        this.hasIntroOffer = z3;
        List<QProductOfferDetails> list7 = this.subscriptionOfferDetails;
        if (list7 == null) {
            z4 = false;
            break;
        }
        List<QProductOfferDetails> list8 = list7;
        if (!(list8 instanceof Collection) || !list8.isEmpty()) {
            Iterator<T> it7 = list8.iterator();
            while (true) {
                if (it7.hasNext()) {
                    if (((QProductOfferDetails) it7.next()).getHasTrialOrIntro()) {
                        z4 = true;
                        break;
                    }
                } else {
                    z4 = false;
                    break;
                }
            }
        } else {
            z4 = false;
            break;
        }
        this.hasTrialOrIntroOffer = z4;
        String productType = this.originalProductDetails.getProductType();
        int iHashCode = productType.hashCode();
        if (iHashCode != 3541555) {
            qProductType = (iHashCode == 100343516 && productType.equals("inapp")) ? QProductType.InApp : QProductType.Unknown;
        } else if (productType.equals("subs") && (qProductOfferDetails3 = this.defaultSubscriptionOfferDetails) != null) {
            qProductType = qProductOfferDetails3.getHasTrial() ? QProductType.Trial : qProductOfferDetails3.getHasIntro() ? QProductType.Intro : QProductType.Subscription;
            if (qProductType == null) {
                qProductType = QProductType.Unknown;
            }
        } else {
            qProductType = QProductType.Unknown;
        }
        this.productType = qProductType;
        this.isInApp = qProductType == QProductType.InApp;
        boolean z7 = qProductType == QProductType.Trial || qProductType == QProductType.Subscription;
        this.isSubscription = z7;
        if (z7) {
            QProductOfferDetails qProductOfferDetails4 = this.basePlanSubscriptionOfferDetails;
            if (((qProductOfferDetails4 == null || (basePlan = qProductOfferDetails4.getBasePlan()) == null) ? null : basePlan.getRecurrenceMode()) == QProductPricingPhase.RecurrenceMode.NonRecurring) {
                z5 = true;
            } else {
                z5 = false;
            }
        } else {
            z5 = false;
        }
        this.isPrepaid = z5;
        if (z7) {
            QProductOfferDetails qProductOfferDetails5 = this.basePlanSubscriptionOfferDetails;
            z6 = (qProductOfferDetails5 != null ? qProductOfferDetails5.getInstallmentPlanDetails() : null) != null;
        }
        this.isInstallment = z6;
    }

    public static /* synthetic */ QProductStoreDetails copy$default(QProductStoreDetails qProductStoreDetails, ProductDetails productDetails, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            productDetails = qProductStoreDetails.originalProductDetails;
        }
        if ((i & 2) != 0) {
            str = qProductStoreDetails.storeBasePlanId;
        }
        return qProductStoreDetails.copy(productDetails, str);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ProductDetails getOriginalProductDetails() {
        return this.originalProductDetails;
    }

    @Nullable
    /* JADX INFO: renamed from: component2$sdk_release, reason: from getter */
    public final String getStoreBasePlanId() {
        return this.storeBasePlanId;
    }

    @NotNull
    public final QProductStoreDetails copy(@NotNull ProductDetails originalProductDetails, @Nullable String storeBasePlanId) {
        Intrinsics.checkNotNullParameter(originalProductDetails, "originalProductDetails");
        return new QProductStoreDetails(originalProductDetails, storeBasePlanId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QProductStoreDetails)) {
            return false;
        }
        QProductStoreDetails qProductStoreDetails = (QProductStoreDetails) other;
        return Intrinsics.areEqual(this.originalProductDetails, qProductStoreDetails.originalProductDetails) && Intrinsics.areEqual(this.storeBasePlanId, qProductStoreDetails.storeBasePlanId);
    }

    @Nullable
    public final QProductOfferDetails findOffer(@NotNull String offerId) {
        Intrinsics.checkNotNullParameter(offerId, "offerId");
        List<QProductOfferDetails> list = this.subscriptionOfferDetails;
        Object obj = null;
        if (list == null) {
            return null;
        }
        for (Object obj2 : list) {
            if (Intrinsics.areEqual(((QProductOfferDetails) obj2).getOfferId(), offerId)) {
                obj = obj2;
                break;
            }
        }
        return (QProductOfferDetails) obj;
    }

    @Nullable
    public final String getBasePlanId() {
        if (this.isInApp) {
            return null;
        }
        return this.storeBasePlanId;
    }

    @Nullable
    public final QProductOfferDetails getBasePlanSubscriptionOfferDetails() {
        return this.basePlanSubscriptionOfferDetails;
    }

    @Nullable
    public final QProductOfferDetails getDefaultSubscriptionOfferDetails() {
        return this.defaultSubscriptionOfferDetails;
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    public final boolean getHasIntroOffer() {
        return this.hasIntroOffer;
    }

    public final boolean getHasTrialOffer() {
        return this.hasTrialOffer;
    }

    public final boolean getHasTrialOrIntroOffer() {
        return this.hasTrialOrIntroOffer;
    }

    @Nullable
    public final QProductInAppDetails getInAppOfferDetails() {
        return this.inAppOfferDetails;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final ProductDetails getOriginalProductDetails() {
        return this.originalProductDetails;
    }

    @NotNull
    public final String getProductId() {
        return this.productId;
    }

    @NotNull
    public final QProductType getProductType() {
        return this.productType;
    }

    @Nullable
    public final String getPurchaseOptionId() {
        if (this.isInApp) {
            return this.storeBasePlanId;
        }
        return null;
    }

    @Nullable
    public final String getStoreBasePlanId$sdk_release() {
        return this.storeBasePlanId;
    }

    @Nullable
    public final List<QProductOfferDetails> getSubscriptionOfferDetails() {
        return this.subscriptionOfferDetails;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = this.originalProductDetails.hashCode() * 31;
        String str = this.storeBasePlanId;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    /* JADX INFO: renamed from: isInApp, reason: from getter */
    public final boolean getIsInApp() {
        return this.isInApp;
    }

    /* JADX INFO: renamed from: isInAppPurchaseOptionResolved, reason: from getter */
    public final boolean getIsInAppPurchaseOptionResolved() {
        return this.isInAppPurchaseOptionResolved;
    }

    /* JADX INFO: renamed from: isInstallment, reason: from getter */
    public final boolean getIsInstallment() {
        return this.isInstallment;
    }

    /* JADX INFO: renamed from: isPrepaid, reason: from getter */
    public final boolean getIsPrepaid() {
        return this.isPrepaid;
    }

    /* JADX INFO: renamed from: isSubscription, reason: from getter */
    public final boolean getIsSubscription() {
        return this.isSubscription;
    }

    @NotNull
    public String toString() {
        return "QProductStoreDetails(originalProductDetails=" + this.originalProductDetails + ", storeBasePlanId=" + this.storeBasePlanId + ")";
    }
}
