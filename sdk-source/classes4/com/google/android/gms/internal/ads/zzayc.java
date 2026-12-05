package com.google.android.gms.internal.ads;

import android.content.pm.ApkChecksum;
import android.content.pm.PackageManager;
import com.google.android.gms.ads.RequestConfiguration;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzayc implements PackageManager.OnChecksumsReadyListener {
    final zzhah zza = zzhah.zze();

    @Override // android.content.pm.PackageManager.OnChecksumsReadyListener
    public final void onChecksumsReady(List list) {
        if (list == null) {
            this.zza.zza(RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
            return;
        }
        try {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                ApkChecksum apkChecksumA = j.a(list.get(i));
                if (apkChecksumA.getType() == 8) {
                    zzhah zzhahVar = this.zza;
                    zzgxa zzgxaVarZzi = zzgxa.zzn().zzi();
                    byte[] value = apkChecksumA.getValue();
                    zzhahVar.zza(zzgxaVarZzi.zzj(value, 0, value.length));
                    return;
                }
            }
        } catch (Throwable unused) {
        }
        this.zza.zza(RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
    }
}
