package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Handler;
import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzftp implements zzfti {
    private static zzftp zza;
    private float zzb = 0.0f;
    private zzftd zzc;
    private zzfth zzd;

    public zzftp(zzfte zzfteVar, zzfta zzftaVar) {
    }

    public static zzftp zza() {
        if (zza == null) {
            zza = new zzftp(new zzfte(), new zzfta());
        }
        return zza;
    }

    public final void zzb(Context context) {
        this.zzc = new zzftd(new Handler(), context, new zzfsz(), this);
    }

    public final void zzc() {
        zzftg.zza().zzg(this);
        zzftg.zza().zze();
        zzfur.zzb().zzc();
        this.zzc.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzfti
    public final void zzd(boolean z) {
        if (z) {
            zzfur.zzb().zzc();
        } else {
            zzfur.zzb().zze();
        }
    }

    public final void zze() {
        zzfur.zzb().zzd();
        zzftg.zza().zzf();
        this.zzc.zzb();
    }

    public final void zzf(float f) {
        this.zzb = f;
        if (this.zzd == null) {
            this.zzd = zzfth.zza();
        }
        Iterator it = this.zzd.zzf().iterator();
        while (it.hasNext()) {
            ((zzfsn) it.next()).zzg().zzo(f);
        }
    }

    public final float zzg() {
        return this.zzb;
    }
}
