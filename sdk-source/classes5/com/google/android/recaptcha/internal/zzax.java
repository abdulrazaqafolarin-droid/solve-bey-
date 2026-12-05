package com.google.android.recaptcha.internal;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: com.google.android.recaptcha:recaptcha@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
public final class zzax {
    private zzax() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int zzb(String str) {
        return Integer.parseInt(StringsKt.replace$default("18.4.0", ".", FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING, false, 4, (Object) null));
    }

    public /* synthetic */ zzax(DefaultConstructorMarker defaultConstructorMarker) {
    }
}
