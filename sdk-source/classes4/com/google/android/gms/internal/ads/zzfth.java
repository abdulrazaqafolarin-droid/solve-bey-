package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzfth {
    private static final zzfth zza = new zzfth();
    private final ArrayList zzb = new ArrayList();
    private final ArrayList zzc = new ArrayList();

    private zzfth() {
    }

    public static zzfth zza() {
        return zza;
    }

    public final void zzb(zzfsn zzfsnVar) {
        this.zzb.add(zzfsnVar);
    }

    public final void zzc(zzfsn zzfsnVar) {
        ArrayList arrayList = this.zzc;
        boolean zZzg = zzg();
        arrayList.add(zzfsnVar);
        if (zZzg) {
            return;
        }
        zzftp.zza().zzc();
    }

    public final void zzd(zzfsn zzfsnVar) {
        ArrayList arrayList = this.zzb;
        boolean zZzg = zzg();
        arrayList.remove(zzfsnVar);
        this.zzc.remove(zzfsnVar);
        if (!zZzg || zzg()) {
            return;
        }
        zzftp.zza().zze();
    }

    public final Collection zze() {
        return Collections.unmodifiableCollection(this.zzb);
    }

    public final Collection zzf() {
        return Collections.unmodifiableCollection(this.zzc);
    }

    public final boolean zzg() {
        return this.zzc.size() > 0;
    }
}
