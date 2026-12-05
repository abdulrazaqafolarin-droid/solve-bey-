package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.1.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
final class zzga implements zzgh {
    private final zzgh[] zza;

    public zzga(zzgh... zzghVarArr) {
        this.zza = zzghVarArr;
    }

    @Override // com.google.android.gms.internal.play_billing.zzgh
    public final zzgg zzb(Class cls) {
        for (int i = 0; i < 2; i++) {
            zzgh zzghVar = this.zza[i];
            if (zzghVar.zzc(cls)) {
                return zzghVar.zzb(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }

    @Override // com.google.android.gms.internal.play_billing.zzgh
    public final boolean zzc(Class cls) {
        for (int i = 0; i < 2; i++) {
            if (this.zza[i].zzc(cls)) {
                return true;
            }
        }
        return false;
    }
}
