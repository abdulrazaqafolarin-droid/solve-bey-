package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: compiled from: com.google.android.ump:user-messaging-platform@@3.2.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
final class zzdc extends zzcz {
    private final zzde zza;

    public zzdc(zzde zzdeVar, int i) {
        super(zzdeVar.size(), i);
        this.zza = zzdeVar;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzcz
    public final Object zza(int i) {
        return this.zza.get(i);
    }
}
