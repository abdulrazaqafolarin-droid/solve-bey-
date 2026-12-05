package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.RequestConfiguration;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zziiq extends zzibr implements zzidd {
    private static final zziiq zze;
    private static volatile zzidk zzf;
    private int zza;
    private String zzb = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private boolean zzc;
    private boolean zzd;

    static {
        zziiq zziiqVar = new zziiq();
        zze = zziiqVar;
        zzibr.zzbu(zziiq.class, zziiqVar);
    }

    private zziiq() {
    }

    @Override // com.google.android.gms.internal.ads.zzibr
    public final Object zzdc(zzibq zzibqVar, Object obj, Object obj2) {
        int iOrdinal = zzibqVar.ordinal();
        if (iOrdinal == 0) {
            return (byte) 1;
        }
        if (iOrdinal == 2) {
            return zzibr.zzbv(zze, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဇ\u0001\u0003ဇ\u0002", new Object[]{"zza", "zzb", "zzc", "zzd"});
        }
        if (iOrdinal == 3) {
            return new zziiq();
        }
        byte[] bArr = null;
        if (iOrdinal == 4) {
            return new zziip(bArr);
        }
        if (iOrdinal == 5) {
            return zze;
        }
        if (iOrdinal != 6) {
            throw null;
        }
        zzidk zzibmVar = zzf;
        if (zzibmVar == null) {
            synchronized (zziiq.class) {
                try {
                    zzibmVar = zzf;
                    if (zzibmVar == null) {
                        zzibmVar = new zzibm(zze);
                        zzf = zzibmVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return zzibmVar;
    }
}
