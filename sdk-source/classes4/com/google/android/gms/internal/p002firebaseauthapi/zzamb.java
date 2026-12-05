package com.google.android.gms.internal.p002firebaseauthapi;

import java.io.IOException;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@22.3.1 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
abstract class zzamb<T, B> {
    public abstract int zza(T t);

    public abstract B zza();

    public abstract T zza(T t, T t2);

    public abstract void zza(B b, int i, int i2);

    public abstract void zza(B b, int i, long j);

    public abstract void zza(B b, int i, zzahm zzahmVar);

    public abstract void zza(B b, int i, T t);

    public abstract void zza(T t, zzanb zzanbVar) throws IOException;

    public abstract boolean zza(zzald zzaldVar);

    public final boolean zza(B b, zzald zzaldVar) throws IOException {
        int iZzd = zzaldVar.zzd();
        int i = iZzd >>> 3;
        int i2 = iZzd & 7;
        if (i2 == 0) {
            zzb(b, i, zzaldVar.zzl());
            return true;
        }
        if (i2 == 1) {
            zza(b, i, zzaldVar.zzk());
            return true;
        }
        if (i2 == 2) {
            zza((Object) b, i, zzaldVar.zzp());
            return true;
        }
        if (i2 != 3) {
            if (i2 == 4) {
                return false;
            }
            if (i2 != 5) {
                throw zzajj.zza();
            }
            zza((Object) b, i, zzaldVar.zzf());
            return true;
        }
        B bZza = zza();
        int i3 = 4 | (i << 3);
        while (zzaldVar.zzc() != Integer.MAX_VALUE && zza((Object) bZza, zzaldVar)) {
        }
        if (i3 != zzaldVar.zzd()) {
            throw zzajj.zzb();
        }
        zza(b, i, zze(bZza));
        return true;
    }

    public abstract int zzb(T t);

    public abstract void zzb(B b, int i, long j);

    public abstract void zzb(T t, zzanb zzanbVar) throws IOException;

    public abstract void zzb(Object obj, B b);

    public abstract B zzc(Object obj);

    public abstract void zzc(Object obj, T t);

    public abstract T zzd(Object obj);

    public abstract T zze(B b);

    public abstract void zzf(Object obj);
}
