package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.1.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzhz extends zzfg implements zzgk {
    private static final zzhz zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private int zzh;

    static {
        zzhz zzhzVar = new zzhz();
        zzb = zzhzVar;
        zzfg.zzz(zzhz.class, zzhzVar);
    }

    private zzhz() {
    }

    public static /* synthetic */ void zzE(zzhz zzhzVar, zzjd zzjdVar) {
        zzjdVar.getClass();
        zzhzVar.zzf = zzjdVar;
        zzhzVar.zze = 4;
    }

    public static /* synthetic */ void zzF(zzhz zzhzVar, zzjt zzjtVar) {
        zzjtVar.getClass();
        zzhzVar.zzf = zzjtVar;
        zzhzVar.zze = 3;
    }

    public static /* synthetic */ void zzG(zzhz zzhzVar, int i) {
        zzhzVar.zzg = i - 1;
        zzhzVar.zzd |= 1;
    }

    public static zzhx zza() {
        return (zzhx) zzb.zzn();
    }

    public static /* synthetic */ void zzd(zzhz zzhzVar, zzij zzijVar) {
        zzhzVar.zzh = zzijVar.zza();
        zzhzVar.zzd |= 2;
    }

    public static /* synthetic */ void zzf(zzhz zzhzVar, zzix zzixVar) {
        zzixVar.getClass();
        zzhzVar.zzf = zzixVar;
        zzhzVar.zze = 2;
    }

    public final zzjd zzc() {
        return this.zze == 4 ? (zzjd) this.zzf : zzjd.zzb();
    }

    @Override // com.google.android.gms.internal.play_billing.zzfg
    public final Object zze(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzfg.zzw(zzb, "\u0004\u0005\u0001\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005᠌\u0001", new Object[]{"zzf", "zze", "zzd", "zzg", zzhw.zza, zzix.class, zzjt.class, zzjd.class, "zzh", zzii.zza});
        }
        if (i2 == 3) {
            return new zzhz();
        }
        zzhy zzhyVar = null;
        if (i2 == 4) {
            return new zzhx(zzhyVar);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
