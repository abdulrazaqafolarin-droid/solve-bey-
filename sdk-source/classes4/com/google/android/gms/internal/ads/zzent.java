package com.google.android.gms.internal.ads;

import java.util.Iterator;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzent {
    private final zzfkd zza;
    private final zzdvm zzb;
    private final zzdxz zzc;

    public zzent(zzfkd zzfkdVar, zzdvm zzdvmVar, zzdxz zzdxzVar) {
        this.zza = zzfkdVar;
        this.zzb = zzdvmVar;
        this.zzc = zzdxzVar;
    }

    public final void zza(zzfiu zzfiuVar, zzfir zzfirVar, int i, @Nullable zzekk zzekkVar, long j) {
        zzdvl zzdvlVarZzc;
        zzdxy zzdxyVarZza = this.zzc.zza();
        zzdxyVarZza.zza(zzfiuVar);
        zzdxyVarZza.zzb(zzfirVar);
        zzdxyVarZza.zzc("action", "adapter_status");
        zzdxyVarZza.zzc("adapter_l", String.valueOf(j));
        zzdxyVarZza.zzc("sc", Integer.toString(i));
        if (zzekkVar != null) {
            zzdxyVarZza.zzc("arec", Integer.toString(zzekkVar.zzb().zza));
            String strZza = this.zza.zza(zzekkVar.getMessage());
            if (strZza != null) {
                zzdxyVarZza.zzc("areec", strZza);
            }
        }
        zzdvm zzdvmVar = this.zzb;
        Iterator it = zzfirVar.zzt.iterator();
        do {
            if (!it.hasNext()) {
                zzdvlVarZzc = null;
                break;
            }
            zzdvlVarZzc = zzdvmVar.zzc((String) it.next());
        } while (zzdvlVarZzc == null);
        if (zzdvlVarZzc != null) {
            zzdxyVarZza.zzc("ancn", zzdvlVarZzc.zza);
            zzbwh zzbwhVar = zzdvlVarZzc.zzb;
            if (zzbwhVar != null) {
                zzdxyVarZza.zzc("adapter_v", zzbwhVar.toString());
            }
            zzbwh zzbwhVar2 = zzdvlVarZzc.zzc;
            if (zzbwhVar2 != null) {
                zzdxyVarZza.zzc("adapter_sv", zzbwhVar2.toString());
            }
        }
        zzdxyVarZza.zzd();
    }
}
