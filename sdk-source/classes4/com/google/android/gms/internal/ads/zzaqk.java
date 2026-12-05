package com.google.android.gms.internal.ads;

import android.util.Pair;
import java.io.IOException;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzaqk implements zzaeu {
    private zzaex zza;
    private zzagh zzb;
    private zzaqh zze;
    private int zzc = 0;
    private long zzd = -1;
    private int zzf = -1;
    private long zzg = -1;

    static {
        int i = zzaqj.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzaeu
    public final boolean zza(zzaev zzaevVar) throws IOException {
        return zzaqn.zza(zzaevVar);
    }

    @Override // com.google.android.gms.internal.ads.zzaeu
    public final void zzc(zzaex zzaexVar) {
        this.zza = zzaexVar;
        this.zzb = zzaexVar.zzu(0, 1);
        zzaexVar.zzv();
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0108  */
    @Override // com.google.android.gms.internal.ads.zzaeu
    public final int zzd(zzaev zzaevVar, zzafv zzafvVar) throws IOException {
        int i;
        this.zzb.getClass();
        String str = zzfj.zza;
        int i2 = this.zzc;
        int iZzz = 4;
        if (i2 == 0) {
            zzgrc.zzi(zzaevVar.zzn() == 0);
            int i3 = this.zzf;
            if (i3 != -1) {
                zzaevVar.zzf(i3);
                this.zzc = 4;
            } else {
                if (!zzaqn.zza(zzaevVar)) {
                    throw zzat.zzb("Unsupported or unrecognized wav file type.", null);
                }
                zzaevVar.zzf((int) (zzaevVar.zzm() - zzaevVar.zzn()));
                this.zzc = 1;
            }
            return 0;
        }
        long jZzE = -1;
        if (i2 == 1) {
            int i4 = zzaqn.zza;
            zzer zzerVar = new zzer(8);
            zzaqm zzaqmVarZza = zzaqm.zza(zzaevVar, zzerVar);
            if (zzaqmVarZza.zza != 1685272116) {
                zzaevVar.zzl();
            } else {
                zzaevVar.zzk(8);
                zzerVar.zzh(0);
                zzaevVar.zzi(zzerVar.zzi(), 0, 8);
                jZzE = zzerVar.zzE();
                zzaevVar.zzf(((int) zzaqmVarZza.zzb) + 8);
            }
            this.zzd = jZzE;
            this.zzc = 2;
            return 0;
        }
        if (i2 == 2) {
            zzaql zzaqlVarZzb = zzaqn.zzb(zzaevVar);
            int i5 = zzaqlVarZzb.zza;
            if (i5 == 17) {
                this.zze = new zzaqg(this.zza, this.zzb, zzaqlVarZzb);
            } else if (i5 == 6) {
                this.zze = new zzaqi(this.zza, this.zzb, zzaqlVarZzb, "audio/g711-alaw", -1);
            } else if (i5 == 7) {
                this.zze = new zzaqi(this.zza, this.zzb, zzaqlVarZzb, "audio/g711-mlaw", -1);
            } else {
                int i6 = zzaqlVarZzb.zze;
                if (i5 == 1) {
                    iZzz = zzfj.zzz(i6, ByteOrder.LITTLE_ENDIAN);
                    i = iZzz;
                } else {
                    if (i5 != 3) {
                        if (i5 == 65534) {
                            iZzz = zzfj.zzz(i6, ByteOrder.LITTLE_ENDIAN);
                            i = iZzz;
                        }
                    } else if (i6 == 32) {
                        i = iZzz;
                    }
                    i = 0;
                }
                if (i == 0) {
                    StringBuilder sb = new StringBuilder(String.valueOf(i5).length() + 29);
                    sb.append("Unsupported WAV format type: ");
                    sb.append(i5);
                    throw zzat.zzc(sb.toString());
                }
                this.zze = new zzaqi(this.zza, this.zzb, zzaqlVarZzb, "audio/raw", i);
            }
            this.zzc = 3;
            return 0;
        }
        if (i2 != 3) {
            zzgrc.zzi(this.zzg != -1);
            long jZzn = this.zzg - zzaevVar.zzn();
            zzaqh zzaqhVar = this.zze;
            zzaqhVar.getClass();
            return zzaqhVar.zzc(zzaevVar, jZzn) ? -1 : 0;
        }
        Pair pairZzc = zzaqn.zzc(zzaevVar);
        this.zzf = ((Long) pairZzc.first).intValue();
        long jLongValue = ((Long) pairZzc.second).longValue();
        long j = this.zzd;
        if (j != -1 && jLongValue == 4294967295L) {
            jLongValue = j;
        }
        long j2 = ((long) this.zzf) + jLongValue;
        this.zzg = j2;
        long jZzo = zzaevVar.zzo();
        if (jZzo != -1 && j2 > jZzo) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(j2).length() + 29 + String.valueOf(jZzo).length());
            sb2.append("Data exceeds input length: ");
            sb2.append(j2);
            sb2.append(", ");
            sb2.append(jZzo);
            zzee.zzc("WavExtractor", sb2.toString());
            this.zzg = jZzo;
            j2 = jZzo;
        }
        zzaqh zzaqhVar2 = this.zze;
        zzaqhVar2.getClass();
        zzaqhVar2.zzb(this.zzf, j2);
        this.zzc = 4;
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzaeu
    public final void zze(long j, long j2) {
        this.zzc = j == 0 ? 0 : 4;
        zzaqh zzaqhVar = this.zze;
        if (zzaqhVar != null) {
            zzaqhVar.zza(j2);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaeu
    public final void zzf() {
    }
}
