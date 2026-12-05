package com.google.android.gms.internal.ads;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
@Deprecated
public class zzceu {
    private final zzcen zza;
    private final AtomicInteger zzb;

    public zzceu() {
        zzcen zzcenVar = new zzcen();
        this.zza = zzcenVar;
        this.zzb = new AtomicInteger(0);
        zzgzo.zzr(zzcenVar, new zzces(this), zzcei.zzg);
    }

    @Deprecated
    public final void zze(zzcer zzcerVar, zzcep zzcepVar) {
        zzgzo.zzr(this.zza, new zzcet(this, zzcerVar, zzcepVar), zzcei.zzg);
    }

    @Deprecated
    public final void zzf(Object obj) {
        this.zza.zzc(obj);
    }

    @Deprecated
    public final void zzg() {
        this.zza.zzd(new Exception());
    }

    @Deprecated
    public final void zzh(Throwable th, String str) {
        this.zza.zzd(th);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbhe.zziK)).booleanValue()) {
            com.google.android.gms.ads.internal.zzt.zzh().zzh(th, str);
        }
    }

    @Deprecated
    public final int zzi() {
        return this.zzb.get();
    }

    public final /* synthetic */ AtomicInteger zzj() {
        return this.zzb;
    }
}
