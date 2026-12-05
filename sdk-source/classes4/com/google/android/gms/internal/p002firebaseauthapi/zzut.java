package com.google.android.gms.internal.p002firebaseauthapi;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@22.3.1 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzut extends zzaja<zzut, zza> implements zzakm {
    private static final zzut zzc;
    private static volatile zzakx<zzut> zzd;
    private int zze;
    private int zzf;
    private zzuw zzg;
    private zzahm zzh = zzahm.zza;

    /* JADX INFO: compiled from: com.google.firebase:firebase-auth@@22.3.1 */
    public static final class zza extends zzaja.zzb<zzut, zza> implements zzakm {
        private zza() {
            super(zzut.zzc);
        }

        public final zza zza(zzahm zzahmVar) {
            zzh();
            ((zzut) this.zza).zza(zzahmVar);
            return this;
        }

        public /* synthetic */ zza(zzuu zzuuVar) {
            this();
        }

        public final zza zza(zzuw zzuwVar) {
            zzh();
            ((zzut) this.zza).zza(zzuwVar);
            return this;
        }

        public final zza zza(int i) {
            zzh();
            ((zzut) this.zza).zza(0);
            return this;
        }
    }

    static {
        zzut zzutVar = new zzut();
        zzc = zzutVar;
        zzaja.zza((Class<zzut>) zzut.class, zzutVar);
    }

    private zzut() {
    }

    public static zza zzb() {
        return zzc.zzl();
    }

    public final int zza() {
        return this.zzf;
    }

    public final zzuw zzd() {
        zzuw zzuwVar = this.zzg;
        return zzuwVar == null ? zzuw.zze() : zzuwVar;
    }

    public final zzahm zze() {
        return this.zzh;
    }

    public final boolean zzf() {
        return (this.zze & 1) != 0;
    }

    public static zzut zza(zzahm zzahmVar, zzaip zzaipVar) throws zzajj {
        return (zzut) zzaja.zza(zzc, zzahmVar, zzaipVar);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaja
    public final Object zza(int i, Object obj, Object obj2) {
        zzuu zzuuVar = null;
        switch (zzuu.zza[i - 1]) {
            case 1:
                return new zzut();
            case 2:
                return new zza(zzuuVar);
            case 3:
                return zzaja.zza(zzc, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000\u0003\n", new Object[]{"zze", "zzf", "zzg", "zzh"});
            case 4:
                return zzc;
            case 5:
                zzakx<zzut> zzaVar = zzd;
                if (zzaVar == null) {
                    synchronized (zzut.class) {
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
        this.zzh = zzahmVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zza(zzuw zzuwVar) {
        zzuwVar.getClass();
        this.zzg = zzuwVar;
        this.zze |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zza(int i) {
        this.zzf = i;
    }
}
