package com.google.android.gms.internal.p002firebaseauthapi;

import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Base64Utils;
import java.io.UnsupportedEncodingException;
import java.util.List;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@22.3.1 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzafo {
    public static long zza(String str) {
        zzafn zzafnVarZzb = zzb(str);
        return zzafnVarZzb.zza().longValue() - zzafnVarZzb.zzb().longValue();
    }

    @NonNull
    private static zzafn zzb(String str) {
        Preconditions.checkNotEmpty(str);
        List<String> listZza = zzac.zza('.').zza((CharSequence) str);
        if (listZza.size() >= 2) {
            try {
                return zzafn.zza(new String(Base64Utils.decodeUrlSafeNoPadding(listZza.get(1)), "UTF-8"));
            } catch (UnsupportedEncodingException e) {
                throw new RuntimeException("Unable to decode token", e);
            }
        }
        throw new RuntimeException("Invalid idToken " + str);
    }
}
