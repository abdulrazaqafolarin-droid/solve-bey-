package com.mathsolvenow.panda.data.model.bean;

import kotlin.Metadata;

/* JADX INFO: compiled from: PurchaseInfoV2.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0002\u001a\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002\u001a\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0002¨\u0006\t"}, d2 = {"hasSpEligibilityHistory", "", "Lcom/mathsolvenow/panda/data/model/bean/SubscriptionInfo;", "normalizeToMillis", "", "time", "normalizeUnlimitedPeriod", "", "period", "Solvely-v3.0.6-11.27.00.41_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class PurchaseInfoV2Kt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean hasSpEligibilityHistory(SubscriptionInfo subscriptionInfo) {
        return subscriptionInfo.isEnjoyedSpFreeTrial() || subscriptionInfo.isEnjoyedSpDiscount();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long normalizeToMillis(long j) {
        return (1 > j || j >= 10000000000L) ? j : j * ((long) 1000);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double normalizeUnlimitedPeriod(double d) {
        return (d < 7.0d || d % 7.0d != 0.0d) ? d : d / 28.0d;
    }
}
