package com.google.android.gms.internal.ads;

import android.util.Pair;
import androidx.annotation.Nullable;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzwf extends zzyp {
    private final boolean zzb;
    private final zzbe zzc;
    private final zzbd zzd;
    private zzwd zze;

    @Nullable
    private zzwc zzf;
    private boolean zzg;
    private boolean zzh;
    private boolean zzi;

    public zzwf(zzwm zzwmVar, boolean z) {
        boolean z2;
        super(zzwmVar);
        if (z) {
            zzwmVar.zzI();
            z2 = true;
        } else {
            z2 = false;
        }
        this.zzb = z2;
        this.zzc = new zzbe();
        this.zzd = new zzbd();
        zzwmVar.zzH();
        this.zze = zzwd.zzp(zzwmVar.zzJ());
    }

    private final Object zzK(Object obj) {
        return (this.zze.zzs() == null || !obj.equals(zzwd.zzc)) ? obj : this.zze.zzs();
    }

    @RequiresNonNull({"unpreparedMaskingMediaPeriod"})
    private final boolean zzL(long j) {
        zzwc zzwcVar = this.zzf;
        int iZze = this.zze.zze(zzwcVar.zza.zza);
        if (iZze == -1) {
            return false;
        }
        zzwd zzwdVar = this.zze;
        zzbd zzbdVar = this.zzd;
        zzwdVar.zzd(iZze, zzbdVar, false);
        long j2 = zzbdVar.zzd;
        if (j2 != -9223372036854775807L && j >= j2) {
            j = Math.max(0L, j2 - 1);
        }
        zzwcVar.zzo(j);
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzwm
    public final void zzA(zzak zzakVar) {
        if (this.zzi) {
            this.zze = this.zze.zzr(new zzyl(this.zze.zzb, zzakVar));
        } else {
            this.zze = zzwd.zzp(zzakVar);
        }
        ((zzyp) this).zza.zzA(zzakVar);
    }

    @Override // com.google.android.gms.internal.ads.zzyp
    public final void zzB() {
        if (this.zzb) {
            return;
        }
        this.zzg = true;
        zzv(null, ((zzyp) this).zza);
    }

    @Override // com.google.android.gms.internal.ads.zzyp, com.google.android.gms.internal.ads.zzwm
    /* JADX INFO: renamed from: zzC, reason: merged with bridge method [inline-methods] */
    public final zzwc zzG(zzwk zzwkVar, zzaan zzaanVar, long j) {
        zzwc zzwcVar = new zzwc(zzwkVar, zzaanVar, j);
        zzwcVar.zzr(((zzyp) this).zza);
        if (this.zzh) {
            zzwcVar.zzt(zzwkVar.zza(zzK(zzwkVar.zza)));
        } else {
            this.zzf = zzwcVar;
            if (!this.zzg) {
                this.zzg = true;
                zzv(null, ((zzyp) this).zza);
            }
        }
        return zzwcVar;
    }

    @Override // com.google.android.gms.internal.ads.zzyp, com.google.android.gms.internal.ads.zzwm
    public final void zzD(zzwi zzwiVar) {
        ((zzwc) zzwiVar).zzu();
        if (zzwiVar == this.zzf) {
            this.zzf = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x005d  */
    @Override // com.google.android.gms.internal.ads.zzyp
    public final void zzE(zzbf zzbfVar) {
        long jZza;
        zzwk zzwkVarZza = null;
        if (this.zzh) {
            this.zze = this.zze.zzr(zzbfVar);
            zzwc zzwcVar = this.zzf;
            if (zzwcVar != null) {
                zzL(zzwcVar.zzq());
            }
        } else if (zzbfVar.zzg()) {
            this.zze = this.zzi ? this.zze.zzr(zzbfVar) : zzwd.zzq(zzbfVar, zzbe.zza, zzwd.zzc);
        } else {
            zzbe zzbeVar = this.zzc;
            zzbfVar.zzb(0, zzbeVar, 0L);
            Object obj = zzbeVar.zzb;
            zzwc zzwcVar2 = this.zzf;
            if (zzwcVar2 != null) {
                jZza = zzwcVar2.zza();
                this.zze.zzo(zzwcVar2.zza.zza, this.zzd);
                this.zze.zzb(0, zzbeVar, 0L);
                if (jZza == 0) {
                    jZza = 0;
                }
            } else {
                jZza = 0;
            }
            Pair pairZzm = zzbfVar.zzm(zzbeVar, this.zzd, 0, jZza);
            Object obj2 = pairZzm.first;
            long jLongValue = ((Long) pairZzm.second).longValue();
            this.zze = this.zzi ? this.zze.zzr(zzbfVar) : zzwd.zzq(zzbfVar, obj, obj2);
            zzwc zzwcVar3 = this.zzf;
            if (zzwcVar3 != null && zzL(jLongValue)) {
                zzwk zzwkVar = zzwcVar3.zza;
                zzwkVarZza = zzwkVar.zza(zzK(zzwkVar.zza));
            }
        }
        this.zzi = true;
        this.zzh = true;
        zze(this.zze);
        if (zzwkVarZza != null) {
            zzwc zzwcVar4 = this.zzf;
            zzwcVar4.getClass();
            zzwcVar4.zzt(zzwkVarZza);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzyp
    @Nullable
    public final zzwk zzF(zzwk zzwkVar) {
        Object objZzs = this.zze.zzs();
        Object obj = zzwkVar.zza;
        if (objZzs != null && this.zze.zzs().equals(obj)) {
            obj = zzwd.zzc;
        }
        return zzwkVar.zza(obj);
    }

    @Override // com.google.android.gms.internal.ads.zzvs, com.google.android.gms.internal.ads.zzvj
    public final void zzd() {
        this.zzh = false;
        this.zzg = false;
        super.zzd();
    }

    public final zzbf zzz() {
        return this.zze;
    }
}
