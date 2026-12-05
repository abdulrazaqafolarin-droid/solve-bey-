package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.TrafficStats;
import android.os.StrictMode;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.common.util.concurrent.ListenableFuture;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
@ParametersAreNonnullByDefault
public final class zzckb {
    public static final zzcjl zza(final Context context, final zzclv zzclvVar, final String str, final boolean z, final boolean z2, @Nullable final zzazh zzazhVar, @Nullable final zzbil zzbilVar, final VersionInfoParcel versionInfoParcel, @Nullable zzbht zzbhtVar, @Nullable final com.google.android.gms.ads.internal.zzn zznVar, @Nullable final com.google.android.gms.ads.internal.zza zzaVar, final zzbgd zzbgdVar, @Nullable final zzfir zzfirVar, @Nullable final zzfiu zzfiuVar, @Nullable final zzejf zzejfVar, @Nullable final zzfjo zzfjoVar, @Nullable final zzdxz zzdxzVar) throws zzcka {
        zzbhe.zza(context);
        try {
            final zzbht zzbhtVar2 = null;
            zzgru zzgruVar = new zzgru(context, zzclvVar, str, z, z2, zzazhVar, zzbilVar, versionInfoParcel, zzbhtVar2, zznVar, zzaVar, zzbgdVar, zzfirVar, zzfiuVar, zzfjoVar, zzdxzVar, zzejfVar) { // from class: com.google.android.gms.internal.ads.zzcjx
                private final /* synthetic */ Context zza;
                private final /* synthetic */ zzclv zzb;
                private final /* synthetic */ String zzc;
                private final /* synthetic */ boolean zzd;
                private final /* synthetic */ boolean zze;
                private final /* synthetic */ zzazh zzf;
                private final /* synthetic */ zzbil zzg;
                private final /* synthetic */ VersionInfoParcel zzh;
                private final /* synthetic */ com.google.android.gms.ads.internal.zzn zzi;
                private final /* synthetic */ com.google.android.gms.ads.internal.zza zzj;
                private final /* synthetic */ zzbgd zzk;
                private final /* synthetic */ zzfir zzl;
                private final /* synthetic */ zzfiu zzm;
                private final /* synthetic */ zzfjo zzn;
                private final /* synthetic */ zzdxz zzo;
                private final /* synthetic */ zzejf zzp;

                {
                    this.zzi = zznVar;
                    this.zzj = zzaVar;
                    this.zzk = zzbgdVar;
                    this.zzl = zzfirVar;
                    this.zzm = zzfiuVar;
                    this.zzn = zzfjoVar;
                    this.zzo = zzdxzVar;
                    this.zzp = zzejfVar;
                }

                @Override // com.google.android.gms.internal.ads.zzgru
                public final /* synthetic */ Object zza() {
                    zzclv zzclvVar2 = this.zzb;
                    String str2 = this.zzc;
                    boolean z3 = this.zzd;
                    boolean z4 = this.zze;
                    zzejf zzejfVar2 = this.zzp;
                    zzdxz zzdxzVar2 = this.zzo;
                    com.google.android.gms.ads.internal.zzn zznVar2 = this.zzi;
                    com.google.android.gms.ads.internal.zza zzaVar2 = this.zzj;
                    zzbgd zzbgdVar2 = this.zzk;
                    zzfir zzfirVar2 = this.zzl;
                    zzfiu zzfiuVar2 = this.zzm;
                    zzfjo zzfjoVar2 = this.zzn;
                    zzazh zzazhVar2 = this.zzf;
                    zzbil zzbilVar2 = this.zzg;
                    VersionInfoParcel versionInfoParcel2 = this.zzh;
                    Context context2 = this.zza;
                    try {
                        TrafficStats.setThreadStatsTag(264);
                        int i = zzcko.zza;
                        zzckh zzckhVar = new zzckh(new zzcko(new zzcln(context2), zzclvVar2, str2, z3, z4, zzazhVar2, zzbilVar2, versionInfoParcel2, null, zznVar2, zzaVar2, zzbgdVar2, zzfirVar2, zzfiuVar2, zzfjoVar2), zzdxzVar2);
                        zzckhVar.setWebViewClient(com.google.android.gms.ads.internal.zzt.zzf().zzb(zzckhVar, zzbgdVar2, z4, zzejfVar2));
                        zzckhVar.setWebChromeClient(new zzcjk(zzckhVar));
                        return zzckhVar;
                    } finally {
                        TrafficStats.clearThreadStatsTag();
                    }
                }
            };
            StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
            try {
                StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitDiskReads().permitDiskWrites().build());
                return (zzcjl) zzgruVar.zza();
            } finally {
                StrictMode.setThreadPolicy(threadPolicy);
            }
        } catch (Throwable th) {
            throw new zzcka("Webview initialization failed.", th);
        }
    }

    public static final ListenableFuture zzb(final Context context, final VersionInfoParcel versionInfoParcel, final String str, final zzazh zzazhVar, final com.google.android.gms.ads.internal.zza zzaVar, final zzejf zzejfVar, final zzfjo zzfjoVar, final zzdxz zzdxzVar) {
        return zzgzo.zzf(new zzgyv() { // from class: com.google.android.gms.internal.ads.zzcjz
            @Override // com.google.android.gms.internal.ads.zzgyv
            public final /* synthetic */ ListenableFuture zza() throws zzcka {
                com.google.android.gms.ads.internal.zzt.zzd();
                Context context2 = context;
                zzclv zzclvVarZzb = zzclv.zzb();
                com.google.android.gms.ads.internal.zza zzaVar2 = zzaVar;
                zzbgd zzbgdVarZza = zzbgd.zza();
                zzejf zzejfVar2 = zzejfVar;
                zzfjo zzfjoVar2 = zzfjoVar;
                zzdxz zzdxzVar2 = zzdxzVar;
                zzcjl zzcjlVarZza = zzckb.zza(context2, zzclvVarZzb, RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED, false, false, zzazhVar, null, versionInfoParcel, null, null, zzaVar2, zzbgdVarZza, null, null, zzejfVar2, zzfjoVar2, zzdxzVar2);
                final zzcem zzcemVarZza = zzcem.zza(zzcjlVarZza);
                zzcjlVarZza.zzP().zzG(new zzclh() { // from class: com.google.android.gms.internal.ads.zzcjy
                    @Override // com.google.android.gms.internal.ads.zzclh
                    public final /* synthetic */ void zza(boolean z, int i, String str2, String str3) {
                        zzcemVarZza.zzb();
                    }
                });
                zzcjlVarZza.loadUrl(str);
                return zzcemVarZza;
            }
        }, zzcei.zzf);
    }
}
