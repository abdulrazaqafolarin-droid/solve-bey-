package com.google.android.gms.internal.measurement;

import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.5.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
abstract class zzma<T, B> {
    public abstract int zza(T t);

    public abstract B zza();

    public abstract T zza(T t, T t2);

    public abstract void zza(B b, int i, int i2);

    public abstract void zza(B b, int i, long j);

    public abstract void zza(B b, int i, zzhm zzhmVar);

    public abstract void zza(B b, int i, T t);

    public abstract void zza(T t, zzmw zzmwVar) throws IOException;

    public abstract boolean zza(zzlc zzlcVar);

    public final boolean zza(B b, zzlc zzlcVar) throws IOException {
        int iZzd = zzlcVar.zzd();
        int i = iZzd >>> 3;
        int i2 = iZzd & 7;
        if (i2 == 0) {
            zzb(b, i, zzlcVar.zzl());
            return true;
        }
        if (i2 == 1) {
            zza(b, i, zzlcVar.zzk());
            return true;
        }
        if (i2 == 2) {
            zza((Object) b, i, zzlcVar.zzp());
            return true;
        }
        if (i2 != 3) {
            if (i2 == 4) {
                return false;
            }
            if (i2 != 5) {
                throw zzji.zza();
            }
            zza((Object) b, i, zzlcVar.zzf());
            return true;
        }
        B bZza = zza();
        int i3 = 4 | (i << 3);
        while (zzlcVar.zzc() != Integer.MAX_VALUE && zza((Object) bZza, zzlcVar)) {
        }
        if (i3 != zzlcVar.zzd()) {
            throw zzji.zzb();
        }
        zza(b, i, zze(bZza));
        return true;
    }

    public abstract int zzb(T t);

    public abstract void zzb(B b, int i, long j);

    public abstract void zzb(T t, zzmw zzmwVar) throws IOException;

    public abstract void zzb(Object obj, B b);

    public abstract B zzc(Object obj);

    public abstract void zzc(Object obj, T t);

    public abstract T zzd(Object obj);

    public abstract T zze(B b);

    public abstract void zzf(Object obj);
}
