package com.google.android.gms.internal.ads;

import android.view.Surface;
import androidx.annotation.Nullable;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
final class zzabt implements zzadr {
    private final zzacs zza;
    private final zzact zzb;
    private final zzada zzc;
    private final Queue zzd;

    @Nullable
    private Surface zze;
    private zzv zzf;
    private long zzg;
    private zzado zzh;
    private Executor zzi;
    private zzacp zzj;

    public zzabt(zzacs zzacsVar, zzact zzactVar, zzdn zzdnVar) {
        this.zza = zzacsVar;
        this.zzb = zzactVar;
        zzacsVar.zzg(zzdnVar);
        this.zzc = new zzada(new zzabs(this, null), zzacsVar, zzactVar);
        this.zzd = new ArrayDeque();
        this.zzf = new zzt().zzM();
        this.zzg = -9223372036854775807L;
        this.zzh = zzado.zzb;
        this.zzi = zzabo.zza;
        this.zzj = zzabm.zza;
    }

    public final /* synthetic */ Surface zzA() {
        return this.zze;
    }

    public final /* synthetic */ zzado zzB() {
        return this.zzh;
    }

    public final /* synthetic */ Executor zzC() {
        return this.zzi;
    }

    public final /* synthetic */ zzacp zzD() {
        return this.zzj;
    }

    @Override // com.google.android.gms.internal.ads.zzadr
    public final void zza() {
        this.zzb.zzd();
        this.zza.zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzadr
    public final void zzb() {
        this.zzb.zzd();
        this.zza.zzc();
    }

    @Override // com.google.android.gms.internal.ads.zzadr
    public final void zzc(zzado zzadoVar, Executor executor) {
        this.zzh = zzadoVar;
        this.zzi = executor;
    }

    @Override // com.google.android.gms.internal.ads.zzadr
    public final boolean zzd(zzv zzvVar) {
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzadr
    public final boolean zze() {
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzadr
    public final void zzf() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.internal.ads.zzadr
    public final void zzg(boolean z) {
        if (z) {
            this.zza.zzl();
        }
        this.zzb.zzd();
        this.zzc.zza();
        this.zzd.clear();
    }

    @Override // com.google.android.gms.internal.ads.zzadr
    public final boolean zzh(boolean z) {
        return this.zza.zzi(z);
    }

    @Override // com.google.android.gms.internal.ads.zzadr
    public final void zzi() {
        this.zzc.zzf();
    }

    @Override // com.google.android.gms.internal.ads.zzadr
    public final boolean zzj() {
        return this.zzc.zzg();
    }

    @Override // com.google.android.gms.internal.ads.zzadr
    public final Surface zzk() {
        Surface surface = this.zze;
        surface.getClass();
        return surface;
    }

    @Override // com.google.android.gms.internal.ads.zzadr
    public final void zzl(zzacp zzacpVar) {
        this.zzj = zzacpVar;
    }

    @Override // com.google.android.gms.internal.ads.zzadr
    public final void zzm(float f) {
        this.zza.zzn(f);
    }

    @Override // com.google.android.gms.internal.ads.zzadr
    public final void zzn(List list) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.internal.ads.zzadr
    public final void zzo(long j) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.internal.ads.zzadr
    public final void zzp(Surface surface, zzes zzesVar) {
        this.zze = surface;
        this.zza.zzd(surface);
    }

    @Override // com.google.android.gms.internal.ads.zzadr
    public final void zzq() {
        this.zze = null;
        this.zza.zzd(null);
    }

    @Override // com.google.android.gms.internal.ads.zzadr
    public final void zzr(int i) {
        this.zza.zzm(i);
    }

    @Override // com.google.android.gms.internal.ads.zzadr
    public final void zzs(int i, zzv zzvVar, long j, int i2, List list) {
        zzgrc.zzi(list.isEmpty());
        int i3 = zzvVar.zzv;
        zzv zzvVar2 = this.zzf;
        if (i3 != zzvVar2.zzv || zzvVar.zzw != zzvVar2.zzw) {
            this.zzc.zzc(i3, zzvVar.zzw);
        }
        float f = zzvVar.zzz;
        if (f != this.zzf.zzz) {
            this.zza.zze(f);
        }
        this.zzf = zzvVar;
        if (j != this.zzg) {
            this.zzc.zzd(i2, j);
            this.zzg = j;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzadr
    public final void zzt() {
        this.zza.zzh();
    }

    @Override // com.google.android.gms.internal.ads.zzadr
    public final boolean zzu(long j, zzadp zzadpVar) {
        this.zzd.add(zzadpVar);
        this.zzc.zze(j);
        this.zzi.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzabn
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.zza.zzy();
            }
        });
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzadr
    public final void zzv(long j, long j2) throws zzadq {
        try {
            this.zzc.zzb(j, j2);
        } catch (zziw e) {
            throw new zzadq(e, this.zzf);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzadr
    public final void zzw(boolean z) {
        this.zza.zzj(z);
    }

    public final /* synthetic */ void zzy() {
        this.zzh.zza();
    }

    public final /* synthetic */ Queue zzz() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzadr
    public final void zzx() {
    }
}
