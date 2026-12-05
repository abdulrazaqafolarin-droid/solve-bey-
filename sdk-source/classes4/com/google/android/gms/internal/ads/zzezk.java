package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.InstallSourceInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.applovin.impl.sdk.c1;
import com.applovin.impl.sdk.r0;
import com.google.android.gms.common.wrappers.Wrappers;
import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzezk implements zzfax {
    private final ApplicationInfo zza;

    @Nullable
    private final PackageInfo zzb;
    private final Context zzc;

    public zzezk(ApplicationInfo applicationInfo, @Nullable PackageInfo packageInfo, Context context) {
        this.zza = applicationInfo;
        this.zzb = packageInfo;
        this.zzc = context;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x007b  */
    @Override // com.google.android.gms.internal.ads.zzfax
    public final ListenableFuture zza() {
        String strValueOf;
        String strA;
        String str;
        PackageManager.NameNotFoundException e;
        String initiatingPackageName;
        String str2 = this.zza.packageName;
        PackageInfo packageInfo = this.zzb;
        Integer numValueOf = packageInfo == null ? null : Integer.valueOf(packageInfo.versionCode);
        String str3 = packageInfo == null ? null : packageInfo.versionName;
        try {
            Context context = this.zzc;
            zzfyn zzfynVar = com.google.android.gms.ads.internal.util.zzs.zza;
            strValueOf = String.valueOf(Wrappers.packageManager(context).getApplicationLabel(str2));
        } catch (PackageManager.NameNotFoundException unused) {
            strValueOf = null;
        }
        if (Build.VERSION.SDK_INT >= 30) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbhe.zzok)).booleanValue()) {
                try {
                    InstallSourceInfo installSourceInfoA = r0.a(this.zzc.getPackageManager(), str2);
                    if (installSourceInfoA != null) {
                        strA = c1.a(installSourceInfoA);
                        try {
                            if (TextUtils.isEmpty(strA)) {
                                com.google.android.gms.ads.internal.util.zze.zza("No installing package name found");
                                strA = null;
                            }
                            initiatingPackageName = installSourceInfoA.getInitiatingPackageName();
                            try {
                                if (TextUtils.isEmpty(initiatingPackageName)) {
                                    com.google.android.gms.ads.internal.util.zze.zza("No initiating package name found");
                                    str = null;
                                } else {
                                    str = initiatingPackageName;
                                }
                            } catch (PackageManager.NameNotFoundException e2) {
                                e = e2;
                                com.google.android.gms.ads.internal.zzt.zzh().zzg(e, "PackageInfoSignalSource.getInstallSourceInfo");
                            }
                        } catch (PackageManager.NameNotFoundException e3) {
                            e = e3;
                            initiatingPackageName = null;
                        }
                    } else {
                        strA = null;
                        str = null;
                    }
                } catch (PackageManager.NameNotFoundException e4) {
                    strA = null;
                    e = e4;
                    initiatingPackageName = null;
                }
            } else {
                strA = null;
                str = null;
            }
        } else {
            strA = null;
            str = null;
        }
        return zzgzo.zza(new zzezl(str2, numValueOf, str3, strValueOf, strA, str));
    }

    @Override // com.google.android.gms.internal.ads.zzfax
    public final int zzb() {
        return 29;
    }
}
