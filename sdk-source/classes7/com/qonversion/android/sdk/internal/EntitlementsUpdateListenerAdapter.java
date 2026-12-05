package com.qonversion.android.sdk.internal;

import com.qonversion.android.sdk.dto.QPurchaseResult;
import com.qonversion.android.sdk.listeners.QDeferredPurchasesListener;
import com.qonversion.android.sdk.listeners.QEntitlementsUpdateListener;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: EntitlementsUpdateListenerAdapter.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/qonversion/android/sdk/internal/EntitlementsUpdateListenerAdapter;", "Lcom/qonversion/android/sdk/listeners/QDeferredPurchasesListener;", "legacyListener", "Lcom/qonversion/android/sdk/listeners/QEntitlementsUpdateListener;", "(Lcom/qonversion/android/sdk/listeners/QEntitlementsUpdateListener;)V", "deferredPurchaseCompleted", "", "purchaseResult", "Lcom/qonversion/android/sdk/dto/QPurchaseResult;", "sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class EntitlementsUpdateListenerAdapter implements QDeferredPurchasesListener {

    @NotNull
    private final QEntitlementsUpdateListener legacyListener;

    public EntitlementsUpdateListenerAdapter(@NotNull QEntitlementsUpdateListener legacyListener) {
        Intrinsics.checkNotNullParameter(legacyListener, "legacyListener");
        this.legacyListener = legacyListener;
    }

    @Override // com.qonversion.android.sdk.listeners.QDeferredPurchasesListener
    public void deferredPurchaseCompleted(@NotNull QPurchaseResult purchaseResult) {
        Intrinsics.checkNotNullParameter(purchaseResult, "purchaseResult");
        this.legacyListener.onEntitlementsUpdated(purchaseResult.getEntitlements());
    }
}
