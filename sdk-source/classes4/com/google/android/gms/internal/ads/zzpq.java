package com.google.android.gms.internal.ads;

import android.media.metrics.LogSessionId;
import android.os.Build;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.media3.exoplayer.e1;
import com.google.android.gms.ads.RequestConfiguration;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzpq {
    public static final zzpq zza;
    public final String zzb;

    @Nullable
    private final zzpp zzc;

    static {
        new zzpq(RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
        zza = new zzpq("preload");
    }

    public zzpq(String str) {
        this.zzb = str;
        this.zzc = Build.VERSION.SDK_INT >= 31 ? new zzpp() : null;
    }

    @RequiresApi(31)
    public final synchronized LogSessionId zza() {
        zzpp zzppVar;
        zzppVar = this.zzc;
        if (zzppVar == null) {
            throw null;
        }
        return zzppVar.zza;
    }

    @RequiresApi(31)
    public final synchronized void zzb(LogSessionId logSessionId) {
        zzpp zzppVar = this.zzc;
        if (zzppVar == null) {
            throw null;
        }
        zzgrc.zzi(androidx.media3.exoplayer.audio.c0.a(zzppVar.zza, e1.a()));
        zzppVar.zza = logSessionId;
    }
}
