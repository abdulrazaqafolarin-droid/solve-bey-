package com.google.android.gms.internal.measurement;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.5.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
final class zzkx {
    private static final zzkx zza = new zzkx();
    private final ConcurrentMap<Class<?>, zzlb<?>> zzc = new ConcurrentHashMap();
    private final zzle zzb = new zzjx();

    private zzkx() {
    }

    public static zzkx zza() {
        return zza;
    }

    public final <T> zzlb<T> zza(Class<T> cls) {
        zziz.zza(cls, "messageType");
        zzlb<T> zzlbVar = (zzlb) this.zzc.get(cls);
        if (zzlbVar != null) {
            return zzlbVar;
        }
        zzlb<T> zzlbVarZza = this.zzb.zza(cls);
        zziz.zza(cls, "messageType");
        zziz.zza(zzlbVarZza, "schema");
        zzlb<T> zzlbVar2 = (zzlb) this.zzc.putIfAbsent(cls, zzlbVarZza);
        return zzlbVar2 != null ? zzlbVar2 : zzlbVarZza;
    }

    public final <T> zzlb<T> zza(T t) {
        return zza((Class) t.getClass());
    }
}
