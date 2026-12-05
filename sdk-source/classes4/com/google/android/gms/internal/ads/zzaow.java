package com.google.android.gms.internal.ads;

import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.util.Collections;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzaow implements zzaon {
    private final zzapq zza;
    private String zzb;
    private zzagh zzc;
    private zzaov zzd;
    private boolean zze;
    private long zzl;
    private final boolean[] zzf = new boolean[3];
    private final zzape zzg = new zzape(32, UserVerificationMethods.USER_VERIFY_PATTERN);
    private final zzape zzh = new zzape(33, UserVerificationMethods.USER_VERIFY_PATTERN);
    private final zzape zzi = new zzape(34, UserVerificationMethods.USER_VERIFY_PATTERN);
    private final zzape zzj = new zzape(39, UserVerificationMethods.USER_VERIFY_PATTERN);
    private final zzape zzk = new zzape(40, UserVerificationMethods.USER_VERIFY_PATTERN);
    private long zzm = -9223372036854775807L;
    private final zzer zzn = new zzer();

    public zzaow(zzapq zzapqVar, String str) {
        this.zza = zzapqVar;
    }

    @RequiresNonNull({"sampleReader"})
    private final void zzf(long j, int i, int i2, long j2) {
        this.zzd.zzb(j, i, i2, j2, this.zze);
        if (!this.zze) {
            this.zzg.zzc(i2);
            this.zzh.zzc(i2);
            this.zzi.zzc(i2);
        }
        this.zzj.zzc(i2);
        this.zzk.zzc(i2);
    }

    @RequiresNonNull({"sampleReader"})
    private final void zzg(byte[] bArr, int i, int i2) {
        this.zzd.zzc(bArr, i, i2);
        if (!this.zze) {
            this.zzg.zzd(bArr, i, i2);
            this.zzh.zzd(bArr, i, i2);
            this.zzi.zzd(bArr, i, i2);
        }
        this.zzj.zzd(bArr, i, i2);
        this.zzk.zzd(bArr, i, i2);
    }

    @RequiresNonNull({"output", "sampleReader"})
    private final void zzh(long j, int i, int i2, long j2) {
        this.zzd.zzd(j, i, this.zze);
        if (!this.zze) {
            zzape zzapeVar = this.zzg;
            zzapeVar.zze(i2);
            zzape zzapeVar2 = this.zzh;
            zzapeVar2.zze(i2);
            zzape zzapeVar3 = this.zzi;
            zzapeVar3.zze(i2);
            if (zzapeVar.zzb() && zzapeVar2.zzb() && zzapeVar3.zzb()) {
                String str = this.zzb;
                int i3 = zzapeVar.zzb;
                byte[] bArr = new byte[zzapeVar2.zzb + i3 + zzapeVar3.zzb];
                System.arraycopy(zzapeVar.zza, 0, bArr, 0, i3);
                System.arraycopy(zzapeVar2.zza, 0, bArr, zzapeVar.zzb, zzapeVar2.zzb);
                System.arraycopy(zzapeVar3.zza, 0, bArr, zzapeVar.zzb + zzapeVar2.zzb, zzapeVar3.zzb);
                String strZzb = null;
                zzgg zzggVarZzg = zzgm.zzg(zzapeVar2.zza, 3, zzapeVar2.zzb, null);
                zzgb zzgbVar = zzggVarZzg.zzb;
                if (zzgbVar != null) {
                    int i4 = zzgbVar.zzf;
                    int[] iArr = zzgbVar.zze;
                    int i5 = zzgbVar.zzd;
                    strZzb = zzdo.zzb(zzgbVar.zza, zzgbVar.zzb, zzgbVar.zzc, i5, iArr, i4);
                }
                zzt zztVar = new zzt();
                zztVar.zza(str);
                zztVar.zzl("video/mp2t");
                zztVar.zzm("video/hevc");
                zztVar.zzj(strZzb);
                zztVar.zzt(zzggVarZzg.zze);
                zztVar.zzu(zzggVarZzg.zzf);
                zztVar.zzv(zzggVarZzg.zzg);
                zztVar.zzw(zzggVarZzg.zzh);
                zzh zzhVar = new zzh();
                zzhVar.zza(zzggVarZzg.zzk);
                zzhVar.zzb(zzggVarZzg.zzl);
                zzhVar.zzc(zzggVarZzg.zzm);
                zzhVar.zze(zzggVarZzg.zzc + 8);
                zzhVar.zzf(zzggVarZzg.zzd + 8);
                zztVar.zzC(zzhVar.zzg());
                zztVar.zzz(zzggVarZzg.zzi);
                zztVar.zzo(zzggVarZzg.zzj);
                zztVar.zzD(zzggVarZzg.zza + 1);
                zztVar.zzp(Collections.singletonList(bArr));
                zzv zzvVarZzM = zztVar.zzM();
                this.zzc.zzz(zzvVarZzM);
                int i6 = zzvVarZzM.zzq;
                zzgrc.zzi(i6 != -1);
                this.zza.zzb(i6);
                this.zze = true;
            }
        }
        zzape zzapeVar4 = this.zzj;
        if (zzapeVar4.zze(i2)) {
            int iZza = zzgm.zza(zzapeVar4.zza, zzapeVar4.zzb);
            zzer zzerVar = this.zzn;
            zzerVar.zzb(zzapeVar4.zza, iZza);
            zzerVar.zzk(5);
            this.zza.zzc(j2, zzerVar);
        }
        zzape zzapeVar5 = this.zzk;
        if (zzapeVar5.zze(i2)) {
            int iZza2 = zzgm.zza(zzapeVar5.zza, zzapeVar5.zzb);
            zzer zzerVar2 = this.zzn;
            zzerVar2.zzb(zzapeVar5.zza, iZza2);
            zzerVar2.zzk(5);
            this.zza.zzc(j2, zzerVar2);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaon
    public final void zza() {
        this.zzl = 0L;
        this.zzm = -9223372036854775807L;
        zzgm.zzj(this.zzf);
        this.zzg.zza();
        this.zzh.zza();
        this.zzi.zza();
        this.zzj.zza();
        this.zzk.zza();
        this.zza.zze();
        zzaov zzaovVar = this.zzd;
        if (zzaovVar != null) {
            zzaovVar.zza();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaon
    public final void zzb(zzaex zzaexVar, zzaqb zzaqbVar) {
        zzaqbVar.zza();
        this.zzb = zzaqbVar.zzc();
        zzagh zzaghVarZzu = zzaexVar.zzu(zzaqbVar.zzb(), 2);
        this.zzc = zzaghVarZzu;
        this.zzd = new zzaov(zzaghVarZzu);
        this.zza.zza(zzaexVar, zzaqbVar);
    }

    @Override // com.google.android.gms.internal.ads.zzaon
    public final void zzc(long j, int i) {
        this.zzm = j;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x004d  */
    @Override // com.google.android.gms.internal.ads.zzaon
    public final void zzd(zzer zzerVar) {
        int i;
        int i2;
        this.zzc.getClass();
        String str = zzfj.zza;
        while (zzerVar.zzd() > 0) {
            int iZzg = zzerVar.zzg();
            int iZze = zzerVar.zze();
            byte[] bArrZzi = zzerVar.zzi();
            this.zzl += (long) zzerVar.zzd();
            this.zzc.zzc(zzerVar, zzerVar.zzd());
            while (iZzg < iZze) {
                int iZzi = zzgm.zzi(bArrZzi, iZzg, iZze, this.zzf);
                if (iZzi == iZze) {
                    zzg(bArrZzi, iZzg, iZze);
                    return;
                }
                int i3 = bArrZzi[iZzi + 3] & 126;
                if (iZzi > 0) {
                    int i4 = iZzi - 1;
                    if (bArrZzi[i4] == 0) {
                        i2 = 4;
                        i = i4;
                    } else {
                        i = iZzi;
                        i2 = 3;
                    }
                } else {
                    i = iZzi;
                    i2 = 3;
                }
                int i5 = i - iZzg;
                if (i5 > 0) {
                    zzg(bArrZzi, iZzg, i);
                }
                int i6 = iZze - i;
                long j = this.zzl - ((long) i6);
                zzh(j, i6, i5 < 0 ? -i5 : 0, this.zzm);
                zzf(j, i6, i3 >> 1, this.zzm);
                iZzg = i + i2;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaon
    public final void zze(boolean z) {
        this.zzc.getClass();
        String str = zzfj.zza;
        if (z) {
            this.zza.zzd();
            zzh(this.zzl, 0, 0, this.zzm);
            zzf(this.zzl, 0, 48, this.zzm);
        }
    }
}
