package com.google.android.gms.internal.p002firebaseauthapi;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@22.3.1 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
final class zzale {
    private static final Class<?> zza = zzd();
    private static final zzamb<?, ?> zzb = zzc();
    private static final zzamb<?, ?> zzc = new zzamd();

    public static int zza(int i, List<?> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * zzaii.zza(i, true);
    }

    public static int zzb(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzb(list) + (size * zzaii.zzg(i));
    }

    public static int zzc(int i, List<?> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * zzaii.zzb(i, 0);
    }

    public static int zzd(int i, List<?> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * zzaii.zza(i, 0L);
    }

    public static int zze(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zze(list) + (size * zzaii.zzg(i));
    }

    public static int zzf(int i, List<Long> list, boolean z) {
        if (list.size() == 0) {
            return 0;
        }
        return zzf(list) + (list.size() * zzaii.zzg(i));
    }

    public static int zzg(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzg(list) + (size * zzaii.zzg(i));
    }

    public static int zzh(int i, List<Long> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzh(list) + (size * zzaii.zzg(i));
    }

    public static int zzi(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzi(list) + (size * zzaii.zzg(i));
    }

    public static int zzj(int i, List<Long> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzj(list) + (size * zzaii.zzg(i));
    }

    public static void zzk(int i, List<Integer> list, zzanb zzanbVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzanbVar.zzk(i, list, z);
    }

    public static void zzl(int i, List<Long> list, zzanb zzanbVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzanbVar.zzl(i, list, z);
    }

    public static void zzm(int i, List<Integer> list, zzanb zzanbVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzanbVar.zzm(i, list, z);
    }

    public static void zzn(int i, List<Long> list, zzanb zzanbVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzanbVar.zzn(i, list, z);
    }

    public static int zza(List<?> list) {
        return list.size();
    }

    public static int zzc(List<?> list) {
        return list.size() << 2;
    }

    public static int zzd(List<?> list) {
        return list.size() << 3;
    }

    public static int zza(int i, List<zzahm> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZzg = size * zzaii.zzg(i);
        for (int i2 = 0; i2 < list.size(); i2++) {
            iZzg += zzaii.zza(list.get(i2));
        }
        return iZzg;
    }

    public static int zzb(List<Integer> list) {
        int iZza;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzajd) {
            zzajd zzajdVar = (zzajd) list;
            iZza = 0;
            while (i < size) {
                iZza += zzaii.zza(zzajdVar.zzb(i));
                i++;
            }
        } else {
            iZza = 0;
            while (i < size) {
                iZza += zzaii.zza(list.get(i).intValue());
                i++;
            }
        }
        return iZza;
    }

    private static zzamb<?, ?> zzc() {
        try {
            Class<?> clsZze = zze();
            if (clsZze == null) {
                return null;
            }
            return (zzamb) clsZze.getConstructor(null).newInstance(null);
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Class<?> zzd() {
        try {
            return Class.forName("com.google.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            return null;
        }
    }

    public static int zze(List<Integer> list) {
        int iZzc;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzajd) {
            zzajd zzajdVar = (zzajd) list;
            iZzc = 0;
            while (i < size) {
                iZzc += zzaii.zzc(zzajdVar.zzb(i));
                i++;
            }
        } else {
            iZzc = 0;
            while (i < size) {
                iZzc += zzaii.zzc(list.get(i).intValue());
                i++;
            }
        }
        return iZzc;
    }

    public static int zzf(List<Long> list) {
        int iZzb;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzajz) {
            zzajz zzajzVar = (zzajz) list;
            iZzb = 0;
            while (i < size) {
                iZzb += zzaii.zzb(zzajzVar.zzb(i));
                i++;
            }
        } else {
            iZzb = 0;
            while (i < size) {
                iZzb += zzaii.zzb(list.get(i).longValue());
                i++;
            }
        }
        return iZzb;
    }

    public static int zzg(List<Integer> list) {
        int iZzf;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzajd) {
            zzajd zzajdVar = (zzajd) list;
            iZzf = 0;
            while (i < size) {
                iZzf += zzaii.zzf(zzajdVar.zzb(i));
                i++;
            }
        } else {
            iZzf = 0;
            while (i < size) {
                iZzf += zzaii.zzf(list.get(i).intValue());
                i++;
            }
        }
        return iZzf;
    }

    public static int zzh(List<Long> list) {
        int iZzd;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzajz) {
            zzajz zzajzVar = (zzajz) list;
            iZzd = 0;
            while (i < size) {
                iZzd += zzaii.zzd(zzajzVar.zzb(i));
                i++;
            }
        } else {
            iZzd = 0;
            while (i < size) {
                iZzd += zzaii.zzd(list.get(i).longValue());
                i++;
            }
        }
        return iZzd;
    }

    public static int zzi(List<Integer> list) {
        int iZzh;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzajd) {
            zzajd zzajdVar = (zzajd) list;
            iZzh = 0;
            while (i < size) {
                iZzh += zzaii.zzh(zzajdVar.zzb(i));
                i++;
            }
        } else {
            iZzh = 0;
            while (i < size) {
                iZzh += zzaii.zzh(list.get(i).intValue());
                i++;
            }
        }
        return iZzh;
    }

    public static int zzj(List<Long> list) {
        int iZze;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzajz) {
            zzajz zzajzVar = (zzajz) list;
            iZze = 0;
            while (i < size) {
                iZze += zzaii.zze(zzajzVar.zzb(i));
                i++;
            }
        } else {
            iZze = 0;
            while (i < size) {
                iZze += zzaii.zze(list.get(i).longValue());
                i++;
            }
        }
        return iZze;
    }

    public static void zzd(int i, List<Integer> list, zzanb zzanbVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzanbVar.zzd(i, list, z);
    }

    public static void zzc(int i, List<Integer> list, zzanb zzanbVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzanbVar.zzc(i, list, z);
    }

    public static int zza(int i, List<zzakk> list, zzalc zzalcVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZza = 0;
        for (int i2 = 0; i2 < size; i2++) {
            iZza += zzaii.zza(i, list.get(i2), zzalcVar);
        }
        return iZza;
    }

    public static int zzb(int i, List<?> list, zzalc zzalcVar) {
        int iZza;
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZzg = zzaii.zzg(i) * size;
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = list.get(i2);
            if (obj instanceof zzajo) {
                iZza = zzaii.zza((zzajo) obj);
            } else {
                iZza = zzaii.zza((zzakk) obj, zzalcVar);
            }
            iZzg += iZza;
        }
        return iZzg;
    }

    private static Class<?> zze() {
        try {
            return Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void zzf(int i, List<Float> list, zzanb zzanbVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzanbVar.zzf(i, list, z);
    }

    public static void zzg(int i, List<Integer> list, zzanb zzanbVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzanbVar.zzg(i, list, z);
    }

    public static void zzh(int i, List<Long> list, zzanb zzanbVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzanbVar.zzh(i, list, z);
    }

    public static void zzi(int i, List<Integer> list, zzanb zzanbVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzanbVar.zzi(i, list, z);
    }

    public static void zzj(int i, List<Long> list, zzanb zzanbVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzanbVar.zzj(i, list, z);
    }

    public static int zza(int i, Object obj, zzalc zzalcVar) {
        if (obj instanceof zzajo) {
            return zzaii.zzb(i, (zzajo) obj);
        }
        return zzaii.zzb(i, (zzakk) obj, zzalcVar);
    }

    public static void zze(int i, List<Long> list, zzanb zzanbVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzanbVar.zze(i, list, z);
    }

    public static zzamb<?, ?> zza() {
        return zzb;
    }

    public static <UT, UB> UB zza(Object obj, int i, List<Integer> list, zzajh zzajhVar, UB ub, zzamb<UT, UB> zzambVar) {
        if (zzajhVar == null) {
            return ub;
        }
        if (list instanceof RandomAccess) {
            int size = list.size();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                Integer num = list.get(i3);
                int iIntValue = num.intValue();
                if (zzajhVar.zza(iIntValue)) {
                    if (i3 != i2) {
                        list.set(i2, num);
                    }
                    i2++;
                } else {
                    ub = (UB) zza(obj, i, iIntValue, ub, zzambVar);
                }
            }
            if (i2 != size) {
                list.subList(i2, size).clear();
            }
        } else {
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                int iIntValue2 = it.next().intValue();
                if (!zzajhVar.zza(iIntValue2)) {
                    ub = (UB) zza(obj, i, iIntValue2, ub, zzambVar);
                    it.remove();
                }
            }
        }
        return ub;
    }

    public static int zzb(int i, List<?> list) {
        int iZza;
        int iZza2;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        int iZzg = zzaii.zzg(i) * size;
        if (list instanceof zzajq) {
            zzajq zzajqVar = (zzajq) list;
            while (i2 < size) {
                Object objZzb = zzajqVar.zzb(i2);
                if (objZzb instanceof zzahm) {
                    iZza2 = zzaii.zza((zzahm) objZzb);
                } else {
                    iZza2 = zzaii.zza((String) objZzb);
                }
                iZzg += iZza2;
                i2++;
            }
        } else {
            while (i2 < size) {
                Object obj = list.get(i2);
                if (obj instanceof zzahm) {
                    iZza = zzaii.zza((zzahm) obj);
                } else {
                    iZza = zzaii.zza((String) obj);
                }
                iZzg += iZza;
                i2++;
            }
        }
        return iZzg;
    }

    public static <UT, UB> UB zza(Object obj, int i, int i2, UB ub, zzamb<UT, UB> zzambVar) {
        if (ub == null) {
            ub = zzambVar.zzc(obj);
        }
        zzambVar.zzb(ub, i, i2);
        return ub;
    }

    public static zzamb<?, ?> zzb() {
        return zzc;
    }

    public static <T, FT extends zzaiu<FT>> void zza(zzair<FT> zzairVar, T t, T t2) {
        zzais<T> zzaisVarZza = zzairVar.zza(t2);
        if (zzaisVarZza.zza.isEmpty()) {
            return;
        }
        zzairVar.zzb(t).zza((zzais) zzaisVarZza);
    }

    public static void zzb(int i, List<Double> list, zzanb zzanbVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzanbVar.zzb(i, list, z);
    }

    public static void zzb(int i, List<?> list, zzanb zzanbVar, zzalc zzalcVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzanbVar.zzb(i, list, zzalcVar);
    }

    public static <T> void zza(zzakh zzakhVar, T t, T t2, long j) {
        zzamh.zza(t, j, zzakhVar.zza(zzamh.zze(t, j), zzamh.zze(t2, j)));
    }

    public static void zzb(int i, List<String> list, zzanb zzanbVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzanbVar.zzb(i, list);
    }

    public static <T, UT, UB> void zza(zzamb<UT, UB> zzambVar, T t, T t2) {
        zzambVar.zzc(t, zzambVar.zza(zzambVar.zzd(t), zzambVar.zzd(t2)));
    }

    public static void zza(Class<?> cls) {
        Class<?> cls2;
        if (!zzaja.class.isAssignableFrom(cls) && (cls2 = zza) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
    }

    public static void zza(int i, List<Boolean> list, zzanb zzanbVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzanbVar.zza(i, list, z);
    }

    public static void zza(int i, List<zzahm> list, zzanb zzanbVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzanbVar.zza(i, list);
    }

    public static void zza(int i, List<?> list, zzanb zzanbVar, zzalc zzalcVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzanbVar.zza(i, list, zzalcVar);
    }

    public static boolean zza(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }
}
