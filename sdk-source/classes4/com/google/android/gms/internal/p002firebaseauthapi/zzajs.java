package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@22.3.1 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
final class zzajs extends zzajt {
    private static final Class<?> zza = Collections.unmodifiableList(Collections.emptyList()).getClass();

    private static <E> List<E> zzc(Object obj, long j) {
        return (List) zzamh.zze(obj, j);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajt
    public final <L> List<L> zza(Object obj, long j) {
        return zza(obj, j, 10);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajt
    public final void zzb(Object obj, long j) {
        Object objUnmodifiableList;
        List list = (List) zzamh.zze(obj, j);
        if (list instanceof zzajq) {
            objUnmodifiableList = ((zzajq) list).a_();
        } else {
            if (zza.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof zzakw) && (list instanceof zzajg)) {
                zzajg zzajgVar = (zzajg) list;
                if (zzajgVar.zzc()) {
                    zzajgVar.b_();
                    return;
                }
                return;
            }
            objUnmodifiableList = Collections.unmodifiableList(list);
        }
        zzamh.zza(obj, j, objUnmodifiableList);
    }

    private zzajs() {
        super();
    }

    private static <L> List<L> zza(Object obj, long j, int i) {
        Object obj2;
        List<L> listZza;
        List<L> listZzc = zzc(obj, j);
        if (listZzc.isEmpty()) {
            if (listZzc instanceof zzajq) {
                listZza = new zzajr(i);
            } else {
                listZza = ((listZzc instanceof zzakw) && (listZzc instanceof zzajg)) ? ((zzajg) listZzc).zza(i) : new ArrayList<>(i);
            }
            zzamh.zza(obj, j, listZza);
            return listZza;
        }
        if (zza.isAssignableFrom(listZzc.getClass())) {
            ArrayList arrayList = new ArrayList(listZzc.size() + i);
            arrayList.addAll(listZzc);
            zzamh.zza(obj, j, arrayList);
            obj2 = arrayList;
        } else {
            if (!(listZzc instanceof zzamg)) {
                if (!(listZzc instanceof zzakw) || !(listZzc instanceof zzajg)) {
                    return listZzc;
                }
                zzajg zzajgVar = (zzajg) listZzc;
                if (zzajgVar.zzc()) {
                    return listZzc;
                }
                zzajg zzajgVarZza = zzajgVar.zza(listZzc.size() + i);
                zzamh.zza(obj, j, zzajgVarZza);
                return zzajgVarZza;
            }
            zzajr zzajrVar = new zzajr(listZzc.size() + i);
            zzajrVar.addAll((zzamg) listZzc);
            zzamh.zza(obj, j, zzajrVar);
            obj2 = zzajrVar;
        }
        return (List<L>) obj2;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajt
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
        zzamh.zza(obj, j, listZzc);
    }
}
