package com.google.android.gms.internal.play_billing;

import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.1.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
final class zzgv {
    public static final /* synthetic */ int zza = 0;
    private static final zzhf zzb;

    static {
        int i = zzdt.zza;
        zzb = new zzhh();
    }

    public static void zzA(int i, List list, zzhs zzhsVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhsVar.zzA(i, list, z);
    }

    public static void zzB(int i, List list, zzhs zzhsVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhsVar.zzC(i, list, z);
    }

    public static void zzC(int i, List list, zzhs zzhsVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhsVar.zzE(i, list, z);
    }

    public static void zzD(int i, List list, zzhs zzhsVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhsVar.zzJ(i, list, z);
    }

    public static void zzE(int i, List list, zzhs zzhsVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhsVar.zzL(i, list, z);
    }

    public static boolean zzF(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    @Deprecated
    public static int zza(int i, zzgj zzgjVar, zzgt zzgtVar) {
        int iZzz = zzen.zzz(i << 3);
        return iZzz + iZzz + ((zzdr) zzgjVar).zzg(zzgtVar);
    }

    public static int zzb(List list) {
        int iZzA;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzfh) {
            zzfh zzfhVar = (zzfh) list;
            iZzA = 0;
            while (i < size) {
                iZzA += zzen.zzA(zzfhVar.zze(i));
                i++;
            }
        } else {
            iZzA = 0;
            while (i < size) {
                iZzA += zzen.zzA(((Integer) list.get(i)).intValue());
                i++;
            }
        }
        return iZzA;
    }

    public static int zzc(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (zzen.zzz(i << 3) + 4);
    }

    public static int zzd(List list) {
        return list.size() * 4;
    }

    public static int zze(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (zzen.zzz(i << 3) + 8);
    }

    public static int zzf(List list) {
        return list.size() * 8;
    }

    public static int zzg(List list) {
        int iZzA;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzfh) {
            zzfh zzfhVar = (zzfh) list;
            iZzA = 0;
            while (i < size) {
                iZzA += zzen.zzA(zzfhVar.zze(i));
                i++;
            }
        } else {
            iZzA = 0;
            while (i < size) {
                iZzA += zzen.zzA(((Integer) list.get(i)).intValue());
                i++;
            }
        }
        return iZzA;
    }

    public static int zzh(List list) {
        int iZzA;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzfy) {
            zzfy zzfyVar = (zzfy) list;
            iZzA = 0;
            while (i < size) {
                iZzA += zzen.zzA(zzfyVar.zze(i));
                i++;
            }
        } else {
            iZzA = 0;
            while (i < size) {
                iZzA += zzen.zzA(((Long) list.get(i)).longValue());
                i++;
            }
        }
        return iZzA;
    }

    public static int zzi(int i, Object obj, zzgt zzgtVar) {
        int iZzz;
        int iZzg;
        int iZzz2;
        int i2 = i << 3;
        if (obj instanceof zzfu) {
            iZzz = zzen.zzz(i2);
            iZzg = ((zzfu) obj).zza();
            iZzz2 = zzen.zzz(iZzg);
        } else {
            iZzz = zzen.zzz(i2);
            iZzg = ((zzdr) obj).zzg(zzgtVar);
            iZzz2 = zzen.zzz(iZzg);
        }
        return iZzz + iZzz2 + iZzg;
    }

    public static int zzj(List list) {
        int iZzz;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzfh) {
            zzfh zzfhVar = (zzfh) list;
            iZzz = 0;
            while (i < size) {
                int iZze = zzfhVar.zze(i);
                iZzz += zzen.zzz((iZze >> 31) ^ (iZze + iZze));
                i++;
            }
        } else {
            iZzz = 0;
            while (i < size) {
                int iIntValue = ((Integer) list.get(i)).intValue();
                iZzz += zzen.zzz((iIntValue >> 31) ^ (iIntValue + iIntValue));
                i++;
            }
        }
        return iZzz;
    }

    public static int zzk(List list) {
        int iZzA;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzfy) {
            zzfy zzfyVar = (zzfy) list;
            iZzA = 0;
            while (i < size) {
                long jZze = zzfyVar.zze(i);
                iZzA += zzen.zzA((jZze >> 63) ^ (jZze + jZze));
                i++;
            }
        } else {
            iZzA = 0;
            while (i < size) {
                long jLongValue = ((Long) list.get(i)).longValue();
                iZzA += zzen.zzA((jLongValue >> 63) ^ (jLongValue + jLongValue));
                i++;
            }
        }
        return iZzA;
    }

    public static int zzl(List list) {
        int iZzz;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzfh) {
            zzfh zzfhVar = (zzfh) list;
            iZzz = 0;
            while (i < size) {
                iZzz += zzen.zzz(zzfhVar.zze(i));
                i++;
            }
        } else {
            iZzz = 0;
            while (i < size) {
                iZzz += zzen.zzz(((Integer) list.get(i)).intValue());
                i++;
            }
        }
        return iZzz;
    }

    public static int zzm(List list) {
        int iZzA;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzfy) {
            zzfy zzfyVar = (zzfy) list;
            iZzA = 0;
            while (i < size) {
                iZzA += zzen.zzA(zzfyVar.zze(i));
                i++;
            }
        } else {
            iZzA = 0;
            while (i < size) {
                iZzA += zzen.zzA(((Long) list.get(i)).longValue());
                i++;
            }
        }
        return iZzA;
    }

    public static zzhf zzn() {
        return zzb;
    }

    public static Object zzo(Object obj, int i, int i2, Object obj2, zzhf zzhfVar) {
        if (obj2 == null) {
            obj2 = zzhfVar.zza(obj);
        }
        ((zzhg) obj2).zzj(i << 3, Long.valueOf(i2));
        return obj2;
    }

    public static void zzp(zzet zzetVar, Object obj, Object obj2) {
        if (((zzfd) obj2).zzb.zza.isEmpty()) {
            return;
        }
        throw null;
    }

    public static void zzq(zzhf zzhfVar, Object obj, Object obj2) {
        zzfg zzfgVar = (zzfg) obj;
        zzhg zzhgVarZze = zzfgVar.zzc;
        zzhg zzhgVar = ((zzfg) obj2).zzc;
        if (!zzhg.zzc().equals(zzhgVar)) {
            if (zzhg.zzc().equals(zzhgVarZze)) {
                zzhgVarZze = zzhg.zze(zzhgVarZze, zzhgVar);
            } else {
                zzhgVarZze.zzd(zzhgVar);
            }
        }
        zzfgVar.zzc = zzhgVarZze;
    }

    public static void zzr(int i, List list, zzhs zzhsVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhsVar.zzc(i, list, z);
    }

    public static void zzs(int i, List list, zzhs zzhsVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhsVar.zzg(i, list, z);
    }

    public static void zzt(int i, List list, zzhs zzhsVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhsVar.zzj(i, list, z);
    }

    public static void zzu(int i, List list, zzhs zzhsVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhsVar.zzl(i, list, z);
    }

    public static void zzv(int i, List list, zzhs zzhsVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhsVar.zzn(i, list, z);
    }

    public static void zzw(int i, List list, zzhs zzhsVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhsVar.zzp(i, list, z);
    }

    public static void zzx(int i, List list, zzhs zzhsVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhsVar.zzs(i, list, z);
    }

    public static void zzy(int i, List list, zzhs zzhsVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhsVar.zzu(i, list, z);
    }

    public static void zzz(int i, List list, zzhs zzhsVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhsVar.zzy(i, list, z);
    }
}
