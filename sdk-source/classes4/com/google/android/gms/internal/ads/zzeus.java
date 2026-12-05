package com.google.android.gms.internal.ads;

import android.os.Build;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzeus implements zzfav {

    @Nullable
    private final Integer zza;

    private zzeus(@Nullable Integer num) {
        this.zza = num;
    }

    public static /* synthetic */ zzeus zzc(VersionInfoParcel versionInfoParcel) {
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbhe.zzly)).booleanValue()) {
            return new zzeus(null);
        }
        com.google.android.gms.ads.internal.zzt.zzc();
        int iA = 0;
        try {
            int i = Build.VERSION.SDK_INT;
            if (i < 30 || b.b.a(30) <= 3) {
                if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbhe.zzlB)).booleanValue()) {
                    if (versionInfoParcel.clientJarVersion >= ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbhe.zzlA)).intValue() && i >= 31 && b.b.a(31) >= 9) {
                        iA = b.b.a(31);
                    }
                }
            } else {
                iA = b.b.a(1000000);
            }
        } catch (Exception e) {
            com.google.android.gms.ads.internal.zzt.zzh().zzg(e, "AdUtil.getAdServicesExtensionVersion");
        }
        return new zzeus(Integer.valueOf(iA));
    }

    @Override // com.google.android.gms.internal.ads.zzfav
    public final /* bridge */ /* synthetic */ void zza(Object obj) {
        Integer num = this.zza;
        zzdah zzdahVar = (zzdah) obj;
        if (num != null) {
            zzdahVar.zza.putInt("aos", num.intValue());
        }
    }
}
