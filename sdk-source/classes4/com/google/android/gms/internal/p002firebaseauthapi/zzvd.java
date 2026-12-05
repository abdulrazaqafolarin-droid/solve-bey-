package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.ads.RequestConfiguration;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@22.3.1 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzvd extends zzaja<zzvd, zza> implements zzakm {
    private static final zzvd zzc;
    private static volatile zzakx<zzvd> zzd;
    private String zze = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private zzahm zzf = zzahm.zza;
    private int zzg;

    /* JADX INFO: compiled from: com.google.firebase:firebase-auth@@22.3.1 */
    public static final class zza extends zzaja.zzb<zzvd, zza> implements zzakm {
        private zza() {
            super(zzvd.zzc);
        }

        public final zza zza(zzvt zzvtVar) {
            zzh();
            ((zzvd) this.zza).zza(zzvtVar);
            return this;
        }

        public /* synthetic */ zza(zzvc zzvcVar) {
            this();
        }

        public final zza zza(String str) {
            zzh();
            ((zzvd) this.zza).zza(str);
            return this;
        }

        public final zza zza(zzahm zzahmVar) {
            zzh();
            ((zzvd) this.zza).zza(zzahmVar);
            return this;
        }
    }

    static {
        zzvd zzvdVar = new zzvd();
        zzc = zzvdVar;
        zzaja.zza((Class<zzvd>) zzvd.class, zzvdVar);
    }

    private zzvd() {
    }

    public static zza zza() {
        return zzc.zzl();
    }

    public static zzvd zzc() {
        return zzc;
    }

    public final zzvt zzd() {
        zzvt zzvtVarZza = zzvt.zza(this.zzg);
        return zzvtVarZza == null ? zzvt.UNRECOGNIZED : zzvtVarZza;
    }

    public final zzahm zze() {
        return this.zzf;
    }

    public final String zzf() {
        return this.zze;
    }

    public static zzvd zza(byte[] bArr, zzaip zzaipVar) throws zzajj {
        return (zzvd) zzaja.zza(zzc, bArr, zzaipVar);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaja
    public final Object zza(int i, Object obj, Object obj2) {
        zzvc zzvcVar = null;
        switch (zzvc.zza[i - 1]) {
            case 1:
                return new zzvd();
            case 2:
                return new zza(zzvcVar);
            case 3:
                return zzaja.zza(zzc, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\n\u0003\f", new Object[]{"zze", "zzf", "zzg"});
            case 4:
                return zzc;
            case 5:
                zzakx<zzvd> zzaVar = zzd;
                if (zzaVar == null) {
                    synchronized (zzvd.class) {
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
    public final void zza(zzvt zzvtVar) {
        this.zzg = zzvtVar.zza();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zza(String str) {
        str.getClass();
        this.zze = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zza(zzahm zzahmVar) {
        zzahmVar.getClass();
        this.zzf = zzahmVar;
    }
}
