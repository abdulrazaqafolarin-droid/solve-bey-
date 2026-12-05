package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.RequestConfiguration;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-api@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzicv {
    private final zzicu zza;

    private zzicv(zzies zziesVar, Object obj, zzies zziesVar2, Object obj2) {
        this.zza = new zzicu(zziesVar, RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED, zziesVar2, obj2);
    }

    public static zzicv zza(zzies zziesVar, Object obj, zzies zziesVar2, Object obj2) {
        return new zzicv(zziesVar, RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED, zziesVar2, obj2);
    }

    public static void zzb(zziaw zziawVar, zzicu zzicuVar, Object obj, Object obj2) throws IOException {
        zzibg.zzf(zziawVar, zzicuVar.zza, 1, obj);
        zzibg.zzf(zziawVar, zzicuVar.zzc, 2, obj2);
    }

    public static int zzc(zzicu zzicuVar, Object obj, Object obj2) {
        return zzibg.zzh(zzicuVar.zza, 1, obj) + zzibg.zzh(zzicuVar.zzc, 2, obj2);
    }

    public final int zzd(int i, Object obj, Object obj2) {
        zzicu zzicuVar = this.zza;
        int iZzA = zziaw.zzA(i << 3);
        int iZzc = zzc(zzicuVar, obj, obj2);
        return iZzA + zziaw.zzA(iZzc) + iZzc;
    }

    public final zzicu zze() {
        return this.zza;
    }
}
