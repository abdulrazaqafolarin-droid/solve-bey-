package com.google.android.gms.internal.ads;

import androidx.annotation.GuardedBy;
import com.google.android.gms.ads.RequestConfiguration;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzeba {
    private final zzeak zza;
    private final zzdvm zzb;
    private final Object zzc = new Object();

    @GuardedBy("lock")
    private final List zzd = new ArrayList();

    @GuardedBy("lock")
    private boolean zze;

    public zzeba(zzeak zzeakVar, zzdvm zzdvmVar) {
        this.zza = zzeakVar;
        this.zzb = zzdvmVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zzd, reason: merged with bridge method [inline-methods] */
    public final void zzc(List list) {
        zzdvl zzdvlVarZzc;
        zzdvl zzdvlVarZzc2;
        zzbwh zzbwhVar;
        synchronized (this.zzc) {
            try {
                if (this.zze) {
                    return;
                }
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    zzbqg zzbqgVar = (zzbqg) it.next();
                    String string = (!((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbhe.zzkM)).booleanValue() || (zzdvlVarZzc2 = this.zzb.zzc(zzbqgVar.zza)) == null || (zzbwhVar = zzdvlVarZzc2.zzc) == null) ? RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED : zzbwhVar.toString();
                    String str = string;
                    boolean z = ((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbhe.zzkN)).booleanValue() && (zzdvlVarZzc = this.zzb.zzc(zzbqgVar.zza)) != null && zzdvlVarZzc.zzd;
                    List list2 = this.zzd;
                    String str2 = zzbqgVar.zza;
                    list2.add(new zzeaz(str2, str, this.zzb.zzd(str2), zzbqgVar.zzb ? 1 : 0, zzbqgVar.zzd, zzbqgVar.zzc, z));
                }
                this.zze = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void zza() {
        this.zza.zzb(new zzeay(this));
    }

    /* JADX WARN: Code duplicated, block: B:17:0x002f A[Catch: all -> 0x001c, LOOP:0: B:15:0x0029->B:17:0x002f, LOOP_END, TryCatch #0 {all -> 0x001c, blocks: (B:4:0x0008, B:6:0x000c, B:8:0x0014, B:11:0x001e, B:12:0x0021, B:14:0x0023, B:15:0x0029, B:17:0x002f, B:18:0x003d), top: B:22:0x0008 }] */
    public final JSONArray zzb() throws JSONException {
        Iterator it;
        JSONArray jSONArray = new JSONArray();
        synchronized (this.zzc) {
            try {
                if (this.zze) {
                    it = this.zzd.iterator();
                    while (it.hasNext()) {
                        jSONArray.put(((zzeaz) it.next()).zza());
                    }
                } else {
                    zzeak zzeakVar = this.zza;
                    if (zzeakVar.zze()) {
                        zzc(zzeakVar.zzd());
                        it = this.zzd.iterator();
                        while (it.hasNext()) {
                            jSONArray.put(((zzeaz) it.next()).zza());
                        }
                    } else {
                        zza();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return jSONArray;
    }
}
