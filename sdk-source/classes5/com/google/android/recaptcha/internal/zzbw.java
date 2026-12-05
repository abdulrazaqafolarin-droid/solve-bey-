package com.google.android.recaptcha.internal;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: com.google.android.recaptcha:recaptcha@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
final class zzbw extends Lambda implements Function1 {
    final /* synthetic */ zzca zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbw(zzca zzcaVar) {
        super(1);
        this.zza = zzcaVar;
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        Intrinsics.checkNotNull((zzpq) obj);
        return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
    }
}
