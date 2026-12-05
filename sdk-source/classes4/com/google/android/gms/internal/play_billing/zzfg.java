package com.google.android.gms.internal.play_billing;

import com.google.android.gms.common.api.Api;
import com.google.android.gms.internal.play_billing.zzfc;
import com.google.android.gms.internal.play_billing.zzfg;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.1.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public abstract class zzfg<MessageType extends zzfg<MessageType, BuilderType>, BuilderType extends zzfc<MessageType, BuilderType>> extends zzdr<MessageType, BuilderType> {
    private static final Map zzb = new ConcurrentHashMap();
    private int zzd = -1;
    protected zzhg zzc = zzhg.zzc();

    private final int zza(zzgt zzgtVar) {
        return zzgq.zza().zzb(getClass()).zza(this);
    }

    private static zzfg zzb(zzfg zzfgVar, byte[] bArr, int i, int i2, zzes zzesVar) throws zzfo {
        if (i2 == 0) {
            return zzfgVar;
        }
        zzfg zzfgVarZzq = zzfgVar.zzq();
        try {
            zzgt zzgtVarZzb = zzgq.zza().zzb(zzfgVarZzq.getClass());
            zzgtVarZzb.zzh(zzfgVarZzq, bArr, 0, i2, new zzdu(zzesVar));
            zzgtVarZzb.zzf(zzfgVarZzq);
            return zzfgVarZzq;
        } catch (zzfo e) {
            throw e;
        } catch (zzhe e2) {
            throw e2.zza();
        } catch (IOException e3) {
            if (e3.getCause() instanceof zzfo) {
                throw ((zzfo) e3.getCause());
            }
            throw new zzfo(e3);
        } catch (IndexOutOfBoundsException unused) {
            throw new zzfo("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean zzc(zzfg zzfgVar, boolean z) {
        byte bByteValue = ((Byte) zzfgVar.zze(1, null, null)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zZzk = zzgq.zza().zzb(zzfgVar.getClass()).zzk(zzfgVar);
        if (z) {
            zzfgVar.zze(2, true != zZzk ? null : zzfgVar, null);
        }
        return zZzk;
    }

    public static zzfg zzp(Class cls) {
        Map map = zzb;
        zzfg zzfgVar = (zzfg) map.get(cls);
        if (zzfgVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                zzfgVar = (zzfg) map.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (zzfgVar == null) {
            zzfgVar = (zzfg) ((zzfg) zzhm.zze(cls)).zze(6, null, null);
            if (zzfgVar == null) {
                throw new IllegalStateException();
            }
            map.put(cls, zzfgVar);
        }
        return zzfgVar;
    }

    public static zzfg zzr(zzfg zzfgVar, byte[] bArr, zzes zzesVar) throws zzfo {
        zzfg zzfgVarZzb = zzb(zzfgVar, bArr, 0, bArr.length, zzesVar);
        if (zzfgVarZzb == null || zzc(zzfgVarZzb, true)) {
            return zzfgVarZzb;
        }
        throw new zzhe(zzfgVarZzb).zza();
    }

    public static zzfk zzs() {
        return zzfh.zzf();
    }

    public static zzfl zzt() {
        return zzgr.zze();
    }

    public static Object zzv(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e);
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    public static Object zzw(zzgj zzgjVar, String str, Object[] objArr) {
        return new zzgs(zzgjVar, str, objArr);
    }

    public static void zzz(Class cls, zzfg zzfgVar) {
        zzfgVar.zzy();
        zzb.put(cls, zzfgVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return zzgq.zza().zzb(getClass()).zzj(this, (zzfg) obj);
    }

    public final int hashCode() {
        if (zzD()) {
            return zzk();
        }
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        int iZzk = zzk();
        this.zza = iZzk;
        return iZzk;
    }

    public final String toString() {
        return zzgl.zza(this, super.toString());
    }

    public final void zzA(int i) {
        this.zzd = (this.zzd & Integer.MIN_VALUE) | Api.BaseClientBuilder.API_PRIORITY_OTHER;
    }

    @Override // com.google.android.gms.internal.play_billing.zzgj
    public final void zzB(zzen zzenVar) throws IOException {
        zzgq.zza().zzb(getClass()).zzi(this, zzeo.zza(zzenVar));
    }

    public final boolean zzD() {
        return (this.zzd & Integer.MIN_VALUE) != 0;
    }

    public abstract Object zze(int i, Object obj, Object obj2);

    @Override // com.google.android.gms.internal.play_billing.zzdr
    public final int zzg(zzgt zzgtVar) {
        if (zzD()) {
            int iZza = zzgtVar.zza(this);
            if (iZza >= 0) {
                return iZza;
            }
            throw new IllegalStateException("serialized size must be non-negative, was " + iZza);
        }
        int i = this.zzd & Api.BaseClientBuilder.API_PRIORITY_OTHER;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int iZza2 = zzgtVar.zza(this);
        if (iZza2 >= 0) {
            this.zzd = (this.zzd & Integer.MIN_VALUE) | iZza2;
            return iZza2;
        }
        throw new IllegalStateException("serialized size must be non-negative, was " + iZza2);
    }

    @Override // com.google.android.gms.internal.play_billing.zzgk
    public final /* synthetic */ zzgj zzj() {
        return (zzfg) zze(6, null, null);
    }

    public final int zzk() {
        return zzgq.zza().zzb(getClass()).zzb(this);
    }

    @Override // com.google.android.gms.internal.play_billing.zzgj
    public final int zzl() {
        int iZza;
        if (zzD()) {
            iZza = zza(null);
            if (iZza < 0) {
                throw new IllegalStateException("serialized size must be non-negative, was " + iZza);
            }
        } else {
            iZza = this.zzd & Api.BaseClientBuilder.API_PRIORITY_OTHER;
            if (iZza == Integer.MAX_VALUE) {
                iZza = zza(null);
                if (iZza < 0) {
                    throw new IllegalStateException("serialized size must be non-negative, was " + iZza);
                }
                this.zzd = (this.zzd & Integer.MIN_VALUE) | iZza;
            }
        }
        return iZza;
    }

    @Override // com.google.android.gms.internal.play_billing.zzgk
    public final boolean zzm() {
        return zzc(this, true);
    }

    public final zzfc zzn() {
        return (zzfc) zze(5, null, null);
    }

    public final zzfc zzo() {
        zzfc zzfcVar = (zzfc) zze(5, null, null);
        zzfcVar.zzf(this);
        return zzfcVar;
    }

    public final zzfg zzq() {
        return (zzfg) zze(4, null, null);
    }

    @Override // com.google.android.gms.internal.play_billing.zzgj
    public final /* synthetic */ zzgi zzu() {
        return (zzfc) zze(5, null, null);
    }

    public final void zzx() {
        zzgq.zza().zzb(getClass()).zzf(this);
        zzy();
    }

    public final void zzy() {
        this.zzd &= Api.BaseClientBuilder.API_PRIORITY_OTHER;
    }
}
