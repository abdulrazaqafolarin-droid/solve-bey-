package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.util.Pair;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.common.internal.Preconditions;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public abstract class zzfeb implements zzesf {
    protected final zzcma zza;
    private final Context zzb;
    private final Executor zzc;
    private final zzfer zzd;
    private final zzfgj zze;
    private final VersionInfoParcel zzf;
    private final ViewGroup zzg;
    private final zzfor zzh;
    private final zzfjj zzi;

    @Nullable
    private ListenableFuture zzj;

    public zzfeb(Context context, Executor executor, zzcma zzcmaVar, zzfgj zzfgjVar, zzfer zzferVar, zzfjj zzfjjVar, VersionInfoParcel versionInfoParcel) {
        this.zzb = context;
        this.zzc = executor;
        this.zza = zzcmaVar;
        this.zze = zzfgjVar;
        this.zzd = zzferVar;
        this.zzi = zzfjjVar;
        this.zzf = versionInfoParcel;
        this.zzg = new FrameLayout(context);
        this.zzh = zzcmaVar.zzx();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zzm, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final synchronized zzdal zzg(zzfgh zzfghVar) {
        zzfdy zzfdyVar = (zzfdy) zzfghVar;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbhe.zzjx)).booleanValue()) {
            zzctu zzctuVar = new zzctu(this.zzg);
            zzdan zzdanVar = new zzdan();
            zzdanVar.zza(this.zzb);
            zzdanVar.zzb(zzfdyVar.zza);
            zzdao zzdaoVarZze = zzdanVar.zze();
            zzdhe zzdheVar = new zzdhe();
            zzfer zzferVar = this.zzd;
            Executor executor = this.zzc;
            zzdheVar.zzd(zzferVar, executor);
            zzdheVar.zzg(zzferVar, executor);
            return zzc(zzctuVar, zzdaoVarZze, zzdheVar.zzn());
        }
        zzfer zzferVarZzn = zzfer.zzn(this.zzd);
        zzdhe zzdheVar2 = new zzdhe();
        Executor executor2 = this.zzc;
        zzdheVar2.zzc(zzferVarZzn, executor2);
        zzdheVar2.zzi(zzferVarZzn, executor2);
        zzdheVar2.zzj(zzferVarZzn, executor2);
        zzdheVar2.zzk(zzferVarZzn, executor2);
        zzdheVar2.zzd(zzferVarZzn, executor2);
        zzdheVar2.zzg(zzferVarZzn, executor2);
        zzdheVar2.zzl(zzferVarZzn);
        zzctu zzctuVar2 = new zzctu(this.zzg);
        zzdan zzdanVar2 = new zzdan();
        zzdanVar2.zza(this.zzb);
        zzdanVar2.zzb(zzfdyVar.zza);
        return zzc(zzctuVar2, zzdanVar2.zze(), zzdheVar2.zzn());
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002c  */
    @Override // com.google.android.gms.internal.ads.zzesf
    public final synchronized boolean zza(com.google.android.gms.ads.internal.client.zzm zzmVar, String str, zzesd zzesdVar, zzese zzeseVar) throws RemoteException {
        boolean z;
        zzfoo zzfooVar;
        zzcth zzcthVar;
        try {
            if (!zzmVar.zzb()) {
                if (!((Boolean) zzbjc.zzd.zze()).booleanValue()) {
                    z = false;
                } else if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbhe.zzmF)).booleanValue()) {
                    z = true;
                } else {
                    z = false;
                }
                if (this.zzf.clientJarVersion < ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbhe.zzmG)).intValue() || !z) {
                    Preconditions.checkMainThread("loadAd must be called on the main UI thread.");
                }
            }
            if (str == null) {
                int i = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzf("Ad unit ID should not be null for app open ad.");
                this.zzc.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzfea
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        this.zza.zze();
                    }
                });
                return false;
            }
            if (this.zzj != null) {
                return false;
            }
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbhe.zzcZ)).booleanValue()) {
                com.google.android.gms.ads.internal.client.zzbb.zzc();
            }
            if (!((Boolean) zzbix.zzc.zze()).booleanValue() || (zzcthVar = (zzcth) this.zze.zzd()) == null) {
                zzfooVar = null;
            } else {
                zzfoo zzfooVarZzd = zzcthVar.zzd();
                zzfooVarZzd.zzi(7);
                zzfooVarZzd.zzc(zzmVar.zzp);
                zzfooVarZzd.zzd(zzmVar.zzm);
                zzfooVar = zzfooVarZzd;
            }
            Context context = this.zzb;
            boolean z2 = zzmVar.zzf;
            zzfkh.zzb(context, z2);
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbhe.zzkq)).booleanValue() && z2) {
                this.zza.zzw().zzc(true);
            }
            Bundle bundleZza = zzdxj.zza(new Pair(zzdxh.PUBLIC_API_CALL.zza(), Long.valueOf(zzmVar.zzz)), new Pair(zzdxh.DYNAMITE_ENTER.zza(), Long.valueOf(com.google.android.gms.ads.internal.zzt.zzk().currentTimeMillis())));
            zzfjj zzfjjVar = this.zzi;
            zzfjjVar.zzg(str);
            zzfjjVar.zzc(com.google.android.gms.ads.internal.client.zzr.zzd());
            zzfjjVar.zza(zzmVar);
            zzfjjVar.zzv(bundleZza);
            zzfjk zzfjkVarZzA = zzfjjVar.zzA();
            zzfoe zzfoeVarZzo = zzfoe.zzo(context, zzfon.zzg(zzfjkVarZzA), 7, zzmVar);
            zzfdy zzfdyVar = new zzfdy(null);
            zzfdyVar.zza = zzfjkVarZzA;
            ListenableFuture listenableFutureZzc = this.zze.zzc(new zzfgk(zzfdyVar, null), new zzfgi() { // from class: com.google.android.gms.internal.ads.zzfdz
                @Override // com.google.android.gms.internal.ads.zzfgi
                public final /* synthetic */ zzdal zza(zzfgh zzfghVar) {
                    return this.zza.zzf(zzfghVar);
                }
            }, null);
            this.zzj = listenableFutureZzc;
            zzgzo.zzr(listenableFutureZzc, new zzfdx(this, zzeseVar, zzfooVar, zzfoeVarZzo, zzfdyVar), this.zzc);
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzesf
    public final boolean zzb() {
        ListenableFuture listenableFuture = this.zzj;
        return (listenableFuture == null || listenableFuture.isDone()) ? false : true;
    }

    public abstract zzdal zzc(zzctu zzctuVar, zzdao zzdaoVar, zzdhf zzdhfVar);

    public final void zzd(com.google.android.gms.ads.internal.client.zzx zzxVar) {
        this.zzi.zzp(zzxVar);
    }

    public final /* synthetic */ void zze() {
        this.zzd.zzdI(zzfkm.zzd(6, null, null));
    }

    public final /* synthetic */ Executor zzh() {
        return this.zzc;
    }

    public final /* synthetic */ zzfer zzi() {
        return this.zzd;
    }

    public final /* synthetic */ zzfgj zzj() {
        return this.zze;
    }

    public final /* synthetic */ zzfor zzk() {
        return this.zzh;
    }

    public final /* synthetic */ void zzl(ListenableFuture listenableFuture) {
        this.zzj = null;
    }
}
