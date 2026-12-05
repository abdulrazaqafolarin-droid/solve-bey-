package com.google.android.gms.internal.p002firebaseauthapi;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@22.3.1 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zztt extends zzaja<zztt, zza> implements zzakm {
    private static final zztt zzc;
    private static volatile zzakx<zztt> zzd;
    private int zze;
    private int zzf;
    private zztp zzg;
    private zzahm zzh;
    private zzahm zzi;

    /* JADX INFO: compiled from: com.google.firebase:firebase-auth@@22.3.1 */
    public static final class zza extends zzaja.zzb<zztt, zza> implements zzakm {
        private zza() {
            super(zztt.zzc);
        }

        public final zza zza(zztp zztpVar) {
            zzh();
            ((zztt) this.zza).zza(zztpVar);
            return this;
        }

        public final zza zzb(zzahm zzahmVar) {
            zzh();
            ((zztt) this.zza).zzb(zzahmVar);
            return this;
        }

        public /* synthetic */ zza(zztu zztuVar) {
            this();
        }

        public final zza zza(int i) {
            zzh();
            ((zztt) this.zza).zza(0);
            return this;
        }

        public final zza zza(zzahm zzahmVar) {
            zzh();
            ((zztt) this.zza).zza(zzahmVar);
            return this;
        }
    }

    static {
        zztt zzttVar = new zztt();
        zzc = zzttVar;
        zzaja.zza((Class<zztt>) zztt.class, zzttVar);
    }

    private zztt() {
        zzahm zzahmVar = zzahm.zza;
        this.zzh = zzahmVar;
        this.zzi = zzahmVar;
    }

    public static zza zzc() {
        return zzc.zzl();
    }

    public static zztt zze() {
        return zzc;
    }

    public final int zza() {
        return this.zzf;
    }

    public final zztp zzb() {
        zztp zztpVar = this.zzg;
        return zztpVar == null ? zztp.zze() : zztpVar;
    }

    public final zzahm zzf() {
        return this.zzh;
    }

    public final zzahm zzg() {
        return this.zzi;
    }

    public static zztt zza(zzahm zzahmVar, zzaip zzaipVar) throws zzajj {
        return (zztt) zzaja.zza(zzc, zzahmVar, zzaipVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzb(zzahm zzahmVar) {
        zzahmVar.getClass();
        this.zzi = zzahmVar;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaja
    public final Object zza(int i, Object obj, Object obj2) {
        zztu zztuVar = null;
        switch (zztu.zza[i - 1]) {
            case 1:
                return new zztt();
            case 2:
                return new zza(zztuVar);
            case 3:
                return zzaja.zza(zzc, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000\u0003\n\u0004\n", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi"});
            case 4:
                return zzc;
            case 5:
                zzakx<zztt> zzaVar = zzd;
                if (zzaVar == null) {
                    synchronized (zztt.class) {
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
    public final void zza(zztp zztpVar) {
        zztpVar.getClass();
        this.zzg = zztpVar;
        this.zze |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zza(int i) {
        this.zzf = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zza(zzahm zzahmVar) {
        zzahmVar.getClass();
        this.zzh = zzahmVar;
    }
}
