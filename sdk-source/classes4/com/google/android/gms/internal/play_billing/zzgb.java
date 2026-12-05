package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.1.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
final class zzgb implements zzgu {
    private static final zzgh zza = new zzfz();
    private final zzgh zzb;

    public zzgb() {
        zzfb zzfbVarZza = zzfb.zza();
        int i = zzdt.zza;
        zzga zzgaVar = new zzga(zzfbVarZza, zza);
        byte[] bArr = zzfm.zzb;
        this.zzb = zzgaVar;
    }

    @Override // com.google.android.gms.internal.play_billing.zzgu
    public final zzgt zza(Class cls) {
        int i = zzgv.zza;
        if (!zzfg.class.isAssignableFrom(cls)) {
            int i2 = zzdt.zza;
        }
        zzgg zzggVarZzb = this.zzb.zzb(cls);
        if (zzggVarZzb.zzb()) {
            int i3 = zzdt.zza;
            return zzgn.zzc(zzgv.zzn(), zzev.zza(), zzggVarZzb.zza());
        }
        int i4 = zzdt.zza;
        return zzgm.zzl(cls, zzggVarZzb, zzgp.zza(), zzfx.zza(), zzgv.zzn(), zzggVarZzb.zzc() + (-1) != 1 ? zzev.zza() : null, zzgf.zza());
    }
}
