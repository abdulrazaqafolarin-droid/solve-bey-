package com.google.android.gms.internal.ads;

import android.media.AudioDeviceInfo;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public interface zzrj {
    void zzA();

    void zzB();

    void zza(zzrg zzrgVar);

    boolean zzd(zzv zzvVar);

    int zze(zzv zzvVar);

    default zzpz zzf(zzv zzvVar) {
        throw null;
    }

    long zzg(boolean z);

    void zzh(zzv zzvVar, int i, @Nullable int[] iArr) throws zzre;

    void zzi();

    void zzj();

    boolean zzk(ByteBuffer byteBuffer, long j, int i) throws zzri, zzrf;

    void zzl() throws zzri;

    boolean zzm();

    boolean zzn();

    void zzo(zzav zzavVar);

    zzav zzp();

    void zzq(boolean z);

    void zzr(zzd zzdVar);

    void zzs(int i);

    void zzt(zze zzeVar);

    long zzw();

    void zzy(float f);

    void zzz();

    default void zzC() {
    }

    default void zzb(@Nullable zzpq zzpqVar) {
    }

    default void zzc(zzdn zzdnVar) {
    }

    default void zzu(@Nullable AudioDeviceInfo audioDeviceInfo) {
    }

    default void zzv(int i) {
    }

    @RequiresApi(29)
    default void zzx(int i, int i2) {
    }
}
