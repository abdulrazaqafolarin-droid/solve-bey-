package com.google.android.gms.internal.play_billing;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.1.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
final class zzex {
    private static final zzex zzd = new zzex(true);
    final zzhb zza = new zzgw();
    boolean zzb;
    boolean zzc;

    private zzex() {
    }

    public static int zza(zzhq zzhqVar, int i, Object obj) {
        int iZzz = zzen.zzz(i << 3);
        if (zzhqVar == zzhq.zzj) {
            iZzz += iZzz;
        }
        return iZzz + zzb(zzhqVar, obj);
    }

    public static int zzb(zzhq zzhqVar, Object obj) {
        int iZze;
        int iZzz;
        zzhq zzhqVar2 = zzhq.zza;
        zzhr zzhrVar = zzhr.INT;
        switch (zzhqVar.ordinal()) {
            case 0:
                ((Double) obj).doubleValue();
                int i = zzen.zzb;
                return 8;
            case 1:
                ((Float) obj).floatValue();
                int i2 = zzen.zzb;
                return 4;
            case 2:
                return zzen.zzA(((Long) obj).longValue());
            case 3:
                return zzen.zzA(((Long) obj).longValue());
            case 4:
                return zzen.zzA(((Integer) obj).intValue());
            case 5:
                ((Long) obj).longValue();
                int i3 = zzen.zzb;
                return 8;
            case 6:
                ((Integer) obj).intValue();
                int i4 = zzen.zzb;
                return 4;
            case 7:
                ((Boolean) obj).booleanValue();
                int i5 = zzen.zzb;
                return 1;
            case 8:
                if (!(obj instanceof zzeg)) {
                    return zzen.zzy((String) obj);
                }
                int i6 = zzen.zzb;
                iZze = ((zzeg) obj).zze();
                iZzz = zzen.zzz(iZze);
                break;
                break;
            case 9:
                return ((zzgj) obj).zzl();
            case 10:
                if (!(obj instanceof zzft)) {
                    return zzen.zzx((zzgj) obj);
                }
                iZze = ((zzft) obj).zza();
                iZzz = zzen.zzz(iZze);
                break;
                break;
            case 11:
                if (!(obj instanceof zzeg)) {
                    int i7 = zzen.zzb;
                    iZze = ((byte[]) obj).length;
                    iZzz = zzen.zzz(iZze);
                } else {
                    int i8 = zzen.zzb;
                    iZze = ((zzeg) obj).zze();
                    iZzz = zzen.zzz(iZze);
                }
                break;
            case 12:
                return zzen.zzz(((Integer) obj).intValue());
            case 13:
                return obj instanceof zzfi ? zzen.zzA(((zzfi) obj).zza()) : zzen.zzA(((Integer) obj).intValue());
            case 14:
                ((Integer) obj).intValue();
                int i9 = zzen.zzb;
                return 4;
            case 15:
                ((Long) obj).longValue();
                int i10 = zzen.zzb;
                return 8;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                return zzen.zzz((iIntValue >> 31) ^ (iIntValue + iIntValue));
            case 17:
                long jLongValue = ((Long) obj).longValue();
                return zzen.zzA((jLongValue >> 63) ^ (jLongValue + jLongValue));
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
        return iZzz + iZze;
    }

    public static int zzc(zzew zzewVar, Object obj) {
        zzhq zzhqVarZzb = zzewVar.zzb();
        int iZza = zzewVar.zza();
        if (!zzewVar.zze()) {
            return zza(zzhqVarZzb, iZza, obj);
        }
        List list = (List) obj;
        int size = list.size();
        int i = 0;
        if (!zzewVar.zzd()) {
            int iZza2 = 0;
            while (i < size) {
                iZza2 += zza(zzhqVarZzb, iZza, list.get(i));
                i++;
            }
            return iZza2;
        }
        if (list.isEmpty()) {
            return 0;
        }
        int iZzb = 0;
        while (i < size) {
            iZzb += zzb(zzhqVarZzb, list.get(i));
            i++;
        }
        return zzen.zzz(iZza << 3) + iZzb + zzen.zzz(iZzb);
    }

    public static zzex zze() {
        return zzd;
    }

    private static boolean zzj(Map.Entry entry) {
        zzew zzewVar = (zzew) entry.getKey();
        if (zzewVar.zzc() != zzhr.MESSAGE) {
            return true;
        }
        if (!zzewVar.zze()) {
            return zzk(entry.getValue());
        }
        List list = (List) entry.getValue();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (!zzk(list.get(i))) {
                return false;
            }
        }
        return true;
    }

    private static boolean zzk(Object obj) {
        if (obj instanceof zzgk) {
            return ((zzgk) obj).zzm();
        }
        if (obj instanceof zzft) {
            return true;
        }
        throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
    }

    private static final int zzl(Map.Entry entry) {
        int i;
        int iZzz;
        int iZzz2;
        zzew zzewVar = (zzew) entry.getKey();
        Object value = entry.getValue();
        if (zzewVar.zzc() != zzhr.MESSAGE || zzewVar.zze() || zzewVar.zzd()) {
            return zzc(zzewVar, value);
        }
        if (value instanceof zzft) {
            int iZza = ((zzew) entry.getKey()).zza();
            int iZzz3 = zzen.zzz(8);
            i = iZzz3 + iZzz3;
            iZzz = zzen.zzz(16) + zzen.zzz(iZza);
            int iZzz4 = zzen.zzz(24);
            int iZza2 = ((zzft) value).zza();
            iZzz2 = iZzz4 + zzen.zzz(iZza2) + iZza2;
        } else {
            int iZza3 = ((zzew) entry.getKey()).zza();
            int iZzz5 = zzen.zzz(8);
            i = iZzz5 + iZzz5;
            iZzz = zzen.zzz(16) + zzen.zzz(iZza3);
            iZzz2 = zzen.zzz(24) + zzen.zzx((zzgj) value);
        }
        return i + iZzz + iZzz2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:32:? A[RETURN, SYNTHETIC] */
    private static final void zzm(zzew zzewVar, Object obj) {
        boolean z;
        zzewVar.zzb();
        byte[] bArr = zzfm.zzb;
        obj.getClass();
        zzhq zzhqVar = zzhq.zza;
        zzhr zzhrVar = zzhr.INT;
        switch (r0.zza()) {
            case INT:
                z = obj instanceof Integer;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzewVar.zza()), zzewVar.zzb().zza(), obj.getClass().getName()));
            case LONG:
                z = obj instanceof Long;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzewVar.zza()), zzewVar.zzb().zza(), obj.getClass().getName()));
            case FLOAT:
                z = obj instanceof Float;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzewVar.zza()), zzewVar.zzb().zza(), obj.getClass().getName()));
            case DOUBLE:
                z = obj instanceof Double;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzewVar.zza()), zzewVar.zzb().zza(), obj.getClass().getName()));
            case BOOLEAN:
                z = obj instanceof Boolean;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzewVar.zza()), zzewVar.zzb().zza(), obj.getClass().getName()));
            case STRING:
                z = obj instanceof String;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzewVar.zza()), zzewVar.zzb().zza(), obj.getClass().getName()));
            case BYTE_STRING:
                if ((obj instanceof zzeg) || (obj instanceof byte[])) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzewVar.zza()), zzewVar.zzb().zza(), obj.getClass().getName()));
            case ENUM:
                if ((obj instanceof Integer) || (obj instanceof zzfi)) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzewVar.zza()), zzewVar.zzb().zza(), obj.getClass().getName()));
            case MESSAGE:
                if ((obj instanceof zzgj) || (obj instanceof zzft)) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzewVar.zza()), zzewVar.zzb().zza(), obj.getClass().getName()));
            default:
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzewVar.zza()), zzewVar.zzb().zza(), obj.getClass().getName()));
        }
    }

    public final /* bridge */ /* synthetic */ Object clone() throws CloneNotSupportedException {
        zzex zzexVar = new zzex();
        zzhb zzhbVar = this.zza;
        int iZzc = zzhbVar.zzc();
        for (int i = 0; i < iZzc; i++) {
            Map.Entry entryZzg = zzhbVar.zzg(i);
            zzexVar.zzh((zzew) ((zzgx) entryZzg).zza(), entryZzg.getValue());
        }
        for (Map.Entry entry : zzhbVar.zzd()) {
            zzexVar.zzh((zzew) entry.getKey(), entry.getValue());
        }
        zzexVar.zzc = this.zzc;
        return zzexVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzex) {
            return this.zza.equals(((zzex) obj).zza);
        }
        return false;
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final int zzd() {
        zzhb zzhbVar = this.zza;
        int iZzc = zzhbVar.zzc();
        int iZzl = 0;
        for (int i = 0; i < iZzc; i++) {
            iZzl += zzl(zzhbVar.zzg(i));
        }
        Iterator it = zzhbVar.zzd().iterator();
        while (it.hasNext()) {
            iZzl += zzl((Map.Entry) it.next());
        }
        return iZzl;
    }

    public final Iterator zzf() {
        zzhb zzhbVar = this.zza;
        if (zzhbVar.isEmpty()) {
            return Collections.emptyIterator();
        }
        return this.zzc ? new zzfr(zzhbVar.entrySet().iterator()) : zzhbVar.entrySet().iterator();
    }

    public final void zzg() {
        if (this.zzb) {
            return;
        }
        zzhb zzhbVar = this.zza;
        int iZzc = zzhbVar.zzc();
        for (int i = 0; i < iZzc; i++) {
            Object value = zzhbVar.zzg(i).getValue();
            if (value instanceof zzfg) {
                ((zzfg) value).zzx();
            }
        }
        Iterator it = zzhbVar.zzd().iterator();
        while (it.hasNext()) {
            Object value2 = ((Map.Entry) it.next()).getValue();
            if (value2 instanceof zzfg) {
                ((zzfg) value2).zzx();
            }
        }
        zzhbVar.zza();
        this.zzb = true;
    }

    public final void zzh(zzew zzewVar, Object obj) {
        if (!zzewVar.zze()) {
            zzm(zzewVar, obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            List list = (List) obj;
            int size = list.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i = 0; i < size; i++) {
                Object obj2 = list.get(i);
                zzm(zzewVar, obj2);
                arrayList.add(obj2);
            }
            obj = arrayList;
        }
        if (obj instanceof zzft) {
            this.zzc = true;
        }
        this.zza.put(zzewVar, obj);
    }

    public final boolean zzi() {
        zzhb zzhbVar = this.zza;
        int iZzc = zzhbVar.zzc();
        for (int i = 0; i < iZzc; i++) {
            if (!zzj(zzhbVar.zzg(i))) {
                return false;
            }
        }
        Iterator it = zzhbVar.zzd().iterator();
        while (it.hasNext()) {
            if (!zzj((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    private zzex(boolean z) {
        zzg();
        zzg();
    }
}
