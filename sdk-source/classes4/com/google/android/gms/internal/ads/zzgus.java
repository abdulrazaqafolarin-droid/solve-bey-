package com.google.android.gms.internal.ads;

import java.util.Comparator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public class zzgus<K, V> extends zzgun<K, V> implements zzgvn<K, V> {
    private final transient zzgup<V> emptySet;
    private transient zzgup zza;

    public zzgus(zzgui zzguiVar, int i, Comparator comparator) {
        super(zzguiVar, i);
        this.emptySet = zzgwg.zza;
    }

    public final zzgup zza() {
        zzgup zzgupVar = this.zza;
        if (zzgupVar != null) {
            return zzgupVar;
        }
        zzgur zzgurVar = new zzgur(this);
        this.zza = zzgurVar;
        return zzgurVar;
    }
}
