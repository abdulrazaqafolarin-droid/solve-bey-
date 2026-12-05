package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.concurrent.atomic.AtomicReference;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@22.3.1 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zznv {
    private static final zznv zza = (zznv) zzpe.zza(new zzph() { // from class: com.google.android.gms.internal.firebase-auth-api.zznu
        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzph
        public final Object zza() throws GeneralSecurityException {
            zznv zznvVar = new zznv();
            zznvVar.zza(zzmx.zza(new zzmz() { // from class: com.google.android.gms.internal.firebase-auth-api.zznx
                @Override // com.google.android.gms.internal.p002firebaseauthapi.zzmz
                public final zzow zza(zzbu zzbuVar, zzct zzctVar) {
                    return ((zznc) zzbuVar).zza(zzctVar);
                }
            }, zznc.class, zzot.class));
            return zznvVar;
        }
    });
    private final AtomicReference<zzoz> zzb = new AtomicReference<>(new zzoy().zza());

    public final <SerializationT extends zzow> zzbu zza(SerializationT serializationt, @Nullable zzct zzctVar) throws GeneralSecurityException {
        return this.zzb.get().zza(serializationt, zzctVar);
    }

    public final <SerializationT extends zzow> boolean zzb(SerializationT serializationt) {
        return this.zzb.get().zzc(serializationt);
    }

    public final zzbu zza(zzot zzotVar, @Nullable zzct zzctVar) throws GeneralSecurityException {
        return !this.zzb.get().zzb(zzotVar) ? new zznc(zzotVar, zzctVar) : zza(zzotVar, zzctVar);
    }

    public final <SerializationT extends zzow> zzci zza(SerializationT serializationt) throws GeneralSecurityException {
        return this.zzb.get().zza(serializationt);
    }

    public static zznv zza() {
        return zza;
    }

    public final <KeyT extends zzbu, SerializationT extends zzow> SerializationT zza(KeyT keyt, Class<SerializationT> cls, @Nullable zzct zzctVar) throws GeneralSecurityException {
        return (SerializationT) this.zzb.get().zza(keyt, cls, zzctVar);
    }

    public final <ParametersT extends zzci, SerializationT extends zzow> SerializationT zza(ParametersT parameterst, Class<SerializationT> cls) throws GeneralSecurityException {
        return (SerializationT) this.zzb.get().zza(parameterst, cls);
    }

    public final synchronized <SerializationT extends zzow> void zza(zzmt<SerializationT> zzmtVar) throws GeneralSecurityException {
        this.zzb.set(new zzoy(this.zzb.get()).zza(zzmtVar).zza());
    }

    public final synchronized <KeyT extends zzbu, SerializationT extends zzow> void zza(zzmx<KeyT, SerializationT> zzmxVar) throws GeneralSecurityException {
        this.zzb.set(new zzoy(this.zzb.get()).zza(zzmxVar).zza());
    }

    public final synchronized <SerializationT extends zzow> void zza(zznw<SerializationT> zznwVar) throws GeneralSecurityException {
        this.zzb.set(new zzoy(this.zzb.get()).zza(zznwVar).zza());
    }

    public final synchronized <ParametersT extends zzci, SerializationT extends zzow> void zza(zzoa<ParametersT, SerializationT> zzoaVar) throws GeneralSecurityException {
        this.zzb.set(new zzoy(this.zzb.get()).zza(zzoaVar).zza());
    }
}
