package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public class zzecr extends Exception {
    private final int zza;

    public zzecr(int i) {
        this.zza = i;
    }

    public final int zza() {
        return this.zza;
    }

    public zzecr(int i, String str) {
        super(str);
        this.zza = i;
    }

    public zzecr(int i, String str, Throwable th) {
        super(str, th);
        this.zza = 1;
    }
}
