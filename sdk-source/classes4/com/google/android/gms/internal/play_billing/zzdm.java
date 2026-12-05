package com.google.android.gms.internal.play_billing;

import com.google.android.gms.ads.RequestConfiguration;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.1.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzdm extends zzfg implements zzgk {
    private static final zzdm zzb;
    private int zzd;
    private String zze = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;

    static {
        zzdm zzdmVar = new zzdm();
        zzb = zzdmVar;
        zzfg.zzz(zzdm.class, zzdmVar);
    }

    private zzdm() {
    }

    public static zzdl zza() {
        return (zzdl) zzb.zzn();
    }

    public static /* synthetic */ void zzc(zzdm zzdmVar, String str) {
        zzdmVar.zzd |= 1;
        zzdmVar.zze = str;
    }

    @Override // com.google.android.gms.internal.play_billing.zzfg
    public final Object zze(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzfg.zzw(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဈ\u0000", new Object[]{"zzd", "zze"});
        }
        if (i2 == 3) {
            return new zzdm();
        }
        zzdn zzdnVar = null;
        if (i2 == 4) {
            return new zzdl(zzdnVar);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
