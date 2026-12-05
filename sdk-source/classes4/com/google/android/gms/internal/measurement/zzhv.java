package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.5.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
final class zzhv {
    private final zzig zza;
    private final byte[] zzb;

    public final zzhm zza() {
        this.zza.zzb();
        return new zzhw(this.zzb);
    }

    public final zzig zzb() {
        return this.zza;
    }

    private zzhv(int i) {
        byte[] bArr = new byte[i];
        this.zzb = bArr;
        this.zza = zzig.zzb(bArr);
    }
}
