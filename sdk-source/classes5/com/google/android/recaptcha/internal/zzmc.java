package com.google.android.recaptcha.internal;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* JADX INFO: compiled from: com.google.android.recaptcha:recaptcha@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
public enum zzmc {
    INT(0),
    LONG(0L),
    FLOAT(Float.valueOf(0.0f)),
    DOUBLE(Double.valueOf(0.0d)),
    BOOLEAN(Boolean.FALSE),
    STRING(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING),
    BYTE_STRING(zzgw.zzb),
    ENUM(null),
    MESSAGE(null);

    private final Object zzk;

    zzmc(Object obj) {
        this.zzk = obj;
    }
}
