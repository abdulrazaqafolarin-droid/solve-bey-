package com.google.android.gms.internal.p002firebaseauthapi;

import androidx.annotation.Nullable;
import com.google.firebase.auth.internal.zzao;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@22.3.1 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
final class zzzp implements zzadm<zzaep> {
    private final /* synthetic */ zzzm zza;

    public zzzp(zzzm zzzmVar) {
        this.zza = zzzmVar;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzadj
    public final void zza(@Nullable String str) {
        this.zza.zza.zza(zzao.zza(str));
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzadm
    public final /* synthetic */ void zza(zzaep zzaepVar) {
        zzaep zzaepVar2 = zzaepVar;
        zzafm zzafmVar = new zzafm(zzaepVar2.zzb(), zzaepVar2.zza(), Long.valueOf(zzafo.zza(zzaepVar2.zza())), "Bearer");
        zzzm zzzmVar = this.zza;
        zzzmVar.zzb.zza(zzafmVar, null, null, Boolean.FALSE, null, zzzmVar.zza, this);
    }
}
