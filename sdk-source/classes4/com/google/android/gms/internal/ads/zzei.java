package com.google.android.gms.internal.ads;

import android.telephony.TelephonyCallback;
import android.telephony.TelephonyDisplayInfo;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
final class zzei extends TelephonyCallback implements TelephonyCallback.DisplayInfoListener {
    private final zzep zza;

    public zzei(zzep zzepVar) {
        this.zza = zzepVar;
    }

    @Override // android.telephony.TelephonyCallback.DisplayInfoListener
    public final void onDisplayInfoChanged(TelephonyDisplayInfo telephonyDisplayInfo) {
        int iA = androidx.media3.common.util.g.a(telephonyDisplayInfo);
        this.zza.zze(true == (iA == 3 || iA == 4 || iA == 5) ? 10 : 5);
    }
}
