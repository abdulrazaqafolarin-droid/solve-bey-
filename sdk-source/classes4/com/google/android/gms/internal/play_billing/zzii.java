package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.1.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
final class zzii implements zzfj {
    static final zzfj zza = new zzii();

    private zzii() {
    }

    @Override // com.google.android.gms.internal.play_billing.zzfj
    public final boolean zza(int i) {
        zzij zzijVar;
        if (i == 0) {
            zzijVar = zzij.BROADCAST_ACTION_UNSPECIFIED;
        } else if (i == 1) {
            zzijVar = zzij.PURCHASES_UPDATED_ACTION;
        } else if (i != 2) {
            zzijVar = i != 3 ? null : zzij.ALTERNATIVE_BILLING_ACTION;
        } else {
            zzijVar = zzij.LOCAL_PURCHASES_UPDATED_ACTION;
        }
        return zzijVar != null;
    }
}
