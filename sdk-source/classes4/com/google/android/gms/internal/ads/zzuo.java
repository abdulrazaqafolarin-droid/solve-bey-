package com.google.android.gms.internal.ads;

import android.media.MediaCodecInfo;
import android.os.Build;
import androidx.annotation.RequiresApi;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
@RequiresApi(29)
final class zzuo {
    public static int zza(MediaCodecInfo.VideoCapabilities videoCapabilities, int i, int i2, double d) {
        List listA = androidx.media3.exoplayer.mediacodec.e.a(videoCapabilities);
        if (listA == null || listA.isEmpty()) {
            return 0;
        }
        int iZzc = zzc(listA, androidx.media3.exoplayer.mediacodec.h.a(i, i2, (int) d));
        boolean z = true;
        if (iZzc == 1 && zzup.zza == null) {
            int iZzb = Build.VERSION.SDK_INT >= 35 ? 2 : zzb(false);
            int iZzb2 = zzb(true);
            if (iZzb != 0 && (iZzb2 != 0 ? !(iZzb != 2 || iZzb2 != 2) : iZzb == 2)) {
                z = false;
            }
            zzup.zza = Boolean.valueOf(z);
            if (zzup.zza.booleanValue()) {
                return 0;
            }
        }
        return iZzc;
    }

    private static int zzb(boolean z) {
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        List listA;
        try {
            zzt zztVar = new zzt();
            zztVar.zzm("video/avc");
            zzv zzvVarZzM = zztVar.zzM();
            if (zzvVarZzM.zzo != null) {
                List listZzc = zzvg.zzc(zzuw.zzb, zzvVarZzM, z, false);
                for (int i = 0; i < listZzc.size(); i++) {
                    if (((zzun) listZzc.get(i)).zzd != null && (videoCapabilities = ((zzun) listZzc.get(i)).zzd.getVideoCapabilities()) != null && (listA = androidx.media3.exoplayer.mediacodec.e.a(videoCapabilities)) != null && !listA.isEmpty()) {
                        androidx.media3.exoplayer.mediacodec.i.a();
                        return zzc(listA, androidx.media3.exoplayer.mediacodec.h.a(1280, 720, 60));
                    }
                }
            }
        } catch (zzuy unused) {
        }
        return 0;
    }

    private static int zzc(List list, MediaCodecInfo.VideoCapabilities.PerformancePoint performancePoint) {
        for (int i = 0; i < list.size(); i++) {
            if (androidx.media3.exoplayer.mediacodec.g.a(androidx.media3.exoplayer.mediacodec.f.a(list.get(i)), performancePoint)) {
                return 2;
            }
        }
        return 1;
    }
}
