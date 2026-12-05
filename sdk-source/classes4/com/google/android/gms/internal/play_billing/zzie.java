package com.google.android.gms.internal.play_billing;

import com.google.android.gms.ads.RequestConfiguration;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.1.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzie extends zzfg implements zzgk {
    private static final zzie zzb;
    private int zzd;
    private int zze;
    private int zzg;
    private int zzi;
    private String zzf = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private String zzh = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;

    static {
        zzie zzieVar = new zzie();
        zzb = zzieVar;
        zzfg.zzz(zzie.class, zzieVar);
    }

    private zzie() {
    }

    public static /* synthetic */ void zzE(zzie zzieVar, zzic zzicVar) {
        zzieVar.zzg = zzicVar.zza();
        zzieVar.zzd |= 4;
    }

    public static /* synthetic */ void zzF(zzie zzieVar, int i) {
        zzieVar.zzd |= 1;
        zzieVar.zze = i;
    }

    public static zzia zza() {
        return (zzia) zzb.zzn();
    }

    public static /* synthetic */ void zzc(zzie zzieVar, String str) {
        zzieVar.zzd |= 8;
        zzieVar.zzh = str;
    }

    public static /* synthetic */ void zzd(zzie zzieVar, String str) {
        str.getClass();
        zzieVar.zzd |= 2;
        zzieVar.zzf = str;
    }

    public static /* synthetic */ void zzf(zzie zzieVar, int i) {
        zzieVar.zzd |= 16;
        zzieVar.zzi = i;
    }

    @Override // com.google.android.gms.internal.play_billing.zzfg
    public final Object zze(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzfg.zzw(zzb, "\u0004\u0005\u0000\u0001\u0001\u0007\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0004᠌\u0002\u0005ဈ\u0003\u0007င\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", zzib.zza, "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new zzie();
        }
        zzid zzidVar = null;
        if (i2 == 4) {
            return new zzia(zzidVar);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
