package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Map;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
@ParametersAreNonnullByDefault
@Deprecated
public final class zzbhr {
    private final Map zza = new HashMap();
    private final zzbht zzb;

    public zzbhr(zzbht zzbhtVar) {
        this.zzb = zzbhtVar;
    }

    public final void zza(String str, @Nullable zzbhq zzbhqVar) {
        this.zza.put(str, zzbhqVar);
    }

    public final void zzb(String str, String str2, long j) {
        Map map = this.zza;
        zzbhq zzbhqVar = (zzbhq) map.get(str2);
        String[] strArr = {str};
        if (zzbhqVar != null) {
            this.zzb.zzb(zzbhqVar, j, strArr);
        }
        map.put(str, new zzbhq(j, null, null));
    }

    public final zzbht zzc() {
        return this.zzb;
    }
}
