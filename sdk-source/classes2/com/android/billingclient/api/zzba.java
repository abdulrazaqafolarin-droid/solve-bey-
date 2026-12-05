package com.android.billingclient.api;

import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;
import androidx.annotation.Nullable;
import java.util.Objects;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.1.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class zzba extends ResultReceiver {
    public final /* synthetic */ InAppMessageResponseListener a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzba(BillingClientImpl billingClientImpl, Handler handler, InAppMessageResponseListener inAppMessageResponseListener) {
        super(handler);
        this.a = inAppMessageResponseListener;
        Objects.requireNonNull(billingClientImpl);
    }

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i2, @Nullable Bundle bundle) {
        this.a.onInAppMessageResponse(com.google.android.gms.internal.play_billing.zzc.zzj(bundle, "BillingClient"));
    }
}
