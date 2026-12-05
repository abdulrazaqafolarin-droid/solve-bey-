package com.android.billingclient.api;

import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;
import androidx.annotation.Nullable;
import com.google.android.gms.internal.play_billing.zzic;
import com.google.android.gms.internal.play_billing.zzij;
import java.util.Objects;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.1.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class zzbb extends ResultReceiver {
    public final /* synthetic */ AlternativeBillingOnlyInformationDialogListener a;
    public final /* synthetic */ BillingClientImpl b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbb(BillingClientImpl billingClientImpl, Handler handler, AlternativeBillingOnlyInformationDialogListener alternativeBillingOnlyInformationDialogListener) {
        super(handler);
        this.a = alternativeBillingOnlyInformationDialogListener;
        Objects.requireNonNull(billingClientImpl);
        this.b = billingClientImpl;
    }

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i2, @Nullable Bundle bundle) {
        BillingResult.Builder builderNewBuilder = BillingResult.newBuilder();
        builderNewBuilder.setResponseCode(i2);
        if (i2 != 0) {
            if (bundle == null) {
                this.b.P(this.a, zzcm.f653h, zzic.zzau, null);
                return;
            }
            builderNewBuilder.setDebugMessage(com.google.android.gms.internal.play_billing.zzc.zzk(bundle, "BillingClient"));
            int i3 = bundle.getInt("INTERNAL_LOG_ERROR_REASON");
            BillingClientImpl billingClientImpl = this.b;
            zzic zzicVarZzb = i3 != 0 ? zzic.zzb(i3) : zzic.zzw;
            BillingResult billingResultBuild = builderNewBuilder.build();
            String string = bundle.getString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS");
            int i4 = zzcj.zza;
            billingClientImpl.R(zzcj.zzb(zzicVarZzb, 16, billingResultBuild, string, zzij.zza));
        }
        this.a.onAlternativeBillingOnlyInformationDialogResponse(builderNewBuilder.build());
    }
}
