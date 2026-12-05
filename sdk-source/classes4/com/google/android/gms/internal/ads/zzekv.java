package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzekv implements zzekm {
    private final Context zza;
    private final zzctl zzb;
    private final Executor zzc;

    public zzekv(Context context, zzctl zzctlVar, Executor executor) {
        this.zza = context;
        this.zzb = zzctlVar;
        this.zzc = executor;
    }

    @Override // com.google.android.gms.internal.ads.zzekm
    public final void zza(zzfjc zzfjcVar, zzfir zzfirVar, zzekj zzekjVar) throws zzfjr {
        zzfki zzfkiVar = (zzfki) zzekjVar.zzb;
        zzfjk zzfjkVar = zzfjcVar.zza.zza;
        String string = zzfirVar.zzv.toString();
        zzfkiVar.zzy(this.zza, zzfjkVar.zzd, string, (zzbtz) zzekjVar.zzc);
    }

    @Override // com.google.android.gms.internal.ads.zzekm
    public final /* bridge */ /* synthetic */ Object zzb(zzfjc zzfjcVar, zzfir zzfirVar, zzekj zzekjVar) throws zzfjr, zzenv {
        zzcti zzctiVarZzf = this.zzb.zzf(new zzcwv(zzfjcVar, zzfirVar, zzekjVar.zza), new zzdkr(new zzeku(this, zzekjVar, zzfirVar), null), new zzctj(zzfirVar.zzaa));
        zzctiVarZzf.zza().zzq(new zzcrl((zzfki) zzekjVar.zzb), this.zzc);
        ((zzelv) zzekjVar.zzc).zzc(zzctiVarZzf.zzf());
        return zzctiVarZzf.zzh();
    }
}
