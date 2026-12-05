package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.5.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzm extends zzal {
    private final zzo zzk;

    public zzm(String str, zzo zzoVar) {
        super(str);
        this.zzk = zzoVar;
        this.zzb.put("getValue", new zzp(this, "getValue", zzoVar));
    }

    @Override // com.google.android.gms.internal.measurement.zzal
    public final zzaq zza(zzh zzhVar, List<zzaq> list) {
        return zzaq.zzc;
    }
}
