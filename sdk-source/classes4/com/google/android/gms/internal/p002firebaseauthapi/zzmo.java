package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzakk;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@22.3.1 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
final class zzmo<KeyFormatProtoT extends zzakk, KeyProtoT extends zzakk> {
    private final zzna<KeyFormatProtoT, KeyProtoT> zza;

    public zzmo(zzna<KeyFormatProtoT, KeyProtoT> zznaVar) {
        this.zza = zznaVar;
    }

    public final KeyProtoT zza(zzahm zzahmVar) throws GeneralSecurityException, zzajj {
        zzakk zzakkVarZza = this.zza.zza(zzahmVar);
        this.zza.zzb(zzakkVarZza);
        return (KeyProtoT) this.zza.zza(zzakkVarZza);
    }
}
