package com.google.android.gms.internal.play_billing;

import com.google.android.gms.ads.RequestConfiguration;
import java.util.Arrays;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.1.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzbb {
    private final String zza;
    private final zzba zzb;
    private zzba zzc;

    public /* synthetic */ zzbb(String str, zzbc zzbcVar) {
        zzba zzbaVar = new zzba();
        this.zzb = zzbaVar;
        this.zzc = zzbaVar;
        str.getClass();
        this.zza = str;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(32);
        sb.append(this.zza);
        sb.append('{');
        zzba zzbaVar = this.zzb.zzb;
        String str = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
        while (zzbaVar != null) {
            Object obj = zzbaVar.zza;
            sb.append(str);
            if (obj == null || !obj.getClass().isArray()) {
                sb.append(obj);
            } else {
                String strDeepToString = Arrays.deepToString(new Object[]{obj});
                sb.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
            }
            zzbaVar = zzbaVar.zzb;
            str = ", ";
        }
        sb.append('}');
        return sb.toString();
    }

    public final zzbb zza(Object obj) {
        zzba zzbaVar = new zzba();
        this.zzc.zzb = zzbaVar;
        this.zzc = zzbaVar;
        zzbaVar.zza = obj;
        return this;
    }
}
