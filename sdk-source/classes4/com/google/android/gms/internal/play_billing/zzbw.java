package com.google.android.gms.internal.play_billing;

import java.util.Set;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.1.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public abstract class zzbw extends zzbp implements Set {
    private transient zzbs zza;

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this || obj == this) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            try {
                if (size() == set.size() && containsAll(set)) {
                    return true;
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        return zzcf.zza(this);
    }

    @Override // com.google.android.gms.internal.play_billing.zzbp
    public zzbs zzd() {
        zzbs zzbsVar = this.zza;
        if (zzbsVar != null) {
            return zzbsVar;
        }
        zzbs zzbsVarZzh = zzh();
        this.zza = zzbsVarZzh;
        return zzbsVarZzh;
    }

    @Override // com.google.android.gms.internal.play_billing.zzbp, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* JADX INFO: renamed from: zze */
    public abstract zzcg iterator();

    public zzbs zzh() {
        Object[] array = toArray();
        int i = zzbs.zzd;
        return zzbs.zzi(array, array.length);
    }
}
