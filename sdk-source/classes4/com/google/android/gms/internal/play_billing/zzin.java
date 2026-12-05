package com.google.android.gms.internal.play_billing;

import com.google.android.gms.ads.RequestConfiguration;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.1.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzin extends zzfg implements zzgk {
    private static final zzin zzb;
    private int zzd;
    private int zzf;
    private zzie zzi;
    private boolean zzj;
    private boolean zzk;
    private String zze = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private zzfk zzg = zzfg.zzs();
    private zzfl zzh = zzfg.zzt();

    static {
        zzin zzinVar = new zzin();
        zzb = zzinVar;
        zzfg.zzz(zzin.class, zzinVar);
    }

    private zzin() {
    }

    @Override // com.google.android.gms.internal.play_billing.zzfg
    public final Object zze(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzfg.zzw(zzb, "\u0004\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0002\u0000\u0001ဈ\u0000\u0002᠌\u0001\u0003ࠬ\u0004\u001b\u0005ဉ\u0002\u0006ဇ\u0003\u0007ဇ\u0004", new Object[]{"zzd", "zze", "zzf", zzil.zza, "zzg", zzii.zza, "zzh", zzjj.class, "zzi", "zzj", "zzk"});
        }
        if (i2 == 3) {
            return new zzin();
        }
        zzim zzimVar = null;
        if (i2 == 4) {
            return new zzik(zzimVar);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
