package com.mathsolvenow.panda.data.model.bean;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PurchaseInfoV2.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 $2\u00020\u0001:\u0001$B?\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fJ\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003JA\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\u0003HÖ\u0001J\t\u0010\"\u001a\u00020#HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e¨\u0006%"}, d2 = {"Lcom/mathsolvenow/panda/data/model/bean/PurchaseInfoV2;", "", "subscribePlan", "", "subscriptionInfo", "Lcom/mathsolvenow/panda/data/model/bean/PurchaseSubscriptionInfo;", "blackFridayInfo", "Lcom/mathsolvenow/panda/data/model/bean/PurchaseBlackFridayInfo;", "unlimitedInfo", "Lcom/mathsolvenow/panda/data/model/bean/PurchaseUnlimitedInfo;", "examSubscribePlan", "<init>", "(ILcom/mathsolvenow/panda/data/model/bean/PurchaseSubscriptionInfo;Lcom/mathsolvenow/panda/data/model/bean/PurchaseBlackFridayInfo;Lcom/mathsolvenow/panda/data/model/bean/PurchaseUnlimitedInfo;I)V", "getSubscribePlan", "()I", "getSubscriptionInfo", "()Lcom/mathsolvenow/panda/data/model/bean/PurchaseSubscriptionInfo;", "getBlackFridayInfo", "()Lcom/mathsolvenow/panda/data/model/bean/PurchaseBlackFridayInfo;", "getUnlimitedInfo", "()Lcom/mathsolvenow/panda/data/model/bean/PurchaseUnlimitedInfo;", "getExamSubscribePlan", "toBackendSubscriptionInfo", "Lcom/mathsolvenow/panda/data/model/bean/SubscriptionInfo;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "", "Companion", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPurchaseInfoV2.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PurchaseInfoV2.kt\ncom/mathsolvenow/panda/data/model/bean/PurchaseInfoV2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,209:1\n1999#2,14:210\n1#3:224\n*S KotlinDebug\n*F\n+ 1 PurchaseInfoV2.kt\ncom/mathsolvenow/panda/data/model/bean/PurchaseInfoV2\n*L\n48#1:210,14\n*E\n"})
public final /* data */ class PurchaseInfoV2 {
    public static final int SUBSCRIBE_PLAN_BLACK_FRIDAY = 2;
    public static final int SUBSCRIBE_PLAN_NONE = 0;
    public static final int SUBSCRIBE_PLAN_PLUS = 1;
    public static final int SUBSCRIBE_PLAN_PLUS_AND_BLACK_FRIDAY = 3;
    public static final int SUBSCRIBE_PLAN_UNLIMITED = 4;

    @Nullable
    private final PurchaseBlackFridayInfo blackFridayInfo;
    private final int examSubscribePlan;
    private final int subscribePlan;

    @Nullable
    private final PurchaseSubscriptionInfo subscriptionInfo;

    @Nullable
    private final PurchaseUnlimitedInfo unlimitedInfo;

    public PurchaseInfoV2() {
        this(0, null, null, null, 0, 31, null);
    }

    public static /* synthetic */ PurchaseInfoV2 copy$default(PurchaseInfoV2 purchaseInfoV2, int i, PurchaseSubscriptionInfo purchaseSubscriptionInfo, PurchaseBlackFridayInfo purchaseBlackFridayInfo, PurchaseUnlimitedInfo purchaseUnlimitedInfo, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = purchaseInfoV2.subscribePlan;
        }
        if ((i3 & 2) != 0) {
            purchaseSubscriptionInfo = purchaseInfoV2.subscriptionInfo;
        }
        PurchaseSubscriptionInfo purchaseSubscriptionInfo2 = purchaseSubscriptionInfo;
        if ((i3 & 4) != 0) {
            purchaseBlackFridayInfo = purchaseInfoV2.blackFridayInfo;
        }
        PurchaseBlackFridayInfo purchaseBlackFridayInfo2 = purchaseBlackFridayInfo;
        if ((i3 & 8) != 0) {
            purchaseUnlimitedInfo = purchaseInfoV2.unlimitedInfo;
        }
        PurchaseUnlimitedInfo purchaseUnlimitedInfo2 = purchaseUnlimitedInfo;
        if ((i3 & 16) != 0) {
            i2 = purchaseInfoV2.examSubscribePlan;
        }
        return purchaseInfoV2.copy(i, purchaseSubscriptionInfo2, purchaseBlackFridayInfo2, purchaseUnlimitedInfo2, i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getSubscribePlan() {
        return this.subscribePlan;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PurchaseSubscriptionInfo getSubscriptionInfo() {
        return this.subscriptionInfo;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final PurchaseBlackFridayInfo getBlackFridayInfo() {
        return this.blackFridayInfo;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final PurchaseUnlimitedInfo getUnlimitedInfo() {
        return this.unlimitedInfo;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getExamSubscribePlan() {
        return this.examSubscribePlan;
    }

    @NotNull
    public final PurchaseInfoV2 copy(int subscribePlan, @Nullable PurchaseSubscriptionInfo subscriptionInfo, @Nullable PurchaseBlackFridayInfo blackFridayInfo, @Nullable PurchaseUnlimitedInfo unlimitedInfo, int examSubscribePlan) {
        return new PurchaseInfoV2(subscribePlan, subscriptionInfo, blackFridayInfo, unlimitedInfo, examSubscribePlan);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PurchaseInfoV2)) {
            return false;
        }
        PurchaseInfoV2 purchaseInfoV2 = (PurchaseInfoV2) other;
        return this.subscribePlan == purchaseInfoV2.subscribePlan && Intrinsics.areEqual(this.subscriptionInfo, purchaseInfoV2.subscriptionInfo) && Intrinsics.areEqual(this.blackFridayInfo, purchaseInfoV2.blackFridayInfo) && Intrinsics.areEqual(this.unlimitedInfo, purchaseInfoV2.unlimitedInfo) && this.examSubscribePlan == purchaseInfoV2.examSubscribePlan;
    }

    @Nullable
    public final PurchaseBlackFridayInfo getBlackFridayInfo() {
        return this.blackFridayInfo;
    }

    public final int getExamSubscribePlan() {
        return this.examSubscribePlan;
    }

    public final int getSubscribePlan() {
        return this.subscribePlan;
    }

    @Nullable
    public final PurchaseSubscriptionInfo getSubscriptionInfo() {
        return this.subscriptionInfo;
    }

    @Nullable
    public final PurchaseUnlimitedInfo getUnlimitedInfo() {
        return this.unlimitedInfo;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.subscribePlan) * 31;
        PurchaseSubscriptionInfo purchaseSubscriptionInfo = this.subscriptionInfo;
        int iHashCode2 = (iHashCode + (purchaseSubscriptionInfo == null ? 0 : purchaseSubscriptionInfo.hashCode())) * 31;
        PurchaseBlackFridayInfo purchaseBlackFridayInfo = this.blackFridayInfo;
        int iHashCode3 = (iHashCode2 + (purchaseBlackFridayInfo == null ? 0 : purchaseBlackFridayInfo.hashCode())) * 31;
        PurchaseUnlimitedInfo purchaseUnlimitedInfo = this.unlimitedInfo;
        return ((iHashCode3 + (purchaseUnlimitedInfo != null ? purchaseUnlimitedInfo.hashCode() : 0)) * 31) + Integer.hashCode(this.examSubscribePlan);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0011  */
    @Nullable
    public final SubscriptionInfo toBackendSubscriptionInfo() {
        SubscriptionInfo expiredEligibilityInfo;
        Object next;
        PurchaseUnlimitedInfo purchaseUnlimitedInfo;
        int i = this.subscribePlan;
        if (i == 0) {
            PurchaseUnlimitedInfo purchaseUnlimitedInfo2 = this.unlimitedInfo;
            if (purchaseUnlimitedInfo2 != null) {
                expiredEligibilityInfo = purchaseUnlimitedInfo2.toExpiredEligibilityInfo();
            } else {
                expiredEligibilityInfo = null;
            }
        } else if (i == 1) {
            PurchaseSubscriptionInfo purchaseSubscriptionInfo = this.subscriptionInfo;
            if (purchaseSubscriptionInfo != null) {
                expiredEligibilityInfo = purchaseSubscriptionInfo.toSubscriptionInfo();
            } else {
                expiredEligibilityInfo = null;
            }
        } else if (i == 2) {
            PurchaseBlackFridayInfo purchaseBlackFridayInfo = this.blackFridayInfo;
            if (purchaseBlackFridayInfo != null) {
                expiredEligibilityInfo = purchaseBlackFridayInfo.toSubscriptionInfo();
            } else {
                expiredEligibilityInfo = null;
            }
        } else if (i == 3) {
            PurchaseSubscriptionInfo purchaseSubscriptionInfo2 = this.subscriptionInfo;
            SubscriptionInfo subscriptionInfo = purchaseSubscriptionInfo2 != null ? purchaseSubscriptionInfo2.toSubscriptionInfo() : null;
            PurchaseBlackFridayInfo purchaseBlackFridayInfo2 = this.blackFridayInfo;
            Iterator it = CollectionsKt.listOfNotNull(new SubscriptionInfo[]{subscriptionInfo, purchaseBlackFridayInfo2 != null ? purchaseBlackFridayInfo2.toSubscriptionInfo() : null}).iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    long expiredTimestamp = ((SubscriptionInfo) next).getExpiredTimestamp();
                    do {
                        Object next2 = it.next();
                        long expiredTimestamp2 = ((SubscriptionInfo) next2).getExpiredTimestamp();
                        if (expiredTimestamp < expiredTimestamp2) {
                            next = next2;
                            expiredTimestamp = expiredTimestamp2;
                        }
                    } while (it.hasNext());
                }
            } else {
                next = null;
            }
            expiredEligibilityInfo = (SubscriptionInfo) next;
        } else if (i == 4 && (purchaseUnlimitedInfo = this.unlimitedInfo) != null) {
            if (purchaseUnlimitedInfo.m19isPauseNoSub()) {
                purchaseUnlimitedInfo = null;
            }
            if (purchaseUnlimitedInfo != null) {
                expiredEligibilityInfo = purchaseUnlimitedInfo.toSubscriptionInfo();
            } else {
                expiredEligibilityInfo = null;
            }
        } else {
            expiredEligibilityInfo = null;
        }
        if (expiredEligibilityInfo == null) {
            return null;
        }
        if (expiredEligibilityInfo.getExpiredTimestamp() > 0 || PurchaseInfoV2Kt.hasSpEligibilityHistory(expiredEligibilityInfo)) {
            return expiredEligibilityInfo;
        }
        return null;
    }

    @NotNull
    public String toString() {
        return "PurchaseInfoV2(subscribePlan=" + this.subscribePlan + ", subscriptionInfo=" + this.subscriptionInfo + ", blackFridayInfo=" + this.blackFridayInfo + ", unlimitedInfo=" + this.unlimitedInfo + ", examSubscribePlan=" + this.examSubscribePlan + ")";
    }

    public PurchaseInfoV2(int i, @Nullable PurchaseSubscriptionInfo purchaseSubscriptionInfo, @Nullable PurchaseBlackFridayInfo purchaseBlackFridayInfo, @Nullable PurchaseUnlimitedInfo purchaseUnlimitedInfo, int i2) {
        this.subscribePlan = i;
        this.subscriptionInfo = purchaseSubscriptionInfo;
        this.blackFridayInfo = purchaseBlackFridayInfo;
        this.unlimitedInfo = purchaseUnlimitedInfo;
        this.examSubscribePlan = i2;
    }

    public /* synthetic */ PurchaseInfoV2(int i, PurchaseSubscriptionInfo purchaseSubscriptionInfo, PurchaseBlackFridayInfo purchaseBlackFridayInfo, PurchaseUnlimitedInfo purchaseUnlimitedInfo, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? null : purchaseSubscriptionInfo, (i3 & 4) != 0 ? null : purchaseBlackFridayInfo, (i3 & 8) == 0 ? purchaseUnlimitedInfo : null, (i3 & 16) != 0 ? 0 : i2);
    }
}
