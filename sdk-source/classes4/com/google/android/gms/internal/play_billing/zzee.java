package com.google.android.gms.internal.play_billing;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.1.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
final class zzee extends zzed {
    private final byte[] zzb;

    public zzee(byte[] bArr) {
        super(null);
        bArr.getClass();
        this.zzb = bArr;
    }

    @Override // com.google.android.gms.internal.play_billing.zzeg
    public final byte zza(int i) {
        return this.zzb[i];
    }

    @Override // com.google.android.gms.internal.play_billing.zzeg
    public final byte zzb(int i) {
        return this.zzb[i];
    }

    @Override // com.google.android.gms.internal.play_billing.zzeg
    public final int zzd(int i, int i2, int i3) {
        return zzfm.zzb(i, this.zzb, 0, i3);
    }

    @Override // com.google.android.gms.internal.play_billing.zzeg
    public final int zze() {
        return this.zzb.length;
    }

    @Override // com.google.android.gms.internal.play_billing.zzeg
    public final zzeg zzf(int i, int i2) {
        byte[] bArr = this.zzb;
        int iZzj = zzeg.zzj(0, i2, bArr.length);
        return iZzj == 0 ? zzeg.zza : new zzea(bArr, 0, iZzj);
    }

    @Override // com.google.android.gms.internal.play_billing.zzeg
    public final void zzg(zzdx zzdxVar) throws IOException {
        byte[] bArr = this.zzb;
        ((zzek) zzdxVar).zzc(bArr, 0, bArr.length);
    }

    @Override // com.google.android.gms.internal.play_billing.zzeg
    public final boolean zzh(zzeg zzegVar) {
        if (zzegVar instanceof zzee) {
            return Arrays.equals(this.zzb, ((zzee) zzegVar).zzb);
        }
        if (!(zzegVar instanceof zzea)) {
            return zzegVar.zzh(this);
        }
        byte[] bArr = this.zzb;
        int iZze = zzegVar.zze();
        int length = bArr.length;
        if (length > iZze) {
            throw new IllegalArgumentException("Length too large: " + length + length);
        }
        if (length <= zzegVar.zze()) {
            zzea zzeaVar = (zzea) zzegVar;
            return zzeg.zzl(bArr, 0, zzeaVar.zzb, zzeaVar.zzc, length);
        }
        throw new IllegalArgumentException("Ran off end of other: 0, " + length + ", " + zzegVar.zze());
    }
}
