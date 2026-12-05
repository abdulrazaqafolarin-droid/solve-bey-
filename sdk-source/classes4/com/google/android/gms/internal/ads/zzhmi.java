package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzhmi {
    public static final zzhmi zza = new zzhmi("SHA1");
    public static final zzhmi zzb = new zzhmi("SHA224");
    public static final zzhmi zzc = new zzhmi("SHA256");
    public static final zzhmi zzd = new zzhmi("SHA384");
    public static final zzhmi zze = new zzhmi("SHA512");
    private final String zzf;

    private zzhmi(String str) {
        this.zzf = str;
    }

    public final String toString() {
        return this.zzf;
    }
}
