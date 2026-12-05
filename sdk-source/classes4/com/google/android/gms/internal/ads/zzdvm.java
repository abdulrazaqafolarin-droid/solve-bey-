package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.RequestConfiguration;
import java.util.HashMap;
import java.util.Map;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzdvm {
    private final Map zza = new HashMap();

    public final synchronized void zza(String str, @Nullable zzfki zzfkiVar) {
        zzbwh zzbwhVarZzB;
        if (this.zza.containsKey(str)) {
            return;
        }
        zzbwh zzbwhVarZzC = null;
        if (zzfkiVar == null) {
            zzbwhVarZzB = null;
        } else {
            try {
                zzbwhVarZzB = zzfkiVar.zzB();
            } catch (zzfjr unused) {
                zzbwhVarZzB = null;
            }
        }
        if (zzfkiVar != null) {
            try {
                zzbwhVarZzC = zzfkiVar.zzC();
            } catch (zzfjr unused2) {
            }
        }
        boolean z = true;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbhe.zzkN)).booleanValue()) {
            if (zzfkiVar == null) {
                z = false;
            } else {
                try {
                    zzfkiVar.zzn();
                } catch (zzfjr unused3) {
                    z = false;
                }
            }
        }
        this.zza.put(str, new zzdvl(str, zzbwhVarZzB, zzbwhVarZzC, z));
    }

    public final synchronized void zzb(String str, zzbvs zzbvsVar) {
        if (this.zza.containsKey(str)) {
            return;
        }
        try {
            this.zza.put(str, new zzdvl(str, zzbvsVar.zzf(), zzbvsVar.zzg(), true));
        } catch (Throwable unused) {
        }
    }

    @Nullable
    public final synchronized zzdvl zzc(String str) {
        return (zzdvl) this.zza.get(str);
    }

    public final String zzd(String str) {
        zzbwh zzbwhVar;
        zzdvl zzdvlVarZzc = zzc(str);
        return (zzdvlVarZzc == null || (zzbwhVar = zzdvlVarZzc.zzb) == null) ? RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED : zzbwhVar.toString();
    }
}
