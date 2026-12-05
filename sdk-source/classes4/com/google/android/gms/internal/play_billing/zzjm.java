package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.1.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzjm extends zzfg implements zzgk {
    private static final zzjm zzb;
    private int zzd;
    private zzie zze;
    private long zzf;

    static {
        zzjm zzjmVar = new zzjm();
        zzb = zzjmVar;
        zzfg.zzz(zzjm.class, zzjmVar);
    }

    private zzjm() {
    }

    public static zzjk zza() {
        return (zzjk) zzb.zzn();
    }

    public static /* synthetic */ void zzc(zzjm zzjmVar, zzie zzieVar) {
        zzieVar.getClass();
        zzjmVar.zze = zzieVar;
        zzjmVar.zzd |= 1;
    }

    public static /* synthetic */ void zzd(zzjm zzjmVar, long j) {
        zzjmVar.zzd |= 2;
        zzjmVar.zzf = j;
    }

    @Override // com.google.android.gms.internal.play_billing.zzfg
    public final Object zze(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzfg.zzw(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဂ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new zzjm();
        }
        zzjl zzjlVar = null;
        if (i2 == 4) {
            return new zzjk(zzjlVar);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
