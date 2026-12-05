package com.google.android.recaptcha.internal;

import com.google.common.primitives.UnsignedBytes;
import java.util.Comparator;

/* JADX INFO: compiled from: com.google.android.recaptcha:recaptcha@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
final class zzgo implements Comparator {
    @Override // java.util.Comparator
    public final /* synthetic */ int compare(Object obj, Object obj2) {
        zzgw zzgwVar = (zzgw) obj;
        zzgw zzgwVar2 = (zzgw) obj2;
        zzgn zzgnVar = new zzgn(zzgwVar);
        zzgn zzgnVar2 = new zzgn(zzgwVar2);
        while (zzgnVar.hasNext() && zzgnVar2.hasNext()) {
            int iCompareTo = Integer.valueOf(zzgnVar.zza() & UnsignedBytes.MAX_VALUE).compareTo(Integer.valueOf(zzgnVar2.zza() & UnsignedBytes.MAX_VALUE));
            if (iCompareTo != 0) {
                return iCompareTo;
            }
        }
        return Integer.valueOf(zzgwVar.zzd()).compareTo(Integer.valueOf(zzgwVar2.zzd()));
    }
}
