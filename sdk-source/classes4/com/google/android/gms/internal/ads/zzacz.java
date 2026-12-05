package com.google.android.gms.internal.ads;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.view.Choreographer;
import android.view.Surface;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzacz {
    private final Context zzb;

    @Nullable
    private zzacv zzc;
    private boolean zzd;

    @Nullable
    private Surface zze;
    private float zzg;
    private float zzh;
    private long zzk;
    private long zzl;
    private long zzm;
    private long zzn;
    private long zzo;
    private long zzp;
    private long zzq;
    private long zzr;
    private long zzs;
    private final zzabv zza = new zzabv();
    private float zzf = -1.0f;
    private float zzi = 1.0f;
    private int zzj = 0;

    public zzacz(Context context) {
        this.zzb = context;
    }

    private final void zzj() {
        this.zzm = 0L;
        this.zzq = -1L;
        this.zzn = -1L;
        this.zzk = 0L;
        this.zzl = 0L;
    }

    private final void zzk() {
        if (Build.VERSION.SDK_INT < 30 || this.zze == null) {
            return;
        }
        zzabv zzabvVar = this.zza;
        float fZzg = zzabvVar.zzc() ? zzabvVar.zzg() : this.zzf;
        float f = this.zzg;
        if (fZzg != f) {
            if (fZzg != -1.0f && f != -1.0f) {
                float f2 = 1.0f;
                if (zzabvVar.zzc() && zzabvVar.zze() >= 5000000000L) {
                    f2 = 0.1f;
                }
                if (Math.abs(fZzg - this.zzg) < f2) {
                    return;
                }
            } else if (fZzg == -1.0f && zzabvVar.zzd() < 30) {
                return;
            }
            this.zzg = fZzg;
            zzl(false);
        }
    }

    private final void zzl(boolean z) {
        Surface surface;
        if (Build.VERSION.SDK_INT < 30 || (surface = this.zze) == null || this.zzj == Integer.MIN_VALUE || !surface.isValid()) {
            return;
        }
        float f = 0.0f;
        if (this.zzd) {
            float f2 = this.zzg;
            if (f2 != -1.0f) {
                f = this.zzi * f2;
            }
        }
        if (z || this.zzh != f) {
            this.zzh = f;
            zzacu.zza(this.zze, f);
        }
    }

    private final void zzm() {
        Surface surface;
        if (Build.VERSION.SDK_INT < 30 || (surface = this.zze) == null || this.zzj == Integer.MIN_VALUE || this.zzh == 0.0f || !surface.isValid()) {
            return;
        }
        this.zzh = 0.0f;
        zzacu.zza(this.zze, 0.0f);
    }

    public final void zza(int i) {
        if (this.zzj == i) {
            return;
        }
        this.zzj = i;
        zzl(true);
    }

    public final void zzb() {
        this.zzd = true;
        zzj();
        DisplayManager displayManager = (DisplayManager) this.zzb.getSystemService("display");
        zzacv zzacyVar = null;
        if (displayManager != null) {
            try {
                Choreographer choreographer = Choreographer.getInstance();
                zzacyVar = Build.VERSION.SDK_INT >= 33 ? new zzacy(choreographer, displayManager, null) : new zzacw(choreographer, displayManager, null);
            } catch (RuntimeException e) {
                zzee.zzd("VideoFrameReleaseHelper", "Vsync sampling disabled due to platform error", e);
            }
        }
        this.zzc = zzacyVar;
        if (zzacyVar != null) {
            zzacyVar.zza();
        }
        zzl(false);
    }

    public final void zzc(@Nullable Surface surface) {
        if (this.zze == surface) {
            return;
        }
        zzm();
        this.zze = surface;
        zzl(true);
    }

    public final void zzd() {
        zzj();
    }

    public final void zze(float f) {
        this.zzi = f;
        zzl(false);
    }

    public final void zzf(float f) {
        this.zzf = f;
        this.zza.zza();
        zzk();
    }

    public final void zzg(long j) {
        long j2 = this.zzn;
        if (j2 != -1) {
            this.zzq = j2;
            this.zzr = this.zzo;
            this.zzs = this.zzp;
            this.zzk = this.zzl;
        }
        this.zzm++;
        this.zza.zzb(j * 1000);
        zzk();
    }

    public final void zzh() {
        this.zzd = false;
        zzacv zzacvVar = this.zzc;
        if (zzacvVar != null) {
            zzacvVar.zzb();
        }
        zzm();
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:40:0x00b7  */
    public final long zzi(long j, long j2) {
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        float f;
        long jZzf;
        if (this.zzq != -1) {
            zzabv zzabvVar = this.zza;
            if (zzabvVar.zzc()) {
                jZzf = zzabvVar.zzf() * (this.zzm - this.zzq);
                f = this.zzi;
            } else {
                long j8 = j2 - this.zzs;
                f = this.zzi;
                jZzf = j8 * 1000;
            }
            j3 = this.zzr + ((long) (jZzf / f));
            if (Math.abs(j - j3) > 20000000) {
                zzj();
                j3 = j;
            }
        } else {
            j3 = j;
        }
        this.zzn = this.zzm;
        this.zzo = j3;
        this.zzp = j2;
        zzacv zzacvVar = this.zzc;
        if (zzacvVar != null) {
            long j9 = zzacvVar.zzc;
            long j10 = this.zzc.zzd;
            if (j9 != -9223372036854775807L && j10 != -9223372036854775807L) {
                long j11 = j9 + (((j3 - j9) / j10) * j10);
                if (j3 <= j11) {
                    j4 = j11 - j10;
                } else {
                    j11 += j10;
                    j4 = j11;
                }
                long j12 = j10 / 2;
                long j13 = j11 - j3;
                long j14 = j3 - j4;
                long jAbs = Math.abs(j13 - j14);
                if (jAbs < j12) {
                    long j15 = j10 / 4;
                    j6 = 0;
                    j5 = j11;
                    if (jAbs < j15) {
                        long j16 = this.zzk;
                        if (j16 != 0) {
                            this.zzl = j16;
                            j6 = j16;
                        } else {
                            if (j13 < j14) {
                                j15 = -j15;
                            }
                            this.zzl = j15;
                            j6 = j15;
                        }
                    }
                    if (j13 + j6 < j14) {
                        j7 = j5;
                    } else {
                        j7 = j4;
                    }
                    return j7 - ((j10 * 80) / 100);
                }
                j5 = j11;
                j6 = this.zzk;
                this.zzl = j6;
                if (j13 + j6 < j14) {
                    j7 = j5;
                } else {
                    j7 = j4;
                }
                return j7 - ((j10 * 80) / 100);
            }
        }
        return j3;
    }
}
