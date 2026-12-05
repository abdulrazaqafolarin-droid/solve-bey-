package com.qonversion.android.sdk.internal;

import com.android.billingclient.api.Purchase;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: QHandledPurchasesCache.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0007\b\u0001¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0014\u0010\n\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\fJ\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\tR\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/qonversion/android/sdk/internal/QHandledPurchasesCache;", "", "()V", "handledOrderIds", "", "", "saveHandledPurchase", "", "purchase", "Lcom/android/billingclient/api/Purchase;", "saveHandledPurchases", "purchases", "", "shouldHandlePurchase", "", "sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nQHandledPurchasesCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QHandledPurchasesCache.kt\ncom/qonversion/android/sdk/internal/QHandledPurchasesCache\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,23:1\n1603#2,9:24\n1855#2:33\n1856#2:35\n1612#2:36\n1#3:34\n*S KotlinDebug\n*F\n+ 1 QHandledPurchasesCache.kt\ncom/qonversion/android/sdk/internal/QHandledPurchasesCache\n*L\n20#1:24,9\n20#1:33\n20#1:35\n20#1:36\n20#1:34\n*E\n"})
public final class QHandledPurchasesCache {

    @NotNull
    private final Set<String> handledOrderIds = new LinkedHashSet();

    @Inject
    public QHandledPurchasesCache() {
    }

    public final void saveHandledPurchase(@NotNull Purchase purchase) {
        Intrinsics.checkNotNullParameter(purchase, "purchase");
        String orderId = purchase.getOrderId();
        if (orderId != null) {
            this.handledOrderIds.add(orderId);
        }
    }

    public final void saveHandledPurchases(@NotNull Collection<? extends Purchase> purchases) {
        Intrinsics.checkNotNullParameter(purchases, "purchases");
        Set<String> set = this.handledOrderIds;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = purchases.iterator();
        while (it.hasNext()) {
            String orderId = ((Purchase) it.next()).getOrderId();
            if (orderId != null) {
                arrayList.add(orderId);
            }
        }
        set.addAll(arrayList);
    }

    public final boolean shouldHandlePurchase(@NotNull Purchase purchase) {
        Intrinsics.checkNotNullParameter(purchase, "purchase");
        return !CollectionsKt.contains(this.handledOrderIds, purchase.getOrderId());
    }
}
