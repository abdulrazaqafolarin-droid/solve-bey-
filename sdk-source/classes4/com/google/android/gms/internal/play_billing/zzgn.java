package com.google.android.gms.internal.play_billing;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.1.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
final class zzgn implements zzgt {
    private final zzgj zza;
    private final zzhf zzb;
    private final boolean zzc;
    private final zzet zzd;

    private zzgn(zzhf zzhfVar, zzet zzetVar, zzgj zzgjVar) {
        this.zzb = zzhfVar;
        this.zzc = zzgjVar instanceof zzfd;
        this.zzd = zzetVar;
        this.zza = zzgjVar;
    }

    public static zzgn zzc(zzhf zzhfVar, zzet zzetVar, zzgj zzgjVar) {
        return new zzgn(zzhfVar, zzetVar, zzgjVar);
    }

    @Override // com.google.android.gms.internal.play_billing.zzgt
    public final int zza(Object obj) {
        int iZzb = ((zzfg) obj).zzc.zzb();
        return this.zzc ? iZzb + ((zzfd) obj).zzb.zzd() : iZzb;
    }

    @Override // com.google.android.gms.internal.play_billing.zzgt
    public final int zzb(Object obj) {
        int iHashCode = ((zzfg) obj).zzc.hashCode();
        return this.zzc ? (iHashCode * 53) + ((zzfd) obj).zzb.zza.hashCode() : iHashCode;
    }

    @Override // com.google.android.gms.internal.play_billing.zzgt
    public final Object zze() {
        zzgj zzgjVar = this.zza;
        return zzgjVar instanceof zzfg ? ((zzfg) zzgjVar).zzq() : zzgjVar.zzu().zzi();
    }

    @Override // com.google.android.gms.internal.play_billing.zzgt
    public final void zzf(Object obj) {
        this.zzb.zzb(obj);
        this.zzd.zza(obj);
    }

    @Override // com.google.android.gms.internal.play_billing.zzgt
    public final void zzg(Object obj, Object obj2) {
        zzgv.zzq(this.zzb, obj, obj2);
        if (this.zzc) {
            zzgv.zzp(this.zzd, obj, obj2);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzgt
    public final void zzh(Object obj, byte[] bArr, int i, int i2, zzdu zzduVar) throws IOException {
        zzfg zzfgVar = (zzfg) obj;
        if (zzfgVar.zzc == zzhg.zzc()) {
            zzfgVar.zzc = zzhg.zzf();
        }
        throw null;
    }

    @Override // com.google.android.gms.internal.play_billing.zzgt
    public final void zzi(Object obj, zzhs zzhsVar) throws IOException {
        Iterator itZzf = ((zzfd) obj).zzb.zzf();
        while (itZzf.hasNext()) {
            Map.Entry entry = (Map.Entry) itZzf.next();
            zzew zzewVar = (zzew) entry.getKey();
            if (zzewVar.zzc() != zzhr.MESSAGE || zzewVar.zze() || zzewVar.zzd()) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            if (entry instanceof zzfq) {
                zzhsVar.zzw(zzewVar.zza(), ((zzfq) entry).zza().zzb());
            } else {
                zzhsVar.zzw(zzewVar.zza(), entry.getValue());
            }
        }
        ((zzfg) obj).zzc.zzk(zzhsVar);
    }

    @Override // com.google.android.gms.internal.play_billing.zzgt
    public final boolean zzj(Object obj, Object obj2) {
        if (!((zzfg) obj).zzc.equals(((zzfg) obj2).zzc)) {
            return false;
        }
        if (this.zzc) {
            return ((zzfd) obj).zzb.equals(((zzfd) obj2).zzb);
        }
        return true;
    }

    @Override // com.google.android.gms.internal.play_billing.zzgt
    public final boolean zzk(Object obj) {
        return ((zzfd) obj).zzb.zzi();
    }
}
