package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.5.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
final class zzjr extends zzjs {
    private static final Class<?> zza = Collections.unmodifiableList(Collections.emptyList()).getClass();

    private static <E> List<E> zzc(Object obj, long j) {
        return (List) zzmg.zze(obj, j);
    }

    @Override // com.google.android.gms.internal.measurement.zzjs
    public final <L> List<L> zza(Object obj, long j) {
        return zza(obj, j, 10);
    }

    @Override // com.google.android.gms.internal.measurement.zzjs
    public final void zzb(Object obj, long j) {
        Object objUnmodifiableList;
        List list = (List) zzmg.zze(obj, j);
        if (list instanceof zzjp) {
            objUnmodifiableList = ((zzjp) list).h_();
        } else {
            if (zza.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof zzkv) && (list instanceof zzjf)) {
                zzjf zzjfVar = (zzjf) list;
                if (zzjfVar.zzc()) {
                    zzjfVar.i_();
                    return;
                }
                return;
            }
            objUnmodifiableList = Collections.unmodifiableList(list);
        }
        zzmg.zza(obj, j, objUnmodifiableList);
    }

    private zzjr() {
        super();
    }

    private static <L> List<L> zza(Object obj, long j, int i) {
        Object obj2;
        List<L> listZza;
        List<L> listZzc = zzc(obj, j);
        if (listZzc.isEmpty()) {
            if (listZzc instanceof zzjp) {
                listZza = new zzjq(i);
            } else {
                listZza = ((listZzc instanceof zzkv) && (listZzc instanceof zzjf)) ? ((zzjf) listZzc).zza(i) : new ArrayList<>(i);
            }
            zzmg.zza(obj, j, listZza);
            return listZza;
        }
        if (zza.isAssignableFrom(listZzc.getClass())) {
            ArrayList arrayList = new ArrayList(listZzc.size() + i);
            arrayList.addAll(listZzc);
            zzmg.zza(obj, j, arrayList);
            obj2 = arrayList;
        } else {
            if (!(listZzc instanceof zzmb)) {
                if (!(listZzc instanceof zzkv) || !(listZzc instanceof zzjf)) {
                    return listZzc;
                }
                zzjf zzjfVar = (zzjf) listZzc;
                if (zzjfVar.zzc()) {
                    return listZzc;
                }
                zzjf zzjfVarZza = zzjfVar.zza(listZzc.size() + i);
                zzmg.zza(obj, j, zzjfVarZza);
                return zzjfVarZza;
            }
            zzjq zzjqVar = new zzjq(listZzc.size() + i);
            zzjqVar.addAll((zzmb) listZzc);
            zzmg.zza(obj, j, zzjqVar);
            obj2 = zzjqVar;
        }
        return (List<L>) obj2;
    }

    @Override // com.google.android.gms.internal.measurement.zzjs
    public final <E> void zza(Object obj, Object obj2, long j) {
        List listZzc = zzc(obj2, j);
        List listZza = zza(obj, j, listZzc.size());
        int size = listZza.size();
        int size2 = listZzc.size();
        if (size > 0 && size2 > 0) {
            listZza.addAll(listZzc);
        }
        if (size > 0) {
            listZzc = listZza;
        }
        zzmg.zza(obj, j, listZzc);
    }
}
