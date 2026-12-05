package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@22.3.1 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zznm {
    private static final zznm zza = new zznm();
    private final Map<Class<? extends zzci>, zznp<? extends zzci>> zzb = new HashMap();

    public static zznm zza() {
        return zza;
    }

    public final synchronized <ParametersT extends zzci> void zza(zznp<ParametersT> zznpVar, Class<ParametersT> cls) throws GeneralSecurityException {
        try {
            zznp<? extends zzci> zznpVar2 = this.zzb.get(cls);
            if (zznpVar2 != null && !zznpVar2.equals(zznpVar)) {
                throw new GeneralSecurityException("Different key creator for parameters class already inserted");
            }
            this.zzb.put(cls, zznpVar);
        } catch (Throwable th) {
            throw th;
        }
    }
}
