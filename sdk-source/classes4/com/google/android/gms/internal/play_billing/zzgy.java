package com.google.android.gms.internal.play_billing;

import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.1.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
final class zzgy implements Iterator {
    final /* synthetic */ zzhb zza;
    private int zzb;
    private boolean zzc;
    private Iterator zzd;

    public /* synthetic */ zzgy(zzhb zzhbVar, zzha zzhaVar) {
        Objects.requireNonNull(zzhbVar);
        this.zza = zzhbVar;
        this.zzb = -1;
    }

    private final Iterator zza() {
        if (this.zzd == null) {
            this.zzd = this.zza.zzc.entrySet().iterator();
        }
        return this.zzd;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i = this.zzb + 1;
        zzhb zzhbVar = this.zza;
        if (i >= zzhbVar.zzb) {
            return !zzhbVar.zzc.isEmpty() && zza().hasNext();
        }
        return true;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        this.zzc = true;
        int i = this.zzb + 1;
        this.zzb = i;
        zzhb zzhbVar = this.zza;
        return i < zzhbVar.zzb ? (zzgx) zzhbVar.zza[i] : (Map.Entry) zza().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.zzc) {
            throw new IllegalStateException("remove() was called before next()");
        }
        this.zzc = false;
        zzhb zzhbVar = this.zza;
        zzhbVar.zzo();
        int i = this.zzb;
        if (i >= zzhbVar.zzb) {
            zza().remove();
        } else {
            this.zzb = i - 1;
            zzhbVar.zzm(i);
        }
    }
}
