package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.1.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzdj extends zzfg implements zzgk {
    private static final zzdj zzb;
    private zzfl zzd = zzfg.zzt();

    static {
        zzdj zzdjVar = new zzdj();
        zzb = zzdjVar;
        zzfg.zzz(zzdj.class, zzdjVar);
    }

    private zzdj() {
    }

    public static zzdi zza() {
        return (zzdi) zzb.zzn();
    }

    public static /* synthetic */ void zzc(zzdj zzdjVar, Iterable iterable) {
        zzfl zzflVar = zzdjVar.zzd;
        if (!zzflVar.zzc()) {
            int size = zzflVar.size();
            zzdjVar.zzd = zzflVar.zzd(size + size);
        }
        zzdr.zzi(iterable, zzdjVar.zzd);
    }

    @Override // com.google.android.gms.internal.play_billing.zzfg
    public final Object zze(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzfg.zzw(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzd", zzdh.class});
        }
        if (i2 == 3) {
            return new zzdj();
        }
        zzdk zzdkVar = null;
        if (i2 == 4) {
            return new zzdi(zzdkVar);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
