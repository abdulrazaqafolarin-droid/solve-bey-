package com.google.android.gms.internal.ads;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import java.io.IOException;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzapx implements zzaeu {
    private final int zza;
    private final List zzb;
    private final zzer zzc;
    private final SparseIntArray zzd;
    private final zzaqa zze;
    private final zzamd zzf;
    private final SparseArray zzg;
    private final SparseBooleanArray zzh;
    private final SparseBooleanArray zzi;
    private final zzapt zzj;
    private zzaps zzk;
    private zzaex zzl;
    private int zzm;
    private boolean zzn;
    private boolean zzo;
    private boolean zzp;
    private int zzq;
    private int zzr;

    static {
        int i = zzapw.zza;
    }

    @Deprecated
    public zzapx() {
        this(1, 1, zzamd.zza, new zzfg(0L), new zzaok(0), 112800);
    }

    @Override // com.google.android.gms.internal.ads.zzaeu
    public final boolean zza(zzaev zzaevVar) throws IOException {
        byte[] bArrZzi = this.zzc.zzi();
        zzael zzaelVar = (zzael) zzaevVar;
        zzaelVar.zzh(bArrZzi, 0, 940, false);
        for (int i = 0; i < 188; i++) {
            int i2 = 0;
            while (true) {
                if (i2 >= 5) {
                    zzaelVar.zze(i, false);
                    return true;
                }
                if (bArrZzi[(i2 * 188) + i] != 71) {
                    break;
                }
                i2++;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzaeu
    public final void zzc(zzaex zzaexVar) {
        if (this.zza == 0) {
            zzaexVar = new zzamg(zzaexVar, this.zzf);
        }
        this.zzl = zzaexVar;
    }

    /* JADX WARN: Code duplicated, block: B:97:0x019f  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3, types: [int] */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7, types: [int] */
    /* JADX WARN: Type inference failed for: r1v6, types: [android.util.SparseArray] */
    /* JADX WARN: Type inference failed for: r1v9, types: [com.google.android.gms.internal.ads.zzapg] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r7v1, types: [android.util.SparseBooleanArray] */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2, types: [com.google.android.gms.internal.ads.zzaqc] */
    /* JADX WARN: Type inference failed for: r9v7 */
    @Override // com.google.android.gms.internal.ads.zzaeu
    public final int zzd(zzaev zzaevVar, zzafv zzafvVar) throws IOException {
        ?? r3;
        ?? r9;
        zzaqc zzaqcVar;
        long j;
        boolean z;
        long jZzo = zzaevVar.zzo();
        if (this.zzn) {
            if (jZzo != -1) {
                zzapt zzaptVar = this.zzj;
                if (!zzaptVar.zza()) {
                    return zzaptVar.zzb(zzaevVar, zzafvVar, this.zzr);
                }
            }
            if (this.zzo) {
                j = 0;
            } else {
                this.zzo = true;
                zzapt zzaptVar2 = this.zzj;
                if (zzaptVar2.zzc() != -9223372036854775807L) {
                    j = 0;
                    zzaps zzapsVar = new zzaps(zzaptVar2.zzd(), zzaptVar2.zzc(), jZzo, this.zzr, 112800);
                    this.zzk = zzapsVar;
                    this.zzl.zzw(zzapsVar.zza());
                } else {
                    j = 0;
                    this.zzl.zzw(new zzafx(zzaptVar2.zzc(), 0L));
                }
            }
            if (this.zzp) {
                z = false;
                this.zzp = false;
                zze(j, j);
                if (zzaevVar.zzn() != j) {
                    zzafvVar.zza = j;
                    return 1;
                }
            } else {
                z = false;
            }
            zzaps zzapsVar2 = this.zzk;
            r3 = z;
            if (zzapsVar2 != null && zzapsVar2.zzc()) {
                r3 = z;
                return zzapsVar2.zzd(zzaevVar, zzafvVar);
            }
        } else {
            r3 = 0;
        }
        r3 = z;
        zzer zzerVar = this.zzc;
        byte[] bArrZzi = zzerVar.zzi();
        if (9400 - zzerVar.zzg() < 188) {
            int iZzd = zzerVar.zzd();
            if (iZzd > 0) {
                System.arraycopy(bArrZzi, zzerVar.zzg(), bArrZzi, r3, iZzd);
            }
            zzerVar.zzb(bArrZzi, iZzd);
        }
        while (zzerVar.zzd() < 188) {
            int iZze = zzerVar.zze();
            int iZza = zzaevVar.zza(bArrZzi, iZze, 9400 - iZze);
            if (iZza == -1) {
                ?? r10 = r3;
                while (true) {
                    ?? r1 = this.zzg;
                    if (r10 >= r1.size()) {
                        return -1;
                    }
                    zzaqc zzaqcVar2 = (zzaqc) r1.valueAt(r10);
                    if (zzaqcVar2 instanceof zzapg) {
                        ?? r2 = (zzapg) zzaqcVar2;
                        if (r2.zzd(r3)) {
                            r2.zzc(new zzer(), 1);
                        }
                    }
                    r10++;
                }
            } else {
                zzerVar.zzf(iZze + iZza);
            }
        }
        int iZzg = zzerVar.zzg();
        int iZze2 = zzerVar.zze();
        int iZza2 = zzaqd.zza(zzerVar.zzi(), iZzg, iZze2);
        zzerVar.zzh(iZza2);
        int i = iZza2 + 188;
        if (i > iZze2) {
            this.zzq += iZza2 - iZzg;
        } else {
            this.zzq = r3;
        }
        int iZze3 = zzerVar.zze();
        if (i > iZze3) {
            return r3;
        }
        int iZzB = zzerVar.zzB();
        if ((8388608 & iZzB) != 0) {
            zzerVar.zzh(i);
            return r3;
        }
        ?? r11 = (4194304 & iZzB) != 0 ? 1 : r3;
        int i2 = iZzB & 32;
        int i3 = (iZzB >> 8) & 8191;
        if ((iZzB & 16) != 0) {
            zzaqcVar = (zzaqc) this.zzg.get(i3);
        } else {
            r9 = 0;
        }
        if (r9 == 0) {
            r9 = zzaqcVar;
            zzerVar.zzh(i);
            return r3;
        }
        int i4 = iZzB & 15;
        SparseIntArray sparseIntArray = this.zzd;
        int i5 = sparseIntArray.get(i3, i4 - 1);
        sparseIntArray.put(i3, i4);
        if (i5 == i4) {
            r9 = zzaqcVar;
            zzerVar.zzh(i);
            return r3;
        }
        if (i4 != ((i5 + 1) & 15)) {
            r9 = zzaqcVar;
            r9.zzb();
        }
        if (i2 != 0) {
            int iZzs = zzerVar.zzs();
            r11 = (r11 == true ? 1 : 0) | ((zzerVar.zzs() & 64) != 0 ? 2 : r3);
            zzerVar.zzk(iZzs - 1);
        }
        boolean z2 = this.zzn;
        if (z2 || !this.zzi.get(i3, r3)) {
            zzerVar.zzf(i);
            r9.zzc(zzerVar, r11);
            zzerVar.zzf(iZze3);
            if (!z2) {
                if (this.zzn && jZzo != -1) {
                    this.zzp = true;
                }
            }
        } else if (this.zzn) {
            this.zzp = true;
        }
        zzerVar.zzh(i);
        return r3;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002f  */
    @Override // com.google.android.gms.internal.ads.zzaeu
    public final void zze(long j, long j2) {
        zzaps zzapsVar;
        List list = this.zzb;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            zzfg zzfgVar = (zzfg) list.get(i);
            if (zzfgVar.zzc() != -9223372036854775807L) {
                long jZza = zzfgVar.zza();
                if (jZza != -9223372036854775807L && jZza != 0 && jZza != j2) {
                    zzfgVar.zzd(j2);
                }
            } else {
                zzfgVar.zzd(j2);
            }
        }
        if (j2 != 0 && (zzapsVar = this.zzk) != null) {
            zzapsVar.zzb(j2);
        }
        this.zzc.zza(0);
        this.zzd.clear();
        int i2 = 0;
        while (true) {
            SparseArray sparseArray = this.zzg;
            if (i2 >= sparseArray.size()) {
                this.zzq = 0;
                return;
            } else {
                ((zzaqc) sparseArray.valueAt(i2)).zzb();
                i2++;
            }
        }
    }

    public final /* synthetic */ List zzh() {
        return this.zzb;
    }

    public final /* synthetic */ zzaqa zzi() {
        return this.zze;
    }

    public final /* synthetic */ SparseArray zzj() {
        return this.zzg;
    }

    public final /* synthetic */ SparseBooleanArray zzk() {
        return this.zzh;
    }

    public final /* synthetic */ SparseBooleanArray zzl() {
        return this.zzi;
    }

    public final /* synthetic */ zzaex zzm() {
        return this.zzl;
    }

    public final /* synthetic */ int zzn() {
        return this.zzm;
    }

    public final /* synthetic */ void zzo(int i) {
        this.zzm = i;
    }

    public final /* synthetic */ void zzp(boolean z) {
        this.zzn = true;
    }

    public final /* synthetic */ void zzq(int i) {
        this.zzr = i;
    }

    public zzapx(int i, int i2, zzamd zzamdVar, zzfg zzfgVar, zzaqa zzaqaVar, int i3) {
        this.zze = zzaqaVar;
        this.zza = i2;
        this.zzf = zzamdVar;
        this.zzb = Collections.singletonList(zzfgVar);
        this.zzc = new zzer(new byte[9400], 0);
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        this.zzh = sparseBooleanArray;
        this.zzi = new SparseBooleanArray();
        SparseArray sparseArray = new SparseArray();
        this.zzg = sparseArray;
        this.zzd = new SparseIntArray();
        this.zzj = new zzapt(112800);
        this.zzl = zzaex.zza;
        this.zzr = -1;
        sparseBooleanArray.clear();
        sparseArray.clear();
        SparseArray sparseArrayZza = zzaqaVar.zza();
        int size = sparseArrayZza.size();
        for (int i4 = 0; i4 < size; i4++) {
            this.zzg.put(sparseArrayZza.keyAt(i4), (zzaqc) sparseArrayZza.valueAt(i4));
        }
        this.zzg.put(0, new zzapo(new zzapu(this)));
    }

    @Override // com.google.android.gms.internal.ads.zzaeu
    public final void zzf() {
    }
}
