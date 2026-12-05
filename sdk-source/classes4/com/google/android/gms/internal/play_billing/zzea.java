package com.google.android.gms.internal.play_billing;

import java.io.IOException;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.1.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
final class zzea extends zzed {
    private final byte[] zzb;
    private final int zzc;
    private final int zzd;

    public zzea(byte[] bArr, int i, int i2) {
        super(null);
        zzeg.zzj(i, i + i2, bArr.length);
        this.zzb = bArr;
        this.zzc = i;
        this.zzd = i2;
    }

    @Override // com.google.android.gms.internal.play_billing.zzeg
    public final byte zza(int i) {
        int i2 = this.zzd;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.zzb[this.zzc + i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException("Index < 0: " + i);
        }
        throw new ArrayIndexOutOfBoundsException("Index > length: " + i + ", " + i2);
    }

    @Override // com.google.android.gms.internal.play_billing.zzeg
    public final byte zzb(int i) {
        return this.zzb[this.zzc + i];
    }

    @Override // com.google.android.gms.internal.play_billing.zzeg
    public final int zzd(int i, int i2, int i3) {
        return zzfm.zzb(i, this.zzb, this.zzc, i3);
    }

    @Override // com.google.android.gms.internal.play_billing.zzeg
    public final int zze() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.play_billing.zzeg
    public final zzeg zzf(int i, int i2) {
        int iZzj = zzeg.zzj(i, i2, this.zzd);
        return iZzj == 0 ? zzeg.zza : new zzea(this.zzb, this.zzc + i, iZzj);
    }

    @Override // com.google.android.gms.internal.play_billing.zzeg
    public final void zzg(zzdx zzdxVar) throws IOException {
        ((zzek) zzdxVar).zzc(this.zzb, this.zzc, this.zzd);
    }

    @Override // com.google.android.gms.internal.play_billing.zzeg
    public final boolean zzh(zzeg zzegVar) {
        boolean z = zzegVar instanceof zzee;
        if (!z && !(zzegVar instanceof zzea)) {
            return zzegVar.zzh(this);
        }
        int i = this.zzd;
        if (i > zzegVar.zze()) {
            throw new IllegalArgumentException("Length too large: " + i + i);
        }
        if (i > zzegVar.zze()) {
            throw new IllegalArgumentException("Ran off end of other: 0, " + i + ", " + zzegVar.zze());
        }
        if (z) {
            return zzeg.zzl(this.zzb, this.zzc, ((zzee) zzegVar).zzb, 0, i);
        }
        if (zzegVar instanceof zzea) {
            zzea zzeaVar = (zzea) zzegVar;
            return zzeg.zzl(this.zzb, this.zzc, zzeaVar.zzb, zzeaVar.zzc, i);
        }
        zzeg zzegVarZzf = zzegVar.zzf(0, i);
        int i2 = this.zzc;
        return zzegVarZzf.equals(zzf(i2, i + i2));
    }
}
