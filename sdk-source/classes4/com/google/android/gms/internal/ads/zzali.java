package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
final class zzali implements zzalp {
    private final zzalo zza;
    private final long zzb;
    private final long zzc;
    private final zzalt zzd;
    private int zze;
    private long zzf;
    private long zzg;
    private long zzh;
    private long zzi;
    private long zzj;
    private long zzk;
    private long zzl;

    public zzali(zzalt zzaltVar, long j, long j2, long j3, long j4, boolean z) {
        zzgrc.zza(j >= 0 && j2 > j);
        this.zzd = zzaltVar;
        this.zzb = j;
        this.zzc = j2;
        if (j3 == j2 - j || z) {
            this.zzf = j4;
            this.zze = 4;
        } else {
            this.zze = 0;
        }
        this.zza = new zzalo();
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001e  */
    @Override // com.google.android.gms.internal.ads.zzalp
    public final long zza(zzaev zzaevVar) throws IOException {
        long jMax;
        int i = this.zze;
        if (i == 0) {
            long jZzn = zzaevVar.zzn();
            this.zzg = jZzn;
            this.zze = 1;
            long j = this.zzc - 65307;
            if (j > jZzn) {
                return j;
            }
        } else if (i != 1) {
            if (i == 2) {
                long j2 = this.zzi;
                long j3 = this.zzj;
                if (j2 == j3) {
                    jMax = -1;
                } else {
                    long jZzn2 = zzaevVar.zzn();
                    zzalo zzaloVar = this.zza;
                    if (zzaloVar.zzb(zzaevVar, j3)) {
                        zzaloVar.zzc(zzaevVar, false);
                        zzaevVar.zzl();
                        long j4 = this.zzh;
                        long j5 = zzaloVar.zzb;
                        long j6 = j4 - j5;
                        int i2 = zzaloVar.zzd + zzaloVar.zze;
                        if (j6 < 0 || j6 >= 72000) {
                            if (j6 < 0) {
                                this.zzj = jZzn2;
                                this.zzl = j5;
                            } else {
                                this.zzi = ((long) i2) + zzaevVar.zzn();
                                this.zzk = j5;
                            }
                            long j7 = this.zzj;
                            long j8 = this.zzi;
                            long j9 = j7 - j8;
                            if (j9 < 100000) {
                                this.zzj = j8;
                                jMax = j8;
                            } else {
                                long j10 = i2;
                                long j11 = j6 <= 0 ? 2L : 1L;
                                String str = zzfj.zza;
                                jMax = Math.max(j8, Math.min((zzaevVar.zzn() - (j10 * j11)) + ((j6 * j9) / (this.zzl - this.zzk)), j7 - 1));
                            }
                        } else {
                            jMax = -1;
                        }
                    } else {
                        jMax = this.zzi;
                        if (jMax == jZzn2) {
                            throw new IOException("No ogg page can be found.");
                        }
                    }
                }
                if (jMax != -1) {
                    return jMax;
                }
                this.zze = 3;
            } else if (i != 3) {
                return -1L;
            }
            while (true) {
                zzalo zzaloVar2 = this.zza;
                zzaloVar2.zzb(zzaevVar, -1L);
                zzaloVar2.zzc(zzaevVar, false);
                if (zzaloVar2.zzb > this.zzh) {
                    zzaevVar.zzl();
                    this.zze = 4;
                    return -(this.zzk + 2);
                }
                zzaevVar.zzf(zzaloVar2.zzd + zzaloVar2.zze);
                this.zzi = zzaevVar.zzn();
                this.zzk = zzaloVar2.zzb;
            }
        }
        zzalo zzaloVar3 = this.zza;
        zzaloVar3.zza();
        if (!zzaloVar3.zzb(zzaevVar, -1L)) {
            throw new EOFException();
        }
        zzaloVar3.zzc(zzaevVar, false);
        zzaevVar.zzf(zzaloVar3.zzd + zzaloVar3.zze);
        long j12 = zzaloVar3.zzb;
        while ((zzaloVar3.zza & 4) != 4 && zzaloVar3.zzb(zzaevVar, -1L) && zzaevVar.zzn() < this.zzc && zzaloVar3.zzc(zzaevVar, true) && zzaey.zzd(zzaevVar, zzaloVar3.zzd + zzaloVar3.zze)) {
            j12 = zzaloVar3.zzb;
        }
        this.zzf = j12;
        this.zze = 4;
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.ads.zzalp
    public final void zzb(long j) {
        long j2 = this.zzf - 1;
        String str = zzfj.zza;
        this.zzh = Math.max(0L, Math.min(j, j2));
        this.zze = 2;
        this.zzi = this.zzb;
        this.zzj = this.zzc;
        this.zzk = 0L;
        this.zzl = this.zzf;
    }

    @Override // com.google.android.gms.internal.ads.zzalp
    @Nullable
    public final /* bridge */ /* synthetic */ zzafy zzc() {
        byte[] bArr = null;
        if (this.zzf != 0) {
            return new zzalh(this, bArr);
        }
        return null;
    }

    public final /* synthetic */ long zzd() {
        return this.zzb;
    }

    public final /* synthetic */ long zze() {
        return this.zzc;
    }

    public final /* synthetic */ zzalt zzf() {
        return this.zzd;
    }

    public final /* synthetic */ long zzg() {
        return this.zzf;
    }
}
