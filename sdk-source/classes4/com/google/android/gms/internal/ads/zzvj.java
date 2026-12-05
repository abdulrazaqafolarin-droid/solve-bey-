package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public abstract class zzvj implements zzwm {
    private final ArrayList zza = new ArrayList(1);
    private final HashSet zzb = new HashSet(1);
    private final zzwu zzc = new zzwu();
    private final zztj zzd = new zztj();

    @Nullable
    private Looper zze;

    @Nullable
    private zzbf zzf;

    @Nullable
    private zzpq zzg;

    public abstract void zza(@Nullable zzhz zzhzVar);

    public abstract void zzd();

    public final void zze(zzbf zzbfVar) {
        this.zzf = zzbfVar;
        ArrayList arrayList = this.zza;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((zzwl) arrayList.get(i)).zza(this, zzbfVar);
        }
    }

    public final zzwu zzf(@Nullable zzwk zzwkVar) {
        return this.zzc.zza(0, zzwkVar);
    }

    public final zzwu zzg(int i, @Nullable zzwk zzwkVar) {
        return this.zzc.zza(0, zzwkVar);
    }

    public final zztj zzh(@Nullable zzwk zzwkVar) {
        return this.zzd.zza(0, zzwkVar);
    }

    public final zztj zzi(int i, @Nullable zzwk zzwkVar) {
        return this.zzd.zza(0, zzwkVar);
    }

    public final boolean zzj() {
        return !this.zzb.isEmpty();
    }

    public final zzpq zzk() {
        zzpq zzpqVar = this.zzg;
        zzpqVar.getClass();
        return zzpqVar;
    }

    @Override // com.google.android.gms.internal.ads.zzwm
    public final void zzl(Handler handler, zzwv zzwvVar) {
        this.zzc.zzb(handler, zzwvVar);
    }

    @Override // com.google.android.gms.internal.ads.zzwm
    public final void zzm(zzwv zzwvVar) {
        this.zzc.zzc(zzwvVar);
    }

    @Override // com.google.android.gms.internal.ads.zzwm
    public final void zzn(Handler handler, zztk zztkVar) {
        this.zzd.zzb(handler, zztkVar);
    }

    @Override // com.google.android.gms.internal.ads.zzwm
    public final void zzo(zztk zztkVar) {
        this.zzd.zzc(zztkVar);
    }

    @Override // com.google.android.gms.internal.ads.zzwm
    public final void zzp(zzwl zzwlVar, @Nullable zzhz zzhzVar, zzpq zzpqVar) {
        Looper looperMyLooper = Looper.myLooper();
        Looper looper = this.zze;
        boolean z = true;
        if (looper != null && looper != looperMyLooper) {
            z = false;
        }
        zzgrc.zza(z);
        this.zzg = zzpqVar;
        zzbf zzbfVar = this.zzf;
        this.zza.add(zzwlVar);
        if (this.zze == null) {
            this.zze = looperMyLooper;
            this.zzb.add(zzwlVar);
            zza(zzhzVar);
        } else if (zzbfVar != null) {
            zzq(zzwlVar);
            zzwlVar.zza(this, zzbfVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzwm
    public final void zzq(zzwl zzwlVar) {
        this.zze.getClass();
        HashSet hashSet = this.zzb;
        boolean zIsEmpty = hashSet.isEmpty();
        hashSet.add(zzwlVar);
        if (zIsEmpty) {
            zzM();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzwm
    public final void zzr(zzwl zzwlVar) {
        HashSet hashSet = this.zzb;
        boolean zIsEmpty = hashSet.isEmpty();
        hashSet.remove(zzwlVar);
        if (zIsEmpty || !hashSet.isEmpty()) {
            return;
        }
        zzc();
    }

    @Override // com.google.android.gms.internal.ads.zzwm
    public final void zzs(zzwl zzwlVar) {
        ArrayList arrayList = this.zza;
        arrayList.remove(zzwlVar);
        if (!arrayList.isEmpty()) {
            zzr(zzwlVar);
            return;
        }
        this.zze = null;
        this.zzf = null;
        this.zzg = null;
        this.zzb.clear();
        zzd();
    }

    public void zzM() {
    }

    public void zzc() {
    }
}
