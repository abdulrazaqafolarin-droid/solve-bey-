package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.1.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzih extends zzfg implements zzgk {
    private static final zzih zzb;

    static {
        zzih zzihVar = new zzih();
        zzb = zzihVar;
        zzfg.zzz(zzih.class, zzihVar);
    }

    private zzih() {
    }

    public static zzih zzb() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.play_billing.zzfg
    public final Object zze(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        zzig zzigVar = null;
        if (i2 == 2) {
            return zzfg.zzw(zzb, "\u0004\u0000", null);
        }
        if (i2 == 3) {
            return new zzih();
        }
        if (i2 == 4) {
            return new zzif(zzigVar);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
