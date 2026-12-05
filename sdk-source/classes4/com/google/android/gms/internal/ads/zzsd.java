package com.google.android.gms.internal.ads;

import android.media.AudioDeviceInfo;
import android.media.AudioTrack;
import android.media.metrics.LogSessionId;
import android.os.Build;
import android.os.Handler;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import androidx.media3.exoplayer.e1;
import java.nio.ByteBuffer;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzsd implements zzqc {
    private static final Object zza = new Object();

    @Nullable
    @GuardedBy("releaseExecutorLock")
    private static ScheduledExecutorService zzb;

    @GuardedBy("releaseExecutorLock")
    private static int zzc;
    private final AudioTrack zzd;
    private final zzql zze;

    @Nullable
    private zzru zzf;
    private final zzsk zzg;
    private final boolean zzh;
    private final int zzi;

    @Nullable
    private final zzsc zzj;
    private final zzed zzk;
    private boolean zzl;
    private long zzm;
    private long zzn;
    private int zzo;
    private int zzp;
    private boolean zzq;

    @Nullable
    private final zzsh zzr;

    /* JADX WARN: Multi-variable type inference failed */
    public zzsd(AudioTrack audioTrack, zzql zzqlVar, @Nullable zzsh zzshVar, zzdn zzdnVar) {
        this.zzd = audioTrack;
        this.zze = zzqlVar;
        this.zzr = zzshVar;
        zzed zzedVar = new zzed(Thread.currentThread());
        this.zzk = zzedVar;
        zzedVar.zzg(false);
        boolean zZzA = zzfj.zzA(zzqlVar.zza);
        this.zzh = zZzA;
        if (zZzA) {
            this.zzi = zzfj.zzD(zzqlVar.zza) * Integer.bitCount(zzqlVar.zzc);
        } else {
            this.zzi = -1;
        }
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        this.zzg = new zzsk(new zzrw(this, null), zzdnVar, audioTrack, zzqlVar.zza, this.zzi, zzqlVar.zze);
        if (zzshVar != null) {
            this.zzf = new zzru(audioTrack, zzshVar, objArr2 == true ? 1 : 0);
        }
        this.zzj = zzg() ? new zzsc(this, objArr == true ? 1 : 0) : null;
    }

    public static /* synthetic */ void zzp(AudioTrack audioTrack, Handler handler, final zzed zzedVar) {
        try {
            audioTrack.flush();
            audioTrack.release();
            if (handler.getLooper().getThread().isAlive()) {
                handler.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzro
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        zzrm zzrmVar = zzrm.zza;
                        zzed zzedVar2 = zzedVar;
                        zzedVar2.zzd(-1, zzrmVar);
                        zzedVar2.zze();
                    }
                });
            }
            synchronized (zza) {
                try {
                    int i = zzc - 1;
                    zzc = i;
                    if (i == 0) {
                        ScheduledExecutorService scheduledExecutorService = zzb;
                        if (scheduledExecutorService == null) {
                            throw null;
                        }
                        scheduledExecutorService.shutdown();
                        zzb = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            if (handler.getLooper().getThread().isAlive()) {
                handler.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzrp
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        zzrm zzrmVar = zzrm.zza;
                        zzed zzedVar2 = zzedVar;
                        zzedVar2.zzd(-1, zzrmVar);
                        zzedVar2.zze();
                    }
                });
            }
            synchronized (zza) {
                try {
                    int i2 = zzc - 1;
                    zzc = i2;
                    if (i2 == 0) {
                        ScheduledExecutorService scheduledExecutorService2 = zzb;
                        if (scheduledExecutorService2 == null) {
                            throw null;
                        }
                        scheduledExecutorService2.shutdown();
                        zzb = null;
                    }
                    throw th2;
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zzt, reason: merged with bridge method [inline-methods] */
    public final long zzq() {
        if (!this.zzh) {
            return this.zzn;
        }
        long j = this.zzm;
        int i = this.zzi;
        String str = zzfj.zza;
        long j2 = i;
        return ((j + j2) - 1) / j2;
    }

    @Override // com.google.android.gms.internal.ads.zzqc
    public final void zza() {
        this.zzg.zzb();
        if (!this.zzl || zzg()) {
            this.zzd.play();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzqc
    public final void zzb() {
        this.zzg.zzf();
        if (!this.zzl || zzg()) {
            this.zzd.pause();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzqc
    public final boolean zzc(ByteBuffer byteBuffer, int i, long j) throws zzqb {
        zzsh zzshVar;
        boolean z = this.zzh;
        if (!z && this.zzo == 0) {
            this.zzo = zzsw.zzD(this.zze.zza, byteBuffer);
        }
        zzq();
        int underrunCount = this.zzd.getUnderrunCount();
        int i2 = this.zzp;
        this.zzp = underrunCount;
        if (underrunCount > i2) {
            zzed zzedVar = this.zzk;
            zzedVar.zzd(-1, zzrn.zza);
            zzedVar.zze();
        }
        int iRemaining = byteBuffer.remaining();
        boolean z2 = true;
        int iWrite = this.zzd.write(byteBuffer, byteBuffer.remaining(), 1);
        if (iWrite >= 0) {
            z2 = iWrite == iRemaining;
            if (z) {
                this.zzm += (long) iWrite;
            } else if (z2) {
                this.zzn += ((long) this.zzo) * ((long) i);
            }
            return z2;
        }
        if (iWrite != -6 && iWrite != -32) {
            z2 = false;
        }
        if (z2 && (zzshVar = this.zzr) != null) {
            zzsi zzsiVar = zzshVar.zza;
            if (zzsiVar.zzi() != null) {
                zzps zzpsVar = zzps.zza;
                zzsiVar.zzh(zzpsVar);
                zzsiVar.zzi().zza(zzpsVar);
            }
        }
        throw new zzqb(iWrite, z2);
    }

    @Override // com.google.android.gms.internal.ads.zzqc
    public final void zzd() {
        if (this.zzl) {
            return;
        }
        this.zzl = true;
        this.zzg.zze(zzq());
        this.zzd.stop();
    }

    @Override // com.google.android.gms.internal.ads.zzqc
    public final void zze() {
        if (this.zzg.zzc()) {
            this.zzd.pause();
        }
        if (Build.VERSION.SDK_INT >= 29 && zzg()) {
            zzsc zzscVar = this.zzj;
            zzscVar.getClass();
            zzscVar.zza();
        }
        zzru zzruVar = this.zzf;
        if (zzruVar != null) {
            zzruVar.zzd();
            this.zzf = null;
        }
        final AudioTrack audioTrack = this.zzd;
        final zzed zzedVar = this.zzk;
        final Handler handlerZzc = zzfj.zzc(null);
        synchronized (zza) {
            try {
                if (zzb == null) {
                    zzb = zzfj.zzg("ExoPlayer:AudioTrackReleaseThread");
                }
                zzc++;
                zzb.schedule(new Runnable() { // from class: com.google.android.gms.internal.ads.zzrq
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        zzsd.zzp(audioTrack, handlerZzc, zzedVar);
                    }
                }, 20L, TimeUnit.MILLISECONDS);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzqc
    public final void zzf(float f) {
        this.zzd.setVolume(f);
    }

    @Override // com.google.android.gms.internal.ads.zzqc
    public final boolean zzg() {
        return Build.VERSION.SDK_INT >= 29 && androidx.media3.exoplayer.audio.x.a(this.zzd);
    }

    @Override // com.google.android.gms.internal.ads.zzqc
    public final int zzh() {
        return this.zzd.getAudioSessionId();
    }

    @Override // com.google.android.gms.internal.ads.zzqc
    public final int zzi() {
        return this.zzd.getSampleRate();
    }

    @Override // com.google.android.gms.internal.ads.zzqc
    public final long zzj() {
        return this.zzd.getBufferSizeInFrames();
    }

    @Override // com.google.android.gms.internal.ads.zzqc
    public final long zzk() {
        return this.zzg.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzqc
    public final boolean zzl() {
        return this.zzg.zzd(zzq());
    }

    @Override // com.google.android.gms.internal.ads.zzqc
    public final void zzm(zzqa zzqaVar) {
        this.zzk.zzb(zzqaVar);
    }

    @Override // com.google.android.gms.internal.ads.zzqc
    public final void zzn(zzpq zzpqVar) {
        if (Build.VERSION.SDK_INT < 31) {
            return;
        }
        LogSessionId logSessionIdZza = zzpqVar.zza();
        if (androidx.media3.exoplayer.audio.c0.a(logSessionIdZza, e1.a())) {
            return;
        }
        androidx.media3.exoplayer.audio.d0.a(this.zzd, logSessionIdZza);
    }

    @Override // com.google.android.gms.internal.ads.zzqc
    public final void zzo(@Nullable AudioDeviceInfo audioDeviceInfo) {
        this.zzd.setPreferredDevice(audioDeviceInfo);
    }

    public final /* synthetic */ AudioTrack zzr() {
        return this.zzd;
    }

    public final /* synthetic */ zzed zzs() {
        return this.zzk;
    }
}
