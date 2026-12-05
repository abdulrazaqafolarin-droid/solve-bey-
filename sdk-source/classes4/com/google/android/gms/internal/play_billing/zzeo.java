package com.google.android.gms.internal.play_billing;

import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.1.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
final class zzeo implements zzhs {
    private final zzen zza;

    private zzeo(zzen zzenVar) {
        byte[] bArr = zzfm.zzb;
        this.zza = zzenVar;
        zzenVar.zza = this;
    }

    public static zzeo zza(zzen zzenVar) {
        Object obj = zzenVar.zza;
        return obj != null ? (zzeo) obj : new zzeo(zzenVar);
    }

    @Override // com.google.android.gms.internal.play_billing.zzhs
    public final void zzA(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzfy)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzi(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            zzen zzenVar = this.zza;
            zzenVar.zzs(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Long) list.get(i4)).longValue();
                i3 += 8;
            }
            zzenVar.zzu(i3);
            while (i2 < list.size()) {
                zzenVar.zzj(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        zzfy zzfyVar = (zzfy) list;
        if (!z) {
            while (i2 < zzfyVar.size()) {
                this.zza.zzi(i, zzfyVar.zze(i2));
                i2++;
            }
            return;
        }
        zzen zzenVar2 = this.zza;
        zzenVar2.zzs(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzfyVar.size(); i6++) {
            zzfyVar.zze(i6);
            i5 += 8;
        }
        zzenVar2.zzu(i5);
        while (i2 < zzfyVar.size()) {
            zzenVar2.zzj(zzfyVar.zze(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzhs
    public final void zzB(int i, int i2) throws IOException {
        this.zza.zzt(i, (i2 >> 31) ^ (i2 + i2));
    }

    @Override // com.google.android.gms.internal.play_billing.zzhs
    public final void zzC(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzfh)) {
            if (!z) {
                while (i2 < list.size()) {
                    zzen zzenVar = this.zza;
                    int iIntValue = ((Integer) list.get(i2)).intValue();
                    zzenVar.zzt(i, (iIntValue >> 31) ^ (iIntValue + iIntValue));
                    i2++;
                }
                return;
            }
            zzen zzenVar2 = this.zza;
            zzenVar2.zzs(i, 2);
            int iZzz = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                int iIntValue2 = ((Integer) list.get(i3)).intValue();
                iZzz += zzen.zzz((iIntValue2 >> 31) ^ (iIntValue2 + iIntValue2));
            }
            zzenVar2.zzu(iZzz);
            while (i2 < list.size()) {
                int iIntValue3 = ((Integer) list.get(i2)).intValue();
                zzenVar2.zzu((iIntValue3 >> 31) ^ (iIntValue3 + iIntValue3));
                i2++;
            }
            return;
        }
        zzfh zzfhVar = (zzfh) list;
        if (!z) {
            while (i2 < zzfhVar.size()) {
                zzen zzenVar3 = this.zza;
                int iZze = zzfhVar.zze(i2);
                zzenVar3.zzt(i, (iZze >> 31) ^ (iZze + iZze));
                i2++;
            }
            return;
        }
        zzen zzenVar4 = this.zza;
        zzenVar4.zzs(i, 2);
        int iZzz2 = 0;
        for (int i4 = 0; i4 < zzfhVar.size(); i4++) {
            int iZze2 = zzfhVar.zze(i4);
            iZzz2 += zzen.zzz((iZze2 >> 31) ^ (iZze2 + iZze2));
        }
        zzenVar4.zzu(iZzz2);
        while (i2 < zzfhVar.size()) {
            int iZze3 = zzfhVar.zze(i2);
            zzenVar4.zzu((iZze3 >> 31) ^ (iZze3 + iZze3));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzhs
    public final void zzD(int i, long j) throws IOException {
        this.zza.zzv(i, (j >> 63) ^ (j + j));
    }

    @Override // com.google.android.gms.internal.play_billing.zzhs
    public final void zzE(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzfy)) {
            if (!z) {
                while (i2 < list.size()) {
                    zzen zzenVar = this.zza;
                    long jLongValue = ((Long) list.get(i2)).longValue();
                    zzenVar.zzv(i, (jLongValue >> 63) ^ (jLongValue + jLongValue));
                    i2++;
                }
                return;
            }
            zzen zzenVar2 = this.zza;
            zzenVar2.zzs(i, 2);
            int iZzA = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                long jLongValue2 = ((Long) list.get(i3)).longValue();
                iZzA += zzen.zzA((jLongValue2 >> 63) ^ (jLongValue2 + jLongValue2));
            }
            zzenVar2.zzu(iZzA);
            while (i2 < list.size()) {
                long jLongValue3 = ((Long) list.get(i2)).longValue();
                zzenVar2.zzw((jLongValue3 >> 63) ^ (jLongValue3 + jLongValue3));
                i2++;
            }
            return;
        }
        zzfy zzfyVar = (zzfy) list;
        if (!z) {
            while (i2 < zzfyVar.size()) {
                zzen zzenVar3 = this.zza;
                long jZze = zzfyVar.zze(i2);
                zzenVar3.zzv(i, (jZze >> 63) ^ (jZze + jZze));
                i2++;
            }
            return;
        }
        zzen zzenVar4 = this.zza;
        zzenVar4.zzs(i, 2);
        int iZzA2 = 0;
        for (int i4 = 0; i4 < zzfyVar.size(); i4++) {
            long jZze2 = zzfyVar.zze(i4);
            iZzA2 += zzen.zzA((jZze2 >> 63) ^ (jZze2 + jZze2));
        }
        zzenVar4.zzu(iZzA2);
        while (i2 < zzfyVar.size()) {
            long jZze3 = zzfyVar.zze(i2);
            zzenVar4.zzw((jZze3 >> 63) ^ (jZze3 + jZze3));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzhs
    @Deprecated
    public final void zzF(int i) throws IOException {
        this.zza.zzs(i, 3);
    }

    @Override // com.google.android.gms.internal.play_billing.zzhs
    public final void zzG(int i, String str) throws IOException {
        this.zza.zzq(i, str);
    }

    @Override // com.google.android.gms.internal.play_billing.zzhs
    public final void zzH(int i, List list) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzfv)) {
            while (i2 < list.size()) {
                this.zza.zzq(i, (String) list.get(i2));
                i2++;
            }
            return;
        }
        zzfv zzfvVar = (zzfv) list;
        while (i2 < list.size()) {
            Object objZza = zzfvVar.zza();
            if (objZza instanceof String) {
                this.zza.zzq(i, (String) objZza);
            } else {
                this.zza.zze(i, (zzeg) objZza);
            }
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzhs
    public final void zzI(int i, int i2) throws IOException {
        this.zza.zzt(i, i2);
    }

    @Override // com.google.android.gms.internal.play_billing.zzhs
    public final void zzJ(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzfh)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzt(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            zzen zzenVar = this.zza;
            zzenVar.zzs(i, 2);
            int iZzz = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iZzz += zzen.zzz(((Integer) list.get(i3)).intValue());
            }
            zzenVar.zzu(iZzz);
            while (i2 < list.size()) {
                zzenVar.zzu(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        zzfh zzfhVar = (zzfh) list;
        if (!z) {
            while (i2 < zzfhVar.size()) {
                this.zza.zzt(i, zzfhVar.zze(i2));
                i2++;
            }
            return;
        }
        zzen zzenVar2 = this.zza;
        zzenVar2.zzs(i, 2);
        int iZzz2 = 0;
        for (int i4 = 0; i4 < zzfhVar.size(); i4++) {
            iZzz2 += zzen.zzz(zzfhVar.zze(i4));
        }
        zzenVar2.zzu(iZzz2);
        while (i2 < zzfhVar.size()) {
            zzenVar2.zzu(zzfhVar.zze(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzhs
    public final void zzK(int i, long j) throws IOException {
        this.zza.zzv(i, j);
    }

    @Override // com.google.android.gms.internal.play_billing.zzhs
    public final void zzL(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzfy)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzv(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            zzen zzenVar = this.zza;
            zzenVar.zzs(i, 2);
            int iZzA = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iZzA += zzen.zzA(((Long) list.get(i3)).longValue());
            }
            zzenVar.zzu(iZzA);
            while (i2 < list.size()) {
                zzenVar.zzw(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        zzfy zzfyVar = (zzfy) list;
        if (!z) {
            while (i2 < zzfyVar.size()) {
                this.zza.zzv(i, zzfyVar.zze(i2));
                i2++;
            }
            return;
        }
        zzen zzenVar2 = this.zza;
        zzenVar2.zzs(i, 2);
        int iZzA2 = 0;
        for (int i4 = 0; i4 < zzfyVar.size(); i4++) {
            iZzA2 += zzen.zzA(zzfyVar.zze(i4));
        }
        zzenVar2.zzu(iZzA2);
        while (i2 < zzfyVar.size()) {
            zzenVar2.zzw(zzfyVar.zze(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzhs
    public final void zzb(int i, boolean z) throws IOException {
        this.zza.zzd(i, z);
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
    @Override // com.google.android.gms.internal.play_billing.zzhs
    public final void zzc(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzdw)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzd(i, ((Boolean) list.get(i2)).booleanValue());
                    i2++;
                }
                return;
            }
            zzen zzenVar = this.zza;
            zzenVar.zzs(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Boolean) list.get(i4)).booleanValue();
                i3++;
            }
            zzenVar.zzu(i3);
            while (i2 < list.size()) {
                zzenVar.zzb(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
                i2++;
            }
            return;
        }
        zzdw zzdwVar = (zzdw) list;
        if (!z) {
            while (i2 < zzdwVar.size()) {
                this.zza.zzd(i, zzdwVar.zzf(i2));
                i2++;
            }
            return;
        }
        zzen zzenVar2 = this.zza;
        zzenVar2.zzs(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzdwVar.size(); i6++) {
            zzdwVar.zzf(i6);
            i5++;
        }
        zzenVar2.zzu(i5);
        while (i2 < zzdwVar.size()) {
            zzenVar2.zzb(zzdwVar.zzf(i2) ? (byte) 1 : (byte) 0);
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzhs
    public final void zzd(int i, zzeg zzegVar) throws IOException {
        this.zza.zze(i, zzegVar);
    }

    @Override // com.google.android.gms.internal.play_billing.zzhs
    public final void zze(int i, List list) throws IOException {
        for (int i2 = 0; i2 < list.size(); i2++) {
            this.zza.zze(i, (zzeg) list.get(i2));
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzhs
    public final void zzf(int i, double d) throws IOException {
        this.zza.zzi(i, Double.doubleToRawLongBits(d));
    }

    @Override // com.google.android.gms.internal.play_billing.zzhs
    public final void zzg(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzep)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzi(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                    i2++;
                }
                return;
            }
            zzen zzenVar = this.zza;
            zzenVar.zzs(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Double) list.get(i4)).doubleValue();
                i3 += 8;
            }
            zzenVar.zzu(i3);
            while (i2 < list.size()) {
                zzenVar.zzj(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
            return;
        }
        zzep zzepVar = (zzep) list;
        if (!z) {
            while (i2 < zzepVar.size()) {
                this.zza.zzi(i, Double.doubleToRawLongBits(zzepVar.zze(i2)));
                i2++;
            }
            return;
        }
        zzen zzenVar2 = this.zza;
        zzenVar2.zzs(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzepVar.size(); i6++) {
            zzepVar.zze(i6);
            i5 += 8;
        }
        zzenVar2.zzu(i5);
        while (i2 < zzepVar.size()) {
            zzenVar2.zzj(Double.doubleToRawLongBits(zzepVar.zze(i2)));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzhs
    @Deprecated
    public final void zzh(int i) throws IOException {
        this.zza.zzs(i, 4);
    }

    @Override // com.google.android.gms.internal.play_billing.zzhs
    public final void zzi(int i, int i2) throws IOException {
        this.zza.zzk(i, i2);
    }

    @Override // com.google.android.gms.internal.play_billing.zzhs
    public final void zzj(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzfh)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzk(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            zzen zzenVar = this.zza;
            zzenVar.zzs(i, 2);
            int iZzA = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iZzA += zzen.zzA(((Integer) list.get(i3)).intValue());
            }
            zzenVar.zzu(iZzA);
            while (i2 < list.size()) {
                zzenVar.zzl(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        zzfh zzfhVar = (zzfh) list;
        if (!z) {
            while (i2 < zzfhVar.size()) {
                this.zza.zzk(i, zzfhVar.zze(i2));
                i2++;
            }
            return;
        }
        zzen zzenVar2 = this.zza;
        zzenVar2.zzs(i, 2);
        int iZzA2 = 0;
        for (int i4 = 0; i4 < zzfhVar.size(); i4++) {
            iZzA2 += zzen.zzA(zzfhVar.zze(i4));
        }
        zzenVar2.zzu(iZzA2);
        while (i2 < zzfhVar.size()) {
            zzenVar2.zzl(zzfhVar.zze(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzhs
    public final void zzk(int i, int i2) throws IOException {
        this.zza.zzg(i, i2);
    }

    @Override // com.google.android.gms.internal.play_billing.zzhs
    public final void zzl(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzfh)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzg(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            zzen zzenVar = this.zza;
            zzenVar.zzs(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).intValue();
                i3 += 4;
            }
            zzenVar.zzu(i3);
            while (i2 < list.size()) {
                zzenVar.zzh(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        zzfh zzfhVar = (zzfh) list;
        if (!z) {
            while (i2 < zzfhVar.size()) {
                this.zza.zzg(i, zzfhVar.zze(i2));
                i2++;
            }
            return;
        }
        zzen zzenVar2 = this.zza;
        zzenVar2.zzs(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzfhVar.size(); i6++) {
            zzfhVar.zze(i6);
            i5 += 4;
        }
        zzenVar2.zzu(i5);
        while (i2 < zzfhVar.size()) {
            zzenVar2.zzh(zzfhVar.zze(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzhs
    public final void zzm(int i, long j) throws IOException {
        this.zza.zzi(i, j);
    }

    @Override // com.google.android.gms.internal.play_billing.zzhs
    public final void zzn(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzfy)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzi(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            zzen zzenVar = this.zza;
            zzenVar.zzs(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Long) list.get(i4)).longValue();
                i3 += 8;
            }
            zzenVar.zzu(i3);
            while (i2 < list.size()) {
                zzenVar.zzj(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        zzfy zzfyVar = (zzfy) list;
        if (!z) {
            while (i2 < zzfyVar.size()) {
                this.zza.zzi(i, zzfyVar.zze(i2));
                i2++;
            }
            return;
        }
        zzen zzenVar2 = this.zza;
        zzenVar2.zzs(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzfyVar.size(); i6++) {
            zzfyVar.zze(i6);
            i5 += 8;
        }
        zzenVar2.zzu(i5);
        while (i2 < zzfyVar.size()) {
            zzenVar2.zzj(zzfyVar.zze(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzhs
    public final void zzo(int i, float f) throws IOException {
        this.zza.zzg(i, Float.floatToRawIntBits(f));
    }

    @Override // com.google.android.gms.internal.play_billing.zzhs
    public final void zzp(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzez)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzg(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                    i2++;
                }
                return;
            }
            zzen zzenVar = this.zza;
            zzenVar.zzs(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Float) list.get(i4)).floatValue();
                i3 += 4;
            }
            zzenVar.zzu(i3);
            while (i2 < list.size()) {
                zzenVar.zzh(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
            return;
        }
        zzez zzezVar = (zzez) list;
        if (!z) {
            while (i2 < zzezVar.size()) {
                this.zza.zzg(i, Float.floatToRawIntBits(zzezVar.zze(i2)));
                i2++;
            }
            return;
        }
        zzen zzenVar2 = this.zza;
        zzenVar2.zzs(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzezVar.size(); i6++) {
            zzezVar.zze(i6);
            i5 += 4;
        }
        zzenVar2.zzu(i5);
        while (i2 < zzezVar.size()) {
            zzenVar2.zzh(Float.floatToRawIntBits(zzezVar.zze(i2)));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzhs
    public final void zzq(int i, Object obj, zzgt zzgtVar) throws IOException {
        zzen zzenVar = this.zza;
        zzenVar.zzs(i, 3);
        zzgtVar.zzi((zzdr) obj, this);
        zzenVar.zzs(i, 4);
    }

    @Override // com.google.android.gms.internal.play_billing.zzhs
    public final void zzr(int i, int i2) throws IOException {
        this.zza.zzk(i, i2);
    }

    @Override // com.google.android.gms.internal.play_billing.zzhs
    public final void zzs(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzfh)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzk(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            zzen zzenVar = this.zza;
            zzenVar.zzs(i, 2);
            int iZzA = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iZzA += zzen.zzA(((Integer) list.get(i3)).intValue());
            }
            zzenVar.zzu(iZzA);
            while (i2 < list.size()) {
                zzenVar.zzl(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        zzfh zzfhVar = (zzfh) list;
        if (!z) {
            while (i2 < zzfhVar.size()) {
                this.zza.zzk(i, zzfhVar.zze(i2));
                i2++;
            }
            return;
        }
        zzen zzenVar2 = this.zza;
        zzenVar2.zzs(i, 2);
        int iZzA2 = 0;
        for (int i4 = 0; i4 < zzfhVar.size(); i4++) {
            iZzA2 += zzen.zzA(zzfhVar.zze(i4));
        }
        zzenVar2.zzu(iZzA2);
        while (i2 < zzfhVar.size()) {
            zzenVar2.zzl(zzfhVar.zze(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzhs
    public final void zzt(int i, long j) throws IOException {
        this.zza.zzv(i, j);
    }

    @Override // com.google.android.gms.internal.play_billing.zzhs
    public final void zzu(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzfy)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzv(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            zzen zzenVar = this.zza;
            zzenVar.zzs(i, 2);
            int iZzA = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iZzA += zzen.zzA(((Long) list.get(i3)).longValue());
            }
            zzenVar.zzu(iZzA);
            while (i2 < list.size()) {
                zzenVar.zzw(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        zzfy zzfyVar = (zzfy) list;
        if (!z) {
            while (i2 < zzfyVar.size()) {
                this.zza.zzv(i, zzfyVar.zze(i2));
                i2++;
            }
            return;
        }
        zzen zzenVar2 = this.zza;
        zzenVar2.zzs(i, 2);
        int iZzA2 = 0;
        for (int i4 = 0; i4 < zzfyVar.size(); i4++) {
            iZzA2 += zzen.zzA(zzfyVar.zze(i4));
        }
        zzenVar2.zzu(iZzA2);
        while (i2 < zzfyVar.size()) {
            zzenVar2.zzw(zzfyVar.zze(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzhs
    public final void zzv(int i, Object obj, zzgt zzgtVar) throws IOException {
        zzen zzenVar = this.zza;
        zzdr zzdrVar = (zzdr) obj;
        zzenVar.zzs(i, 2);
        zzenVar.zzu(zzdrVar.zzg(zzgtVar));
        zzgtVar.zzi(zzdrVar, this);
    }

    @Override // com.google.android.gms.internal.play_billing.zzhs
    public final void zzw(int i, Object obj) throws IOException {
        if (obj instanceof zzeg) {
            this.zza.zzp(i, (zzeg) obj);
        } else {
            this.zza.zzo(i, (zzgj) obj);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzhs
    public final void zzx(int i, int i2) throws IOException {
        this.zza.zzg(i, i2);
    }

    @Override // com.google.android.gms.internal.play_billing.zzhs
    public final void zzy(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzfh)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzg(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            zzen zzenVar = this.zza;
            zzenVar.zzs(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).intValue();
                i3 += 4;
            }
            zzenVar.zzu(i3);
            while (i2 < list.size()) {
                zzenVar.zzh(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        zzfh zzfhVar = (zzfh) list;
        if (!z) {
            while (i2 < zzfhVar.size()) {
                this.zza.zzg(i, zzfhVar.zze(i2));
                i2++;
            }
            return;
        }
        zzen zzenVar2 = this.zza;
        zzenVar2.zzs(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzfhVar.size(); i6++) {
            zzfhVar.zze(i6);
            i5 += 4;
        }
        zzenVar2.zzu(i5);
        while (i2 < zzfhVar.size()) {
            zzenVar2.zzh(zzfhVar.zze(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzhs
    public final void zzz(int i, long j) throws IOException {
        this.zza.zzi(i, j);
    }
}
