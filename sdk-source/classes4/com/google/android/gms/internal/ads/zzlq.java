package com.google.android.gms.internal.ads;

import android.util.Pair;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
final class zzlq {
    private final zzmx zzc;
    private final zzdx zzd;
    private long zze;
    private int zzf;
    private boolean zzg;
    private zzjg zzh;

    @Nullable
    private zzln zzi;

    @Nullable
    private zzln zzj;

    @Nullable
    private zzln zzk;

    @Nullable
    private zzln zzl;

    @Nullable
    private zzln zzm;
    private int zzn;

    @Nullable
    private Object zzo;
    private long zzp;
    private final zzky zzr;
    private final zzbd zza = new zzbd();
    private final zzbe zzb = new zzbe();
    private List zzq = new ArrayList();

    public zzlq(zzmx zzmxVar, zzdx zzdxVar, zzky zzkyVar, zzjg zzjgVar) {
        this.zzc = zzmxVar;
        this.zzd = zzdxVar;
        this.zzr = zzkyVar;
        this.zzh = zzjgVar;
    }

    private static zzwk zzA(zzbf zzbfVar, Object obj, long j, long j2, zzbe zzbeVar, zzbd zzbdVar) {
        zzbfVar.zzo(obj, zzbdVar);
        zzbfVar.zzb(zzbdVar.zzc, zzbeVar, 0L);
        zzbfVar.zze(obj);
        zzbdVar.zzb();
        zzbfVar.zzo(obj, zzbdVar);
        int iZze = zzbdVar.zze(j);
        return iZze == -1 ? new zzwk(obj, j2, zzbdVar.zzf(j)) : new zzwk(obj, iZze, zzbdVar.zzd(iZze), j2);
    }

    private final void zzB() {
        int i = zzguf.zzd;
        final zzguc zzgucVar = new zzguc();
        for (zzln zzlnVarZzp = this.zzi; zzlnVarZzp != null; zzlnVarZzp = zzlnVarZzp.zzp()) {
            zzgucVar.zzf(zzlnVarZzp.zzg.zza);
        }
        zzln zzlnVar = this.zzj;
        final zzwk zzwkVar = zzlnVar == null ? null : zzlnVar.zzg.zza;
        this.zzd.zzn(new Runnable() { // from class: com.google.android.gms.internal.ads.zzlp
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.zza.zzz(zzgucVar, zzwkVar);
            }
        });
    }

    private final long zzC(Object obj) {
        for (int i = 0; i < this.zzq.size(); i++) {
            zzln zzlnVar = (zzln) this.zzq.get(i);
            if (zzlnVar.zzb.equals(obj)) {
                return zzlnVar.zzg.zza.zzd;
            }
        }
        return -1L;
    }

    private final int zzD(zzbf zzbfVar) {
        zzln zzlnVarZzp = this.zzi;
        if (zzlnVarZzp == null) {
            return 0;
        }
        int iZze = zzbfVar.zze(zzlnVarZzp.zzb);
        while (true) {
            iZze = zzbfVar.zzl(iZze, this.zza, this.zzb, this.zzf, this.zzg);
            while (true) {
                zzlnVarZzp.getClass();
                if (zzlnVarZzp.zzp() == null || zzlnVarZzp.zzg.zzh) {
                    break;
                }
                zzlnVarZzp = zzlnVarZzp.zzp();
            }
            zzln zzlnVarZzp2 = zzlnVarZzp.zzp();
            if (iZze == -1 || zzlnVarZzp2 == null || zzbfVar.zze(zzlnVarZzp2.zzb) != iZze) {
                break;
            }
            zzlnVarZzp = zzlnVarZzp2;
        }
        int iZzs = zzs(zzlnVarZzp);
        zzlnVarZzp.zzg = zzx(zzbfVar, zzlnVarZzp.zzg);
        return iZzs;
    }

    @Nullable
    private final zzlo zzE(zzbf zzbfVar, zzln zzlnVar, long j) {
        long j2;
        long j3;
        long j4;
        zzlo zzloVar = zzlnVar.zzg;
        long jZza = zzlnVar.zza();
        long j5 = zzloVar.zze;
        long j6 = (jZza + j5) - j;
        if (zzloVar.zzh) {
            zzwk zzwkVar = zzloVar.zza;
            Object obj = zzwkVar.zza;
            int iZze = zzbfVar.zze(obj);
            int i = this.zzf;
            boolean z = this.zzg;
            zzbe zzbeVar = this.zzb;
            zzbd zzbdVar = this.zza;
            int iZzl = zzbfVar.zzl(iZze, zzbdVar, zzbeVar, i, z);
            if (iZzl != -1) {
                int i2 = zzbfVar.zzd(iZzl, zzbdVar, true).zzc;
                Object obj2 = zzbdVar.zzb;
                obj2.getClass();
                long jZzC = zzwkVar.zzd;
                if (zzbfVar.zzb(i2, zzbeVar, 0L).zzn == iZzl) {
                    Pair pairZzn = zzbfVar.zzn(zzbeVar, zzbdVar, i2, -9223372036854775807L, Math.max(0L, j6));
                    if (pairZzn != null) {
                        obj2 = pairZzn.first;
                        long jLongValue = ((Long) pairZzn.second).longValue();
                        zzln zzlnVarZzp = zzlnVar.zzp();
                        if (zzlnVarZzp == null || !zzlnVarZzp.zzb.equals(obj2)) {
                            jZzC = zzC(obj2);
                            if (jZzC == -1) {
                                jZzC = this.zze;
                                this.zze = 1 + jZzC;
                            }
                        } else {
                            jZzC = zzlnVarZzp.zzg.zza.zzd;
                        }
                        j4 = jLongValue;
                        j3 = -9223372036854775807L;
                    }
                } else {
                    j3 = 0;
                    j4 = 0;
                }
                zzwk zzwkVarZzA = zzA(zzbfVar, obj2, j4, jZzC, zzbeVar, zzbdVar);
                if (j3 != -9223372036854775807L && zzloVar.zzc != -9223372036854775807L) {
                    zzbfVar.zzo(obj, zzbdVar).zzb();
                    int i3 = zzbdVar.zzg.zzd;
                }
                return zzF(zzbfVar, zzwkVarZzA, j3, j4);
            }
        } else {
            zzwk zzwkVar2 = zzloVar.zza;
            Object obj3 = zzwkVar2.zza;
            zzbd zzbdVar2 = this.zza;
            zzbfVar.zzo(obj3, zzbdVar2);
            if (!zzwkVar2.zzb()) {
                int i4 = zzwkVar2.zze;
                if (i4 != -1) {
                    zzbdVar2.zzi(i4);
                }
                int iZzd = zzbdVar2.zzd(i4);
                zzbdVar2.zzk(i4);
                if (iZzd != zzbdVar2.zzg(i4)) {
                    return zzG(zzbfVar, obj3, i4, iZzd, j5, zzwkVar2.zzd, false);
                }
                zzK(zzbfVar, obj3, i4);
                return zzH(zzbfVar, obj3, 0L, j5, zzwkVar2.zzd, false);
            }
            int i5 = zzwkVar2.zzb;
            if (zzbdVar2.zzg(i5) != -1) {
                int iZza = zzbdVar2.zzg.zza(i5).zza(zzwkVar2.zzc);
                if (iZza < 0) {
                    return zzG(zzbfVar, obj3, i5, iZza, zzloVar.zzc, zzwkVar2.zzd, false);
                }
                long jLongValue2 = zzloVar.zzc;
                if (jLongValue2 == -9223372036854775807L) {
                    Pair pairZzn2 = zzbfVar.zzn(this.zzb, zzbdVar2, zzbdVar2.zzc, -9223372036854775807L, Math.max(0L, j6));
                    if (pairZzn2 != null) {
                        jLongValue2 = ((Long) pairZzn2.second).longValue();
                        j2 = -9223372036854775807L;
                    }
                } else {
                    j2 = jLongValue2;
                }
                zzK(zzbfVar, obj3, i5);
                return zzH(zzbfVar, obj3, Math.max(0L, jLongValue2), j2, zzwkVar2.zzd, false);
            }
        }
        return null;
    }

    private final zzlo zzF(zzbf zzbfVar, zzwk zzwkVar, long j, long j2) {
        Object obj = zzwkVar.zza;
        zzbfVar.zzo(obj, this.zza);
        return zzwkVar.zzb() ? zzG(zzbfVar, obj, zzwkVar.zzb, zzwkVar.zzc, j, zzwkVar.zzd, false) : zzH(zzbfVar, obj, j2, j, zzwkVar.zzd, false);
    }

    private final zzlo zzG(zzbf zzbfVar, Object obj, int i, int i2, long j, long j2, boolean z) {
        zzwk zzwkVar = new zzwk(obj, i, i2, j2);
        Object obj2 = zzwkVar.zza;
        int i3 = zzwkVar.zzb;
        int i4 = zzwkVar.zzc;
        zzbd zzbdVar = this.zza;
        long jZzh = zzbfVar.zzo(obj2, zzbdVar).zzh(i3, i4);
        if (i2 == zzbdVar.zzd(i)) {
            zzbdVar.zzj();
        }
        zzbdVar.zzk(i3);
        return new zzlo(zzwkVar, (jZzh == -9223372036854775807L || jZzh > 0) ? 0L : Math.max(0L, (-1) + jZzh), j, -9223372036854775807L, jZzh, false, false, false, false, false);
    }

    private final zzlo zzH(zzbf zzbfVar, Object obj, long j, long j2, long j3, boolean z) {
        long j4;
        long j5;
        long j6;
        long jMax = j;
        zzbd zzbdVar = this.zza;
        zzbfVar.zzo(obj, zzbdVar);
        int iZzf = zzbdVar.zzf(jMax);
        if (iZzf == -1) {
            zzbdVar.zzb();
        } else {
            zzbdVar.zzk(iZzf);
        }
        zzwk zzwkVar = new zzwk(obj, j3, iZzf);
        boolean zZzL = zzL(zzwkVar);
        boolean zZzI = zzI(zzbfVar, zzwkVar);
        boolean zZzJ = zzJ(zzbfVar, zzwkVar, zZzL);
        if (iZzf != -1) {
            zzbdVar.zzk(iZzf);
        }
        if (iZzf != -1) {
            zzbdVar.zzi(iZzf);
        }
        if (iZzf != -1) {
            zzbdVar.zzc(iZzf);
            j4 = 0;
        } else {
            j4 = -9223372036854775807L;
        }
        if (j4 != -9223372036854775807L) {
            j6 = j4;
            j5 = j6;
        } else {
            j5 = zzbdVar.zzd;
            j6 = -9223372036854775807L;
        }
        if (j5 != -9223372036854775807L && jMax >= j5) {
            jMax = Math.max(0L, j5 - 1);
        }
        return new zzlo(zzwkVar, jMax, j2, j6, j5, false, false, zZzL, zZzI, zZzJ);
    }

    private final boolean zzI(zzbf zzbfVar, zzwk zzwkVar) {
        if (!zzL(zzwkVar)) {
            return false;
        }
        Object obj = zzwkVar.zza;
        return zzbfVar.zzb(zzbfVar.zzo(obj, this.zza).zzc, this.zzb, 0L).zzo == zzbfVar.zze(obj);
    }

    private final boolean zzJ(zzbf zzbfVar, zzwk zzwkVar, boolean z) {
        int iZze = zzbfVar.zze(zzwkVar.zza);
        zzbd zzbdVar = this.zza;
        int i = zzbfVar.zzd(iZze, zzbdVar, false).zzc;
        zzbe zzbeVar = this.zzb;
        return !zzbfVar.zzb(i, zzbeVar, 0L).zzi && zzbfVar.zzl(iZze, zzbdVar, zzbeVar, this.zzf, this.zzg) == -1 && z;
    }

    private final long zzK(zzbf zzbfVar, Object obj, int i) {
        zzbd zzbdVar = this.zza;
        zzbfVar.zzo(obj, zzbdVar);
        zzbdVar.zzc(i);
        long j = zzbdVar.zzg.zza(i).zzi;
        return 0L;
    }

    private static final boolean zzL(zzwk zzwkVar) {
        return !zzwkVar.zzb() && zzwkVar.zze == -1;
    }

    public final int zza(zzbf zzbfVar, int i) {
        this.zzf = i;
        return zzD(zzbfVar);
    }

    public final int zzb(zzbf zzbfVar, boolean z) {
        this.zzg = z;
        return zzD(zzbfVar);
    }

    public final void zzc(zzbf zzbfVar, zzjg zzjgVar) {
        this.zzh = zzjgVar;
        long j = zzjgVar.zzb;
        zzj();
    }

    public final boolean zzd(zzwi zzwiVar) {
        zzln zzlnVar = this.zzl;
        return zzlnVar != null && zzlnVar.zza == zzwiVar;
    }

    public final boolean zze(zzwi zzwiVar) {
        zzln zzlnVar = this.zzm;
        return zzlnVar != null && zzlnVar.zza == zzwiVar;
    }

    public final void zzf(long j) {
        zzln zzlnVar = this.zzl;
        if (zzlnVar != null) {
            zzlnVar.zzi(j);
        }
    }

    public final boolean zzg() {
        zzln zzlnVar = this.zzl;
        if (zzlnVar == null) {
            return true;
        }
        if (zzlnVar.zzg.zzj || !zzlnVar.zzd() || this.zzl.zzg.zze == -9223372036854775807L) {
            return false;
        }
        return this.zzn < 100;
    }

    @Nullable
    public final zzlo zzh(long j, zzmd zzmdVar) {
        zzln zzlnVar = this.zzl;
        return zzlnVar == null ? zzF(zzmdVar.zza, zzmdVar.zzb, zzmdVar.zzc, zzmdVar.zzs) : zzE(zzmdVar.zza, zzlnVar, j);
    }

    public final zzln zzi(zzlo zzloVar) {
        zzln zzlnVarZza;
        zzln zzlnVar = this.zzl;
        long jZza = zzlnVar == null ? 1000000000000L : (zzlnVar.zza() + zzlnVar.zzg.zze) - zzloVar.zzb;
        int i = 0;
        while (true) {
            if (i >= this.zzq.size()) {
                zzlnVarZza = null;
                break;
            }
            zzlo zzloVar2 = ((zzln) this.zzq.get(i)).zzg;
            long j = zzloVar2.zze;
            long j2 = zzloVar.zze;
            if ((j == -9223372036854775807L || j == j2) && zzloVar2.zzb == zzloVar.zzb && zzloVar2.zza.equals(zzloVar.zza)) {
                zzlnVarZza = (zzln) this.zzq.remove(i);
                break;
            }
            i++;
        }
        if (zzlnVarZza == null) {
            zzlnVarZza = this.zzr.zza(zzloVar, jZza);
        } else {
            zzlnVarZza.zzg = zzloVar;
            zzlnVarZza.zzb(jZza);
        }
        zzln zzlnVar2 = this.zzl;
        if (zzlnVar2 != null) {
            zzlnVar2.zzo(zzlnVarZza);
        } else {
            this.zzi = zzlnVarZza;
            this.zzj = zzlnVarZza;
            this.zzk = zzlnVarZza;
        }
        this.zzo = null;
        this.zzl = zzlnVarZza;
        this.zzn++;
        zzB();
        return zzlnVarZza;
    }

    public final void zzj() {
        if (this.zzq.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < this.zzq.size(); i++) {
            ((zzln) this.zzq.get(i)).zzn();
        }
        this.zzq = arrayList;
        this.zzm = null;
        zzt();
    }

    @Nullable
    public final zzln zzk() {
        return this.zzl;
    }

    @Nullable
    public final zzln zzl() {
        return this.zzm;
    }

    @Nullable
    public final zzln zzm() {
        return this.zzi;
    }

    @Nullable
    public final zzln zzn() {
        return this.zzj;
    }

    @Nullable
    public final zzln zzo() {
        return this.zzk;
    }

    public final zzln zzp() {
        zzln zzlnVar = this.zzk;
        zzln zzlnVar2 = this.zzj;
        if (zzlnVar == zzlnVar2) {
            zzlnVar2.getClass();
            this.zzk = zzlnVar2.zzp();
        }
        zzlnVar2.getClass();
        this.zzj = zzlnVar2.zzp();
        zzB();
        zzln zzlnVar3 = this.zzj;
        zzlnVar3.getClass();
        return zzlnVar3;
    }

    public final zzln zzq() {
        zzln zzlnVar = this.zzk;
        zzlnVar.getClass();
        this.zzk = zzlnVar.zzp();
        zzB();
        zzln zzlnVar2 = this.zzk;
        zzlnVar2.getClass();
        return zzlnVar2;
    }

    @Nullable
    public final zzln zzr() {
        zzln zzlnVar = this.zzi;
        if (zzlnVar == null) {
            return null;
        }
        if (zzlnVar == this.zzj) {
            this.zzj = zzlnVar.zzp();
        }
        if (zzlnVar == this.zzk) {
            this.zzk = zzlnVar.zzp();
        }
        zzlnVar.zzn();
        int i = this.zzn - 1;
        this.zzn = i;
        if (i == 0) {
            this.zzl = null;
            zzln zzlnVar2 = this.zzi;
            this.zzo = zzlnVar2.zzb;
            this.zzp = zzlnVar2.zzg.zza.zzd;
        }
        this.zzi = this.zzi.zzp();
        zzB();
        return this.zzi;
    }

    public final int zzs(zzln zzlnVar) {
        zzlnVar.getClass();
        int i = 0;
        if (zzlnVar.equals(this.zzl)) {
            return 0;
        }
        this.zzl = zzlnVar;
        while (zzlnVar.zzp() != null) {
            zzlnVar = zzlnVar.zzp();
            zzlnVar.getClass();
            if (zzlnVar == this.zzj) {
                zzln zzlnVar2 = this.zzi;
                this.zzj = zzlnVar2;
                this.zzk = zzlnVar2;
                i = 3;
            }
            if (zzlnVar == this.zzk) {
                this.zzk = this.zzj;
                i |= 2;
            }
            zzlnVar.zzn();
            this.zzn--;
        }
        zzln zzlnVar3 = this.zzl;
        zzlnVar3.getClass();
        zzlnVar3.zzo(null);
        zzB();
        return i;
    }

    public final void zzt() {
        zzln zzlnVar = this.zzm;
        if (zzlnVar == null || zzlnVar.zze()) {
            this.zzm = null;
            for (int i = 0; i < this.zzq.size(); i++) {
                zzln zzlnVar2 = (zzln) this.zzq.get(i);
                if (!zzlnVar2.zze()) {
                    this.zzm = zzlnVar2;
                    return;
                }
            }
        }
    }

    @Nullable
    public final zzln zzu(zzwi zzwiVar) {
        for (int i = 0; i < this.zzq.size(); i++) {
            zzln zzlnVar = (zzln) this.zzq.get(i);
            if (zzlnVar.zza == zzwiVar) {
                return zzlnVar;
            }
        }
        return null;
    }

    public final void zzv() {
        if (this.zzn == 0) {
            return;
        }
        zzln zzlnVarZzp = this.zzi;
        zzlnVarZzp.getClass();
        this.zzo = zzlnVarZzp.zzb;
        this.zzp = zzlnVarZzp.zzg.zza.zzd;
        while (zzlnVarZzp != null) {
            zzlnVarZzp.zzn();
            zzlnVarZzp = zzlnVarZzp.zzp();
        }
        this.zzi = null;
        this.zzl = null;
        this.zzj = null;
        this.zzk = null;
        this.zzn = 0;
        zzB();
    }

    /* JADX WARN: Code duplicated, block: B:28:0x006b  */
    public final int zzw(zzbf zzbfVar, long j, long j2, long j3) {
        zzlo zzloVarZzx;
        boolean z;
        zzln zzlnVarZzp = this.zzi;
        zzln zzlnVar = null;
        while (true) {
            int i = 0;
            if (zzlnVarZzp == null) {
                return 0;
            }
            zzlo zzloVar = zzlnVarZzp.zzg;
            if (zzlnVar == null) {
                zzloVarZzx = zzx(zzbfVar, zzloVar);
            } else {
                zzlo zzloVarZzE = zzE(zzbfVar, zzlnVar, j);
                if (zzloVarZzE == null || zzloVar.zzb != zzloVarZzE.zzb || !zzloVar.zza.equals(zzloVarZzE.zza)) {
                    return zzs(zzlnVar);
                }
                zzloVarZzx = zzloVarZzE;
            }
            zzlnVarZzp.zzg = zzloVarZzx.zzb(zzloVar.zzc);
            long j4 = zzloVar.zze;
            long j5 = zzloVarZzx.zze;
            if (j4 != j5) {
                zzlnVarZzp.zzs();
                long jZza = j5 == -9223372036854775807L ? Long.MAX_VALUE : j5 + zzlnVarZzp.zza();
                if (zzlnVarZzp == this.zzj) {
                    boolean z2 = zzlnVarZzp.zzg.zzg;
                    if (j2 == Long.MIN_VALUE || j2 >= jZza) {
                        z = true;
                    } else {
                        z = false;
                    }
                } else {
                    z = false;
                }
                boolean z3 = zzlnVarZzp == this.zzk && (j3 == Long.MIN_VALUE || j3 >= jZza);
                int iZzs = zzs(zzlnVarZzp);
                if (iZzs != 0) {
                    return iZzs;
                }
                if (j4 == -9223372036854775807L) {
                    j4 = -9223372036854775807L;
                }
                if (z && j4 != -9223372036854775807L) {
                    i = 1;
                }
                return z3 ? i | 2 : i;
            }
            zzlnVar = zzlnVarZzp;
            zzlnVarZzp = zzlnVarZzp.zzp();
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0057  */
    /* JADX WARN: Code duplicated, block: B:19:0x005d  */
    /* JADX WARN: Code duplicated, block: B:21:0x0061  */
    public final zzlo zzx(zzbf zzbfVar, zzlo zzloVar) {
        long j;
        long jZzh;
        long j2;
        long j3;
        int i;
        int i2;
        zzwk zzwkVar = zzloVar.zza;
        boolean zZzL = zzL(zzwkVar);
        boolean zZzI = zzI(zzbfVar, zzwkVar);
        boolean zZzJ = zzJ(zzbfVar, zzwkVar, zZzL);
        Object obj = zzwkVar.zza;
        zzbd zzbdVar = this.zza;
        zzbfVar.zzo(obj, zzbdVar);
        if (zzwkVar.zzb() || (i2 = zzwkVar.zze) == -1) {
            j = -9223372036854775807L;
        } else {
            zzbdVar.zzc(i2);
            j = 0;
        }
        if (!zzwkVar.zzb()) {
            if (j != -9223372036854775807L) {
                j2 = 0;
                j3 = 0;
            } else {
                jZzh = zzbdVar.zzd;
            }
            if (zzwkVar.zzb()) {
                zzbdVar.zzk(zzwkVar.zzb);
            } else {
                i = zzwkVar.zze;
                if (i != -1) {
                    zzbdVar.zzk(i);
                }
            }
            return new zzlo(zzwkVar, zzloVar.zzb, zzloVar.zzc, j3, j2, false, false, zZzL, zZzI, zZzJ);
        }
        jZzh = zzbdVar.zzh(zzwkVar.zzb, zzwkVar.zzc);
        j3 = j;
        j2 = jZzh;
        if (zzwkVar.zzb()) {
            zzbdVar.zzk(zzwkVar.zzb);
        } else {
            i = zzwkVar.zze;
            if (i != -1) {
                zzbdVar.zzk(i);
            }
        }
        return new zzlo(zzwkVar, zzloVar.zzb, zzloVar.zzc, j3, j2, false, false, zZzL, zZzI, zZzJ);
    }

    public final zzwk zzy(zzbf zzbfVar, Object obj, long j) {
        long jZzC;
        int iZze;
        zzbd zzbdVar = this.zza;
        int i = zzbfVar.zzo(obj, zzbdVar).zzc;
        Object obj2 = this.zzo;
        if (obj2 == null || (iZze = zzbfVar.zze(obj2)) == -1 || zzbfVar.zzd(iZze, zzbdVar, false).zzc != i) {
            zzln zzlnVarZzp = this.zzi;
            while (true) {
                if (zzlnVarZzp == null) {
                    zzln zzlnVarZzp2 = this.zzi;
                    while (true) {
                        if (zzlnVarZzp2 == null) {
                            jZzC = zzC(obj);
                            if (jZzC != -1) {
                                break;
                            }
                            jZzC = this.zze;
                            this.zze = 1 + jZzC;
                            if (this.zzi != null) {
                                break;
                            }
                            this.zzo = obj;
                            this.zzp = jZzC;
                            break;
                        }
                        int iZze2 = zzbfVar.zze(zzlnVarZzp2.zzb);
                        if (iZze2 != -1 && zzbfVar.zzd(iZze2, zzbdVar, false).zzc == i) {
                            jZzC = zzlnVarZzp2.zzg.zza.zzd;
                            break;
                        }
                        zzlnVarZzp2 = zzlnVarZzp2.zzp();
                    }
                } else {
                    if (zzlnVarZzp.zzb.equals(obj)) {
                        jZzC = zzlnVarZzp.zzg.zza.zzd;
                        break;
                    }
                    zzlnVarZzp = zzlnVarZzp.zzp();
                }
            }
        } else {
            jZzC = this.zzp;
        }
        long j2 = jZzC;
        zzbfVar.zzo(obj, zzbdVar);
        int i2 = zzbdVar.zzc;
        zzbe zzbeVar = this.zzb;
        zzbfVar.zzb(i2, zzbeVar, 0L);
        Object obj3 = obj;
        for (int iZze3 = zzbfVar.zze(obj); iZze3 >= zzbeVar.zzn; iZze3--) {
            zzbfVar.zzd(iZze3, zzbdVar, true);
            zzbdVar.zzb();
            if (zzbdVar.zze(zzbdVar.zzd) != -1) {
                Object obj4 = zzbdVar.zzb;
                obj4.getClass();
                obj3 = obj4;
            }
        }
        return zzA(zzbfVar, obj3, j, j2, zzbeVar, zzbdVar);
    }

    public final /* synthetic */ void zzz(zzguc zzgucVar, zzwk zzwkVar) {
        this.zzc.zzz(zzgucVar.zzi(), zzwkVar);
    }
}
