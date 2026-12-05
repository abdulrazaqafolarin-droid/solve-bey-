package com.google.android.gms.internal.play_billing;

import com.google.android.gms.ads.RequestConfiguration;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.1.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzjd extends zzfg implements zzgk {
    private static final zzjd zzb;
    private int zzd;
    private zzfl zze = zzfg.zzt();
    private String zzf = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private boolean zzg;

    static {
        zzjd zzjdVar = new zzjd();
        zzb = zzjdVar;
        zzfg.zzz(zzjd.class, zzjdVar);
    }

    private zzjd() {
    }

    public static zzjd zzb() {
        return zzb;
    }

    public static /* synthetic */ void zzc(zzjd zzjdVar, boolean z) {
        zzjdVar.zzd |= 2;
        zzjdVar.zzg = z;
    }

    @Override // com.google.android.gms.internal.play_billing.zzfg
    public final Object zze(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzfg.zzw(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဇ\u0001", new Object[]{"zzd", "zze", zzjb.class, "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new zzjd();
        }
        zzjc zzjcVar = null;
        if (i2 == 4) {
            return new zziy(zzjcVar);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
