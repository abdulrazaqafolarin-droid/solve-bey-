package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import android.util.Log;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzfxc {
    final /* synthetic */ zzfxd zza;
    private final byte[] zzb;
    private int zzc;
    private int zzd;

    public /* synthetic */ zzfxc(zzfxd zzfxdVar, byte[] bArr, byte[] bArr2) {
        Objects.requireNonNull(zzfxdVar);
        this.zza = zzfxdVar;
        this.zzb = bArr;
    }

    public final synchronized void zza() {
        try {
            zzfxd zzfxdVar = this.zza;
            if (zzfxdVar.zzb) {
                zzfxg zzfxgVar = zzfxdVar.zza;
                zzfxgVar.zzg(this.zzb);
                zzfxgVar.zzh(this.zzc);
                zzfxgVar.zzi(this.zzd);
                zzfxgVar.zzf(null);
                zzfxgVar.zze();
            }
        } catch (RemoteException e) {
            Log.d("GASS", "Clearcut log failed", e);
        }
    }

    public final zzfxc zzb(int i) {
        this.zzc = i;
        return this;
    }

    public final zzfxc zzc(int i) {
        this.zzd = i;
        return this;
    }
}
