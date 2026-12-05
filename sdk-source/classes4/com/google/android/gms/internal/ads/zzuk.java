package com.google.android.gms.internal.ads;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Bundle;
import android.view.Surface;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public interface zzuk {
    void zza(int i, int i2, int i3, long j, int i4);

    void zzb(int i, int i2, zzie zzieVar, long j, int i3);

    void zzc(int i, boolean z);

    void zzd(int i, long j);

    int zze();

    int zzf(MediaCodec.BufferInfo bufferInfo);

    MediaFormat zzg();

    @Nullable
    ByteBuffer zzh(int i);

    default void zzi(Runnable runnable) {
        runnable.run();
    }

    @Nullable
    ByteBuffer zzj(int i);

    void zzk();

    void zzl();

    default boolean zzm(zzuj zzujVar) {
        return false;
    }

    void zzn(Surface surface);

    @RequiresApi(35)
    void zzo();

    void zzp(Bundle bundle);

    void zzq(int i);

    @RequiresApi(31)
    void zzr(List list);
}
