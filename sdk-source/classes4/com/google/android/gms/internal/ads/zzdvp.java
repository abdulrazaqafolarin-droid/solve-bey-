package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import androidx.annotation.VisibleForTesting;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.ads.mediation.MediationAdapter;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzdvp {
    private final zzfkg zza;
    private final zzdvm zzb;

    public zzdvp(zzfkg zzfkgVar, zzdvm zzdvmVar) {
        this.zza = zzfkgVar;
        this.zzb = zzdvmVar;
    }

    public final zzfki zza(String str, JSONObject jSONObject) throws zzfjr {
        zzbtw zzbtwVarZzb;
        try {
            if ("com.google.ads.mediation.admob.AdMobAdapter".equals(str)) {
                zzbtwVarZzb = new zzbuu((MediationAdapter) new AdMobAdapter());
            } else if ("com.google.ads.mediation.admob.AdMobCustomTabsAdapter".equals(str)) {
                zzbtwVarZzb = new zzbuu(new zzbwl());
            } else {
                zzbtt zzbttVarZzd = zzd();
                if ("com.google.android.gms.ads.mediation.customevent.CustomEventAdapter".equals(str) || "com.google.ads.mediation.customevent.CustomEventAdapter".equals(str)) {
                    try {
                        String string = jSONObject.getString("class_name");
                        if (zzbttVarZzd.zzc(string)) {
                            zzbtwVarZzb = zzbttVarZzd.zzb("com.google.android.gms.ads.mediation.customevent.CustomEventAdapter");
                        } else {
                            zzbtwVarZzb = zzbttVarZzd.zzd(string) ? zzbttVarZzd.zzb(string) : zzbttVarZzd.zzb("com.google.ads.mediation.customevent.CustomEventAdapter");
                        }
                    } catch (JSONException e) {
                        int i = com.google.android.gms.ads.internal.util.zze.zza;
                        com.google.android.gms.ads.internal.util.client.zzo.zzg("Invalid custom event.", e);
                        zzbtwVarZzb = zzbttVarZzd.zzb(str);
                    }
                } else {
                    zzbtwVarZzb = zzbttVarZzd.zzb(str);
                }
            }
            zzfki zzfkiVar = new zzfki(zzbtwVarZzb);
            this.zzb.zza(str, zzfkiVar);
            return zzfkiVar;
        } catch (Throwable th) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbhe.zzkN)).booleanValue()) {
                this.zzb.zza(str, null);
            }
            throw new zzfjr(th);
        }
    }

    public final zzbvs zzb(String str) throws RemoteException {
        zzbvs zzbvsVarZze = zzd().zze(str);
        this.zzb.zzb(str, zzbvsVarZze);
        return zzbvsVarZze;
    }

    public final boolean zzc() {
        return this.zza.zzd() != null;
    }

    @VisibleForTesting
    public final zzbtt zzd() throws RemoteException {
        zzbtt zzbttVarZzd = this.zza.zzd();
        if (zzbttVarZzd != null) {
            return zzbttVarZzd;
        }
        int i = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzi("Unexpected call to adapter creator.");
        throw new RemoteException();
    }
}
