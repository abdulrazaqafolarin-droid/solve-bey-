package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
final class zzanh {
    @Nullable
    public static zzani zza(@Nullable zzani zzaniVar, @Nullable String[] strArr, Map map) {
        int length;
        int i = 0;
        if (zzaniVar == null) {
            if (strArr == null) {
                return null;
            }
            int length2 = strArr.length;
            if (length2 == 1) {
                return (zzani) map.get(strArr[0]);
            }
            if (length2 > 1) {
                zzani zzaniVar2 = new zzani();
                while (i < length2) {
                    zzaniVar2.zzr((zzani) map.get(strArr[i]));
                    i++;
                }
                return zzaniVar2;
            }
        } else {
            if (strArr != null && strArr.length == 1) {
                zzaniVar.zzr((zzani) map.get(strArr[0]));
                return zzaniVar;
            }
            if (strArr != null && (length = strArr.length) > 1) {
                while (i < length) {
                    zzaniVar.zzr((zzani) map.get(strArr[i]));
                    i++;
                }
            }
        }
        return zzaniVar;
    }
}
