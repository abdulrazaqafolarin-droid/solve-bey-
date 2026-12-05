package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.5.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
final class zzjx implements zzle {
    private static final zzkk zza = new zzka();
    private final zzkk zzb;

    public zzjx() {
        this(new zzkc(zziy.zza(), zza()));
    }

    private static zzkk zza() {
        try {
            return (zzkk) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            return zza;
        }
    }

    private zzjx(zzkk zzkkVar) {
        this.zzb = (zzkk) zziz.zza(zzkkVar, "messageInfoFactory");
    }

    @Override // com.google.android.gms.internal.measurement.zzle
    public final <T> zzlb<T> zza(Class<T> cls) {
        zzld.zza((Class<?>) cls);
        zzkh zzkhVarZza = this.zzb.zza(cls);
        if (zzkhVarZza.zzc()) {
            if (zzix.class.isAssignableFrom(cls)) {
                return zzkp.zza(zzld.zzb(), zzin.zzb(), zzkhVarZza.zza());
            }
            return zzkp.zza(zzld.zza(), zzin.zza(), zzkhVarZza.zza());
        }
        if (zzix.class.isAssignableFrom(cls)) {
            if (zza(zzkhVarZza)) {
                return zzkn.zza(cls, zzkhVarZza, zzkt.zzb(), zzjs.zzb(), zzld.zzb(), zzin.zzb(), zzki.zzb());
            }
            return zzkn.zza(cls, zzkhVarZza, zzkt.zzb(), zzjs.zzb(), zzld.zzb(), (zzim<?>) null, zzki.zzb());
        }
        if (zza(zzkhVarZza)) {
            return zzkn.zza(cls, zzkhVarZza, zzkt.zza(), zzjs.zza(), zzld.zza(), zzin.zza(), zzki.zza());
        }
        return zzkn.zza(cls, zzkhVarZza, zzkt.zza(), zzjs.zza(), zzld.zza(), (zzim<?>) null, zzki.zza());
    }

    private static boolean zza(zzkh zzkhVar) {
        return zzjz.zza[zzkhVar.zzb().ordinal()] != 1;
    }
}
