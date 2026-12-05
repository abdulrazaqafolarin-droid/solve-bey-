package com.google.android.gms.internal.p002firebaseauthapi;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@22.3.1 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
final class zzait {
    private static final zzair<?> zza = new zzaiq();
    private static final zzair<?> zzb = zzc();

    public static zzair<?> zza() {
        zzair<?> zzairVar = zzb;
        if (zzairVar != null) {
            return zzairVar;
        }
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    }

    public static zzair<?> zzb() {
        return zza;
    }

    private static zzair<?> zzc() {
        try {
            return (zzair) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
