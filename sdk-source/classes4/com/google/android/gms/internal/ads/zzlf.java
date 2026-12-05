package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Pair;
import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
final class zzlf implements Handler.Callback, zzwh, zzaai, zzmb, zzit, zzmf, zzcc, zzacp {
    private static final long zza = zzfj.zzp(10000);
    private zzmt zzA;
    private boolean zzC;
    private boolean zzD;

    @Nullable
    private zzle zzE;
    private int zzF;
    private zzmd zzG;
    private zzlc zzH;
    private boolean zzI;
    private boolean zzK;
    private boolean zzL;
    private boolean zzN;
    private boolean zzQ;
    private int zzR;

    @Nullable
    private zzle zzS;
    private long zzT;
    private long zzU;
    private int zzV;
    private boolean zzW;

    @Nullable
    private zziw zzX;
    private zzjg zzZ;
    private boolean zzab;
    private final zzip zzad;
    private final zzmp[] zzb;
    private final zzmn[] zzc;
    private final boolean[] zzd;
    private final zzaaj zze;
    private final zzaak zzf;
    private final zzlj zzg;
    private final zzaas zzh;
    private final zzdx zzi;
    private final zzme zzj;
    private final Looper zzk;
    private final zzbe zzl;
    private final zzbd zzm;
    private final long zzn;
    private final zziu zzo;
    private final ArrayList zzp;
    private final zzdn zzq;
    private final zzld zzr;
    private final zzlq zzs;
    private final zzmc zzt;
    private final long zzu;
    private final zzpq zzv;
    private final zzmx zzw;
    private final zzdx zzx;
    private final boolean zzy;
    private final zzcd zzz;
    private long zzaa = -9223372036854775807L;
    private int zzO = 0;
    private boolean zzP = false;
    private boolean zzJ = false;
    private float zzac = 1.0f;
    private zzms zzB = zzms.zza;
    private long zzY = -9223372036854775807L;
    private long zzM = -9223372036854775807L;

    public zzlf(Context context, zzml[] zzmlVarArr, zzml[] zzmlVarArr2, zzaaj zzaajVar, zzaak zzaakVar, zzlj zzljVar, zzaas zzaasVar, int i, boolean z, zzmx zzmxVar, zzmt zzmtVar, zzip zzipVar, long j, boolean z2, boolean z3, Looper looper, zzdn zzdnVar, zzld zzldVar, zzpq zzpqVar, @Nullable zzme zzmeVar, zzjg zzjgVar, final zzacp zzacpVar) {
        this.zzr = zzldVar;
        this.zze = zzaajVar;
        this.zzf = zzaakVar;
        this.zzg = zzljVar;
        this.zzh = zzaasVar;
        int i2 = 0;
        this.zzA = zzmtVar;
        this.zzad = zzipVar;
        this.zzu = j;
        this.zzq = zzdnVar;
        this.zzv = zzpqVar;
        this.zzZ = zzjgVar;
        this.zzw = zzmxVar;
        this.zzn = zzljVar.zzf(zzpqVar);
        zzljVar.zzg(zzpqVar);
        zzbf zzbfVar = zzbf.zza;
        zzmd zzmdVarZza = zzmd.zza(zzaakVar);
        this.zzG = zzmdVarZza;
        this.zzH = new zzlc(zzmdVarZza);
        int length = zzmlVarArr.length;
        this.zzc = new zzmn[2];
        this.zzd = new boolean[2];
        zzmm zzmmVarZzg = zzaajVar.zzg();
        this.zzb = new zzmp[2];
        boolean z4 = false;
        for (int i3 = 2; i2 < i3; i3 = 2) {
            zzmlVarArr[i2].zzc(i2, zzpqVar, zzdnVar);
            this.zzc[i2] = zzmlVarArr[i2].zzb();
            this.zzc[i2].zzv(zzmmVarZzg);
            zzml zzmlVar = zzmlVarArr2[i2];
            if (zzmlVar != null) {
                zzmlVar.zzc(i2, zzpqVar, zzdnVar);
                z4 = true;
            }
            this.zzb[i2] = new zzmp(zzmlVarArr[i2], zzmlVarArr2[i2], i2);
            i2++;
        }
        this.zzy = z4;
        this.zzo = new zziu(this, zzdnVar);
        this.zzp = new ArrayList();
        this.zzl = new zzbe();
        this.zzm = new zzbd();
        zzaajVar.zzr(this, zzaasVar);
        this.zzW = true;
        zzdx zzdxVarZzd = zzdnVar.zzd(looper, null);
        this.zzx = zzdxVarZzd;
        this.zzs = new zzlq(zzmxVar, zzdxVarZzd, new zzky(this), zzjgVar);
        this.zzt = new zzmc(this, zzmxVar, zzdxVarZzd, zzpqVar);
        zzme zzmeVar2 = new zzme(null);
        this.zzj = zzmeVar2;
        Looper looperZza = zzmeVar2.zza();
        this.zzk = looperZza;
        zzdx zzdxVarZzd2 = zzdnVar.zzd(looperZza, this);
        this.zzi = zzdxVarZzd2;
        this.zzz = new zzcd(context, looperZza, this);
        zzdxVarZzd2.zzd(35, new zzacp() { // from class: com.google.android.gms.internal.ads.zzku
            @Override // com.google.android.gms.internal.ads.zzacp
            public final /* synthetic */ void zzcS(long j2, long j3, zzv zzvVar, MediaFormat mediaFormat) {
                this.zza.zzcS(j2, j3, zzvVar, mediaFormat);
            }
        }).zza();
    }

    private final void zzA(IOException iOException, int i) {
        zzlq zzlqVar = this.zzs;
        zziw zziwVarZza = zziw.zza(iOException, i);
        zzln zzlnVarZzm = zzlqVar.zzm();
        if (zzlnVarZzm != null) {
            zziwVarZza = zziwVarZza.zzd(zzlnVarZzm.zzg.zza);
        }
        zzee.zzf("ExoPlayerImplInternal", "Playback error", zziwVarZza);
        zzW(false, false);
        this.zzG = this.zzG.zzf(zziwVarZza);
    }

    private final void zzB(int i) {
        zzmd zzmdVar = this.zzG;
        if (zzmdVar.zze != i) {
            if (i != 2) {
                this.zzY = -9223372036854775807L;
            }
            this.zzG = zzmdVar.zze(i);
        }
    }

    private final void zzC() {
        this.zzH.zzb(this.zzG);
        if (this.zzH.zzd()) {
            this.zzr.zza(this.zzH);
            this.zzH = new zzlc(this.zzG);
        }
    }

    private final void zzD(float f) throws zziw {
        this.zzac = f;
        float fZza = f * this.zzz.zza();
        int i = 0;
        while (true) {
            zzmp[] zzmpVarArr = this.zzb;
            if (i >= 2) {
                return;
            }
            zzmpVarArr[i].zzL(fZza);
            i++;
        }
    }

    private final void zzE(boolean z, int i, boolean z2, int i2) throws zziw {
        this.zzH.zza(z2 ? 1 : 0);
        zzG(z, i, i2);
    }

    private final void zzF() throws zziw {
        zzmd zzmdVar = this.zzG;
        zzG(zzmdVar.zzl, zzmdVar.zzn, zzmdVar.zzm);
    }

    private final void zzG(boolean z, int i, int i2) throws zziw {
        zzH(z, this.zzz.zzc(z, this.zzG.zze), i, i2);
    }

    private final void zzH(boolean z, int i, int i2, int i3) throws zziw {
        boolean z2;
        if (!z) {
            z2 = false;
        } else if (i != -1) {
            z2 = true;
        } else {
            i = -1;
            z2 = false;
        }
        if (i == -1) {
            i3 = 2;
        } else if (i3 == 2) {
            i3 = 1;
        }
        boolean z3 = this.zzC;
        if (i == 0) {
            i2 = 1;
        } else if (i2 == 1) {
            i2 = z3 ? 4 : 0;
        }
        zzmd zzmdVar = this.zzG;
        if (zzmdVar.zzl == z2 && zzmdVar.zzn == i2 && zzmdVar.zzm == i3) {
            return;
        }
        this.zzG = zzmdVar.zzi(z2, i3, i2);
        zzaC(false, false);
        zzlq zzlqVar = this.zzs;
        for (zzln zzlnVarZzm = zzlqVar.zzm(); zzlnVarZzm != null; zzlnVarZzm = zzlnVarZzm.zzp()) {
            for (zzaac zzaacVar : zzlnVarZzm.zzr().zzc) {
            }
        }
        if (!zzax()) {
            zzK();
            zzL();
            boolean z4 = this.zzG.zzp;
            zzlqVar.zzf(this.zzT);
            return;
        }
        int i4 = this.zzG.zze;
        if (i4 == 3) {
            this.zzo.zza();
            zzJ();
            this.zzi.zzh(2);
        } else if (i4 == 2) {
            this.zzi.zzh(2);
        }
    }

    private final void zzI(boolean z) throws zziw {
        zzwk zzwkVar = this.zzs.zzm().zzg.zza;
        long jZzT = zzT(zzwkVar, this.zzG.zzs, true, false);
        if (jZzT != this.zzG.zzs) {
            zzmd zzmdVar = this.zzG;
            this.zzG = zzao(zzwkVar, jZzT, zzmdVar.zzc, zzmdVar.zzd, z, 5);
        }
    }

    private final void zzJ() throws zziw {
        zzln zzlnVarZzm = this.zzs.zzm();
        if (zzlnVarZzm == null) {
            return;
        }
        zzaak zzaakVarZzr = zzlnVarZzm.zzr();
        int i = 0;
        while (true) {
            zzmp[] zzmpVarArr = this.zzb;
            if (i >= 2) {
                return;
            }
            if (zzaakVarZzr.zza(i)) {
                zzmpVarArr[i].zzv();
            }
            i++;
        }
    }

    private final void zzK() throws zziw {
        this.zzo.zzb();
        int i = 0;
        while (true) {
            zzmp[] zzmpVarArr = this.zzb;
            if (i >= 2) {
                return;
            }
            zzmpVarArr[i].zzw();
            i++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:62:0x00a9, code lost:
    
        r13 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void zzL() throws com.google.android.gms.internal.ads.zziw {
        /*
            Method dump skipped, instruction units count: 368
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzlf.zzL():void");
    }

    private final void zzM(zzav zzavVar) {
        this.zzi.zzk(16);
        this.zzo.zzi(zzavVar);
    }

    private final void zzN(final int i, final boolean z) {
        boolean[] zArr = this.zzd;
        if (zArr[i] != z) {
            zArr[i] = z;
            this.zzx.zzn(new Runnable() { // from class: com.google.android.gms.internal.ads.zzkv
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.zza.zzu(i, z);
                }
            });
        }
    }

    private final long zzO(zzbf zzbfVar, Object obj, long j) {
        int i = zzbfVar.zzo(obj, this.zzm).zzc;
        zzbe zzbeVar = this.zzl;
        zzbfVar.zzb(i, zzbeVar, 0L);
        if (zzbeVar.zzf == -9223372036854775807L || !zzbeVar.zzb() || !zzbeVar.zzi) {
            return -9223372036854775807L;
        }
        long j2 = zzbeVar.zzg;
        String str = zzfj.zza;
        return zzfj.zzq((j2 == -9223372036854775807L ? System.currentTimeMillis() : j2 + SystemClock.elapsedRealtime()) - zzbeVar.zzf) - j;
    }

    private final boolean zzP(zzbf zzbfVar, zzwk zzwkVar) {
        if (!zzwkVar.zzb() && !zzbfVar.zzg()) {
            int i = zzbfVar.zzo(zzwkVar.zza, this.zzm).zzc;
            zzbe zzbeVar = this.zzl;
            zzbfVar.zzb(i, zzbeVar, 0L);
            if (zzbeVar.zzb() && zzbeVar.zzi && zzbeVar.zzf != -9223372036854775807L) {
                return true;
            }
        }
        return false;
    }

    private final void zzQ(long j) {
        long jMin = 1000;
        if (zzw()) {
            jMin = this.zzG.zze != 3 ? zza : 1000L;
            zzmp[] zzmpVarArr = this.zzb;
            for (int i = 0; i < 2; i++) {
                jMin = Math.min(jMin, zzfj.zzp(zzmpVarArr[i].zzk(this.zzT, this.zzU)));
            }
            if (this.zzG.zzj()) {
                zzlq zzlqVar = this.zzs;
                zzln zzlnVarZzp = zzlqVar.zzm() != null ? zzlqVar.zzm().zzp() : null;
                if (zzlnVarZzp != null) {
                    if (this.zzT + (zzfj.zzq(jMin) * this.zzG.zzo.zzb) >= zzlnVarZzp.zzc()) {
                        jMin = Math.min(jMin, zza);
                    }
                }
            }
        } else if (this.zzG.zze != 3 || zzax()) {
            jMin = zza;
        }
        this.zzi.zzj(2, j + jMin);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00ba A[Catch: all -> 0x00bd, TryCatch #1 {all -> 0x00bd, blocks: (B:27:0x00b0, B:29:0x00ba, B:34:0x00c3, B:36:0x00c9, B:37:0x00cc, B:39:0x00d4, B:41:0x00e0, B:43:0x00e8, B:47:0x00f0, B:51:0x0101, B:52:0x0105, B:54:0x010d, B:56:0x011d, B:60:0x0126, B:62:0x012c, B:64:0x0130, B:66:0x0135, B:68:0x013d, B:70:0x0143, B:73:0x014c, B:77:0x0156, B:71:0x0147), top: B:94:0x00b0 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:34:0x00c3 A[Catch: all -> 0x00bd, TryCatch #1 {all -> 0x00bd, blocks: (B:27:0x00b0, B:29:0x00ba, B:34:0x00c3, B:36:0x00c9, B:37:0x00cc, B:39:0x00d4, B:41:0x00e0, B:43:0x00e8, B:47:0x00f0, B:51:0x0101, B:52:0x0105, B:54:0x010d, B:56:0x011d, B:60:0x0126, B:62:0x012c, B:64:0x0130, B:66:0x0135, B:68:0x013d, B:70:0x0143, B:73:0x014c, B:77:0x0156, B:71:0x0147), top: B:94:0x00b0 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x00c9 A[Catch: all -> 0x00bd, TryCatch #1 {all -> 0x00bd, blocks: (B:27:0x00b0, B:29:0x00ba, B:34:0x00c3, B:36:0x00c9, B:37:0x00cc, B:39:0x00d4, B:41:0x00e0, B:43:0x00e8, B:47:0x00f0, B:51:0x0101, B:52:0x0105, B:54:0x010d, B:56:0x011d, B:60:0x0126, B:62:0x012c, B:64:0x0130, B:66:0x0135, B:68:0x013d, B:70:0x0143, B:73:0x014c, B:77:0x0156, B:71:0x0147), top: B:94:0x00b0 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00d4 A[Catch: all -> 0x00bd, TryCatch #1 {all -> 0x00bd, blocks: (B:27:0x00b0, B:29:0x00ba, B:34:0x00c3, B:36:0x00c9, B:37:0x00cc, B:39:0x00d4, B:41:0x00e0, B:43:0x00e8, B:47:0x00f0, B:51:0x0101, B:52:0x0105, B:54:0x010d, B:56:0x011d, B:60:0x0126, B:62:0x012c, B:64:0x0130, B:66:0x0135, B:68:0x013d, B:70:0x0143, B:73:0x014c, B:77:0x0156, B:71:0x0147), top: B:94:0x00b0 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00e0 A[Catch: all -> 0x00bd, TryCatch #1 {all -> 0x00bd, blocks: (B:27:0x00b0, B:29:0x00ba, B:34:0x00c3, B:36:0x00c9, B:37:0x00cc, B:39:0x00d4, B:41:0x00e0, B:43:0x00e8, B:47:0x00f0, B:51:0x0101, B:52:0x0105, B:54:0x010d, B:56:0x011d, B:60:0x0126, B:62:0x012c, B:64:0x0130, B:66:0x0135, B:68:0x013d, B:70:0x0143, B:73:0x014c, B:77:0x0156, B:71:0x0147), top: B:94:0x00b0 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x010c  */
    /* JADX WARN: Code duplicated, block: B:61:0x012b  */
    /* JADX WARN: Code duplicated, block: B:64:0x0130 A[Catch: all -> 0x00bd, TryCatch #1 {all -> 0x00bd, blocks: (B:27:0x00b0, B:29:0x00ba, B:34:0x00c3, B:36:0x00c9, B:37:0x00cc, B:39:0x00d4, B:41:0x00e0, B:43:0x00e8, B:47:0x00f0, B:51:0x0101, B:52:0x0105, B:54:0x010d, B:56:0x011d, B:60:0x0126, B:62:0x012c, B:64:0x0130, B:66:0x0135, B:68:0x013d, B:70:0x0143, B:73:0x014c, B:77:0x0156, B:71:0x0147), top: B:94:0x00b0 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x0135 A[Catch: all -> 0x00bd, TryCatch #1 {all -> 0x00bd, blocks: (B:27:0x00b0, B:29:0x00ba, B:34:0x00c3, B:36:0x00c9, B:37:0x00cc, B:39:0x00d4, B:41:0x00e0, B:43:0x00e8, B:47:0x00f0, B:51:0x0101, B:52:0x0105, B:54:0x010d, B:56:0x011d, B:60:0x0126, B:62:0x012c, B:64:0x0130, B:66:0x0135, B:68:0x013d, B:70:0x0143, B:73:0x014c, B:77:0x0156, B:71:0x0147), top: B:94:0x00b0 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x014b A[EDGE_INSN: B:72:0x014b->B:73:0x014c BREAK  A[LOOP:0: B:65:0x0133->B:71:0x0147]] */
    /* JADX WARN: Code duplicated, block: B:75:0x0153  */
    /* JADX WARN: Code duplicated, block: B:76:0x0155  */
    /* JADX WARN: Code duplicated, block: B:80:0x015e  */
    /* JADX WARN: Code duplicated, block: B:81:0x0160  */
    /* JADX WARN: Code duplicated, block: B:95:0x014b A[SYNTHETIC] */
    private final void zzR(zzle zzleVar) throws Throwable {
        long jLongValue;
        boolean z;
        zzwk zzwkVar;
        long jMax;
        long j;
        boolean z2;
        long j2;
        long jZzk;
        boolean z3;
        boolean z4;
        long jZzS;
        boolean z5;
        long j3;
        zzmp[] zzmpVarArr;
        int i;
        zzmp zzmpVar;
        zzln zzlnVarZzm;
        zzmd zzmdVar;
        int i2;
        if (this.zzD) {
            if (this.zzE != null) {
                this.zzF++;
                this.zzH.zza(1);
            }
            this.zzE = zzleVar;
            return;
        }
        this.zzH.zza(1);
        zzbf zzbfVar = this.zzG.zza;
        int i3 = this.zzO;
        boolean z6 = this.zzP;
        zzbe zzbeVar = this.zzl;
        zzbd zzbdVar = this.zzm;
        Pair pairZzaD = zzaD(zzbfVar, zzleVar, true, i3, z6, zzbeVar, zzbdVar);
        long j4 = -9223372036854775807L;
        try {
            if (pairZzaD != null) {
                Object obj = pairZzaD.first;
                jLongValue = ((Long) pairZzaD.second).longValue();
                long j5 = zzleVar.zzc;
                j4 = j5 != -9223372036854775807L ? jLongValue : -9223372036854775807L;
                zzwk zzwkVarZzy = this.zzs.zzy(this.zzG.zza, obj, jLongValue);
                if (zzwkVarZzy.zzb()) {
                    this.zzG.zza.zzo(zzwkVarZzy.zza, zzbdVar);
                    int i4 = zzwkVarZzy.zzb;
                    if (zzbdVar.zzd(i4) == zzwkVarZzy.zzc) {
                        zzbdVar.zzj();
                    }
                    long j6 = zzbdVar.zzg.zza(i4).zza;
                    jMax = Math.max(j4, 0L);
                    zzwkVar = zzwkVarZzy;
                    z = true;
                    j = 0;
                } else {
                    z = j5 == -9223372036854775807L;
                    zzwkVar = zzwkVarZzy;
                }
                if (this.zzG.zza.zzg()) {
                    if (pairZzaD == null) {
                        if (this.zzG.zze != 1) {
                            zzB(4);
                        }
                        zzX(false, true, false, true);
                    } else {
                        if (zzwkVar.equals(this.zzG.zzb)) {
                            zzlnVarZzm = this.zzs.zzm();
                            if (zzlnVarZzm == null && zzlnVarZzm.zze && j != 0) {
                                zzwi zzwiVar = zzlnVarZzm.zza;
                                long j7 = zzbeVar.zzm;
                                if (this.zzC && j7 != -9223372036854775807L) {
                                    Double d = this.zzB.zzc;
                                }
                                jZzk = zzwiVar.zzk(j, this.zzA);
                            } else {
                                jZzk = j;
                            }
                            if (zzfj.zzp(jZzk) != zzfj.zzp(this.zzG.zzs) && ((i2 = (zzmdVar = this.zzG).zze) == 2 || i2 == 3)) {
                                z2 = z;
                                j3 = zzmdVar.zzs;
                            }
                        } else {
                            jZzk = j;
                        }
                        if (this.zzC) {
                            z3 = true;
                            break;
                        }
                        zzmpVarArr = this.zzb;
                        i = 0;
                        while (true) {
                            if (i < 2) {
                                z3 = true;
                                break;
                            }
                            zzmpVar = zzmpVarArr[i];
                            if (!zzmpVar.zzM() && zzmpVar.zze() == 2) {
                                z3 = true;
                                this.zzD = true;
                                break;
                            }
                            i++;
                        }
                        if (this.zzG.zze == 4) {
                            z4 = z3;
                        } else {
                            z4 = false;
                        }
                        jZzS = zzS(zzwkVar, jZzk, z4);
                        if (j != jZzS) {
                            z5 = z3;
                        } else {
                            z5 = false;
                        }
                        z2 = z | z5;
                        try {
                            zzmd zzmdVar2 = this.zzG;
                            zzbf zzbfVar2 = zzmdVar2.zza;
                            zzag(zzbfVar2, zzwkVar, zzbfVar2, zzmdVar2.zzb, jMax, true);
                            j3 = jZzS;
                        } catch (Throwable th) {
                            th = th;
                            j2 = jZzS;
                            this.zzG = zzao(zzwkVar, j2, jMax, j2, z2, 2);
                            throw th;
                        }
                    }
                    this.zzG = zzao(zzwkVar, j3, jMax, j3, z2, 2);
                    return;
                }
                this.zzS = zzleVar;
                z2 = z;
                j3 = j;
                this.zzG = zzao(zzwkVar, j3, jMax, j3, z2, 2);
                return;
            }
            Pair pairZzY = zzY(this.zzG.zza);
            zzwkVar = (zzwk) pairZzY.first;
            jLongValue = ((Long) pairZzY.second).longValue();
            z = !this.zzG.zza.zzg();
            if (this.zzG.zza.zzg()) {
                if (pairZzaD == null) {
                    if (this.zzG.zze != 1) {
                        zzB(4);
                    }
                    zzX(false, true, false, true);
                } else {
                    if (zzwkVar.equals(this.zzG.zzb)) {
                        zzlnVarZzm = this.zzs.zzm();
                        if (zzlnVarZzm == null) {
                            jZzk = j;
                        } else {
                            jZzk = j;
                        }
                        if (zzfj.zzp(jZzk) != zzfj.zzp(this.zzG.zzs)) {
                        }
                    } else {
                        jZzk = j;
                    }
                    if (this.zzC) {
                        z3 = true;
                        break;
                    }
                    zzmpVarArr = this.zzb;
                    i = 0;
                    while (true) {
                        if (i < 2) {
                            z3 = true;
                            break;
                        } else {
                            zzmpVar = zzmpVarArr[i];
                            if (!zzmpVar.zzM()) {
                            }
                            i++;
                        }
                    }
                    if (this.zzG.zze == 4) {
                        z4 = z3;
                    } else {
                        z4 = false;
                    }
                    jZzS = zzS(zzwkVar, jZzk, z4);
                    if (j != jZzS) {
                        z5 = z3;
                    } else {
                        z5 = false;
                    }
                    z2 = z | z5;
                    zzmd zzmdVar3 = this.zzG;
                    zzbf zzbfVar3 = zzmdVar3.zza;
                    zzag(zzbfVar3, zzwkVar, zzbfVar3, zzmdVar3.zzb, jMax, true);
                    j3 = jZzS;
                }
                this.zzG = zzao(zzwkVar, j3, jMax, j3, z2, 2);
                return;
            }
            this.zzS = zzleVar;
            z2 = z;
            j3 = j;
            this.zzG = zzao(zzwkVar, j3, jMax, j3, z2, 2);
            return;
        } catch (Throwable th2) {
            th = th2;
            z2 = z;
            j2 = j;
        }
        long j8 = j4;
        j = jLongValue;
        jMax = j8;
    }

    private final long zzS(zzwk zzwkVar, long j, boolean z) throws zziw {
        zzlq zzlqVar = this.zzs;
        return zzT(zzwkVar, j, zzlqVar.zzm() != zzlqVar.zzn(), z);
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00c6  */
    private final long zzT(zzwk zzwkVar, long j, boolean z, boolean z2) throws zziw {
        zzK();
        boolean z3 = true;
        zzaC(false, true);
        if (z2 || this.zzG.zze == 3) {
            zzB(2);
        }
        zzlq zzlqVar = this.zzs;
        zzln zzlnVarZzm = zzlqVar.zzm();
        zzln zzlnVarZzp = zzlnVarZzm;
        while (zzlnVarZzp != null && !zzwkVar.equals(zzlnVarZzp.zzg.zza)) {
            zzlnVarZzp = zzlnVarZzp.zzp();
        }
        if (z || zzlnVarZzm != zzlnVarZzp || (zzlnVarZzp != null && zzlnVarZzp.zza() + j < 0)) {
            zzaa();
            if (zzlnVarZzp != null) {
                while (zzlqVar.zzm() != zzlnVarZzp) {
                    zzlqVar.zzr();
                }
                zzlqVar.zzs(zzlnVarZzp);
                zzlnVarZzp.zzb(1000000000000L);
                zzap();
                zzlnVarZzp.zzh = true;
            }
        }
        zzab();
        if (zzlnVarZzp != null) {
            zzlqVar.zzs(zzlnVarZzp);
            if (!zzlnVarZzp.zze) {
                zzlnVarZzp.zzg = zzlnVarZzp.zzg.zza(j);
            } else if (zzlnVarZzp.zzf) {
                if (this.zzC) {
                    boolean z4 = this.zzB.zzi;
                    if (this.zzG.zza.zzg() || !zzlnVarZzp.zzg.zza.equals(this.zzG.zzb)) {
                        zzwi zzwiVar = zzlnVarZzp.zza;
                        j = zzwiVar.zzj(j);
                        zzwiVar.zzf(j - this.zzn, false);
                    } else {
                        zzmp[] zzmpVarArr = this.zzb;
                        boolean zZzF = true;
                        for (int i = 0; i < 2; i++) {
                            zzmp zzmpVar = zzmpVarArr[i];
                            if (zzmpVar.zzM()) {
                                zZzF &= zzmpVar.zzF(zzlnVarZzp, j);
                            }
                        }
                        if (zZzF) {
                            zzwi zzwiVar2 = zzlnVarZzp.zza;
                            long j2 = this.zzG.zzs;
                            zzmt zzmtVar = zzmt.zzb;
                            if (zzwiVar2.zzk(j2, zzmtVar) == zzwiVar2.zzk(j, zzmtVar)) {
                                z3 = false;
                            } else {
                                zzwi zzwiVar3 = zzlnVarZzp.zza;
                                j = zzwiVar3.zzj(j);
                                zzwiVar3.zzf(j - this.zzn, false);
                            }
                        } else {
                            zzwi zzwiVar4 = zzlnVarZzp.zza;
                            j = zzwiVar4.zzj(j);
                            zzwiVar4.zzf(j - this.zzn, false);
                        }
                    }
                } else {
                    zzwi zzwiVar5 = zzlnVarZzp.zza;
                    j = zzwiVar5.zzj(j);
                    zzwiVar5.zzf(j - this.zzn, false);
                }
            }
            zzU(j, z3);
            zzam();
        } else {
            zzlqVar.zzv();
            zzU(j, true);
        }
        zzas(false);
        this.zzi.zzh(2);
        return j;
    }

    private final void zzU(long j, boolean z) throws zziw {
        zzln zzlnVarZzm = this.zzs.zzm();
        long jZza = j + (zzlnVarZzm == null ? 1000000000000L : zzlnVarZzm.zza());
        this.zzT = jZza;
        this.zzo.zzc(jZza);
        zzmp[] zzmpVarArr = this.zzb;
        for (int i = 0; i < 2; i++) {
            zzmpVarArr[i].zzE(zzlnVarZzm, this.zzT, z);
        }
        for (zzln zzlnVarZzm2 = r0.zzm(); zzlnVarZzm2 != null; zzlnVarZzm2 = zzlnVarZzm2.zzp()) {
            for (zzaac zzaacVar : zzlnVarZzm2.zzr().zzc) {
            }
        }
    }

    private final void zzV() throws zziw {
        int i = 0;
        while (true) {
            zzmp[] zzmpVarArr = this.zzb;
            if (i >= 2) {
                return;
            }
            zzmpVarArr[i].zzz(this.zzC ? this.zzB : null);
            i++;
        }
    }

    private final void zzW(boolean z, boolean z2) {
        zzX(z || !this.zzQ, false, true, false);
        this.zzH.zza(z2 ? 1 : 0);
        this.zzg.zzc(this.zzv);
        this.zzz.zzc(this.zzG.zzl, 1);
        zzB(1);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x009f A[PHI: r2 r7 r9
  0x009f: PHI (r2v2 com.google.android.gms.internal.ads.zzwk) = (r2v1 com.google.android.gms.internal.ads.zzwk), (r2v6 com.google.android.gms.internal.ads.zzwk) binds: [B:28:0x0074, B:30:0x0099] A[DONT_GENERATE, DONT_INLINE]
  0x009f: PHI (r7v3 long) = (r7v2 long), (r7v11 long) binds: [B:28:0x0074, B:30:0x0099] A[DONT_GENERATE, DONT_INLINE]
  0x009f: PHI (r9v2 long) = (r9v1 long), (r9v5 long) binds: [B:28:0x0074, B:30:0x0099] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:42:0x00e4 A[PHI: r3
  0x00e4: PHI (r3v3 com.google.android.gms.internal.ads.zzbf) = 
  (r3v2 com.google.android.gms.internal.ads.zzbf)
  (r3v2 com.google.android.gms.internal.ads.zzbf)
  (r3v11 com.google.android.gms.internal.ads.zzbf)
  (r3v11 com.google.android.gms.internal.ads.zzbf)
 binds: [B:34:0x00ac, B:36:0x00b0, B:38:0x00c1, B:40:0x00d7] A[DONT_GENERATE, DONT_INLINE]] */
    private final void zzX(boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5;
        zzwk zzwkVar;
        zzbf zzbfVar;
        this.zzi.zzk(2);
        this.zzD = false;
        if (this.zzE != null) {
            this.zzH.zza(1);
            this.zzE = null;
        }
        this.zzX = null;
        zzaC(false, true);
        this.zzo.zzb();
        this.zzT = 1000000000000L;
        try {
            zzaa();
        } catch (zziw | RuntimeException e) {
            zzee.zzf("ExoPlayerImplInternal", "Disable failed.", e);
        }
        if (z) {
            zzmp[] zzmpVarArr = this.zzb;
            for (int i = 0; i < 2; i++) {
                try {
                    zzmpVarArr[i].zzG();
                } catch (RuntimeException e2) {
                    zzee.zzf("ExoPlayerImplInternal", "Reset failed.", e2);
                }
            }
        }
        this.zzR = 0;
        zzmd zzmdVar = this.zzG;
        zzwk zzwkVar2 = zzmdVar.zzb;
        long jLongValue = zzmdVar.zzs;
        long j = (this.zzG.zzb.zzb() || zzaB(this.zzG, this.zzm)) ? this.zzG.zzc : this.zzG.zzs;
        if (z2) {
            this.zzS = null;
            Pair pairZzY = zzY(this.zzG.zza);
            zzwkVar2 = (zzwk) pairZzY.first;
            jLongValue = ((Long) pairZzY.second).longValue();
            j = -9223372036854775807L;
            z5 = zzwkVar2.equals(this.zzG.zzb) ? false : true;
        }
        long j2 = jLongValue;
        long j3 = j;
        zzlq zzlqVar = this.zzs;
        zzlqVar.zzv();
        this.zzN = false;
        zzbf zzbfVarZzx = this.zzG.zza;
        if (z3 && (zzbfVarZzx instanceof zzmj)) {
            zzbfVarZzx = ((zzmj) zzbfVarZzx).zzx(this.zzt.zzq());
            if (zzwkVar2.zzb != -1) {
                Object obj = zzwkVar2.zza;
                zzbd zzbdVar = this.zzm;
                zzbfVarZzx.zzo(obj, zzbdVar);
                zzbe zzbeVar = this.zzl;
                zzbfVarZzx.zzb(zzbdVar.zzc, zzbeVar, 0L);
                if (zzbeVar.zzb()) {
                    zzbfVar = zzbfVarZzx;
                    zzwkVar = new zzwk(obj, zzwkVar2.zzd);
                } else {
                    zzwkVar = zzwkVar2;
                    zzbfVar = zzbfVarZzx;
                }
            } else {
                zzwkVar = zzwkVar2;
                zzbfVar = zzbfVarZzx;
            }
        } else {
            zzwkVar = zzwkVar2;
            zzbfVar = zzbfVarZzx;
        }
        zzmd zzmdVar2 = this.zzG;
        int i2 = zzmdVar2.zze;
        zziw zziwVar = z4 ? null : zzmdVar2.zzf;
        zzyn zzynVar = z5 ? zzyn.zza : zzmdVar2.zzh;
        zzaak zzaakVar = z5 ? this.zzf : zzmdVar2.zzi;
        List listZzi = z5 ? zzguf.zzi() : zzmdVar2.zzj;
        zzmd zzmdVar3 = this.zzG;
        this.zzG = new zzmd(zzbfVar, zzwkVar, j3, j2, i2, zziwVar, false, zzynVar, zzaakVar, listZzi, zzwkVar, zzmdVar3.zzl, zzmdVar3.zzm, zzmdVar3.zzn, zzmdVar3.zzo, j2, 0L, j2, 0L, false);
        if (z3) {
            zzlqVar.zzj();
            this.zzt.zzg();
        }
    }

    private final Pair zzY(zzbf zzbfVar) {
        long j = 0;
        if (zzbfVar.zzg()) {
            return Pair.create(zzmd.zzb(), 0L);
        }
        int iZzk = zzbfVar.zzk(this.zzP);
        zzbe zzbeVar = this.zzl;
        zzbd zzbdVar = this.zzm;
        Pair pairZzm = zzbfVar.zzm(zzbeVar, zzbdVar, iZzk, -9223372036854775807L);
        zzwk zzwkVarZzy = this.zzs.zzy(zzbfVar, pairZzm.first, 0L);
        long jLongValue = ((Long) pairZzm.second).longValue();
        if (zzwkVarZzy.zzb()) {
            zzbfVar.zzo(zzwkVarZzy.zza, zzbdVar);
            if (zzwkVarZzy.zzc == zzbdVar.zzd(zzwkVarZzy.zzb)) {
                zzbdVar.zzj();
            }
        } else {
            j = jLongValue;
        }
        return Pair.create(zzwkVarZzy, Long.valueOf(j));
    }

    private final void zzZ(zzbf zzbfVar, zzbf zzbfVar2) {
        if (zzbfVar.zzg() && zzbfVar2.zzg()) {
            return;
        }
        ArrayList arrayList = this.zzp;
        int size = arrayList.size() - 1;
        if (size < 0) {
            Collections.sort(arrayList);
        } else {
            Object obj = ((zzlb) arrayList.get(size)).zzb;
            String str = zzfj.zza;
            throw null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zzaA, reason: merged with bridge method [inline-methods] */
    public final boolean zzw() {
        if (!this.zzC) {
            return false;
        }
        boolean z = this.zzB.zzg;
        return true;
    }

    private static boolean zzaB(zzmd zzmdVar, zzbd zzbdVar) {
        zzwk zzwkVar = zzmdVar.zzb;
        zzbf zzbfVar = zzmdVar.zza;
        return zzbfVar.zzg() || zzbfVar.zzo(zzwkVar.zza, zzbdVar).zzf;
    }

    private final void zzaC(boolean z, boolean z2) {
        this.zzL = z;
        long jElapsedRealtime = -9223372036854775807L;
        if (z && !z2) {
            jElapsedRealtime = SystemClock.elapsedRealtime();
        }
        this.zzM = jElapsedRealtime;
    }

    @Nullable
    private static Pair zzaD(zzbf zzbfVar, zzle zzleVar, boolean z, int i, boolean z2, zzbe zzbeVar, zzbd zzbdVar) {
        zzbf zzbfVar2 = zzleVar.zza;
        if (zzbfVar.zzg()) {
            return null;
        }
        zzbf zzbfVar3 = true == zzbfVar2.zzg() ? zzbfVar : zzbfVar2;
        try {
            Pair pairZzm = zzbfVar3.zzm(zzbeVar, zzbdVar, zzleVar.zzb, zzleVar.zzc);
            if (zzbfVar.equals(zzbfVar3)) {
                return pairZzm;
            }
            if (zzbfVar.zze(pairZzm.first) != -1) {
                return (zzbfVar3.zzo(pairZzm.first, zzbdVar).zzf && zzbfVar3.zzb(zzbdVar.zzc, zzbeVar, 0L).zzn == zzbfVar3.zze(pairZzm.first)) ? zzbfVar.zzm(zzbeVar, zzbdVar, zzbfVar.zzo(pairZzm.first, zzbdVar).zzc, zzleVar.zzc) : pairZzm;
            }
            int iZzr = zzr(zzbeVar, zzbdVar, i, z2, pairZzm.first, zzbfVar3, zzbfVar);
            if (iZzr != -1) {
                return zzbfVar.zzm(zzbeVar, zzbdVar, iZzr, -9223372036854775807L);
            }
            return null;
        } catch (IndexOutOfBoundsException unused) {
        }
    }

    private static final void zzaE(zzmh zzmhVar) throws zziw {
        zzmhVar.zzh();
        try {
            zzmhVar.zza().zzx(zzmhVar.zzc(), zzmhVar.zze());
        } finally {
            zzmhVar.zzi(true);
        }
    }

    private static final boolean zzaF(@Nullable zzln zzlnVar) {
        if (zzlnVar != null) {
            try {
                if (zzlnVar.zze) {
                    zzyc[] zzycVarArr = zzlnVar.zzc;
                    for (int i = 0; i < 2; i++) {
                        zzyc zzycVar = zzycVarArr[i];
                        if (zzycVar != null) {
                            zzycVar.zzc();
                        }
                    }
                } else {
                    zzlnVar.zza.zzc();
                }
                if (zzlnVar.zzg() != Long.MIN_VALUE) {
                    return true;
                }
            } catch (IOException unused) {
            }
        }
        return false;
    }

    private final void zzaa() throws zziw {
        int i = 0;
        while (true) {
            zzmp[] zzmpVarArr = this.zzb;
            if (i >= 2) {
                this.zzaa = -9223372036854775807L;
                return;
            }
            int iZzd = zzmpVarArr[i].zzd();
            zzmpVarArr[i].zzA(this.zzo);
            zzN(i, false);
            this.zzR -= iZzd;
            i++;
        }
    }

    private final void zzab() {
        if (this.zzy && zzaz()) {
            zzmp[] zzmpVarArr = this.zzb;
            for (int i = 0; i < 2; i++) {
                zzmp zzmpVar = zzmpVarArr[i];
                int iZzd = zzmpVar.zzd();
                zzmpVar.zzC(this.zzo);
                this.zzR -= iZzd - zzmpVar.zzd();
            }
            this.zzaa = -9223372036854775807L;
        }
    }

    private final void zzac() throws zziw {
        zzad();
        zzI(true);
    }

    private final void zzad() throws zziw {
        zziu zziuVar = this.zzo;
        float f = zziuVar.zzj().zzb;
        zzlq zzlqVar = this.zzs;
        zzln zzlnVarZzm = zzlqVar.zzm();
        zzln zzlnVarZzn = zzlqVar.zzn();
        zzaak zzaakVar = null;
        boolean z = true;
        while (zzlnVarZzm != null && zzlnVarZzm.zze) {
            zzmd zzmdVar = this.zzG;
            zzaak zzaakVarZzk = zzlnVarZzm.zzk(f, zzmdVar.zza, zzmdVar.zzl);
            zzaak zzaakVar2 = zzlnVarZzm == zzlqVar.zzm() ? zzaakVarZzk : zzaakVar;
            zzaak zzaakVarZzr = zzlnVarZzm.zzr();
            boolean z2 = false;
            if (zzaakVarZzr != null) {
                zzaac[] zzaacVarArr = zzaakVarZzk.zzc;
                if (zzaakVarZzr.zzc.length == zzaacVarArr.length) {
                    int i = 0;
                    while (true) {
                        if (i >= zzaacVarArr.length) {
                            if (zzlnVarZzm != zzlnVarZzn) {
                                z2 = true;
                            }
                            z &= z2;
                            zzlnVarZzm = zzlnVarZzm.zzp();
                            zzaakVar = zzaakVar2;
                        } else if (zzaakVarZzk.zzb(zzaakVarZzr, i)) {
                            i++;
                        }
                    }
                }
            }
            int i2 = 2;
            if (z) {
                zzln zzlnVarZzm2 = zzlqVar.zzm();
                int iZzs = zzlqVar.zzs(zzlnVarZzm2) & 1;
                zzmp[] zzmpVarArr = this.zzb;
                boolean[] zArr = new boolean[2];
                zzaakVar2.getClass();
                long jZzm = zzlnVarZzm2.zzm(zzaakVar2, this.zzG.zzs, 1 == iZzs, zArr);
                zzmd zzmdVar2 = this.zzG;
                boolean z3 = (zzmdVar2.zze == 4 || jZzm == zzmdVar2.zzs) ? false : true;
                zzmd zzmdVar3 = this.zzG;
                zzln zzlnVar = zzlnVarZzm2;
                this.zzG = zzao(zzmdVar3.zzb, jZzm, zzmdVar3.zzc, zzmdVar3.zzd, z3, 5);
                if (z3) {
                    zzU(jZzm, true);
                }
                zzab();
                i2 = 2;
                boolean[] zArr2 = new boolean[2];
                int i3 = 0;
                while (i3 < 2) {
                    int iZzd = zzmpVarArr[i3].zzd();
                    zArr2[i3] = zzmpVarArr[i3].zzM();
                    zzln zzlnVar2 = zzlnVar;
                    zzmpVarArr[i3].zzD(zzlnVar2.zzc[i3], zziuVar, this.zzT, zArr[i3]);
                    if (iZzd - zzmpVarArr[i3].zzd() > 0) {
                        zzN(i3, false);
                    }
                    this.zzR -= iZzd - zzmpVarArr[i3].zzd();
                    i3++;
                    zzlnVar = zzlnVar2;
                }
                zzaq(zArr2, this.zzT);
                zzlnVar.zzh = true;
            } else {
                zzlqVar.zzs(zzlnVarZzm);
                if (zzlnVarZzm.zze) {
                    long jMax = Math.max(zzlnVarZzm.zzg.zzb, this.zzT - zzlnVarZzm.zza());
                    if (this.zzy && zzaz() && zzlqVar.zzo() == zzlnVarZzm) {
                        zzab();
                    }
                    zzlnVarZzm.zzl(zzaakVarZzk, jMax, false);
                }
            }
            zzas(true);
            if (this.zzG.zze != 4) {
                zzam();
                zzL();
                this.zzi.zzh(i2);
                return;
            }
            return;
        }
    }

    private final boolean zzae() {
        zzln zzlnVarZzm = this.zzs.zzm();
        long j = zzlnVarZzm.zzg.zze;
        if (!zzlnVarZzm.zze) {
            return false;
        }
        if (j == -9223372036854775807L || this.zzG.zzs < j) {
            return true;
        }
        return !zzax();
    }

    /* JADX WARN: Code duplicated, block: B:213:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:216:0x03d2  */
    /* JADX WARN: Code duplicated, block: B:218:0x03da  */
    /* JADX WARN: Code duplicated, block: B:220:0x03e4 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:226:0x03f7  */
    /* JADX WARN: Code duplicated, block: B:228:0x03fa  */
    /* JADX WARN: Code duplicated, block: B:229:0x03fc  */
    /* JADX WARN: Code duplicated, block: B:233:0x0409  */
    /* JADX WARN: Code duplicated, block: B:237:0x0432  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r13v9, types: [boolean] */
    /* JADX WARN: Type inference failed for: r19v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r19v10 */
    /* JADX WARN: Type inference failed for: r19v11 */
    /* JADX WARN: Type inference failed for: r19v12 */
    /* JADX WARN: Type inference failed for: r19v13 */
    /* JADX WARN: Type inference failed for: r19v14 */
    /* JADX WARN: Type inference failed for: r19v16 */
    /* JADX WARN: Type inference failed for: r19v17 */
    /* JADX WARN: Type inference failed for: r19v18 */
    /* JADX WARN: Type inference failed for: r19v19 */
    /* JADX WARN: Type inference failed for: r19v20 */
    /* JADX WARN: Type inference failed for: r19v21 */
    /* JADX WARN: Type inference failed for: r19v22 */
    /* JADX WARN: Type inference failed for: r19v23 */
    /* JADX WARN: Type inference failed for: r19v24 */
    /* JADX WARN: Type inference failed for: r19v25 */
    /* JADX WARN: Type inference failed for: r19v3 */
    /* JADX WARN: Type inference failed for: r19v4 */
    /* JADX WARN: Type inference failed for: r19v5 */
    /* JADX WARN: Type inference failed for: r19v8 */
    /* JADX WARN: Type inference failed for: r19v9 */
    /* JADX WARN: Type inference failed for: r32v0, types: [com.google.android.gms.internal.ads.zzlf] */
    private final void zzaf(zzbf zzbfVar, boolean z) throws Throwable {
        ?? Zzb;
        Object obj;
        zzwk zzwkVar;
        zzbd zzbdVar;
        long j;
        int i;
        long j2;
        int iZzk;
        boolean z2;
        boolean z3;
        long jMax;
        boolean z4;
        boolean z5;
        long jMin;
        boolean z6;
        long jZzah;
        long jZzS;
        boolean z7;
        boolean z8;
        boolean z9;
        zzwk zzwkVarZzb;
        int i2;
        long jLongValue;
        boolean z10;
        int iZzk2;
        boolean z11;
        boolean z12;
        boolean z13;
        char c;
        int i3;
        char c2;
        ?? r19;
        Object obj2;
        long j3;
        ?? r110;
        ?? r111;
        int i4;
        ?? r112;
        char c3;
        zzmd zzmdVar = this.zzG;
        zzle zzleVar = this.zzS;
        int i5 = this.zzO;
        boolean z14 = this.zzP;
        if (zzbfVar.zzg()) {
            zzwkVarZzb = zzmd.zzb();
            j = -9223372036854775807L;
            z7 = false;
            z8 = true;
            z6 = true;
            z9 = false;
            jZzS = 0;
            jZzah = 0;
        } else {
            zzbd zzbdVar2 = this.zzm;
            zzwk zzwkVar2 = zzmdVar.zzb;
            Object obj3 = zzwkVar2.zza;
            boolean zZzaB = zzaB(zzmdVar, zzbdVar2);
            Zzb = zzwkVar2.zzb();
            long j4 = (Zzb != 0 || zZzaB) ? zzmdVar.zzc : zzmdVar.zzs;
            zzbe zzbeVar = this.zzl;
            if (zzleVar != null) {
                obj = obj3;
                zzwkVar = zzwkVar2;
                long j5 = j4;
                Pair pairZzaD = zzaD(zzbfVar, zzleVar, true, i5, z14, zzbeVar, zzbdVar2);
                if (pairZzaD == null) {
                    iZzk2 = zzbfVar.zzk(z14);
                    obj = obj;
                    zzbdVar = zzbdVar2;
                    jLongValue = j5;
                    z13 = true;
                    z11 = false;
                    z12 = false;
                } else {
                    if (zzleVar.zzc == -9223372036854775807L) {
                        zzbdVar = zzbdVar2;
                        iZzk2 = zzbfVar.zzo(pairZzaD.first, zzbdVar).zzc;
                        obj = obj;
                        jLongValue = j5;
                        z10 = false;
                    } else {
                        zzbdVar = zzbdVar2;
                        Object obj4 = pairZzaD.first;
                        jLongValue = ((Long) pairZzaD.second).longValue();
                        obj = obj4;
                        z10 = true;
                        iZzk2 = -1;
                    }
                    z11 = zzmdVar.zze == 4;
                    z12 = z10;
                    z13 = false;
                }
                z3 = z13;
                z4 = z12;
                iZzk = iZzk2;
                i = -1;
                z2 = z11;
                long j6 = jLongValue;
                j2 = j5;
                j = j6;
            } else {
                obj = obj3;
                zzwkVar = zzwkVar2;
                zzbdVar = zzbdVar2;
                j = j4;
                zzbf zzbfVar2 = zzmdVar.zza;
                if (zzbfVar2.zzg()) {
                    iZzk = zzbfVar.zzk(z14);
                    j2 = j;
                    z2 = false;
                    z3 = false;
                    i = -1;
                } else if (zzbfVar.zze(obj) == -1) {
                    i = -1;
                    int iZzr = zzr(zzbeVar, zzbdVar, i5, z14, obj, zzbfVar2, zzbfVar);
                    if (iZzr == -1) {
                        iZzr = zzbfVar.zzk(z14);
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    iZzk = iZzr;
                    z3 = z5;
                    j2 = j;
                    z2 = false;
                } else {
                    i = -1;
                    if (j == -9223372036854775807L) {
                        z2 = false;
                        z3 = false;
                        z4 = false;
                        iZzk = zzbfVar.zzo(obj, zzbdVar).zzc;
                        j2 = j;
                        obj = obj;
                    } else if (zZzaB) {
                        zzbfVar2.zzo(obj, zzbdVar);
                        if (zzbfVar2.zzb(zzbdVar.zzc, zzbeVar, 0L).zzn == zzbfVar2.zze(obj)) {
                            Pair pairZzm = zzbfVar.zzm(zzbeVar, zzbdVar, zzbfVar.zzo(obj, zzbdVar).zzc, j);
                            Object obj5 = pairZzm.first;
                            long jLongValue2 = ((Long) pairZzm.second).longValue();
                            obj = obj5;
                            jMax = jLongValue2;
                            j2 = j;
                        } else {
                            if (zzbfVar.zzo(obj, zzbdVar).zzd != -9223372036854775807L) {
                                long j7 = zzbdVar.zzd - 1;
                                String str = zzfj.zza;
                                j2 = j;
                                jMax = Math.max(0L, Math.min(j2, j7));
                            } else {
                                j2 = j;
                                jMax = j2;
                            }
                            obj = obj;
                        }
                        j = jMax;
                        iZzk = -1;
                        z2 = false;
                        z3 = false;
                        z4 = true;
                    } else {
                        j2 = j;
                        j = j2;
                        iZzk = -1;
                        z2 = false;
                        z3 = false;
                    }
                }
                z4 = false;
            }
            if (iZzk != i) {
                j = j;
                Pair pairZzm2 = zzbfVar.zzm(zzbeVar, zzbdVar, iZzk, -9223372036854775807L);
                Object obj6 = pairZzm2.first;
                long jLongValue3 = ((Long) pairZzm2.second).longValue();
                obj = obj6;
                jMin = jLongValue3;
                j = -9223372036854775807L;
            } else {
                j = j;
                jMin = j;
            }
            zzwk zzwkVarZzy = this.zzs.zzy(zzbfVar, obj, jMin);
            int i6 = zzwkVarZzy.zze;
            boolean z15 = i6 == i || ((i2 = zzwkVar.zze) != i && i6 >= i2);
            boolean zEquals = obj.equals(obj);
            boolean z16 = zEquals && !zzwkVar.zzb() && !zzwkVarZzy.zzb() && z15;
            zzbd zzbdVarZzo = zzbfVar.zzo(obj, zzbdVar);
            if (!zZzaB && j2 == j && obj.equals(zzwkVarZzy.zza)) {
                if (zzwkVar.zzb()) {
                    zzbdVarZzo.zzk(zzwkVar.zzb);
                }
                if (zzwkVarZzy.zzb()) {
                    zzbdVarZzo.zzk(zzwkVarZzy.zzb);
                }
            }
            z6 = true;
            if (true == z16) {
                zzwkVarZzy = zzwkVar;
            }
            if (!zzwkVarZzy.zzb()) {
                if (zEquals && zzwkVar.zzb()) {
                    zza zzaVarZza = zzbfVar.zzo(obj, zzbdVar).zzg.zza(zzwkVar.zzb);
                    long j8 = zzaVarZza.zzi;
                    long j9 = zzmdVar.zzc;
                    jZzah = 0;
                    if (j9 == -9223372036854775807L || j9 < 0) {
                        int i7 = zzaVarZza.zzb;
                        int i8 = zzwkVar.zzc;
                        if (i7 > i8 && zzaVarZza.zze[i8] == 2) {
                            long j10 = zzbfVar.zzo(obj, zzbdVar).zzd;
                            if (j10 != -9223372036854775807L) {
                                jMin = Math.min(j10 - 1, jMin);
                            }
                            j = jMin;
                        }
                    }
                }
                jZzS = jMin;
                z7 = z2;
                z8 = z3;
                z9 = z4;
                zzwkVarZzb = zzwkVarZzy;
            } else if (zzwkVarZzy.equals(zzwkVar)) {
                jMin = zzmdVar.zzs;
            } else {
                zzbfVar.zzo(zzwkVarZzy.zza, zzbdVar);
                if (zzwkVarZzy.zzc == zzbdVar.zzd(zzwkVarZzy.zzb)) {
                    zzbdVar.zzj();
                }
                jMin = 0;
            }
            jZzah = 0;
            jZzS = jMin;
            z7 = z2;
            z8 = z3;
            z9 = z4;
            zzwkVarZzb = zzwkVarZzy;
        }
        boolean z17 = (this.zzG.zzb.equals(zzwkVarZzb) && jZzS == this.zzG.zzs) ? false : z6 ? 1 : 0;
        if (z8) {
            try {
                if (this.zzG.zze != z6) {
                    c = 4;
                    try {
                        zzB(4);
                    } catch (Throwable th) {
                        th = th;
                        c2 = 4;
                        r19 = c2;
                        zzmd zzmdVar2 = this.zzG;
                        zzag(zzbfVar, zzwkVarZzb, zzmdVar2.zza, zzmdVar2.zzb, z6 == z9 ? jZzS : -9223372036854775807L, false);
                        if (z17) {
                            zzmd zzmdVar3 = this.zzG;
                            obj2 = zzmdVar3.zzb.zza;
                            zzbf zzbfVar3 = zzmdVar3.zza;
                            if (z17) {
                                z6 = false;
                            } else {
                                z6 = false;
                            }
                            if (z6) {
                                j3 = jZzS;
                            } else {
                                j3 = this.zzG.zzd;
                            }
                            r110 = r19;
                            if (zzbfVar.zze(obj2) != -1) {
                                r110 = 3;
                            }
                            this.zzG = zzao(zzwkVarZzb, jZzS, j, j3, z6, r110 == true ? 1 : 0);
                        } else {
                            zzmd zzmdVar4 = this.zzG;
                            obj2 = zzmdVar4.zzb.zza;
                            zzbf zzbfVar4 = zzmdVar4.zza;
                            if (z17) {
                                z6 = false;
                            } else {
                                z6 = false;
                            }
                            if (z6) {
                                j3 = jZzS;
                            } else {
                                j3 = this.zzG.zzd;
                            }
                            r110 = r19;
                            if (zzbfVar.zze(obj2) != -1) {
                                r110 = 3;
                            }
                            this.zzG = zzao(zzwkVarZzb, jZzS, j, j3, z6, r110 == true ? 1 : 0);
                        }
                        zzaj();
                        zzZ(zzbfVar, this.zzG.zza);
                        this.zzG = this.zzG.zzd(zzbfVar);
                        if (!zzbfVar.zzg()) {
                            this.zzS = null;
                        }
                        zzas(false);
                        this.zzi.zzh(2);
                        throw th;
                    }
                } else {
                    c = 4;
                }
                i3 = 0;
                try {
                    zzX(false, false, false, z6);
                } catch (Throwable th2) {
                    th = th2;
                    c2 = c;
                    r19 = c2;
                    zzmd zzmdVar5 = this.zzG;
                    zzag(zzbfVar, zzwkVarZzb, zzmdVar5.zza, zzmdVar5.zzb, z6 == z9 ? jZzS : -9223372036854775807L, false);
                    if (z17 || j != this.zzG.zzc) {
                        zzmd zzmdVar6 = this.zzG;
                        obj2 = zzmdVar6.zzb.zza;
                        zzbf zzbfVar5 = zzmdVar6.zza;
                        if (z17 || !z || zzbfVar5.zzg() || zzbfVar5.zzo(obj2, this.zzm).zzf) {
                            z6 = false;
                        }
                        if (z6) {
                            j3 = jZzS;
                        } else {
                            j3 = this.zzG.zzd;
                        }
                        r110 = r19;
                        if (zzbfVar.zze(obj2) != -1) {
                            r110 = 3;
                        }
                        this.zzG = zzao(zzwkVarZzb, jZzS, j, j3, z6, r110 == true ? 1 : 0);
                    }
                    zzaj();
                    zzZ(zzbfVar, this.zzG.zza);
                    this.zzG = this.zzG.zzd(zzbfVar);
                    if (!zzbfVar.zzg()) {
                        this.zzS = null;
                    }
                    zzas(false);
                    this.zzi.zzh(2);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                c = 4;
                c2 = c;
                r19 = c2;
                zzmd zzmdVar7 = this.zzG;
                zzag(zzbfVar, zzwkVarZzb, zzmdVar7.zza, zzmdVar7.zzb, z6 == z9 ? jZzS : -9223372036854775807L, false);
                if (z17) {
                    zzmd zzmdVar8 = this.zzG;
                    obj2 = zzmdVar8.zzb.zza;
                    zzbf zzbfVar6 = zzmdVar8.zza;
                    if (z17) {
                        z6 = false;
                    } else {
                        z6 = false;
                    }
                    if (z6) {
                        j3 = jZzS;
                    } else {
                        j3 = this.zzG.zzd;
                    }
                    r110 = r19;
                    if (zzbfVar.zze(obj2) != -1) {
                        r110 = 3;
                    }
                    this.zzG = zzao(zzwkVarZzb, jZzS, j, j3, z6, r110 == true ? 1 : 0);
                } else {
                    zzmd zzmdVar9 = this.zzG;
                    obj2 = zzmdVar9.zzb.zza;
                    zzbf zzbfVar7 = zzmdVar9.zza;
                    if (z17) {
                        z6 = false;
                    } else {
                        z6 = false;
                    }
                    if (z6) {
                        j3 = jZzS;
                    } else {
                        j3 = this.zzG.zzd;
                    }
                    r110 = r19;
                    if (zzbfVar.zze(obj2) != -1) {
                        r110 = 3;
                    }
                    this.zzG = zzao(zzwkVarZzb, jZzS, j, j3, z6, r110 == true ? 1 : 0);
                }
                zzaj();
                zzZ(zzbfVar, this.zzG.zza);
                this.zzG = this.zzG.zzd(zzbfVar);
                if (!zzbfVar.zzg()) {
                    this.zzS = null;
                }
                zzas(false);
                this.zzi.zzh(2);
                throw th;
            }
        } else {
            i3 = 0;
            c = 4;
        }
        zzmp[] zzmpVarArr = this.zzb;
        for (int i9 = i3; i9 < 2; i9 += z6 ? 1 : 0) {
            zzmpVarArr[i9].zzn(zzbfVar);
        }
        try {
            if (z17) {
                c3 = c;
                i4 = i3;
                if (!zzbfVar.zzg()) {
                    zzlq zzlqVar = this.zzs;
                    for (zzln zzlnVarZzm = zzlqVar.zzm(); zzlnVarZzm != null; zzlnVarZzm = zzlnVarZzm.zzp()) {
                        if (zzlnVarZzm.zzg.zza.equals(zzwkVarZzb)) {
                            r112 = c3;
                            zzlnVarZzm.zzg = zzlqVar.zzx(zzbfVar, zzlnVarZzm.zzg);
                            zzlnVarZzm.zzs();
                        } else {
                            r112 = c3;
                        }
                    }
                    r112 = c3;
                    jZzS = zzS(zzwkVarZzb, jZzS, z7);
                    r112 = c3;
                }
            } else {
                try {
                    zzlq zzlqVar2 = this.zzs;
                    long jZzah2 = zzlqVar2.zzn() == null ? jZzah : zzah(zzlqVar2.zzn());
                    if (zzaz() && zzlqVar2.zzo() != null) {
                        jZzah = zzah(zzlqVar2.zzo());
                    }
                    Zzb = c;
                    try {
                        int iZzw = zzlqVar2.zzw(zzbfVar, this.zzT, jZzah2, jZzah);
                        if ((iZzw & 1) != 0) {
                            i4 = 0;
                            zzI(false);
                            r112 = Zzb;
                        } else {
                            i4 = 0;
                            if ((iZzw & 2) != 0) {
                                r112 = Zzb;
                                zzab();
                                r112 = Zzb;
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        c = 0;
                        r111 = Zzb;
                        r19 = r111;
                        zzmd zzmdVar10 = this.zzG;
                        zzag(zzbfVar, zzwkVarZzb, zzmdVar10.zza, zzmdVar10.zzb, z6 == z9 ? jZzS : -9223372036854775807L, false);
                        if (z17) {
                            zzmd zzmdVar11 = this.zzG;
                            obj2 = zzmdVar11.zzb.zza;
                            zzbf zzbfVar8 = zzmdVar11.zza;
                            if (z17) {
                                z6 = false;
                            } else {
                                z6 = false;
                            }
                            if (z6) {
                                j3 = jZzS;
                            } else {
                                j3 = this.zzG.zzd;
                            }
                            r110 = r19;
                            if (zzbfVar.zze(obj2) != -1) {
                                r110 = 3;
                            }
                            this.zzG = zzao(zzwkVarZzb, jZzS, j, j3, z6, r110 == true ? 1 : 0);
                        } else {
                            zzmd zzmdVar12 = this.zzG;
                            obj2 = zzmdVar12.zzb.zza;
                            zzbf zzbfVar9 = zzmdVar12.zza;
                            if (z17) {
                                z6 = false;
                            } else {
                                z6 = false;
                            }
                            if (z6) {
                                j3 = jZzS;
                            } else {
                                j3 = this.zzG.zzd;
                            }
                            r110 = r19;
                            if (zzbfVar.zze(obj2) != -1) {
                                r110 = 3;
                            }
                            this.zzG = zzao(zzwkVarZzb, jZzS, j, j3, z6, r110 == true ? 1 : 0);
                        }
                        zzaj();
                        zzZ(zzbfVar, this.zzG.zza);
                        this.zzG = this.zzG.zzd(zzbfVar);
                        if (!zzbfVar.zzg()) {
                            this.zzS = null;
                        }
                        zzas(false);
                        this.zzi.zzh(2);
                        throw th;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    r111 = c;
                    r19 = r111;
                    zzmd zzmdVar13 = this.zzG;
                    zzag(zzbfVar, zzwkVarZzb, zzmdVar13.zza, zzmdVar13.zzb, z6 == z9 ? jZzS : -9223372036854775807L, false);
                    if (z17) {
                        zzmd zzmdVar14 = this.zzG;
                        obj2 = zzmdVar14.zzb.zza;
                        zzbf zzbfVar10 = zzmdVar14.zza;
                        if (z17) {
                            z6 = false;
                        } else {
                            z6 = false;
                        }
                        if (z6) {
                            j3 = jZzS;
                        } else {
                            j3 = this.zzG.zzd;
                        }
                        r110 = r19;
                        if (zzbfVar.zze(obj2) != -1) {
                            r110 = 3;
                        }
                        this.zzG = zzao(zzwkVarZzb, jZzS, j, j3, z6, r110 == true ? 1 : 0);
                    } else {
                        zzmd zzmdVar15 = this.zzG;
                        obj2 = zzmdVar15.zzb.zza;
                        zzbf zzbfVar11 = zzmdVar15.zza;
                        if (z17) {
                            z6 = false;
                        } else {
                            z6 = false;
                        }
                        if (z6) {
                            j3 = jZzS;
                        } else {
                            j3 = this.zzG.zzd;
                        }
                        r110 = r19;
                        if (zzbfVar.zze(obj2) != -1) {
                            r110 = 3;
                        }
                        this.zzG = zzao(zzwkVarZzb, jZzS, j, j3, z6, r110 == true ? 1 : 0);
                    }
                    zzaj();
                    zzZ(zzbfVar, this.zzG.zza);
                    this.zzG = this.zzG.zzd(zzbfVar);
                    if (!zzbfVar.zzg()) {
                        this.zzS = null;
                    }
                    zzas(false);
                    this.zzi.zzh(2);
                    throw th;
                }
            }
            r112 = Zzb;
            r112 = c3;
            zzmd zzmdVar16 = this.zzG;
            zzbf zzbfVar12 = zzmdVar16.zza;
            zzwk zzwkVar3 = zzmdVar16.zzb;
            long j11 = z6 != z9 ? -9223372036854775807L : jZzS;
            ?? r13 = i4;
            zzag(zzbfVar, zzwkVarZzb, zzbfVar12, zzwkVar3, j11, false);
            if (z17 || j != this.zzG.zzc) {
                zzmd zzmdVar17 = this.zzG;
                Object obj7 = zzmdVar17.zzb.zza;
                zzbf zzbfVar13 = zzmdVar17.zza;
                if (!z17 || !z || zzbfVar13.zzg() || zzbfVar13.zzo(obj7, this.zzm).zzf) {
                    z6 = r13 == true ? 1 : 0;
                }
                long j12 = z6 ? jZzS : this.zzG.zzd;
                ?? r113 = r112;
                if (zzbfVar.zze(obj7) != -1) {
                    r113 = 3;
                }
                this.zzG = zzao(zzwkVarZzb, jZzS, j, j12, z6, r113 == true ? 1 : 0);
            }
            zzaj();
            zzZ(zzbfVar, this.zzG.zza);
            this.zzG = this.zzG.zzd(zzbfVar);
            if (!zzbfVar.zzg()) {
                this.zzS = null;
            }
            zzas(r13);
            this.zzi.zzh(2);
        } catch (Throwable th6) {
            th = th6;
        }
    }

    private final void zzag(zzbf zzbfVar, zzwk zzwkVar, zzbf zzbfVar2, zzwk zzwkVar2, long j, boolean z) throws zziw {
        if (!zzP(zzbfVar, zzwkVar)) {
            zzav zzavVar = zzwkVar.zzb() ? zzav.zza : this.zzG.zzo;
            if (this.zzo.zzj().equals(zzavVar)) {
                return;
            }
            zzM(zzavVar);
            zzal(this.zzG.zzo, zzavVar.zzb, false, false);
            return;
        }
        Object obj = zzwkVar.zza;
        zzbd zzbdVar = this.zzm;
        int i = zzbfVar.zzo(obj, zzbdVar).zzc;
        zzbe zzbeVar = this.zzl;
        zzbfVar.zzb(i, zzbeVar, 0L);
        zzip zzipVar = this.zzad;
        zzaf zzafVar = zzbeVar.zzj;
        String str = zzfj.zza;
        zzipVar.zza(zzafVar);
        if (j != -9223372036854775807L) {
            zzipVar.zzb(zzO(zzbfVar, obj, j));
            return;
        }
        if (!Objects.equals(!zzbfVar2.zzg() ? zzbfVar2.zzb(zzbfVar2.zzo(zzwkVar2.zza, zzbdVar).zzc, zzbeVar, 0L).zzb : null, zzbeVar.zzb) || z) {
            zzipVar.zzb(-9223372036854775807L);
        }
    }

    private final long zzah(zzln zzlnVar) {
        if (zzlnVar == null) {
            return 0L;
        }
        long jZza = zzlnVar.zza();
        if (zzlnVar.zze) {
            int i = 0;
            while (true) {
                zzmp[] zzmpVarArr = this.zzb;
                if (i >= 2) {
                    break;
                }
                if (zzmpVarArr[i].zzp(zzlnVar)) {
                    long jZzf = zzmpVarArr[i].zzf(zzlnVar);
                    if (jZzf == Long.MIN_VALUE) {
                        return Long.MIN_VALUE;
                    }
                    jZza = Math.max(jZzf, jZza);
                }
                i++;
            }
        }
        return jZza;
    }

    private final void zzai() {
        zzlq zzlqVar = this.zzs;
        zzlqVar.zzt();
        zzln zzlnVarZzl = zzlqVar.zzl();
        if (zzlnVarZzl != null) {
            if (!zzlnVarZzl.zzd || zzlnVarZzl.zze) {
                zzwi zzwiVar = zzlnVarZzl.zza;
                if (zzwiVar.zzn()) {
                    return;
                }
                if (this.zzg.zzj(this.zzv, this.zzG.zza, zzlnVarZzl.zzg.zza, zzlnVarZzl.zze ? zzwiVar.zzi() : 0L)) {
                    if (!zzlnVarZzl.zzd) {
                        zzlnVarZzl.zzt(this, zzlnVarZzl.zzg.zzb);
                        return;
                    }
                    zzlk zzlkVar = new zzlk();
                    zzlkVar.zza(this.zzT - zzlnVarZzl.zza());
                    zzlkVar.zzb(this.zzo.zzj().zzb);
                    zzlkVar.zzc(this.zzM);
                    zzlnVarZzl.zzj(new zzll(zzlkVar, null));
                }
            }
        }
    }

    private final void zzaj() {
        zzln zzlnVarZzm = this.zzs.zzm();
        boolean z = false;
        if (zzlnVarZzm != null && zzlnVarZzm.zzg.zzi && this.zzJ) {
            z = true;
        }
        this.zzK = z;
    }

    private final void zzak(zzav zzavVar, boolean z) throws zziw {
        zzal(zzavVar, zzavVar.zzb, true, z);
    }

    private final void zzal(zzav zzavVar, float f, boolean z, boolean z2) throws zziw {
        int i;
        if (z) {
            if (z2) {
                this.zzH.zza(1);
            }
            zzmd zzmdVar = this.zzG;
            this.zzG = new zzmd(zzmdVar.zza, zzmdVar.zzb, zzmdVar.zzc, zzmdVar.zzd, zzmdVar.zze, zzmdVar.zzf, zzmdVar.zzg, zzmdVar.zzh, zzmdVar.zzi, zzmdVar.zzj, zzmdVar.zzk, zzmdVar.zzl, zzmdVar.zzm, zzmdVar.zzn, zzavVar, zzmdVar.zzq, zzmdVar.zzr, zzmdVar.zzs, zzmdVar.zzt, false);
        }
        float f2 = zzavVar.zzb;
        zzln zzlnVarZzm = this.zzs.zzm();
        while (true) {
            i = 0;
            if (zzlnVarZzm == null) {
                break;
            }
            zzaac[] zzaacVarArr = zzlnVarZzm.zzr().zzc;
            int length = zzaacVarArr.length;
            while (i < length) {
                zzaac zzaacVar = zzaacVarArr[i];
                i++;
            }
            zzlnVarZzm = zzlnVarZzm.zzp();
        }
        zzmp[] zzmpVarArr = this.zzb;
        while (i < 2) {
            zzmpVarArr[i].zzm(f, f2);
            i++;
        }
    }

    private final void zzam() {
        long jZza;
        long jZza2;
        zzlq zzlqVar;
        boolean zZzh;
        zzlq zzlqVar2 = this.zzs;
        if (zzaF(zzlqVar2.zzk())) {
            zzln zzlnVarZzk = zzlqVar2.zzk();
            long jZzau = zzau(zzlnVarZzk.zzg());
            if (zzlnVarZzk == zzlqVar2.zzm()) {
                jZza = this.zzT;
                jZza2 = zzlnVarZzk.zza();
            } else {
                jZza = this.zzT - zzlnVarZzk.zza();
                jZza2 = zzlnVarZzk.zzg.zzb;
            }
            zzlqVar = zzlqVar2;
            zzli zzliVar = new zzli(this.zzv, this.zzG.zza, zzlnVarZzk.zzg.zza, jZza - jZza2, jZzau, this.zzo.zzj().zzb, this.zzG.zzl, this.zzL, zzP(this.zzG.zza, zzlnVarZzk.zzg.zza) ? this.zzad.zze() : -9223372036854775807L, this.zzM);
            zzlj zzljVar = this.zzg;
            zZzh = zzljVar.zzh(zzliVar);
            zzln zzlnVarZzm = zzlqVar.zzm();
            if (!zZzh && zzlnVarZzm.zze && jZzau < 500000 && this.zzn > 0) {
                zzlnVarZzm.zza.zzf(this.zzG.zzs, false);
                zZzh = zzljVar.zzh(zzliVar);
            }
        } else {
            zzlqVar = zzlqVar2;
            zZzh = false;
        }
        this.zzN = zZzh;
        if (zZzh) {
            zzln zzlnVarZzk2 = zzlqVar.zzk();
            zzlnVarZzk2.getClass();
            zzlk zzlkVar = new zzlk();
            zzlkVar.zza(this.zzT - zzlnVarZzk2.zza());
            zzlkVar.zzb(this.zzo.zzj().zzb);
            zzlkVar.zzc(this.zzM);
            zzlnVarZzk2.zzj(new zzll(zzlkVar, null));
        }
        zzan();
    }

    private final void zzan() {
        zzln zzlnVarZzk = this.zzs.zzk();
        boolean z = true;
        if (!this.zzN && (zzlnVarZzk == null || !zzlnVarZzk.zza.zzn())) {
            z = false;
        }
        zzmd zzmdVar = this.zzG;
        if (z != zzmdVar.zzg) {
            this.zzG = zzmdVar.zzg(z);
        }
    }

    @CheckResult
    private final zzmd zzao(zzwk zzwkVar, long j, long j2, long j3, boolean z, int i) {
        List listZzi;
        zzyn zzynVar;
        zzaak zzaakVar;
        zzln zzlnVarZzm;
        int i2 = 0;
        this.zzW = (!this.zzW && j == this.zzG.zzs && zzwkVar.equals(this.zzG.zzb)) ? false : true;
        zzaj();
        zzmd zzmdVar = this.zzG;
        zzyn zzynVar2 = zzmdVar.zzh;
        zzaak zzaakVar2 = zzmdVar.zzi;
        List list = zzmdVar.zzj;
        if (this.zzt.zzb()) {
            zzlq zzlqVar = this.zzs;
            zzln zzlnVarZzm2 = zzlqVar.zzm();
            zzyn zzynVarZzq = zzlnVarZzm2 == null ? zzyn.zza : zzlnVarZzm2.zzq();
            zzaak zzaakVarZzr = zzlnVarZzm2 == null ? this.zzf : zzlnVarZzm2.zzr();
            zzaac[] zzaacVarArr = zzaakVarZzr.zzc;
            zzguc zzgucVar = new zzguc();
            boolean z2 = false;
            for (zzaac zzaacVar : zzaacVarArr) {
                if (zzaacVar != null) {
                    zzap zzapVar = zzaacVar.zzb(0).zzl;
                    if (zzapVar == null) {
                        zzgucVar.zzf(new zzap(-9223372036854775807L, new zzao[0]));
                    } else {
                        zzgucVar.zzf(zzapVar);
                        z2 = true;
                    }
                }
            }
            zzguf zzgufVarZzi = z2 ? zzgucVar.zzi() : zzguf.zzi();
            if (zzlnVarZzm2 != null) {
                zzlo zzloVar = zzlnVarZzm2.zzg;
                if (zzloVar.zzc != j2) {
                    zzlnVarZzm2.zzg = zzloVar.zzb(j2);
                }
            }
            if (zzlqVar.zzm() == zzlqVar.zzn() && (zzlnVarZzm = zzlqVar.zzm()) != null) {
                zzaak zzaakVarZzr2 = zzlnVarZzm.zzr();
                while (true) {
                    zzmp[] zzmpVarArr = this.zzb;
                    if (i2 >= 2) {
                        break;
                    }
                    if (zzaakVarZzr2.zza(i2)) {
                        if (zzmpVarArr[i2].zze() != 1) {
                            break;
                        }
                        int i3 = zzaakVarZzr2.zzb[i2].zzb;
                    }
                    i2++;
                }
            }
            listZzi = zzgufVarZzi;
            zzynVar = zzynVarZzq;
            zzaakVar = zzaakVarZzr;
        } else if (zzwkVar.equals(this.zzG.zzb)) {
            listZzi = list;
            zzynVar = zzynVar2;
            zzaakVar = zzaakVar2;
        } else {
            zzaakVar = this.zzf;
            zzynVar = zzyn.zza;
            listZzi = zzguf.zzi();
        }
        if (z) {
            this.zzH.zzc(i);
        }
        return this.zzG.zzc(zzwkVar, j, j2, j3, zzat(), zzynVar, zzaakVar, listZzi);
    }

    private final void zzap() throws zziw {
        zzaq(new boolean[2], this.zzs.zzn().zzc());
    }

    private final void zzaq(boolean[] zArr, long j) throws zziw {
        zzmp[] zzmpVarArr;
        zzln zzlnVarZzn = this.zzs.zzn();
        zzaak zzaakVarZzr = zzlnVarZzn.zzr();
        int i = 0;
        while (true) {
            zzmpVarArr = this.zzb;
            if (i >= 2) {
                break;
            }
            if (!zzaakVarZzr.zza(i)) {
                zzmpVarArr[i].zzG();
            }
            i++;
        }
        for (int i2 = 0; i2 < 2; i2++) {
            if (zzaakVarZzr.zza(i2) && !zzmpVarArr[i2].zzp(zzlnVarZzn)) {
                zzar(zzlnVarZzn, i2, zArr[i2], j);
            }
        }
    }

    private final void zzar(zzln zzlnVar, int i, boolean z, long j) throws zziw {
        zzmp zzmpVar = this.zzb[i];
        if (zzmpVar.zzM()) {
            return;
        }
        boolean z2 = zzlnVar == this.zzs.zzm();
        zzaak zzaakVarZzr = zzlnVar.zzr();
        zzmo zzmoVar = zzaakVarZzr.zzb[i];
        zzaac zzaacVar = zzaakVarZzr.zzc[i];
        boolean z3 = zzax() && this.zzG.zze == 3;
        boolean z4 = !z && z3;
        this.zzR++;
        zzmpVar.zzx(zzmoVar, zzaacVar, zzlnVar.zzc[i], this.zzT, z4, z2, j, zzlnVar.zza(), zzlnVar.zzg.zza, this.zzo);
        zzmpVar.zzy(11, new zzkt(this), zzlnVar);
        if (z3 && z2) {
            zzmpVar.zzv();
        }
    }

    private final void zzas(boolean z) {
        zzln zzlnVarZzk = this.zzs.zzk();
        zzwk zzwkVar = zzlnVarZzk == null ? this.zzG.zzb : zzlnVarZzk.zzg.zza;
        boolean zEquals = this.zzG.zzk.equals(zzwkVar);
        if (!zEquals) {
            this.zzG = this.zzG.zzh(zzwkVar);
        }
        zzmd zzmdVar = this.zzG;
        zzmdVar.zzq = zzlnVarZzk == null ? zzmdVar.zzs : zzlnVarZzk.zzf();
        this.zzG.zzr = zzat();
        if ((!zEquals || z) && zzlnVarZzk != null && zzlnVarZzk.zze) {
            zzaw(zzlnVarZzk.zzg.zza, zzlnVarZzk.zzq(), zzlnVarZzk.zzr());
        }
    }

    private final long zzat() {
        return zzau(this.zzG.zzq);
    }

    private final long zzau(long j) {
        zzln zzlnVarZzk = this.zzs.zzk();
        if (zzlnVarZzk == null) {
            return 0L;
        }
        return Math.max(0L, j - (this.zzT - zzlnVarZzk.zza()));
    }

    private final long zzav(zzln zzlnVar) {
        zzgrc.zzi(zzlnVar.zze);
        return (long) ((zzlnVar.zzc() - this.zzT) / this.zzo.zzj().zzb);
    }

    private final void zzaw(zzwk zzwkVar, zzyn zzynVar, zzaak zzaakVar) {
        long jZza;
        long jZza2;
        zzlq zzlqVar = this.zzs;
        zzln zzlnVarZzk = zzlqVar.zzk();
        zzlnVarZzk.getClass();
        if (zzlnVarZzk == zzlqVar.zzm()) {
            jZza = this.zzT;
            jZza2 = zzlnVarZzk.zza();
        } else {
            jZza = this.zzT - zzlnVarZzk.zza();
            jZza2 = zzlnVarZzk.zzg.zzb;
        }
        this.zzg.zzb(new zzli(this.zzv, this.zzG.zza, zzwkVar, jZza - jZza2, zzau(zzlnVarZzk.zzf()), this.zzo.zzj().zzb, this.zzG.zzl, this.zzL, zzP(this.zzG.zza, zzlnVarZzk.zzg.zza) ? this.zzad.zze() : -9223372036854775807L, this.zzM), zzynVar, zzaakVar.zzc);
    }

    private final boolean zzax() {
        zzmd zzmdVar = this.zzG;
        return zzmdVar.zzl && zzmdVar.zzn == 0;
    }

    private final void zzay(int i) throws Throwable {
        zzmp zzmpVar = this.zzb[i];
        try {
            zzln zzlnVarZzm = this.zzs.zzm();
            if (zzlnVarZzm == null) {
                throw null;
            }
            zzmpVar.zzu(zzlnVarZzm);
        } catch (IOException e) {
            e = e;
            zzmpVar.zze();
            throw e;
        } catch (RuntimeException e2) {
            e = e2;
            zzmpVar.zze();
            throw e;
        }
    }

    private final boolean zzaz() {
        if (!this.zzy) {
            return false;
        }
        zzmp[] zzmpVarArr = this.zzb;
        for (int i = 0; i < 2; i++) {
            if (zzmpVarArr[i].zzc()) {
                return true;
            }
        }
        return false;
    }

    public static int zzr(zzbe zzbeVar, zzbd zzbdVar, int i, boolean z, Object obj, zzbf zzbfVar, zzbf zzbfVar2) {
        Object obj2 = zzbfVar.zzb(zzbfVar.zzo(obj, zzbdVar).zzc, zzbeVar, 0L).zzb;
        for (int i2 = 0; i2 < zzbfVar2.zza(); i2++) {
            if (zzbfVar2.zzb(i2, zzbeVar, 0L).zzb.equals(obj2)) {
                return i2;
            }
        }
        int iZze = zzbfVar.zze(obj);
        int iZzc = zzbfVar.zzc();
        int iZzl = iZze;
        int iZze2 = -1;
        for (int i3 = 0; i3 < iZzc && iZze2 == -1; i3++) {
            iZzl = zzbfVar.zzl(iZzl, zzbdVar, zzbeVar, i, z);
            if (iZzl == -1) {
                iZze2 = -1;
                break;
            }
            iZze2 = zzbfVar2.zze(zzbfVar.zzf(iZzl));
        }
        if (iZze2 == -1) {
            return -1;
        }
        return zzbfVar2.zzd(iZze2, zzbdVar, false).zzc;
    }

    public static final /* synthetic */ void zzz(zzmh zzmhVar) {
        try {
            zzaE(zzmhVar);
        } catch (zziw e) {
            zzee.zzf("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e);
            throw new RuntimeException(e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:268:0x05b5  */
    /* JADX WARN: Code duplicated, block: B:271:0x05bd  */
    /* JADX WARN: Code duplicated, block: B:307:0x0679 A[Catch: RuntimeException -> 0x0022, IOException -> 0x0029, zzvk -> 0x002d, zzhc -> 0x0031, zzat -> 0x0035, zztg -> 0x0039, zziw -> 0x003d, PHI: r7
  0x0679: PHI (r7v7 long) = (r7v8 long), (r7v9 long) binds: [B:306:0x0677, B:302:0x0667] A[DONT_GENERATE, DONT_INLINE], TryCatch #8 {RuntimeException -> 0x0022, blocks: (B:7:0x0016, B:24:0x0041, B:26:0x0047, B:27:0x004d, B:29:0x0057, B:31:0x005d, B:33:0x0061, B:35:0x0069, B:36:0x006e, B:38:0x0072, B:39:0x007c, B:41:0x0089, B:42:0x0090, B:43:0x0096, B:45:0x009f, B:46:0x00a7, B:47:0x00ae, B:48:0x00bd, B:49:0x00ca, B:53:0x00db, B:54:0x00e3, B:56:0x00f2, B:57:0x00fa, B:62:0x0109, B:60:0x0102, B:63:0x010e, B:67:0x012a, B:68:0x0142, B:69:0x0153, B:70:0x016b, B:71:0x0170, B:72:0x0175, B:76:0x017c, B:78:0x0185, B:80:0x0191, B:81:0x0199, B:82:0x01a4, B:83:0x01b8, B:84:0x01d0, B:85:0x01e6, B:87:0x01f5, B:88:0x01f9, B:89:0x020a, B:91:0x0219, B:92:0x0235, B:93:0x0248, B:94:0x0251, B:96:0x0263, B:97:0x026f, B:98:0x027f, B:100:0x028b, B:103:0x0296, B:104:0x029d, B:105:0x02a8, B:109:0x02af, B:111:0x02b7, B:113:0x02bb, B:115:0x02c0, B:117:0x02ca, B:118:0x02cf, B:122:0x02d6, B:124:0x02e6, B:128:0x02f0, B:125:0x02ea, B:127:0x02ed, B:129:0x02f5, B:131:0x0307, B:135:0x0311, B:132:0x030b, B:134:0x030e, B:136:0x0316, B:137:0x031b, B:139:0x0327, B:140:0x0331, B:142:0x0337, B:150:0x0352, B:155:0x03a4, B:171:0x03cb, B:174:0x03d3, B:175:0x03d4, B:177:0x03dc, B:179:0x03f9, B:182:0x03ff, B:191:0x0432, B:195:0x0443, B:196:0x0450, B:199:0x0455, B:200:0x045c, B:201:0x0466, B:202:0x047a, B:212:0x04b8, B:214:0x04c2, B:216:0x04ca, B:220:0x04df, B:222:0x04e5, B:223:0x04ea, B:217:0x04d0, B:219:0x04d4, B:226:0x04f1, B:232:0x0509, B:234:0x050d, B:236:0x0511, B:238:0x0517, B:240:0x051d, B:242:0x0523, B:244:0x0529, B:246:0x0531, B:248:0x053d, B:250:0x0546, B:251:0x054b, B:253:0x054f, B:255:0x0555, B:257:0x055d, B:259:0x0565, B:261:0x058b, B:262:0x0594, B:264:0x059d, B:266:0x05ab, B:359:0x0734, B:361:0x073a, B:364:0x0742, B:365:0x074c, B:368:0x0751, B:373:0x0777, B:375:0x077d, B:377:0x0785, B:379:0x0794, B:383:0x07a1, B:384:0x07a6, B:403:0x07e4, B:409:0x0802, B:411:0x080b, B:413:0x0813, B:274:0x05cb, B:277:0x05d7, B:280:0x05e0, B:282:0x05e4, B:284:0x05ec, B:285:0x05ef, B:287:0x05f5, B:289:0x05ff, B:291:0x0607, B:293:0x0615, B:295:0x061d, B:297:0x0629, B:299:0x065a, B:301:0x065e, B:305:0x066f, B:334:0x06e8, B:307:0x0679, B:309:0x067d, B:314:0x0685, B:316:0x068d, B:318:0x06aa, B:321:0x06b3, B:325:0x06bd, B:328:0x06c5, B:329:0x06cd, B:331:0x06d3, B:338:0x06fa, B:344:0x0704, B:347:0x070d, B:349:0x0713, B:353:0x0721, B:355:0x0728), top: B:701:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:314:0x0685 A[Catch: RuntimeException -> 0x0022, IOException -> 0x0029, zzvk -> 0x002d, zzhc -> 0x0031, zzat -> 0x0035, zztg -> 0x0039, zziw -> 0x003d, TryCatch #8 {RuntimeException -> 0x0022, blocks: (B:7:0x0016, B:24:0x0041, B:26:0x0047, B:27:0x004d, B:29:0x0057, B:31:0x005d, B:33:0x0061, B:35:0x0069, B:36:0x006e, B:38:0x0072, B:39:0x007c, B:41:0x0089, B:42:0x0090, B:43:0x0096, B:45:0x009f, B:46:0x00a7, B:47:0x00ae, B:48:0x00bd, B:49:0x00ca, B:53:0x00db, B:54:0x00e3, B:56:0x00f2, B:57:0x00fa, B:62:0x0109, B:60:0x0102, B:63:0x010e, B:67:0x012a, B:68:0x0142, B:69:0x0153, B:70:0x016b, B:71:0x0170, B:72:0x0175, B:76:0x017c, B:78:0x0185, B:80:0x0191, B:81:0x0199, B:82:0x01a4, B:83:0x01b8, B:84:0x01d0, B:85:0x01e6, B:87:0x01f5, B:88:0x01f9, B:89:0x020a, B:91:0x0219, B:92:0x0235, B:93:0x0248, B:94:0x0251, B:96:0x0263, B:97:0x026f, B:98:0x027f, B:100:0x028b, B:103:0x0296, B:104:0x029d, B:105:0x02a8, B:109:0x02af, B:111:0x02b7, B:113:0x02bb, B:115:0x02c0, B:117:0x02ca, B:118:0x02cf, B:122:0x02d6, B:124:0x02e6, B:128:0x02f0, B:125:0x02ea, B:127:0x02ed, B:129:0x02f5, B:131:0x0307, B:135:0x0311, B:132:0x030b, B:134:0x030e, B:136:0x0316, B:137:0x031b, B:139:0x0327, B:140:0x0331, B:142:0x0337, B:150:0x0352, B:155:0x03a4, B:171:0x03cb, B:174:0x03d3, B:175:0x03d4, B:177:0x03dc, B:179:0x03f9, B:182:0x03ff, B:191:0x0432, B:195:0x0443, B:196:0x0450, B:199:0x0455, B:200:0x045c, B:201:0x0466, B:202:0x047a, B:212:0x04b8, B:214:0x04c2, B:216:0x04ca, B:220:0x04df, B:222:0x04e5, B:223:0x04ea, B:217:0x04d0, B:219:0x04d4, B:226:0x04f1, B:232:0x0509, B:234:0x050d, B:236:0x0511, B:238:0x0517, B:240:0x051d, B:242:0x0523, B:244:0x0529, B:246:0x0531, B:248:0x053d, B:250:0x0546, B:251:0x054b, B:253:0x054f, B:255:0x0555, B:257:0x055d, B:259:0x0565, B:261:0x058b, B:262:0x0594, B:264:0x059d, B:266:0x05ab, B:359:0x0734, B:361:0x073a, B:364:0x0742, B:365:0x074c, B:368:0x0751, B:373:0x0777, B:375:0x077d, B:377:0x0785, B:379:0x0794, B:383:0x07a1, B:384:0x07a6, B:403:0x07e4, B:409:0x0802, B:411:0x080b, B:413:0x0813, B:274:0x05cb, B:277:0x05d7, B:280:0x05e0, B:282:0x05e4, B:284:0x05ec, B:285:0x05ef, B:287:0x05f5, B:289:0x05ff, B:291:0x0607, B:293:0x0615, B:295:0x061d, B:297:0x0629, B:299:0x065a, B:301:0x065e, B:305:0x066f, B:334:0x06e8, B:307:0x0679, B:309:0x067d, B:314:0x0685, B:316:0x068d, B:318:0x06aa, B:321:0x06b3, B:325:0x06bd, B:328:0x06c5, B:329:0x06cd, B:331:0x06d3, B:338:0x06fa, B:344:0x0704, B:347:0x070d, B:349:0x0713, B:353:0x0721, B:355:0x0728), top: B:701:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:316:0x068d A[Catch: RuntimeException -> 0x0022, IOException -> 0x0029, zzvk -> 0x002d, zzhc -> 0x0031, zzat -> 0x0035, zztg -> 0x0039, zziw -> 0x003d, TryCatch #8 {RuntimeException -> 0x0022, blocks: (B:7:0x0016, B:24:0x0041, B:26:0x0047, B:27:0x004d, B:29:0x0057, B:31:0x005d, B:33:0x0061, B:35:0x0069, B:36:0x006e, B:38:0x0072, B:39:0x007c, B:41:0x0089, B:42:0x0090, B:43:0x0096, B:45:0x009f, B:46:0x00a7, B:47:0x00ae, B:48:0x00bd, B:49:0x00ca, B:53:0x00db, B:54:0x00e3, B:56:0x00f2, B:57:0x00fa, B:62:0x0109, B:60:0x0102, B:63:0x010e, B:67:0x012a, B:68:0x0142, B:69:0x0153, B:70:0x016b, B:71:0x0170, B:72:0x0175, B:76:0x017c, B:78:0x0185, B:80:0x0191, B:81:0x0199, B:82:0x01a4, B:83:0x01b8, B:84:0x01d0, B:85:0x01e6, B:87:0x01f5, B:88:0x01f9, B:89:0x020a, B:91:0x0219, B:92:0x0235, B:93:0x0248, B:94:0x0251, B:96:0x0263, B:97:0x026f, B:98:0x027f, B:100:0x028b, B:103:0x0296, B:104:0x029d, B:105:0x02a8, B:109:0x02af, B:111:0x02b7, B:113:0x02bb, B:115:0x02c0, B:117:0x02ca, B:118:0x02cf, B:122:0x02d6, B:124:0x02e6, B:128:0x02f0, B:125:0x02ea, B:127:0x02ed, B:129:0x02f5, B:131:0x0307, B:135:0x0311, B:132:0x030b, B:134:0x030e, B:136:0x0316, B:137:0x031b, B:139:0x0327, B:140:0x0331, B:142:0x0337, B:150:0x0352, B:155:0x03a4, B:171:0x03cb, B:174:0x03d3, B:175:0x03d4, B:177:0x03dc, B:179:0x03f9, B:182:0x03ff, B:191:0x0432, B:195:0x0443, B:196:0x0450, B:199:0x0455, B:200:0x045c, B:201:0x0466, B:202:0x047a, B:212:0x04b8, B:214:0x04c2, B:216:0x04ca, B:220:0x04df, B:222:0x04e5, B:223:0x04ea, B:217:0x04d0, B:219:0x04d4, B:226:0x04f1, B:232:0x0509, B:234:0x050d, B:236:0x0511, B:238:0x0517, B:240:0x051d, B:242:0x0523, B:244:0x0529, B:246:0x0531, B:248:0x053d, B:250:0x0546, B:251:0x054b, B:253:0x054f, B:255:0x0555, B:257:0x055d, B:259:0x0565, B:261:0x058b, B:262:0x0594, B:264:0x059d, B:266:0x05ab, B:359:0x0734, B:361:0x073a, B:364:0x0742, B:365:0x074c, B:368:0x0751, B:373:0x0777, B:375:0x077d, B:377:0x0785, B:379:0x0794, B:383:0x07a1, B:384:0x07a6, B:403:0x07e4, B:409:0x0802, B:411:0x080b, B:413:0x0813, B:274:0x05cb, B:277:0x05d7, B:280:0x05e0, B:282:0x05e4, B:284:0x05ec, B:285:0x05ef, B:287:0x05f5, B:289:0x05ff, B:291:0x0607, B:293:0x0615, B:295:0x061d, B:297:0x0629, B:299:0x065a, B:301:0x065e, B:305:0x066f, B:334:0x06e8, B:307:0x0679, B:309:0x067d, B:314:0x0685, B:316:0x068d, B:318:0x06aa, B:321:0x06b3, B:325:0x06bd, B:328:0x06c5, B:329:0x06cd, B:331:0x06d3, B:338:0x06fa, B:344:0x0704, B:347:0x070d, B:349:0x0713, B:353:0x0721, B:355:0x0728), top: B:701:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:328:0x06c5 A[Catch: RuntimeException -> 0x0022, IOException -> 0x0029, zzvk -> 0x002d, zzhc -> 0x0031, zzat -> 0x0035, zztg -> 0x0039, zziw -> 0x003d, LOOP:19: B:326:0x06c2->B:328:0x06c5, LOOP_END, TryCatch #8 {RuntimeException -> 0x0022, blocks: (B:7:0x0016, B:24:0x0041, B:26:0x0047, B:27:0x004d, B:29:0x0057, B:31:0x005d, B:33:0x0061, B:35:0x0069, B:36:0x006e, B:38:0x0072, B:39:0x007c, B:41:0x0089, B:42:0x0090, B:43:0x0096, B:45:0x009f, B:46:0x00a7, B:47:0x00ae, B:48:0x00bd, B:49:0x00ca, B:53:0x00db, B:54:0x00e3, B:56:0x00f2, B:57:0x00fa, B:62:0x0109, B:60:0x0102, B:63:0x010e, B:67:0x012a, B:68:0x0142, B:69:0x0153, B:70:0x016b, B:71:0x0170, B:72:0x0175, B:76:0x017c, B:78:0x0185, B:80:0x0191, B:81:0x0199, B:82:0x01a4, B:83:0x01b8, B:84:0x01d0, B:85:0x01e6, B:87:0x01f5, B:88:0x01f9, B:89:0x020a, B:91:0x0219, B:92:0x0235, B:93:0x0248, B:94:0x0251, B:96:0x0263, B:97:0x026f, B:98:0x027f, B:100:0x028b, B:103:0x0296, B:104:0x029d, B:105:0x02a8, B:109:0x02af, B:111:0x02b7, B:113:0x02bb, B:115:0x02c0, B:117:0x02ca, B:118:0x02cf, B:122:0x02d6, B:124:0x02e6, B:128:0x02f0, B:125:0x02ea, B:127:0x02ed, B:129:0x02f5, B:131:0x0307, B:135:0x0311, B:132:0x030b, B:134:0x030e, B:136:0x0316, B:137:0x031b, B:139:0x0327, B:140:0x0331, B:142:0x0337, B:150:0x0352, B:155:0x03a4, B:171:0x03cb, B:174:0x03d3, B:175:0x03d4, B:177:0x03dc, B:179:0x03f9, B:182:0x03ff, B:191:0x0432, B:195:0x0443, B:196:0x0450, B:199:0x0455, B:200:0x045c, B:201:0x0466, B:202:0x047a, B:212:0x04b8, B:214:0x04c2, B:216:0x04ca, B:220:0x04df, B:222:0x04e5, B:223:0x04ea, B:217:0x04d0, B:219:0x04d4, B:226:0x04f1, B:232:0x0509, B:234:0x050d, B:236:0x0511, B:238:0x0517, B:240:0x051d, B:242:0x0523, B:244:0x0529, B:246:0x0531, B:248:0x053d, B:250:0x0546, B:251:0x054b, B:253:0x054f, B:255:0x0555, B:257:0x055d, B:259:0x0565, B:261:0x058b, B:262:0x0594, B:264:0x059d, B:266:0x05ab, B:359:0x0734, B:361:0x073a, B:364:0x0742, B:365:0x074c, B:368:0x0751, B:373:0x0777, B:375:0x077d, B:377:0x0785, B:379:0x0794, B:383:0x07a1, B:384:0x07a6, B:403:0x07e4, B:409:0x0802, B:411:0x080b, B:413:0x0813, B:274:0x05cb, B:277:0x05d7, B:280:0x05e0, B:282:0x05e4, B:284:0x05ec, B:285:0x05ef, B:287:0x05f5, B:289:0x05ff, B:291:0x0607, B:293:0x0615, B:295:0x061d, B:297:0x0629, B:299:0x065a, B:301:0x065e, B:305:0x066f, B:334:0x06e8, B:307:0x0679, B:309:0x067d, B:314:0x0685, B:316:0x068d, B:318:0x06aa, B:321:0x06b3, B:325:0x06bd, B:328:0x06c5, B:329:0x06cd, B:331:0x06d3, B:338:0x06fa, B:344:0x0704, B:347:0x070d, B:349:0x0713, B:353:0x0721, B:355:0x0728), top: B:701:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:331:0x06d3 A[Catch: RuntimeException -> 0x0022, IOException -> 0x0029, zzvk -> 0x002d, zzhc -> 0x0031, zzat -> 0x0035, zztg -> 0x0039, zziw -> 0x003d, TryCatch #8 {RuntimeException -> 0x0022, blocks: (B:7:0x0016, B:24:0x0041, B:26:0x0047, B:27:0x004d, B:29:0x0057, B:31:0x005d, B:33:0x0061, B:35:0x0069, B:36:0x006e, B:38:0x0072, B:39:0x007c, B:41:0x0089, B:42:0x0090, B:43:0x0096, B:45:0x009f, B:46:0x00a7, B:47:0x00ae, B:48:0x00bd, B:49:0x00ca, B:53:0x00db, B:54:0x00e3, B:56:0x00f2, B:57:0x00fa, B:62:0x0109, B:60:0x0102, B:63:0x010e, B:67:0x012a, B:68:0x0142, B:69:0x0153, B:70:0x016b, B:71:0x0170, B:72:0x0175, B:76:0x017c, B:78:0x0185, B:80:0x0191, B:81:0x0199, B:82:0x01a4, B:83:0x01b8, B:84:0x01d0, B:85:0x01e6, B:87:0x01f5, B:88:0x01f9, B:89:0x020a, B:91:0x0219, B:92:0x0235, B:93:0x0248, B:94:0x0251, B:96:0x0263, B:97:0x026f, B:98:0x027f, B:100:0x028b, B:103:0x0296, B:104:0x029d, B:105:0x02a8, B:109:0x02af, B:111:0x02b7, B:113:0x02bb, B:115:0x02c0, B:117:0x02ca, B:118:0x02cf, B:122:0x02d6, B:124:0x02e6, B:128:0x02f0, B:125:0x02ea, B:127:0x02ed, B:129:0x02f5, B:131:0x0307, B:135:0x0311, B:132:0x030b, B:134:0x030e, B:136:0x0316, B:137:0x031b, B:139:0x0327, B:140:0x0331, B:142:0x0337, B:150:0x0352, B:155:0x03a4, B:171:0x03cb, B:174:0x03d3, B:175:0x03d4, B:177:0x03dc, B:179:0x03f9, B:182:0x03ff, B:191:0x0432, B:195:0x0443, B:196:0x0450, B:199:0x0455, B:200:0x045c, B:201:0x0466, B:202:0x047a, B:212:0x04b8, B:214:0x04c2, B:216:0x04ca, B:220:0x04df, B:222:0x04e5, B:223:0x04ea, B:217:0x04d0, B:219:0x04d4, B:226:0x04f1, B:232:0x0509, B:234:0x050d, B:236:0x0511, B:238:0x0517, B:240:0x051d, B:242:0x0523, B:244:0x0529, B:246:0x0531, B:248:0x053d, B:250:0x0546, B:251:0x054b, B:253:0x054f, B:255:0x0555, B:257:0x055d, B:259:0x0565, B:261:0x058b, B:262:0x0594, B:264:0x059d, B:266:0x05ab, B:359:0x0734, B:361:0x073a, B:364:0x0742, B:365:0x074c, B:368:0x0751, B:373:0x0777, B:375:0x077d, B:377:0x0785, B:379:0x0794, B:383:0x07a1, B:384:0x07a6, B:403:0x07e4, B:409:0x0802, B:411:0x080b, B:413:0x0813, B:274:0x05cb, B:277:0x05d7, B:280:0x05e0, B:282:0x05e4, B:284:0x05ec, B:285:0x05ef, B:287:0x05f5, B:289:0x05ff, B:291:0x0607, B:293:0x0615, B:295:0x061d, B:297:0x0629, B:299:0x065a, B:301:0x065e, B:305:0x066f, B:334:0x06e8, B:307:0x0679, B:309:0x067d, B:314:0x0685, B:316:0x068d, B:318:0x06aa, B:321:0x06b3, B:325:0x06bd, B:328:0x06c5, B:329:0x06cd, B:331:0x06d3, B:338:0x06fa, B:344:0x0704, B:347:0x070d, B:349:0x0713, B:353:0x0721, B:355:0x0728), top: B:701:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:363:0x073e  */
    /* JADX WARN: Code duplicated, block: B:426:0x085b A[Catch: IOException -> 0x0029, zzvk -> 0x002d, zzhc -> 0x0031, zzat -> 0x0035, zztg -> 0x0039, RuntimeException -> 0x0863, zziw -> 0x0867, LOOP:12: B:425:0x0859->B:426:0x085b, LOOP_END, TryCatch #28 {zziw -> 0x0867, RuntimeException -> 0x0863, blocks: (B:449:0x08ae, B:463:0x08d4, B:473:0x090c, B:420:0x083e, B:422:0x0850, B:424:0x0856, B:426:0x085b, B:432:0x086d, B:434:0x0874, B:435:0x0877, B:436:0x0880, B:438:0x0884, B:440:0x088a, B:441:0x088f, B:448:0x08ad), top: B:720:0x083e }] */
    /* JADX WARN: Code duplicated, block: B:434:0x0874 A[Catch: IOException -> 0x0029, zzvk -> 0x002d, zzhc -> 0x0031, zzat -> 0x0035, zztg -> 0x0039, RuntimeException -> 0x0863, zziw -> 0x0867, TryCatch #28 {zziw -> 0x0867, RuntimeException -> 0x0863, blocks: (B:449:0x08ae, B:463:0x08d4, B:473:0x090c, B:420:0x083e, B:422:0x0850, B:424:0x0856, B:426:0x085b, B:432:0x086d, B:434:0x0874, B:435:0x0877, B:436:0x0880, B:438:0x0884, B:440:0x088a, B:441:0x088f, B:448:0x08ad), top: B:720:0x083e }] */
    /* JADX WARN: Code duplicated, block: B:438:0x0884 A[Catch: IOException -> 0x0029, zzvk -> 0x002d, zzhc -> 0x0031, zzat -> 0x0035, zztg -> 0x0039, RuntimeException -> 0x0863, zziw -> 0x0867, TryCatch #28 {zziw -> 0x0867, RuntimeException -> 0x0863, blocks: (B:449:0x08ae, B:463:0x08d4, B:473:0x090c, B:420:0x083e, B:422:0x0850, B:424:0x0856, B:426:0x085b, B:432:0x086d, B:434:0x0874, B:435:0x0877, B:436:0x0880, B:438:0x0884, B:440:0x088a, B:441:0x088f, B:448:0x08ad), top: B:720:0x083e }] */
    /* JADX WARN: Code duplicated, block: B:440:0x088a A[Catch: IOException -> 0x0029, zzvk -> 0x002d, zzhc -> 0x0031, zzat -> 0x0035, zztg -> 0x0039, RuntimeException -> 0x0863, zziw -> 0x0867, TryCatch #28 {zziw -> 0x0867, RuntimeException -> 0x0863, blocks: (B:449:0x08ae, B:463:0x08d4, B:473:0x090c, B:420:0x083e, B:422:0x0850, B:424:0x0856, B:426:0x085b, B:432:0x086d, B:434:0x0874, B:435:0x0877, B:436:0x0880, B:438:0x0884, B:440:0x088a, B:441:0x088f, B:448:0x08ad), top: B:720:0x083e }] */
    /* JADX WARN: Code duplicated, block: B:671:0x0c40  */
    /* JADX WARN: Code duplicated, block: B:673:0x0c44  */
    /* JADX WARN: Code duplicated, block: B:676:0x0c4f  */
    /* JADX WARN: Code duplicated, block: B:678:0x0c5b A[LOOP:5: B:678:0x0c5b->B:680:0x0c65, LOOP_START] */
    /* JADX WARN: Code duplicated, block: B:680:0x0c65 A[LOOP:5: B:678:0x0c5b->B:680:0x0c65, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:697:0x0734 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:751:0x088f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:759:0x06b8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:761:0x06b3 A[SYNTHETIC] */
    /* JADX WARN: Not initialized variable reg: 15, insn: 0x092b: MOVE (r13 I:??[OBJECT, ARRAY]) = (r15 I:??[OBJECT, ARRAY]), block:B:486:0x092a */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:390:0x07ba
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    @Override // android.os.Handler.Callback
    public final boolean handleMessage(android.os.Message r45) {
        /*
            Method dump skipped, instruction units count: 3348
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzlf.handleMessage(android.os.Message):boolean");
    }

    @Override // com.google.android.gms.internal.ads.zzcc
    public final void zza(float f) {
        this.zzi.zzh(34);
    }

    @Override // com.google.android.gms.internal.ads.zzcc
    public final void zzb(int i) {
        this.zzi.zze(33, i, 0).zza();
    }

    @Override // com.google.android.gms.internal.ads.zzit
    public final void zzc(zzav zzavVar) {
        this.zzi.zzd(16, zzavVar).zza();
    }

    @Override // com.google.android.gms.internal.ads.zzacp
    public final void zzcS(long j, long j2, zzv zzvVar, @Nullable MediaFormat mediaFormat) {
        if (this.zzD) {
            this.zzi.zzc(37).zza();
        }
    }

    public final void zzd() {
        this.zzi.zzc(29).zza();
    }

    public final void zze(boolean z, int i, int i2) {
        this.zzi.zze(1, z ? 1 : 0, (i2 << 4) | 1).zza();
    }

    public final void zzf(zzbf zzbfVar, int i, long j) {
        this.zzi.zzd(3, new zzle(zzbfVar, i, j)).zza();
    }

    public final void zzg(zzms zzmsVar) {
        this.zzi.zzd(38, zzmsVar).zza();
    }

    public final void zzh() {
        this.zzi.zzc(6).zza();
    }

    public final void zzi(zzd zzdVar, boolean z) {
        this.zzi.zzf(31, 0, 0, zzdVar).zza();
    }

    public final void zzj(float f) {
        this.zzi.zzd(32, Float.valueOf(f)).zza();
    }

    @Override // com.google.android.gms.internal.ads.zzmf
    public final void zzk(zzmh zzmhVar) {
        if (!this.zzI && this.zzk.getThread().isAlive()) {
            this.zzi.zzd(14, zzmhVar).zza();
        } else {
            zzee.zzc("ExoPlayerImplInternal", "Ignoring messages sent after release.");
            zzmhVar.zzi(false);
        }
    }

    public final boolean zzl(@Nullable Object obj, long j) {
        if (this.zzI || !this.zzk.getThread().isAlive()) {
            return true;
        }
        zzdq zzdqVar = new zzdq(this.zzq);
        this.zzi.zzd(30, new Pair(obj, zzdqVar)).zza();
        if (j != -9223372036854775807L) {
            return zzdqVar.zze(j);
        }
        return true;
    }

    public final boolean zzm() {
        if (this.zzI || !this.zzk.getThread().isAlive()) {
            return true;
        }
        this.zzI = true;
        zzdq zzdqVar = new zzdq(this.zzq);
        this.zzi.zzd(7, zzdqVar).zza();
        return zzdqVar.zze(this.zzu);
    }

    public final Looper zzn() {
        return this.zzk;
    }

    @Override // com.google.android.gms.internal.ads.zzmb
    public final void zzo() {
        zzdx zzdxVar = this.zzi;
        zzdxVar.zzk(2);
        zzdxVar.zzh(22);
    }

    @Override // com.google.android.gms.internal.ads.zzwh
    public final void zzp(zzwi zzwiVar) {
        this.zzi.zzd(8, zzwiVar).zza();
    }

    @Override // com.google.android.gms.internal.ads.zzaai
    public final void zzq() {
        this.zzi.zzh(10);
    }

    @Override // com.google.android.gms.internal.ads.zzyd
    public final /* bridge */ /* synthetic */ void zzs(zzye zzyeVar) {
        this.zzi.zzd(9, (zzwi) zzyeVar).zza();
    }

    public final /* synthetic */ zzln zzt(zzlo zzloVar, long j) {
        zzaan zzaanVarZze = this.zzg.zze(this.zzv);
        long j2 = this.zzZ.zzb;
        zzaak zzaakVar = this.zzf;
        zzmc zzmcVar = this.zzt;
        return new zzln(this.zzc, j, this.zze, zzaanVarZze, zzmcVar, zzloVar, zzaakVar, -9223372036854775807L);
    }

    public final /* synthetic */ void zzu(int i, boolean z) {
        this.zzw.zzB(i, this.zzb[i].zze(), z);
    }

    public final /* synthetic */ void zzv(int i) {
        this.zzw.zzW(i);
    }

    public final /* synthetic */ zzdx zzx() {
        return this.zzi;
    }

    public final void zzy(List list, int i, long j, zzyf zzyfVar) {
        this.zzi.zzd(17, new zzkz(list, zzyfVar, i, j, null)).zza();
    }
}
