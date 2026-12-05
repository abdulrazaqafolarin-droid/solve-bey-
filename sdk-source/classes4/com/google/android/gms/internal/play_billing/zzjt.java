package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.1.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzjt extends zzfg implements zzgk {
    private static final zzjt zzb;
    private int zzd;
    private int zze;
    private boolean zzf;
    private long zzg;
    private boolean zzh;
    private int zzi;

    static {
        zzjt zzjtVar = new zzjt();
        zzb = zzjtVar;
        zzfg.zzz(zzjt.class, zzjtVar);
    }

    private zzjt() {
    }

    public static /* synthetic */ void zzE(zzjt zzjtVar, boolean z) {
        zzjtVar.zzd |= 2;
        zzjtVar.zzf = true;
    }

    public static zzjr zza() {
        return (zzjr) zzb.zzn();
    }

    public static /* synthetic */ void zzc(zzjt zzjtVar, boolean z) {
        zzjtVar.zzd |= 8;
        zzjtVar.zzh = z;
    }

    public static /* synthetic */ void zzd(zzjt zzjtVar, int i) {
        zzjtVar.zzd |= 16;
        zzjtVar.zzi = i;
    }

    public static /* synthetic */ void zzf(zzjt zzjtVar, long j) {
        zzjtVar.zzd |= 4;
        zzjtVar.zzg = j;
    }

    @Override // com.google.android.gms.internal.play_billing.zzfg
    public final Object zze(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzfg.zzw(zzb, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ဇ\u0001\u0003ဂ\u0002\u0004ဇ\u0003\u0005င\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new zzjt();
        }
        zzjs zzjsVar = null;
        if (i2 == 4) {
            return new zzjr(zzjsVar);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
