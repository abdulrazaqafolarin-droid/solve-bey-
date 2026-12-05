package com.google.android.gms.internal.play_billing;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.1.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
final class zzgq {
    private static final zzgq zza = new zzgq();
    private final ConcurrentMap zzc = new ConcurrentHashMap();
    private final zzgu zzb = new zzgb();

    private zzgq() {
    }

    public static zzgq zza() {
        return zza;
    }

    public final zzgt zzb(Class cls) {
        byte[] bArr = zzfm.zzb;
        if (cls == null) {
            throw new NullPointerException("messageType");
        }
        ConcurrentMap concurrentMap = this.zzc;
        zzgt zzgtVarZza = (zzgt) concurrentMap.get(cls);
        if (zzgtVarZza == null) {
            zzgtVarZza = this.zzb.zza(cls);
            zzgt zzgtVar = (zzgt) concurrentMap.putIfAbsent(cls, zzgtVarZza);
            if (zzgtVar != null) {
                return zzgtVar;
            }
        }
        return zzgtVarZza;
    }
}
