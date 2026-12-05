package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public interface zzfoe {
    static zzfoe zzn(Context context, int i) {
        boolean zBooleanValue;
        if (zzfor.zza()) {
            int i2 = i - 2;
            if (i2 == 20 || i2 == 21) {
                zBooleanValue = ((Boolean) zzbix.zze.zze()).booleanValue();
            } else if (i2 != 110) {
                switch (i2) {
                    case 2:
                    case 3:
                    case 6:
                    case 7:
                    case 8:
                        zBooleanValue = ((Boolean) zzbix.zzc.zze()).booleanValue();
                        break;
                    case 4:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        zBooleanValue = ((Boolean) zzbix.zzd.zze()).booleanValue();
                        break;
                    case 5:
                        zBooleanValue = ((Boolean) zzbix.zzb.zze()).booleanValue();
                        break;
                }
            } else {
                zBooleanValue = ((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbhe.zzkm)).booleanValue();
            }
            if (zBooleanValue) {
                return new zzfog(context, i);
            }
        }
        return new zzfph();
    }

    static zzfoe zzo(Context context, int i, int i2, com.google.android.gms.ads.internal.client.zzm zzmVar) {
        zzfoe zzfoeVarZzn = zzn(context, i);
        if (zzfoeVarZzn instanceof zzfog) {
            zzfoeVarZzn.zza();
            zzfoeVarZzn.zzp(i2);
            zzfoeVarZzn.zzf(com.google.android.gms.ads.nonagon.signalgeneration.zzaa.zzd(zzmVar.zzm));
            String str = zzmVar.zzp;
            if (zzfon.zza(str)) {
                zzfoeVarZzn.zze(str);
            }
        }
        return zzfoeVarZzn;
    }

    zzfoe zza();

    boolean zzb();

    zzfoe zzc();

    zzfoe zzd(boolean z);

    zzfoe zze(String str);

    zzfoe zzf(zzfot zzfotVar);

    zzfoe zzg(zzfjb zzfjbVar);

    zzfoe zzh(com.google.android.gms.ads.internal.client.zze zzeVar);

    zzfoe zzi(String str);

    zzfoe zzj(Throwable th);

    zzfoe zzk(String str);

    boolean zzl();

    @Nullable
    zzfoh zzm();

    zzfoe zzp(int i);
}
