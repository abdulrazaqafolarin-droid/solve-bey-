package com.google.android.gms.internal.ads;

import com.google.android.gms.location.LocationRequest;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzdwo implements zzdel, zzdct, zzdbi, zzdbz, com.google.android.gms.ads.internal.client.zza, zzdgw {
    private final zzbgd zza;
    private boolean zzb = false;

    public zzdwo(zzbgd zzbgdVar, @Nullable zzfgn zzfgnVar) {
        this.zza = zzbgdVar;
        zzbgdVar.zzc(2);
        if (zzfgnVar != null) {
            zzbgdVar.zzc(1101);
        }
    }

    @Override // com.google.android.gms.ads.internal.client.zza
    public final synchronized void onAdClicked() {
        if (this.zzb) {
            this.zza.zzc(8);
        } else {
            this.zza.zzc(7);
            this.zzb = true;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdbi
    public final void zzdI(com.google.android.gms.ads.internal.client.zze zzeVar) {
        switch (zzeVar.zza) {
            case 1:
                this.zza.zzc(101);
                break;
            case 2:
                this.zza.zzc(LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY);
                break;
            case 3:
                this.zza.zzc(5);
                break;
            case 4:
                this.zza.zzc(103);
                break;
            case 5:
                this.zza.zzc(LocationRequest.PRIORITY_LOW_POWER);
                break;
            case 6:
                this.zza.zzc(LocationRequest.PRIORITY_NO_POWER);
                break;
            case 7:
                this.zza.zzc(106);
                break;
            default:
                this.zza.zzc(4);
                break;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdel
    public final void zzdP(final zzfjc zzfjcVar) {
        this.zza.zzb(new zzbgc() { // from class: com.google.android.gms.internal.ads.zzdwn
            @Override // com.google.android.gms.internal.ads.zzbgc
            public final /* synthetic */ void zza(zzbgj.zzt.zza zzaVar) {
                zzbgj.zza.zzb zzbVarZzcc = zzaVar.zzY().zzcc();
                zzbgj.zzi.zza zzaVarZzcc = zzaVar.zzY().zzp().zzcc();
                zzaVarZzcc.zzd(zzfjcVar.zzb.zzb.zzb);
                zzbVarZzcc.zzr(zzaVarZzcc);
                zzaVar.zzaa(zzbVarZzcc);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzdbz
    public final synchronized void zzdr() {
        this.zza.zzc(6);
    }

    @Override // com.google.android.gms.internal.ads.zzdct
    public final void zzg() {
        this.zza.zzc(3);
    }

    @Override // com.google.android.gms.internal.ads.zzdgw
    public final void zzj(final zzbgj.zzb zzbVar) {
        zzbgc zzbgcVar = new zzbgc() { // from class: com.google.android.gms.internal.ads.zzdwk
            @Override // com.google.android.gms.internal.ads.zzbgc
            public final /* synthetic */ void zza(zzbgj.zzt.zza zzaVar) {
                zzaVar.zzar(zzbVar);
            }
        };
        zzbgd zzbgdVar = this.zza;
        zzbgdVar.zzb(zzbgcVar);
        zzbgdVar.zzc(1103);
    }

    @Override // com.google.android.gms.internal.ads.zzdgw
    public final void zzk(final zzbgj.zzb zzbVar) {
        zzbgc zzbgcVar = new zzbgc() { // from class: com.google.android.gms.internal.ads.zzdwl
            @Override // com.google.android.gms.internal.ads.zzbgc
            public final /* synthetic */ void zza(zzbgj.zzt.zza zzaVar) {
                zzaVar.zzar(zzbVar);
            }
        };
        zzbgd zzbgdVar = this.zza;
        zzbgdVar.zzb(zzbgcVar);
        zzbgdVar.zzc(1102);
    }

    @Override // com.google.android.gms.internal.ads.zzdgw
    public final void zzl(final zzbgj.zzb zzbVar) {
        zzbgc zzbgcVar = new zzbgc() { // from class: com.google.android.gms.internal.ads.zzdwm
            @Override // com.google.android.gms.internal.ads.zzbgc
            public final /* synthetic */ void zza(zzbgj.zzt.zza zzaVar) {
                zzaVar.zzar(zzbVar);
            }
        };
        zzbgd zzbgdVar = this.zza;
        zzbgdVar.zzb(zzbgcVar);
        zzbgdVar.zzc(1104);
    }

    @Override // com.google.android.gms.internal.ads.zzdgw
    public final void zzm(boolean z) {
        this.zza.zzc(true != z ? 1106 : 1105);
    }

    @Override // com.google.android.gms.internal.ads.zzdgw
    public final void zzn(boolean z) {
        this.zza.zzc(true != z ? 1108 : 1107);
    }

    @Override // com.google.android.gms.internal.ads.zzdgw
    public final void zzo() {
        this.zza.zzc(1109);
    }

    @Override // com.google.android.gms.internal.ads.zzdel
    public final void zzdO(zzbzu zzbzuVar) {
    }
}
