package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzhrg extends zzibr implements zzidd {
    private static final zzhrg zzj;
    private static volatile zzidk zzk;
    private int zza;
    private int zzb;
    private zzhri zzc;
    private zzian zzd;
    private zzian zze;
    private zzian zzf;
    private zzian zzg;
    private zzian zzh;
    private zzian zzi;

    static {
        zzhrg zzhrgVar = new zzhrg();
        zzj = zzhrgVar;
        zzibr.zzbu(zzhrg.class, zzhrgVar);
    }

    private zzhrg() {
        zzian zzianVar = zzian.zza;
        this.zzd = zzianVar;
        this.zze = zzianVar;
        this.zzf = zzianVar;
        this.zzg = zzianVar;
        this.zzh = zzianVar;
        this.zzi = zzianVar;
    }

    public static zzhrg zzj(zzian zzianVar, zzibb zzibbVar) throws zzicg {
        return (zzhrg) zzibr.zzbT(zzj, zzianVar, zzibbVar);
    }

    public static zzhrf zzk() {
        return (zzhrf) zzj.zzbn();
    }

    public static zzidk zzl() {
        return zzj.zzbd();
    }

    public final int zza() {
        return this.zzb;
    }

    public final zzhri zzb() {
        zzhri zzhriVar = this.zzc;
        return zzhriVar == null ? zzhri.zzh() : zzhriVar;
    }

    public final zzian zzc() {
        return this.zzd;
    }

    public final zzian zzd() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.ads.zzibr
    public final Object zzdc(zzibq zzibqVar, Object obj, Object obj2) {
        int iOrdinal = zzibqVar.ordinal();
        if (iOrdinal == 0) {
            return (byte) 1;
        }
        if (iOrdinal == 2) {
            return zzibr.zzbv(zzj, "\u0000\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000\u0003\n\u0004\n\u0005\n\u0006\n\u0007\n\b\n", new Object[]{"zza", "zzb", "zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (iOrdinal == 3) {
            return new zzhrg();
        }
        byte[] bArr = null;
        if (iOrdinal == 4) {
            return new zzhrf(bArr);
        }
        if (iOrdinal == 5) {
            return zzj;
        }
        if (iOrdinal != 6) {
            throw null;
        }
        zzidk zzibmVar = zzk;
        if (zzibmVar == null) {
            synchronized (zzhrg.class) {
                try {
                    zzibmVar = zzk;
                    if (zzibmVar == null) {
                        zzibmVar = new zzibm(zzj);
                        zzk = zzibmVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return zzibmVar;
    }

    public final zzian zze() {
        return this.zzf;
    }

    public final zzian zzg() {
        return this.zzg;
    }

    public final zzian zzh() {
        return this.zzh;
    }

    public final zzian zzi() {
        return this.zzi;
    }

    public final /* synthetic */ void zzm(int i) {
        this.zzb = 0;
    }

    public final /* synthetic */ void zzn(zzhri zzhriVar) {
        zzhriVar.getClass();
        this.zzc = zzhriVar;
        this.zza |= 1;
    }

    public final /* synthetic */ void zzo(zzian zzianVar) {
        this.zzd = zzianVar;
    }

    public final /* synthetic */ void zzp(zzian zzianVar) {
        this.zze = zzianVar;
    }

    public final /* synthetic */ void zzq(zzian zzianVar) {
        this.zzf = zzianVar;
    }

    public final /* synthetic */ void zzr(zzian zzianVar) {
        this.zzg = zzianVar;
    }

    public final /* synthetic */ void zzs(zzian zzianVar) {
        this.zzh = zzianVar;
    }

    public final /* synthetic */ void zzt(zzian zzianVar) {
        this.zzi = zzianVar;
    }
}
