package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.1.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzit extends zzfg implements zzgk {
    private static final zzit zzb;
    private int zzd;
    private boolean zze;
    private boolean zzf;

    static {
        zzit zzitVar = new zzit();
        zzb = zzitVar;
        zzfg.zzz(zzit.class, zzitVar);
    }

    private zzit() {
    }

    @Override // com.google.android.gms.internal.play_billing.zzfg
    public final Object zze(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzfg.zzw(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new zzit();
        }
        zzis zzisVar = null;
        if (i2 == 4) {
            return new zzir(zzisVar);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
