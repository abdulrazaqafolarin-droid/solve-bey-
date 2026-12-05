package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.1.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzix extends zzfg implements zzgk {
    private static final zzix zzb;
    private int zzd;
    private int zze;

    static {
        zzix zzixVar = new zzix();
        zzb = zzixVar;
        zzfg.zzz(zzix.class, zzixVar);
    }

    private zzix() {
    }

    public static zziu zza() {
        return (zziu) zzb.zzn();
    }

    public static /* synthetic */ void zzc(zzix zzixVar, int i) {
        zzixVar.zze = i - 1;
        zzixVar.zzd |= 1;
    }

    @Override // com.google.android.gms.internal.play_billing.zzfg
    public final Object zze(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzfg.zzw(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzd", "zze", zziv.zza});
        }
        if (i2 == 3) {
            return new zzix();
        }
        zziw zziwVar = null;
        if (i2 == 4) {
            return new zziu(zziwVar);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
