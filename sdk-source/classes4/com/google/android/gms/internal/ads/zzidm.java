package com.google.android.gms.internal.ads;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-api@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
final class zzidm {
    private static final zzidm zza = new zzidm();
    private final ConcurrentMap zzc = new ConcurrentHashMap();
    private final zzidv zzb = new zzict();

    private zzidm() {
    }

    public static zzidm zza() {
        return zza;
    }

    public final zzidu zzb(Class cls) {
        zzice.zza(cls, "messageType");
        ConcurrentMap concurrentMap = this.zzc;
        zzidu zziduVarZza = (zzidu) concurrentMap.get(cls);
        if (zziduVarZza == null) {
            zziduVarZza = this.zzb.zza(cls);
            zzidu zziduVar = (zzidu) concurrentMap.putIfAbsent(cls, zziduVarZza);
            if (zziduVar != null) {
                return zziduVar;
            }
        }
        return zziduVarZza;
    }
}
