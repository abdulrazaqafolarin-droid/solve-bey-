package com.google.android.gms.internal.play_billing;

import android.os.SystemClock;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.1.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
final class zzay extends zzbk {
    @Override // com.google.android.gms.internal.play_billing.zzbk
    public final long zza() {
        return SystemClock.elapsedRealtime() * 1000000;
    }
}
