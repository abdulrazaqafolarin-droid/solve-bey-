package com.google.android.gms.internal.p002firebaseauthapi;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@22.3.1 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
final class zzakq<T> implements zzalc<T> {
    private final zzakk zza;
    private final zzamb<?, ?> zzb;
    private final boolean zzc;
    private final zzair<?> zzd;

    private zzakq(zzamb<?, ?> zzambVar, zzair<?> zzairVar, zzakk zzakkVar) {
        this.zzb = zzambVar;
        this.zzc = zzairVar.zza(zzakkVar);
        this.zzd = zzairVar;
        this.zza = zzakkVar;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzalc
    public final int zza(T t) {
        zzamb<?, ?> zzambVar = this.zzb;
        int iZzb = zzambVar.zzb(zzambVar.zzd(t));
        return this.zzc ? iZzb + this.zzd.zza(t).zza() : iZzb;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzalc
    public final int zzb(T t) {
        int iHashCode = this.zzb.zzd(t).hashCode();
        return this.zzc ? (iHashCode * 53) + this.zzd.zza(t).hashCode() : iHashCode;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzalc
    public final void zzc(T t) {
        this.zzb.zzf(t);
        this.zzd.zzc(t);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzalc
    public final boolean zzd(T t) {
        return this.zzd.zza(t).zzg();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzalc
    public final boolean zzb(T t, T t2) {
        if (!this.zzb.zzd(t).equals(this.zzb.zzd(t2))) {
            return false;
        }
        if (this.zzc) {
            return this.zzd.zza(t).equals(this.zzd.zza(t2));
        }
        return true;
    }

    public static <T> zzakq<T> zza(zzamb<?, ?> zzambVar, zzair<?> zzairVar, zzakk zzakkVar) {
        return new zzakq<>(zzambVar, zzairVar, zzakkVar);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzalc
    public final T zza() {
        zzakk zzakkVar = this.zza;
        if (zzakkVar instanceof zzaja) {
            return (T) ((zzaja) zzakkVar).zzn();
        }
        return (T) zzakkVar.zzp().zzg();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzalc
    public final void zza(T t, T t2) {
        zzale.zza(this.zzb, t, t2);
        if (this.zzc) {
            zzale.zza(this.zzd, t, t2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0088 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:? A[LOOP:0: B:46:0x000c->B:54:?, LOOP_END, SYNTHETIC] */
    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzalc
    public final void zza(T t, zzald zzaldVar, zzaip zzaipVar) throws IOException {
        boolean zZzt;
        zzamb<?, ?> zzambVar = this.zzb;
        zzair<?> zzairVar = this.zzd;
        Object objZzc = zzambVar.zzc(t);
        zzais<T> zzaisVarZzb = zzairVar.zzb(t);
        while (zzaldVar.zzc() != Integer.MAX_VALUE) {
            try {
                int iZzd = zzaldVar.zzd();
                if (iZzd != 11) {
                    if ((iZzd & 7) == 2) {
                        Object objZza = zzairVar.zza(zzaipVar, this.zza, iZzd >>> 3);
                        if (objZza != null) {
                            zzairVar.zza(zzaldVar, objZza, zzaipVar, zzaisVarZzb);
                        } else {
                            zZzt = zzambVar.zza(objZzc, zzaldVar);
                        }
                    } else {
                        zZzt = zzaldVar.zzt();
                    }
                    if (!zZzt) {
                        zzambVar.zzb(t, objZzc);
                        return;
                    }
                } else {
                    Object objZza2 = null;
                    int iZzj = 0;
                    zzahm zzahmVarZzp = null;
                    while (zzaldVar.zzc() != Integer.MAX_VALUE) {
                        int iZzd2 = zzaldVar.zzd();
                        if (iZzd2 == 16) {
                            iZzj = zzaldVar.zzj();
                            objZza2 = zzairVar.zza(zzaipVar, this.zza, iZzj);
                        } else if (iZzd2 == 26) {
                            if (objZza2 != null) {
                                zzairVar.zza(zzaldVar, objZza2, zzaipVar, zzaisVarZzb);
                            } else {
                                zzahmVarZzp = zzaldVar.zzp();
                            }
                        } else if (!zzaldVar.zzt()) {
                            break;
                        }
                    }
                    if (zzaldVar.zzd() != 12) {
                        throw zzajj.zzb();
                    }
                    if (zzahmVarZzp != null) {
                        if (objZza2 != null) {
                            zzairVar.zza(zzahmVarZzp, objZza2, zzaipVar, zzaisVarZzb);
                        } else {
                            zzambVar.zza(objZzc, iZzj, zzahmVarZzp);
                        }
                    }
                }
                zZzt = true;
                if (!zZzt) {
                    zzambVar.zzb(t, objZzc);
                    return;
                }
            } catch (Throwable th) {
                zzambVar.zzb(t, objZzc);
                throw th;
            }
        }
        zzambVar.zzb(t, objZzc);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0094  */
    /* JADX WARN: Code duplicated, block: B:56:0x0099 A[EDGE_INSN: B:56:0x0099->B:34:0x0099 BREAK  A[LOOP:1: B:18:0x0053->B:61:0x0053], SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzalc
    public final void zza(T t, byte[] bArr, int i, int i2, zzahl zzahlVar) throws IOException {
        zzaja zzajaVar = (zzaja) t;
        zzame zzameVarZzd = zzajaVar.zzb;
        if (zzameVarZzd == zzame.zzc()) {
            zzameVarZzd = zzame.zzd();
            zzajaVar.zzb = zzameVarZzd;
        }
        ((zzaja.zzd) t).zza();
        zzaja.zzf zzfVar = null;
        while (i < i2) {
            int iZzc = zzahi.zzc(bArr, i, zzahlVar);
            int i3 = zzahlVar.zza;
            if (i3 == 11) {
                int i4 = 0;
                zzahm zzahmVar = null;
                while (iZzc < i2) {
                    iZzc = zzahi.zzc(bArr, iZzc, zzahlVar);
                    int i5 = zzahlVar.zza;
                    int i6 = i5 >>> 3;
                    int i7 = i5 & 7;
                    if (i6 == 2) {
                        if (i7 != 0) {
                            if (i5 != 12) {
                                break;
                                break;
                            }
                            iZzc = zzahi.zza(i5, bArr, iZzc, i2, zzahlVar);
                        } else {
                            iZzc = zzahi.zzc(bArr, iZzc, zzahlVar);
                            i4 = zzahlVar.zza;
                            zzfVar = (zzaja.zzf) this.zzd.zza(zzahlVar.zzd, this.zza, i4);
                        }
                    } else {
                        if (i6 == 3) {
                            if (zzfVar != null) {
                                zzaky.zza();
                                throw new NoSuchMethodError();
                            }
                            if (i7 == 2) {
                                iZzc = zzahi.zza(bArr, iZzc, zzahlVar);
                                zzahmVar = (zzahm) zzahlVar.zzc;
                            }
                        }
                        if (i5 != 12) {
                            break;
                        } else {
                            iZzc = zzahi.zza(i5, bArr, iZzc, i2, zzahlVar);
                        }
                    }
                }
                if (zzahmVar != null) {
                    zzameVarZzd.zza((i4 << 3) | 2, zzahmVar);
                }
                i = iZzc;
            } else if ((i3 & 7) == 2) {
                zzfVar = (zzaja.zzf) this.zzd.zza(zzahlVar.zzd, this.zza, i3 >>> 3);
                if (zzfVar == null) {
                    i = zzahi.zza(i3, bArr, iZzc, i2, zzameVarZzd, zzahlVar);
                } else {
                    zzaky.zza();
                    throw new NoSuchMethodError();
                }
            } else {
                i = zzahi.zza(i3, bArr, iZzc, i2, zzahlVar);
            }
        }
        if (i != i2) {
            throw zzajj.zzg();
        }
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzalc
    public final void zza(T t, zzanb zzanbVar) throws IOException {
        Iterator itZzd = this.zzd.zza(t).zzd();
        while (itZzd.hasNext()) {
            Map.Entry entry = (Map.Entry) itZzd.next();
            zzaiu zzaiuVar = (zzaiu) entry.getKey();
            if (zzaiuVar.zzc() == zzamy.MESSAGE && !zzaiuVar.zze() && !zzaiuVar.zzd()) {
                if (entry instanceof zzajn) {
                    zzanbVar.zza(zzaiuVar.zza(), (Object) ((zzajn) entry).zza().zzc());
                } else {
                    zzanbVar.zza(zzaiuVar.zza(), entry.getValue());
                }
            } else {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
        }
        zzamb<?, ?> zzambVar = this.zzb;
        zzambVar.zza(zzambVar.zzd(t), zzanbVar);
    }
}
