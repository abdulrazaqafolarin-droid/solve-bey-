package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Looper;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzfo {
    private final zzfn zza;
    private final zzdx zzb;
    private final zzdx zzc;
    private boolean zzd;
    private boolean zze;

    public zzfo(Context context, Looper looper, zzdn zzdnVar) {
        this.zza = new zzfn(context.getApplicationContext());
        this.zzb = zzdnVar.zzd(looper, null);
        this.zzc = zzdnVar.zzd(Looper.getMainLooper(), null);
    }

    private final void zzf(final boolean z, final boolean z2) {
        if (zzg(z, z2)) {
            this.zzb.zzn(new Runnable() { // from class: com.google.android.gms.internal.ads.zzfl
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.zza.zzd(z, z2);
                }
            });
            return;
        }
        final zzfn zzfnVar = this.zza;
        Objects.requireNonNull(zzfnVar);
        final Runnable runnable = new Runnable() { // from class: com.google.android.gms.internal.ads.zzfk
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzfnVar.zza();
            }
        };
        this.zzc.zzo(runnable, 1000L);
        this.zzb.zzn(new Runnable() { // from class: com.google.android.gms.internal.ads.zzfm
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.zza.zzc(runnable, z, z2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean zzg(boolean z, boolean z2) {
        return z && z2;
    }

    public final void zza(boolean z) {
        if (this.zzd == z) {
            return;
        }
        this.zzd = z;
        zzf(z, this.zze);
    }

    public final void zzb(boolean z) {
        if (this.zze == z) {
            return;
        }
        this.zze = z;
        if (this.zzd) {
            zzf(true, z);
        }
    }

    public final /* synthetic */ void zzc(Runnable runnable, boolean z, boolean z2) {
        this.zzc.zzl(runnable);
        this.zza.zzb(z, z2);
    }

    public final /* synthetic */ void zzd(boolean z, boolean z2) {
        this.zza.zzb(z, z2);
    }
}
