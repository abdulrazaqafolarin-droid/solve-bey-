package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzhpr extends zzibr implements zzidd {
    private static final zzhpr zzc;
    private static volatile zzidk zzd;
    private int zza;
    private zzian zzb = zzian.zza;

    static {
        zzhpr zzhprVar = new zzhpr();
        zzc = zzhprVar;
        zzibr.zzbu(zzhpr.class, zzhprVar);
    }

    private zzhpr() {
    }

    public static zzhpr zzc(zzian zzianVar, zzibb zzibbVar) throws zzicg {
        return (zzhpr) zzibr.zzbT(zzc, zzianVar, zzibbVar);
    }

    public static zzhpq zzd() {
        return (zzhpq) zzc.zzbn();
    }

    public static zzhpr zze() {
        return zzc;
    }

    public static zzidk zzg() {
        return zzc.zzbd();
    }

    public final int zza() {
        return this.zza;
    }

    public final zzian zzb() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzibr
    public final Object zzdc(zzibq zzibqVar, Object obj, Object obj2) {
        int iOrdinal = zzibqVar.ordinal();
        if (iOrdinal == 0) {
            return (byte) 1;
        }
        if (iOrdinal == 2) {
            return zzibr.zzbv(zzc, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002\n", new Object[]{"zza", "zzb"});
        }
        if (iOrdinal == 3) {
            return new zzhpr();
        }
        byte[] bArr = null;
        if (iOrdinal == 4) {
            return new zzhpq(bArr);
        }
        if (iOrdinal == 5) {
            return zzc;
        }
        if (iOrdinal != 6) {
            throw null;
        }
        zzidk zzibmVar = zzd;
        if (zzibmVar == null) {
            synchronized (zzhpr.class) {
                try {
                    zzibmVar = zzd;
                    if (zzibmVar == null) {
                        zzibmVar = new zzibm(zzc);
                        zzd = zzibmVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return zzibmVar;
    }

    public final /* synthetic */ void zzh(zzian zzianVar) {
        this.zzb = zzianVar;
    }
}
