package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
final class zzgud extends zzgsc {
    private final zzguf zza;

    public zzgud(zzguf zzgufVar, int i) {
        super(zzgufVar.size(), i);
        this.zza = zzgufVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgsc
    public final Object zza(int i) {
        return this.zza.get(i);
    }
}
