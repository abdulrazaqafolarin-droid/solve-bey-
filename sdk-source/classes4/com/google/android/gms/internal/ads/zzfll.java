package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzfll implements zzflj {
    private final String zza;

    public zzfll(String str) {
        this.zza = str;
    }

    @Override // com.google.android.gms.internal.ads.zzflj
    public final boolean equals(@Nullable Object obj) {
        if (obj instanceof zzfll) {
            return this.zza.equals(((zzfll) obj).zza);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzflj
    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final String toString() {
        return this.zza;
    }
}
