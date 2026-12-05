package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@22.3.1 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzfw {
    private static final zzoe<zzgb, zzbh> zza = zzoe.zza(new zzog() { // from class: com.google.android.gms.internal.firebase-auth-api.zzfv
        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzog
        public final Object zza(zzbu zzbuVar) {
            zzgb zzgbVar = (zzgb) zzbuVar;
            return zzcg.zza(zzgbVar.zzb().zzb()).zza(zzgbVar.zzb().zzb());
        }
    }, zzgb.class, zzbh.class);
    private static final zzbt<zzbh> zzb = zznd.zza("type.googleapis.com/google.crypto.tink.KmsAeadKey", zzbh.class, zzux.zzb.REMOTE, zzvl.zze());
    private static final zznn<zzge> zzc = new zznn() { // from class: com.google.android.gms.internal.firebase-auth-api.zzfy
        @Override // com.google.android.gms.internal.p002firebaseauthapi.zznn
        public final zzbu zza(zzci zzciVar, Integer num) {
            return zzfw.zza((zzge) zzciVar, null);
        }
    };

    public static /* synthetic */ zzgb zza(zzge zzgeVar, Integer num) throws GeneralSecurityException {
        if (num == null) {
            return zzgb.zza(zzgeVar);
        }
        throw new GeneralSecurityException("Id Requirement is not supported for LegacyKmsEnvelopeAeadKey");
    }

    public static void zza(boolean z) throws GeneralSecurityException {
        zzgd.zza();
        zzns.zza().zza(zza);
        zznk.zza().zza(zzc, zzge.class);
        zzcu.zza((zzbt) zzb, true);
    }
}
