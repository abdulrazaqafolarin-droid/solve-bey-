package com.google.android.gms.internal.p002firebaseauthapi;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@22.3.1 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzvw extends zzaja<zzvw, zza> implements zzakm {
    private static final zzvw zzc;
    private static volatile zzakx<zzvw> zzd;
    private int zze;
    private zzahm zzf = zzahm.zza;

    /* JADX INFO: compiled from: com.google.firebase:firebase-auth@@22.3.1 */
    public static final class zza extends zzaja.zzb<zzvw, zza> implements zzakm {
        private zza() {
            super(zzvw.zzc);
        }

        public final zza zza(zzahm zzahmVar) {
            zzh();
            ((zzvw) this.zza).zza(zzahmVar);
            return this;
        }

        public /* synthetic */ zza(zzvx zzvxVar) {
            this();
        }
    }

    static {
        zzvw zzvwVar = new zzvw();
        zzc = zzvwVar;
        zzaja.zza((Class<zzvw>) zzvw.class, zzvwVar);
    }

    private zzvw() {
    }

    public static zza zzb() {
        return zzc.zzl();
    }

    public static zzakx<zzvw> zze() {
        return (zzakx) zzc.zza(zzaja.zze.zzg, (Object) null, (Object) null);
    }

    public final int zza() {
        return this.zze;
    }

    public final zzahm zzd() {
        return this.zzf;
    }

    public static zzvw zza(zzahm zzahmVar, zzaip zzaipVar) throws zzajj {
        return (zzvw) zzaja.zza(zzc, zzahmVar, zzaipVar);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaja
    public final Object zza(int i, Object obj, Object obj2) {
        zzvx zzvxVar = null;
        switch (zzvx.zza[i - 1]) {
            case 1:
                return new zzvw();
            case 2:
                return new zza(zzvxVar);
            case 3:
                return zzaja.zza(zzc, "\u0000\u0002\u0000\u0000\u0001\u0003\u0002\u0000\u0000\u0000\u0001\u000b\u0003\n", new Object[]{"zze", "zzf"});
            case 4:
                return zzc;
            case 5:
                zzakx<zzvw> zzaVar = zzd;
                if (zzaVar == null) {
                    synchronized (zzvw.class) {
                        try {
                            zzaVar = zzd;
                            if (zzaVar == null) {
                                zzaVar = new zzaja.zza<>(zzc);
                                zzd = zzaVar;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                }
                return zzaVar;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zza(zzahm zzahmVar) {
        zzahmVar.getClass();
        this.zzf = zzahmVar;
    }
}
