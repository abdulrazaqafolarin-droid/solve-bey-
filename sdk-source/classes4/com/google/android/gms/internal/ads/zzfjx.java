package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzfjx {
    private final zzfir zza;
    private final zzfiu zzb;
    private final zzfqk zzc;
    private final zzfqc zzd;
    private final zzfoo zze;
    private final zzcrv zzf;

    @VisibleForTesting
    public zzfjx(zzfqk zzfqkVar, zzfqc zzfqcVar, zzfir zzfirVar, zzfiu zzfiuVar, zzcrv zzcrvVar, zzfoo zzfooVar) {
        this.zza = zzfirVar;
        this.zzb = zzfiuVar;
        this.zzc = zzfqkVar;
        this.zzd = zzfqcVar;
        this.zzf = zzcrvVar;
        this.zze = zzfooVar;
    }

    public final void zza(List list, @Nullable zzddu zzdduVar) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            zzc((String) it.next(), 2, zzdduVar);
        }
    }

    public final void zzb(List list, int i) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            zzgzo.zzr((((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbhe.zzly)).booleanValue() && zzcrv.zzc(str)) ? this.zzf.zzb(str, com.google.android.gms.ads.internal.client.zzbb.zzh()) : zzgzo.zza(str), new zzfjw(this, i), zzcei.zza);
        }
    }

    public final void zzc(String str, int i, @Nullable zzddu zzdduVar) {
        zzfir zzfirVar = this.zza;
        if (zzfirVar.zzai) {
            this.zzd.zza(str, this.zzb.zzb, i);
            return;
        }
        this.zzc.zzb(str, zzfirVar.zzax, this.zze, zzdduVar);
    }
}
