package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.1.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzdh extends zzfg implements zzgk {
    private static final zzdh zzb;
    private int zzd;
    private zzdm zze;
    private zzdm zzf;
    private int zzg;

    static {
        zzdh zzdhVar = new zzdh();
        zzb = zzdhVar;
        zzfg.zzz(zzdh.class, zzdhVar);
    }

    private zzdh() {
    }

    public static zzdg zza() {
        return (zzdg) zzb.zzn();
    }

    public static /* synthetic */ void zzc(zzdh zzdhVar, zzdm zzdmVar) {
        zzdmVar.getClass();
        zzdhVar.zze = zzdmVar;
        zzdhVar.zzd |= 1;
    }

    public static /* synthetic */ void zzd(zzdh zzdhVar, zzdm zzdmVar) {
        zzdmVar.getClass();
        zzdhVar.zzf = zzdmVar;
        zzdhVar.zzd |= 2;
    }

    public static /* synthetic */ void zzf(zzdh zzdhVar, int i) {
        zzdhVar.zzg = i - 1;
        zzdhVar.zzd |= 4;
    }

    @Override // com.google.android.gms.internal.play_billing.zzfg
    public final Object zze(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzfg.zzw(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003᠌\u0002", new Object[]{"zzd", "zze", "zzf", "zzg", zzdp.zza()});
        }
        if (i2 == 3) {
            return new zzdh();
        }
        zzdk zzdkVar = null;
        if (i2 == 4) {
            return new zzdg(zzdkVar);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
