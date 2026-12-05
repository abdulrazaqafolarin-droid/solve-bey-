package com.google.android.gms.internal.ads;

import android.view.Surface;
import androidx.annotation.RequiresApi;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
@RequiresApi(30)
final class zzacu {
    public static void zza(Surface surface, float f) {
        try {
            androidx.media3.exoplayer.video.i.a(surface, f, f == 0.0f ? 0 : 1);
        } catch (IllegalStateException e) {
            zzee.zzf("VideoFrameReleaseHelper", "Failed to call Surface.setFrameRate", e);
        }
    }
}
