package com.google.android.gms.internal.play_billing;

import com.google.android.gms.internal.play_billing.zzfc;
import com.google.android.gms.internal.play_billing.zzfg;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.1.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public class zzfc<MessageType extends zzfg<MessageType, BuilderType>, BuilderType extends zzfc<MessageType, BuilderType>> extends zzdq<MessageType, BuilderType> {
    protected zzfg zza;
    private final zzfg zzb;

    public zzfc(MessageType messagetype) {
        this.zzb = messagetype;
        if (messagetype.zzD()) {
            throw new IllegalArgumentException("Default instance must be immutable.");
        }
        this.zza = messagetype.zzq();
    }

    private static void zza(Object obj, Object obj2) {
        zzgq.zza().zzb(obj.getClass()).zzg(obj, obj2);
    }

    @Override // com.google.android.gms.internal.play_billing.zzdq
    /* JADX INFO: renamed from: zze, reason: merged with bridge method [inline-methods] */
    public final zzfc clone() {
        zzfc zzfcVar = (zzfc) this.zzb.zze(5, null, null);
        zzfcVar.zza = zzi();
        return zzfcVar;
    }

    public final zzfc zzf(zzfg zzfgVar) {
        if (!this.zzb.equals(zzfgVar)) {
            if (!this.zza.zzD()) {
                zzl();
            }
            zza(this.zza, zzfgVar);
        }
        return this;
    }

    public final MessageType zzg() {
        MessageType messagetype = (MessageType) zzi();
        if (messagetype.zzm()) {
            return messagetype;
        }
        throw new zzhe(messagetype);
    }

    @Override // com.google.android.gms.internal.play_billing.zzgi
    /* JADX INFO: renamed from: zzh, reason: merged with bridge method [inline-methods] */
    public MessageType zzi() {
        if (!this.zza.zzD()) {
            return (MessageType) this.zza;
        }
        this.zza.zzx();
        return (MessageType) this.zza;
    }

    @Override // com.google.android.gms.internal.play_billing.zzgk
    public final /* bridge */ /* synthetic */ zzgj zzj() {
        throw null;
    }

    public final void zzk() {
        if (this.zza.zzD()) {
            return;
        }
        zzl();
    }

    public void zzl() {
        zzfg zzfgVarZzq = this.zzb.zzq();
        zza(zzfgVarZzq, this.zza);
        this.zza = zzfgVarZzq;
    }

    @Override // com.google.android.gms.internal.play_billing.zzgk
    public final boolean zzm() {
        return zzfg.zzc(this.zza, false);
    }
}
