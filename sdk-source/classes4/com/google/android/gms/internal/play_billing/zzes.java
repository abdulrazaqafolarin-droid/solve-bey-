package com.google.android.gms.internal.play_billing;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.1.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzes {
    static final zzes zza = new zzes(true);
    public static final /* synthetic */ int zzb = 0;
    private static volatile boolean zzc = false;
    private static volatile zzes zzd;
    private final Map zze;

    public zzes() {
        this.zze = new HashMap();
    }

    public static zzes zza() {
        zzes zzesVar = zzd;
        if (zzesVar != null) {
            return zzesVar;
        }
        synchronized (zzes.class) {
            try {
                zzes zzesVar2 = zzd;
                if (zzesVar2 != null) {
                    return zzesVar2;
                }
                int i = zzdt.zza;
                zzes zzesVarZzb = zzfa.zzb(zzes.class);
                zzd = zzesVarZzb;
                return zzesVarZzb;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final zzff zzb(zzgj zzgjVar, int i) {
        return (zzff) this.zze.get(new zzer(zzgjVar, i));
    }

    public zzes(boolean z) {
        this.zze = Collections.emptyMap();
    }
}
