package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.1.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
final class zzfb implements zzgh {
    private static final zzfb zza = new zzfb();

    private zzfb() {
    }

    public static zzfb zza() {
        return zza;
    }

    @Override // com.google.android.gms.internal.play_billing.zzgh
    public final zzgg zzb(Class cls) {
        if (!zzfg.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
        }
        try {
            return (zzgg) zzfg.zzp(cls.asSubclass(zzfg.class)).zze(3, null, null);
        } catch (Exception e) {
            throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzgh
    public final boolean zzc(Class cls) {
        return zzfg.class.isAssignableFrom(cls);
    }
}
