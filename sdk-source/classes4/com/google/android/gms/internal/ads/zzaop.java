package com.google.android.gms.internal.ads;

import android.util.Pair;
import androidx.annotation.Nullable;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzaop implements zzaon {
    private static final double[] zzc = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};
    private String zza;
    private zzagh zzb;

    @Nullable
    private final zzaqf zzd;
    private final String zze;

    @Nullable
    private final zzer zzf;

    @Nullable
    private final zzape zzg;
    private final boolean[] zzh = new boolean[4];
    private final zzaoo zzi = new zzaoo(UserVerificationMethods.USER_VERIFY_PATTERN);
    private long zzj;
    private boolean zzk;
    private boolean zzl;
    private long zzm;
    private long zzn;
    private long zzo;
    private long zzp;
    private boolean zzq;
    private boolean zzr;

    public zzaop(@Nullable zzaqf zzaqfVar, String str) {
        zzer zzerVar;
        this.zzd = zzaqfVar;
        this.zze = str;
        if (zzaqfVar != null) {
            this.zzg = new zzape(178, UserVerificationMethods.USER_VERIFY_PATTERN);
            zzerVar = new zzer();
        } else {
            zzerVar = null;
            this.zzg = null;
        }
        this.zzf = zzerVar;
        this.zzn = -9223372036854775807L;
        this.zzp = -9223372036854775807L;
    }

    @Override // com.google.android.gms.internal.ads.zzaon
    public final void zza() {
        zzgm.zzj(this.zzh);
        this.zzi.zza();
        zzape zzapeVar = this.zzg;
        if (zzapeVar != null) {
            zzapeVar.zza();
        }
        this.zzj = 0L;
        this.zzk = false;
        this.zzn = -9223372036854775807L;
        this.zzp = -9223372036854775807L;
    }

    @Override // com.google.android.gms.internal.ads.zzaon
    public final void zzb(zzaex zzaexVar, zzaqb zzaqbVar) {
        zzaqbVar.zza();
        this.zza = zzaqbVar.zzc();
        this.zzb = zzaexVar.zzu(zzaqbVar.zzb(), 2);
        zzaqf zzaqfVar = this.zzd;
        if (zzaqfVar != null) {
            zzaqfVar.zza(zzaexVar, zzaqbVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaon
    public final void zzc(long j, int i) {
        this.zzn = j;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0131  */
    /* JADX WARN: Code duplicated, block: B:55:0x0174  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.google.android.gms.internal.ads.zzaon
    public final void zzd(zzer zzerVar) {
        boolean z;
        boolean z2;
        int i;
        float f;
        int i2;
        int i3;
        char c = 4;
        this.zzb.getClass();
        int iZzg = zzerVar.zzg();
        int iZze = zzerVar.zze();
        byte[] bArrZzi = zzerVar.zzi();
        this.zzj += (long) zzerVar.zzd();
        this.zzb.zzc(zzerVar, zzerVar.zzd());
        while (true) {
            int iZzi = zzgm.zzi(bArrZzi, iZzg, iZze, this.zzh);
            if (iZzi == iZze) {
                break;
            }
            int i4 = iZzi + 3;
            int i5 = zzerVar.zzi()[i4] & 255;
            int i6 = iZzi - iZzg;
            if (!this.zzl) {
                if (i6 > 0) {
                    this.zzi.zzc(bArrZzi, iZzg, iZzi);
                }
                int i7 = i6 < 0 ? -i6 : 0;
                zzaoo zzaooVar = this.zzi;
                if (zzaooVar.zzb(i5, i7)) {
                    String str = this.zza;
                    str.getClass();
                    String str2 = this.zze;
                    byte[] bArrCopyOf = Arrays.copyOf(zzaooVar.zzc, zzaooVar.zza);
                    int i8 = bArrCopyOf[c] & 255;
                    byte b = bArrCopyOf[5];
                    int i9 = bArrCopyOf[6] & 255;
                    int i10 = ((b & 255) >> 4) | (i8 << 4);
                    int i11 = (bArrCopyOf[7] & 240) >> 4;
                    int i12 = ((b & 15) << 8) | i9;
                    if (i11 != 2) {
                        if (i11 == 3) {
                            i2 = i12 * 16;
                            i3 = i10 * 9;
                        } else if (i11 != 4) {
                            f = 1.0f;
                        } else {
                            i2 = i12 * 121;
                            i3 = i10 * 100;
                        }
                        f = i2 / i3;
                    } else {
                        f = (i12 * 4) / (i10 * 3);
                    }
                    zzt zztVar = new zzt();
                    zztVar.zza(str);
                    zztVar.zzl(str2);
                    zztVar.zzm("video/mpeg2");
                    zztVar.zzt(i10);
                    zztVar.zzu(i12);
                    zztVar.zzz(f);
                    zztVar.zzp(Collections.singletonList(bArrCopyOf));
                    zzv zzvVarZzM = zztVar.zzM();
                    int i13 = (bArrCopyOf[7] & 15) - 1;
                    long j = 0;
                    if (i13 >= 0 && i13 < 8) {
                        double d = zzc[i13];
                        byte b2 = bArrCopyOf[zzaooVar.zzb + 9];
                        int i14 = (b2 & 96) >> 5;
                        int i15 = b2 & 31;
                        if (i14 != i15) {
                            d *= (((double) i14) + 1.0d) / ((double) (i15 + 1));
                        }
                        j = (long) (1000000.0d / d);
                    }
                    Pair pairCreate = Pair.create(zzvVarZzM, Long.valueOf(j));
                    this.zzb.zzz((zzv) pairCreate.first);
                    this.zzm = ((Long) pairCreate.second).longValue();
                    this.zzl = true;
                }
            }
            zzape zzapeVar = this.zzg;
            if (zzapeVar != null) {
                if (i6 > 0) {
                    zzapeVar.zzd(bArrZzi, iZzg, iZzi);
                    i = 0;
                } else {
                    i = -i6;
                }
                if (zzapeVar.zze(i)) {
                    int iZza = zzgm.zza(zzapeVar.zza, zzapeVar.zzb);
                    zzer zzerVar2 = this.zzf;
                    String str3 = zzfj.zza;
                    zzerVar2.zzb(zzapeVar.zza, iZza);
                    this.zzd.zzb(this.zzp, zzerVar2);
                }
                if (i5 == 178) {
                    if (zzerVar.zzi()[iZzi + 2] == 1) {
                        zzapeVar.zzc(178);
                    }
                    i5 = 178;
                }
            }
            if (i5 == 0 || i5 == 179) {
                int i16 = iZze - iZzi;
                if (this.zzr && this.zzl) {
                    long j2 = this.zzp;
                    if (j2 != -9223372036854775807L) {
                        this.zzb.zze(j2, this.zzq ? 1 : 0, ((int) (this.zzj - this.zzo)) - i16, i16, null);
                    }
                }
                if (!this.zzk || this.zzr) {
                    this.zzo = this.zzj - ((long) i16);
                    long j3 = this.zzn;
                    if (j3 == -9223372036854775807L) {
                        long j4 = this.zzp;
                        j3 = j4 != -9223372036854775807L ? j4 + this.zzm : -9223372036854775807L;
                    }
                    this.zzp = j3;
                    z = false;
                    this.zzq = false;
                    this.zzn = -9223372036854775807L;
                    z2 = true;
                    this.zzk = true;
                } else {
                    z = false;
                    z2 = true;
                }
                this.zzr = i5 == 0 ? z2 : z;
            } else if (i5 == 184) {
                this.zzq = true;
            }
            iZzg = i4;
            iZze = iZze;
            c = 4;
        }
        if (!this.zzl) {
            this.zzi.zzc(bArrZzi, iZzg, iZze);
        }
        zzape zzapeVar2 = this.zzg;
        if (zzapeVar2 != null) {
            zzapeVar2.zzd(bArrZzi, iZzg, iZze);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.google.android.gms.internal.ads.zzaon
    public final void zze(boolean z) {
        zzagh zzaghVar = this.zzb;
        zzaghVar.getClass();
        if (z) {
            boolean z2 = this.zzq;
            long j = this.zzj - this.zzo;
            zzaghVar.zze(this.zzp, z2 ? 1 : 0, (int) j, 0, null);
        }
    }
}
