package com.google.android.gms.internal.ads;

import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzdil extends zzdhd implements zzdin {
    public zzdil(Set set) {
        super(set);
    }

    @Override // com.google.android.gms.internal.ads.zzdin
    public final void zza(final String str) {
        zzs(new zzdhc() { // from class: com.google.android.gms.internal.ads.zzdik
            @Override // com.google.android.gms.internal.ads.zzdhc
            public final /* synthetic */ void zza(Object obj) {
                ((zzdin) obj).zza(str);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzdin
    public final void zzb(final String str) {
        zzs(new zzdhc() { // from class: com.google.android.gms.internal.ads.zzdif
            @Override // com.google.android.gms.internal.ads.zzdhc
            public final /* synthetic */ void zza(Object obj) {
                ((zzdin) obj).zzb(str);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzdin
    public final void zzc(final String str, final String str2) {
        zzs(new zzdhc() { // from class: com.google.android.gms.internal.ads.zzdig
            @Override // com.google.android.gms.internal.ads.zzdhc
            public final /* synthetic */ void zza(Object obj) {
                ((zzdin) obj).zzc(str, str2);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzdin
    public final void zzd(String str) {
        final String str2 = "MalformedJson";
        zzs(new zzdhc(str2) { // from class: com.google.android.gms.internal.ads.zzdih
            @Override // com.google.android.gms.internal.ads.zzdhc
            public final /* synthetic */ void zza(Object obj) {
                ((zzdin) obj).zzd("MalformedJson");
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzdin
    public final void zze() {
        zzs(zzdii.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzdin
    public final void zzf() {
        zzs(zzdij.zza);
    }
}
