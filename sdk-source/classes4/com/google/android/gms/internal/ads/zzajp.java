package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.EOFException;
import java.io.IOException;
import java.math.RoundingMode;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzajp implements zzaeu {
    public static final /* synthetic */ int zza = 0;
    private final zzer zzb;
    private final zzafr zzc;
    private final zzafn zzd;
    private final zzafp zze;
    private final zzagh zzf;
    private zzaex zzg;
    private zzagh zzh;
    private zzagh zzi;
    private int zzj;

    @Nullable
    private zzap zzk;
    private long zzl;
    private long zzm;
    private long zzn;
    private long zzo;
    private int zzp;
    private zzajr zzq;
    private boolean zzr;

    static {
        int i = zzajn.zza;
    }

    public zzajp() {
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:117:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:118:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:122:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:24:0x005f  */
    /* JADX WARN: Code duplicated, block: B:26:0x0067  */
    /* JADX WARN: Code duplicated, block: B:28:0x0070  */
    /* JADX WARN: Code duplicated, block: B:29:0x0072  */
    /* JADX WARN: Code duplicated, block: B:34:0x007c  */
    /* JADX WARN: Code duplicated, block: B:36:0x0093  */
    /* JADX WARN: Code duplicated, block: B:45:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:47:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:49:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:52:0x010c  */
    /* JADX WARN: Code duplicated, block: B:53:0x0111  */
    /* JADX WARN: Code duplicated, block: B:56:0x011f  */
    /* JADX WARN: Code duplicated, block: B:58:0x0125  */
    /* JADX WARN: Code duplicated, block: B:60:0x0130  */
    /* JADX WARN: Code duplicated, block: B:62:0x0134  */
    @RequiresNonNull({"extractorOutput", "realTrackOutput"})
    private final int zzi(zzaev zzaevVar) throws IOException {
        int iZza;
        int i;
        int iZzB;
        zzajt zzajtVarZza;
        zzafn zzafnVar;
        long jZzn;
        long jZzo;
        long jZzb;
        long j;
        int i2;
        zzajr zzajkVar;
        long j2;
        long j3;
        int i3;
        int i4;
        zzaiq zzaiqVar;
        zzajm zzajmVarZzd;
        zzajr zzajkVar2;
        if (this.zzj == 0) {
            try {
                zzk(zzaevVar, false);
            } catch (EOFException unused) {
                return -1;
            }
        }
        if (this.zzq == null) {
            zzafr zzafrVar = this.zzc;
            zzer zzerVar = new zzer(zzafrVar.zzc);
            zzaevVar.zzi(zzerVar.zzi(), 0, zzafrVar.zzc);
            int i5 = 21;
            if ((zzafrVar.zza & 1) != 0) {
                if (zzafrVar.zze != 1) {
                    i5 = 36;
                }
            } else if (zzafrVar.zze == 1) {
                i5 = 13;
            }
            if (zzerVar.zze() >= i5 + 4) {
                zzerVar.zzh(i5);
                iZzB = zzerVar.zzB();
                if (iZzB != 1483304551) {
                    if (iZzB == 1231971951) {
                        iZzB = 1231971951;
                    } else if (zzerVar.zze() >= 40) {
                        zzerVar.zzh(36);
                        if (zzerVar.zzB() == 1447187017) {
                            iZzB = 1447187017;
                        } else {
                            iZzB = 0;
                        }
                    } else {
                        iZzB = 0;
                    }
                }
            } else if (zzerVar.zze() >= 40) {
                zzerVar.zzh(36);
                if (zzerVar.zzB() == 1447187017) {
                    iZzB = 1447187017;
                } else {
                    iZzB = 0;
                }
            } else {
                iZzB = 0;
            }
            if (iZzB == 1231971951) {
                zzajtVarZza = zzajt.zza(zzafrVar, zzerVar);
                zzafnVar = this.zzd;
                if (!zzafnVar.zzb() && (i3 = zzajtVarZza.zzd) != -1 && (i4 = zzajtVarZza.zze) != -1) {
                    zzafnVar.zza = i3;
                    zzafnVar.zzb = i4;
                }
                jZzn = zzaevVar.zzn();
                if (zzaevVar.zzo() != -1) {
                    j2 = zzajtVarZza.zzc;
                    if (j2 != -1) {
                        j3 = j2 + jZzn;
                        if (zzaevVar.zzo() != j3) {
                            long jZzo2 = zzaevVar.zzo();
                            StringBuilder sb = new StringBuilder(String.valueOf(jZzo2).length() + 53 + String.valueOf(j3).length() + 20);
                            sb.append("Data size mismatch between stream (");
                            sb.append(jZzo2);
                            sb.append(") and Xing frame (");
                            sb.append(j3);
                            sb.append("), using Xing value.");
                            zzee.zzb("Mp3Extractor", sb.toString());
                        }
                    }
                }
                zzaevVar.zzf(zzafrVar.zzc);
                if (iZzB == 1483304551) {
                    zzajkVar = zzaju.zzd(zzajtVarZza, jZzn);
                } else {
                    jZzo = zzaevVar.zzo();
                    jZzb = zzajtVarZza.zzb();
                    if (jZzb != -9223372036854775807L) {
                        zzajkVar = null;
                    } else {
                        j = zzajtVarZza.zzc;
                        if (j != -1) {
                            jZzo = jZzn + j;
                            i2 = zzajtVarZza.zza.zzc;
                        } else if (jZzo != -1) {
                            j = jZzo - jZzn;
                            i2 = zzajtVarZza.zza.zzc;
                        } else {
                            zzajkVar = null;
                        }
                        long j4 = j - ((long) i2);
                        long j5 = jZzo;
                        RoundingMode roundingMode = RoundingMode.HALF_UP;
                        zzajkVar = new zzajk(j5, jZzn + ((long) zzajtVarZza.zza.zzc), zzgxz.zza(zzfj.zzt(j4, 8000000L, jZzb, roundingMode)), zzgxz.zza(zzgxu.zza(j4, zzajtVarZza.zzb, roundingMode)), false);
                    }
                }
            } else if (iZzB != 1447187017) {
                if (iZzB != 1483304551) {
                    zzaevVar.zzl();
                } else {
                    zzajtVarZza = zzajt.zza(zzafrVar, zzerVar);
                    zzafnVar = this.zzd;
                    if (!zzafnVar.zzb()) {
                        zzafnVar.zza = i3;
                        zzafnVar.zzb = i4;
                    }
                    jZzn = zzaevVar.zzn();
                    if (zzaevVar.zzo() != -1) {
                        j2 = zzajtVarZza.zzc;
                        if (j2 != -1) {
                            j3 = j2 + jZzn;
                            if (zzaevVar.zzo() != j3) {
                                long jZzo3 = zzaevVar.zzo();
                                StringBuilder sb2 = new StringBuilder(String.valueOf(jZzo3).length() + 53 + String.valueOf(j3).length() + 20);
                                sb2.append("Data size mismatch between stream (");
                                sb2.append(jZzo3);
                                sb2.append(") and Xing frame (");
                                sb2.append(j3);
                                sb2.append("), using Xing value.");
                                zzee.zzb("Mp3Extractor", sb2.toString());
                            }
                        }
                    }
                    zzaevVar.zzf(zzafrVar.zzc);
                    if (iZzB == 1483304551) {
                        zzajkVar = zzaju.zzd(zzajtVarZza, jZzn);
                    } else {
                        jZzo = zzaevVar.zzo();
                        jZzb = zzajtVarZza.zzb();
                        if (jZzb != -9223372036854775807L) {
                            j = zzajtVarZza.zzc;
                            if (j != -1) {
                                jZzo = jZzn + j;
                                i2 = zzajtVarZza.zza.zzc;
                            } else if (jZzo != -1) {
                                j = jZzo - jZzn;
                                i2 = zzajtVarZza.zza.zzc;
                            }
                            long j6 = j - ((long) i2);
                            long j7 = jZzo;
                            RoundingMode roundingMode2 = RoundingMode.HALF_UP;
                            zzajkVar = new zzajk(j7, jZzn + ((long) zzajtVarZza.zza.zzc), zzgxz.zza(zzfj.zzt(j6, 8000000L, jZzb, roundingMode2)), zzgxz.zza(zzgxu.zza(j6, zzajtVarZza.zzb, roundingMode2)), false);
                        }
                    }
                }
                zzajkVar = null;
            } else {
                zzajkVar = zzajs.zzd(zzaevVar.zzo(), zzaevVar.zzn(), zzafrVar, zzerVar);
                zzaevVar.zzf(zzafrVar.zzc);
            }
            zzap zzapVar = this.zzk;
            long jZzn2 = zzaevVar.zzn();
            if (zzapVar == null || (zzaiqVar = (zzaiq) zzapVar.zzc(zzaiq.class, zzgrg.zza())) == null) {
                zzajmVarZzd = null;
            } else {
                zzais zzaisVar = (zzais) zzapVar.zzc(zzais.class, zzajo.zza);
                zzajmVarZzd = zzajm.zzd(jZzn2, zzaiqVar, zzaisVar == null ? -9223372036854775807L : zzfj.zzq(Long.parseLong((String) zzaisVar.zzb.get(0))));
            }
            if (this.zzr) {
                zzajkVar2 = new zzajq();
            } else {
                if (zzajmVarZzd != null) {
                    zzajkVar = zzajmVarZzd;
                } else if (zzajkVar == null) {
                    zzajkVar = null;
                }
                if (zzajkVar == null) {
                    zzer zzerVar2 = this.zzb;
                    zzaevVar.zzi(zzerVar2.zzi(), 0, 4);
                    zzerVar2.zzh(0);
                    zzafrVar.zza(zzerVar2.zzB());
                    zzajkVar2 = new zzajk(zzaevVar.zzo(), zzaevVar.zzn(), zzafrVar.zzf, zzafrVar.zzc, false);
                } else {
                    zzajkVar2 = zzajkVar;
                }
                this.zzh.zzN(zzajkVar2.zza());
            }
            this.zzq = zzajkVar2;
            this.zzg.zzw(zzajkVar2);
            zzt zztVar = new zzt();
            zztVar.zzl("audio/mpeg");
            zztVar.zzm(zzafrVar.zzb);
            zztVar.zzn(4096);
            zztVar.zzE(zzafrVar.zze);
            zztVar.zzF(zzafrVar.zzd);
            zzafn zzafnVar2 = this.zzd;
            zztVar.zzH(zzafnVar2.zza);
            zztVar.zzI(zzafnVar2.zzb);
            zztVar.zzk(this.zzk);
            if (this.zzq.zzg() != -2147483647) {
                zztVar.zzh(this.zzq.zzg());
            }
            this.zzi.zzz(zztVar.zzM());
            this.zzn = zzaevVar.zzn();
        } else {
            long j8 = this.zzn;
            if (j8 != 0) {
                long jZzn3 = zzaevVar.zzn();
                if (jZzn3 < j8) {
                    zzaevVar.zzf((int) (j8 - jZzn3));
                }
            }
        }
        int i6 = this.zzp;
        if (i6 == 0) {
            zzaevVar.zzl();
            if (zzl(zzaevVar)) {
                return -1;
            }
            zzer zzerVar3 = this.zzb;
            zzerVar3.zzh(0);
            int iZzB2 = zzerVar3.zzB();
            if (!zzn(iZzB2, this.zzj) || zzafs.zza(iZzB2) == -1) {
                zzaevVar.zzf(1);
                this.zzj = 0;
            } else {
                zzafr zzafrVar2 = this.zzc;
                zzafrVar2.zza(iZzB2);
                if (this.zzl == -9223372036854775807L) {
                    this.zzl = this.zzq.zze(zzaevVar.zzn());
                }
                i6 = zzafrVar2.zzc;
                this.zzp = i6;
                this.zzo = zzaevVar.zzn() + ((long) i6);
                if (this.zzq instanceof zzajl) {
                    zzj(this.zzm + ((long) zzafrVar2.zzg));
                    throw null;
                }
                iZza = this.zzi.zza(zzaevVar, i6, true);
                if (iZza == -1) {
                    return -1;
                }
                i = this.zzp - iZza;
                this.zzp = i;
                if (i <= 0) {
                    zzagh zzaghVar = this.zzi;
                    long jZzj = zzj(this.zzm);
                    zzafr zzafrVar3 = this.zzc;
                    zzaghVar.zze(jZzj, 1, zzafrVar3.zzc, 0, null);
                    this.zzm += (long) zzafrVar3.zzg;
                    this.zzp = 0;
                    return 0;
                }
            }
        } else {
            iZza = this.zzi.zza(zzaevVar, i6, true);
            if (iZza == -1) {
                return -1;
            }
            i = this.zzp - iZza;
            this.zzp = i;
            if (i <= 0) {
                zzagh zzaghVar2 = this.zzi;
                long jZzj2 = zzj(this.zzm);
                zzafr zzafrVar4 = this.zzc;
                zzaghVar2.zze(jZzj2, 1, zzafrVar4.zzc, 0, null);
                this.zzm += (long) zzafrVar4.zzg;
                this.zzp = 0;
                return 0;
            }
        }
        return 0;
    }

    private final long zzj(long j) {
        return this.zzl + ((j * 1000000) / ((long) this.zzc.zzd));
    }

    private final boolean zzk(zzaev zzaevVar, boolean z) throws IOException {
        int iZzm;
        int i;
        int iZza;
        zzaevVar.zzl();
        if (zzaevVar.zzn() == 0) {
            zzap zzapVarZza = this.zze.zza(zzaevVar, null, 131072);
            this.zzk = zzapVarZza;
            if (zzapVarZza != null) {
                this.zzd.zza(zzapVarZza);
            }
            iZzm = (int) zzaevVar.zzm();
            if (!z) {
                zzaevVar.zzf(iZzm);
            }
            i = 0;
        } else {
            iZzm = 0;
            i = 0;
        }
        int i2 = i;
        int i3 = i2;
        while (true) {
            if (zzl(zzaevVar)) {
                if (i2 > 0) {
                    break;
                }
                zzm();
                throw new EOFException();
            }
            zzer zzerVar = this.zzb;
            zzerVar.zzh(0);
            int iZzB = zzerVar.zzB();
            if ((i == 0 || zzn(iZzB, i)) && (iZza = zzafs.zza(iZzB)) != -1) {
                i2++;
                if (i2 != 1) {
                    if (i2 == 4) {
                        break;
                    }
                } else {
                    this.zzc.zza(iZzB);
                    i = iZzB;
                }
                zzaevVar.zzk(iZza - 4);
            } else {
                int i4 = i3 + 1;
                if (i3 == 131072) {
                    if (z) {
                        return false;
                    }
                    zzm();
                    throw new EOFException();
                }
                if (z) {
                    zzaevVar.zzl();
                    zzaevVar.zzk(iZzm + i4);
                } else {
                    zzaevVar.zzf(1);
                }
                i2 = 0;
                i3 = i4;
                i = 0;
            }
        }
        if (z) {
            zzaevVar.zzf(iZzm + i3);
        } else {
            zzaevVar.zzl();
        }
        this.zzj = i;
        return true;
    }

    private final boolean zzl(zzaev zzaevVar) throws IOException {
        zzajr zzajrVar = this.zzq;
        if (zzajrVar != null) {
            long jZzf = zzajrVar.zzf();
            if (jZzf != -1 && zzaevVar.zzm() > jZzf - 4) {
                return true;
            }
        }
        try {
            return !zzaevVar.zzh(this.zzb.zzi(), 0, 4, true);
        } catch (EOFException unused) {
            return true;
        }
    }

    private final void zzm() {
        zzajr zzajrVar = this.zzq;
        if ((zzajrVar instanceof zzajk) && zzajrVar.zzb()) {
            long j = this.zzo;
            if (j == -1 || j == this.zzq.zzf()) {
                return;
            }
            this.zzq = ((zzajk) this.zzq).zzh(this.zzo);
            zzaex zzaexVar = this.zzg;
            zzaexVar.getClass();
            zzaexVar.zzw(this.zzq);
            this.zzh.getClass();
            this.zzq.zza();
        }
    }

    private static boolean zzn(int i, long j) {
        return ((long) (i & (-128000))) == (j & (-128000));
    }

    @Override // com.google.android.gms.internal.ads.zzaeu
    public final boolean zza(zzaev zzaevVar) throws IOException {
        return zzk(zzaevVar, true);
    }

    @Override // com.google.android.gms.internal.ads.zzaeu
    public final void zzc(zzaex zzaexVar) {
        this.zzg = zzaexVar;
        zzagh zzaghVarZzu = zzaexVar.zzu(0, 1);
        this.zzh = zzaghVarZzu;
        this.zzi = zzaghVarZzu;
        this.zzg.zzv();
    }

    @Override // com.google.android.gms.internal.ads.zzaeu
    public final int zzd(zzaev zzaevVar, zzafv zzafvVar) throws IOException {
        this.zzh.getClass();
        String str = zzfj.zza;
        int iZzi = zzi(zzaevVar);
        if (iZzi == -1 && (this.zzq instanceof zzajl)) {
            if (this.zzq.zza() != zzj(this.zzm)) {
                throw null;
            }
        }
        return iZzi;
    }

    @Override // com.google.android.gms.internal.ads.zzaeu
    public final void zze(long j, long j2) {
        this.zzj = 0;
        this.zzl = -9223372036854775807L;
        this.zzm = 0L;
        this.zzp = 0;
        this.zzo = -1L;
        if (this.zzq instanceof zzajl) {
            throw null;
        }
    }

    public final void zzh() {
        this.zzr = true;
    }

    public zzajp(int i) {
        this.zzb = new zzer(10);
        this.zzc = new zzafr();
        this.zzd = new zzafn();
        this.zzl = -9223372036854775807L;
        this.zze = new zzafp();
        zzaer zzaerVar = new zzaer();
        this.zzf = zzaerVar;
        this.zzi = zzaerVar;
        this.zzo = -1L;
    }

    @Override // com.google.android.gms.internal.ads.zzaeu
    public final void zzf() {
    }
}
