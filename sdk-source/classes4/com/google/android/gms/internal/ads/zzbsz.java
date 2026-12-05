package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import javax.annotation.Nullable;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
@ParametersAreNonnullByDefault
public final class zzbsz {

    @VisibleForTesting
    static final com.google.android.gms.ads.internal.util.zzbc zza = new zzbsx();

    @VisibleForTesting
    static final com.google.android.gms.ads.internal.util.zzbc zzb = new zzbsy();
    private final zzbsl zzc;

    public zzbsz(Context context, VersionInfoParcel versionInfoParcel, String str, @Nullable zzfor zzforVar) {
        this.zzc = new zzbsl(context, versionInfoParcel, str, zza, zzb, zzforVar);
    }

    public final zzbsp zza(String str, zzbss zzbssVar, zzbsr zzbsrVar) {
        return new zzbtd(this.zzc, str, zzbssVar, zzbsrVar);
    }

    public final zzbti zzb() {
        return new zzbti(this.zzc);
    }

    public final void zzc() {
        this.zzc.zzc();
    }
}
