package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
final /* synthetic */ class zzvc implements zzvf {
    static final /* synthetic */ zzvc zza = new zzvc();

    private /* synthetic */ zzvc() {
    }

    @Override // com.google.android.gms.internal.ads.zzvf
    public final /* synthetic */ int zza(Object obj) {
        int i = zzvg.zza;
        String str = ((zzun) obj).zza;
        return (str.startsWith("OMX.google") || str.startsWith("c2.android")) ? 1 : 0;
    }
}
