package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
@Deprecated
public final class zzbhl {
    public static boolean zza(@Nullable zzbht zzbhtVar, @Nullable zzbhq zzbhqVar, String... strArr) {
        if (zzbhqVar == null) {
            return false;
        }
        zzbhtVar.zzb(zzbhqVar, com.google.android.gms.ads.internal.zzt.zzk().elapsedRealtime(), strArr);
        return true;
    }
}
