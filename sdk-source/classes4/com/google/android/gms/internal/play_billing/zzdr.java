package com.google.android.gms.internal.play_billing;

import com.google.android.gms.internal.play_billing.zzdq;
import com.google.android.gms.internal.play_billing.zzdr;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.1.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public abstract class zzdr<MessageType extends zzdr<MessageType, BuilderType>, BuilderType extends zzdq<MessageType, BuilderType>> implements zzgj {
    protected transient int zza = 0;

    public static void zzi(Iterable iterable, List list) {
        byte[] bArr = zzfm.zzb;
        int size = ((Collection) iterable).size();
        if (list instanceof ArrayList) {
            ((ArrayList) list).ensureCapacity(list.size() + size);
        } else if (list instanceof zzgr) {
            ((zzgr) list).zzf(list.size() + size);
        }
        int size2 = list.size();
        List list2 = (List) iterable;
        int size3 = list2.size();
        for (int i = 0; i < size3; i++) {
            Object obj = list2.get(i);
            if (obj == null) {
                String str = "Element at index " + (list.size() - size2) + " is null.";
                int size4 = list.size();
                while (true) {
                    size4--;
                    if (size4 < size2) {
                        throw new NullPointerException(str);
                    }
                    list.remove(size4);
                }
            } else {
                list.add(obj);
            }
        }
    }

    public final byte[] zzQ() {
        try {
            int iZzl = zzl();
            byte[] bArr = new byte[iZzl];
            int i = zzen.zzb;
            zzek zzekVar = new zzek(bArr, 0, iZzl);
            zzB(zzekVar);
            zzekVar.zzB();
            return bArr;
        } catch (IOException e) {
            throw new RuntimeException("Serializing " + getClass().getName() + " to a byte array threw an IOException (should never happen).", e);
        }
    }

    public int zzg(zzgt zzgtVar) {
        throw null;
    }

    @Override // com.google.android.gms.internal.play_billing.zzgj
    public final zzeg zzh() {
        try {
            int iZzl = zzl();
            zzeg zzegVar = zzeg.zza;
            byte[] bArr = new byte[iZzl];
            int i = zzen.zzb;
            zzek zzekVar = new zzek(bArr, 0, iZzl);
            zzB(zzekVar);
            return zzec.zza(zzekVar, bArr);
        } catch (IOException e) {
            throw new RuntimeException("Serializing " + getClass().getName() + " to a ByteString threw an IOException (should never happen).", e);
        }
    }
}
