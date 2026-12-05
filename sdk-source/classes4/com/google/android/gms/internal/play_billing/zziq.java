package com.google.android.gms.internal.play_billing;

import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.1.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zziq extends zzfg implements zzgk {
    private static final zziq zzb;
    private int zzd;
    private int zzh;
    private long zzi;
    private long zzj;
    private boolean zzk;
    private int zzl;
    private int zzm;
    private long zzn;
    private int zzs;
    private String zze = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private String zzf = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private String zzg = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private String zzo = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private String zzp = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private String zzq = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private String zzr = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;

    static {
        zziq zziqVar = new zziq();
        zzb = zziqVar;
        zzfg.zzz(zziq.class, zziqVar);
    }

    private zziq() {
    }

    public static /* synthetic */ void zzE(zziq zziqVar, long j) {
        zziqVar.zzd |= 16;
        zziqVar.zzi = j;
    }

    public static /* synthetic */ void zzF(zziq zziqVar, long j) {
        zziqVar.zzd |= 32;
        zziqVar.zzj = j;
    }

    public static /* synthetic */ void zzG(zziq zziqVar, long j) {
        zziqVar.zzd |= 512;
        zziqVar.zzn = 828052417L;
    }

    public static /* synthetic */ void zzH(zziq zziqVar, String str) {
        str.getClass();
        zziqVar.zzd |= 4;
        zziqVar.zzg = str;
    }

    public static /* synthetic */ void zzI(zziq zziqVar, String str) {
        str.getClass();
        zziqVar.zzd |= UserVerificationMethods.USER_VERIFY_ALL;
        zziqVar.zzo = str;
    }

    public static /* synthetic */ void zzJ(zziq zziqVar, String str) {
        str.getClass();
        zziqVar.zzd |= 8192;
        zziqVar.zzr = str;
    }

    public static /* synthetic */ void zzK(zziq zziqVar, String str) {
        str.getClass();
        zziqVar.zzd |= 4096;
        zziqVar.zzq = str;
    }

    public static /* synthetic */ void zzL(zziq zziqVar, String str) {
        str.getClass();
        zziqVar.zzd |= 2048;
        zziqVar.zzp = str;
    }

    public static /* synthetic */ void zzM(zziq zziqVar, int i) {
        zziqVar.zzd |= 16384;
        zziqVar.zzs = i;
    }

    public static /* synthetic */ void zzN(zziq zziqVar, boolean z) {
        zziqVar.zzd |= 64;
        zziqVar.zzk = z;
    }

    public static /* synthetic */ void zzO(zziq zziqVar, String str) {
        str.getClass();
        zziqVar.zzd |= 1;
        zziqVar.zze = str;
    }

    public static /* synthetic */ void zzP(zziq zziqVar, String str) {
        zziqVar.zzd |= 2;
        zziqVar.zzf = str;
    }

    public static zzio zza() {
        return (zzio) zzb.zzn();
    }

    public static /* synthetic */ void zzc(zziq zziqVar, int i) {
        zziqVar.zzd |= UserVerificationMethods.USER_VERIFY_PATTERN;
        zziqVar.zzl = i;
    }

    public static /* synthetic */ void zzd(zziq zziqVar, int i) {
        zziqVar.zzd |= UserVerificationMethods.USER_VERIFY_HANDPRINT;
        zziqVar.zzm = i;
    }

    public static /* synthetic */ void zzf(zziq zziqVar, int i) {
        zziqVar.zzd |= 8;
        zziqVar.zzh = i;
    }

    @Override // com.google.android.gms.internal.play_billing.zzfg
    public final Object zze(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzfg.zzw(zzb, "\u0004\u000f\u0000\u0001\u0001\u000f\u000f\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0002\u0003င\u0003\u0004ဂ\u0004\u0005ဈ\u0001\u0006ဂ\u0005\u0007ဇ\u0006\bင\u0007\tင\b\nဂ\t\u000bဈ\n\fဈ\u000b\rဈ\f\u000eဈ\r\u000fင\u000e", new Object[]{"zzd", "zze", "zzg", "zzh", "zzi", "zzf", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp", "zzq", "zzr", "zzs"});
        }
        if (i2 == 3) {
            return new zziq();
        }
        zzip zzipVar = null;
        if (i2 == 4) {
            return new zzio(zzipVar);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
