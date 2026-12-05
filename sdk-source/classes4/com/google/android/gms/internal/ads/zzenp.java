package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.MobileAds;
import java.util.LinkedHashMap;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
final class zzenp implements zzgzl {
    final /* synthetic */ long zza;
    final /* synthetic */ zzfiu zzb;
    final /* synthetic */ zzfir zzc;
    final /* synthetic */ String zzd;
    final /* synthetic */ zzfqg zze;
    final /* synthetic */ zzfjc zzf;
    final /* synthetic */ zzenr zzg;

    public zzenp(zzenr zzenrVar, long j, zzfiu zzfiuVar, zzfir zzfirVar, String str, zzfqg zzfqgVar, zzfjc zzfjcVar) {
        this.zza = j;
        this.zzb = zzfiuVar;
        this.zzc = zzfirVar;
        this.zzd = str;
        this.zze = zzfqgVar;
        this.zzf = zzfjcVar;
        Objects.requireNonNull(zzenrVar);
        this.zzg = zzenrVar;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0062 A[PHI: r8
  0x0062: PHI (r8v1 int) = (r8v0 int), (r8v3 int), (r8v3 int), (r8v3 int) binds: [B:16:0x002f, B:21:0x004a, B:23:0x004e, B:25:0x0057] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:32:0x006b A[Catch: all -> 0x007c, TryCatch #0 {all -> 0x007c, blocks: (B:30:0x0065, B:32:0x006b, B:34:0x0077, B:38:0x007f, B:39:0x0087, B:41:0x0099, B:42:0x00ae, B:44:0x00b4, B:46:0x00b6, B:54:0x00f4, B:55:0x00fb, B:49:0x00d9, B:51:0x00dd, B:53:0x00e7), top: B:59:0x0065 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x0077 A[Catch: all -> 0x007c, TryCatch #0 {all -> 0x007c, blocks: (B:30:0x0065, B:32:0x006b, B:34:0x0077, B:38:0x007f, B:39:0x0087, B:41:0x0099, B:42:0x00ae, B:44:0x00b4, B:46:0x00b6, B:54:0x00f4, B:55:0x00fb, B:49:0x00d9, B:51:0x00dd, B:53:0x00e7), top: B:59:0x0065 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x0099 A[Catch: all -> 0x007c, TryCatch #0 {all -> 0x007c, blocks: (B:30:0x0065, B:32:0x006b, B:34:0x0077, B:38:0x007f, B:39:0x0087, B:41:0x0099, B:42:0x00ae, B:44:0x00b4, B:46:0x00b6, B:54:0x00f4, B:55:0x00fb, B:49:0x00d9, B:51:0x00dd, B:53:0x00e7), top: B:59:0x0065 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00b4 A[Catch: all -> 0x007c, DONT_GENERATE, TryCatch #0 {all -> 0x007c, blocks: (B:30:0x0065, B:32:0x006b, B:34:0x0077, B:38:0x007f, B:39:0x0087, B:41:0x0099, B:42:0x00ae, B:44:0x00b4, B:46:0x00b6, B:54:0x00f4, B:55:0x00fb, B:49:0x00d9, B:51:0x00dd, B:53:0x00e7), top: B:59:0x0065 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00b6 A[Catch: all -> 0x007c, TryCatch #0 {all -> 0x007c, blocks: (B:30:0x0065, B:32:0x006b, B:34:0x0077, B:38:0x007f, B:39:0x0087, B:41:0x0099, B:42:0x00ae, B:44:0x00b4, B:46:0x00b6, B:54:0x00f4, B:55:0x00fb, B:49:0x00d9, B:51:0x00dd, B:53:0x00e7), top: B:59:0x0065 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0065 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.google.android.gms.internal.ads.zzgzl
    public final void zza(Throwable th) {
        Integer numValueOf;
        int i;
        com.google.android.gms.ads.internal.client.zze zzeVarZzb;
        com.google.android.gms.ads.internal.client.zze zzeVarZza;
        int i2;
        com.google.android.gms.ads.internal.client.zze zzeVar;
        zzenr zzenrVar = this.zzg;
        long jElapsedRealtime = zzenrVar.zzj().elapsedRealtime() - this.zza;
        if (th instanceof TimeoutException) {
            i = 2;
        } else if (th instanceof zzemz) {
            i = 3;
        } else {
            if (!(th instanceof CancellationException)) {
                if (th instanceof zzfjr) {
                    i = 5;
                } else {
                    int i3 = 6;
                    if (th instanceof zzecr) {
                        i3 = zzfkm.zza(th).zza == 3 ? 1 : 6;
                        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbhe.zzci)).booleanValue() && (th instanceof zzekk) && (zzeVarZzb = ((zzekk) th).zzb()) != null) {
                            numValueOf = Integer.valueOf(zzeVarZzb.zza);
                        } else {
                            numValueOf = null;
                        }
                    } else {
                        numValueOf = null;
                    }
                    i = i3;
                }
                synchronized (zzenrVar) {
                    try {
                        if (zzenrVar.zzn()) {
                            zzenrVar.zzk().zza(this.zzb, this.zzc, i, th instanceof zzekk ? (zzekk) th : null, jElapsedRealtime);
                        }
                        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbhe.zzjG)).booleanValue()) {
                            zzfqk zzfqkVarZzl = zzenrVar.zzl();
                            zzfqg zzfqgVar = this.zze;
                            zzfjc zzfjcVar = this.zzf;
                            zzfir zzfirVar = this.zzc;
                            zzfqkVarZzl.zza(zzfqgVar.zza(zzfjcVar, zzfirVar, zzfirVar.zzn), zzfirVar.zzax);
                        }
                        if (zzenrVar.zzp()) {
                            return;
                        }
                        LinkedHashMap linkedHashMapZzm = zzenrVar.zzm();
                        zzfir zzfirVar2 = this.zzc;
                        linkedHashMapZzm.put(zzfirVar2, new zzenq(this.zzd, zzfirVar2.zzaf, i, jElapsedRealtime, numValueOf));
                        zzeVarZza = zzfkm.zza(th);
                        i2 = zzeVarZza.zza;
                        if ((i2 != 3 || i2 == 0) && (zzeVar = zzeVarZza.zzd) != null && !zzeVar.zzc.equals(MobileAds.ERROR_DOMAIN)) {
                        }
                        zzenrVar.zzo().zze(zzfirVar2, jElapsedRealtime, zzeVarZza);
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            i = 4;
        }
        numValueOf = null;
        synchronized (zzenrVar) {
            if (zzenrVar.zzn()) {
                zzenrVar.zzk().zza(this.zzb, this.zzc, i, th instanceof zzekk ? (zzekk) th : null, jElapsedRealtime);
            }
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbhe.zzjG)).booleanValue()) {
                zzfqk zzfqkVarZzl2 = zzenrVar.zzl();
                zzfqg zzfqgVar2 = this.zze;
                zzfjc zzfjcVar2 = this.zzf;
                zzfir zzfirVar3 = this.zzc;
                zzfqkVarZzl2.zza(zzfqgVar2.zza(zzfjcVar2, zzfirVar3, zzfirVar3.zzn), zzfirVar3.zzax);
            }
            if (zzenrVar.zzp()) {
                return;
            }
            LinkedHashMap linkedHashMapZzm2 = zzenrVar.zzm();
            zzfir zzfirVar4 = this.zzc;
            linkedHashMapZzm2.put(zzfirVar4, new zzenq(this.zzd, zzfirVar4.zzaf, i, jElapsedRealtime, numValueOf));
            zzeVarZza = zzfkm.zza(th);
            i2 = zzeVarZza.zza;
            zzeVarZza = i2 != 3 ? zzfkm.zza(new zzekk(13, zzeVarZza.zzd)) : zzfkm.zza(new zzekk(13, zzeVarZza.zzd));
            zzenrVar.zzo().zze(zzfirVar4, jElapsedRealtime, zzeVarZza);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgzl
    public final void zzb(Object obj) {
        zzenr zzenrVar = this.zzg;
        long jElapsedRealtime = zzenrVar.zzj().elapsedRealtime() - this.zza;
        synchronized (zzenrVar) {
            try {
                if (zzenrVar.zzn()) {
                    zzenrVar.zzk().zza(this.zzb, this.zzc, 0, null, jElapsedRealtime);
                }
                if (zzenrVar.zzp()) {
                    return;
                }
                zzfir zzfirVar = this.zzc;
                if (zzenrVar.zzi(zzfirVar)) {
                    ((zzenq) zzenrVar.zzm().get(zzfirVar)).zzd = jElapsedRealtime;
                } else {
                    zzenrVar.zzm().put(zzfirVar, new zzenq(this.zzd, zzfirVar.zzaf, 0, jElapsedRealtime, null));
                }
                zzenrVar.zzo().zzd(zzfirVar, jElapsedRealtime, null);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
