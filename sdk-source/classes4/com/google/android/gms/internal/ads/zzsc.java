package com.google.android.gms.internal.ads;

import android.media.AudioTrack;
import android.os.Handler;
import androidx.annotation.RequiresApi;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
@RequiresApi(29)
final class zzsc {
    final /* synthetic */ zzsd zza;
    private final Handler zzb;
    private final AudioTrack.StreamEventCallback zzc;

    public /* synthetic */ zzsc(zzsd zzsdVar, byte[] bArr) {
        Objects.requireNonNull(zzsdVar);
        this.zza = zzsdVar;
        final Handler handlerZzc = zzfj.zzc(null);
        this.zzb = handlerZzc;
        zzsa zzsaVar = new zzsa(this);
        this.zzc = zzsaVar;
        Objects.requireNonNull(handlerZzc);
        androidx.media3.exoplayer.audio.h0.a(zzsdVar.zzr(), new Executor() { // from class: com.google.android.gms.internal.ads.zzsb
            @Override // java.util.concurrent.Executor
            public final /* synthetic */ void execute(Runnable runnable) {
                handlerZzc.post(runnable);
            }
        }, zzsaVar);
    }

    public final /* synthetic */ void zza() {
        androidx.media3.exoplayer.audio.g0.a(this.zza.zzr(), this.zzc);
        this.zzb.removeCallbacksAndMessages(null);
    }
}
