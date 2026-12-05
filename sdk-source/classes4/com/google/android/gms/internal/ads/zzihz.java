package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzihz extends zzibr implements zzidd {
    private static final zzihz zzR;
    private static volatile zzidk zzS;
    private zzihv zzA;
    private zzigb zzC;
    private zzift zzE;
    private zzigu zzG;
    private int zzH;
    private long zzK;
    private zzihy zzL;
    private zzigz zzM;
    private zzihs zzO;
    private int zza;
    private int zzb;
    private int zzc;
    private zzifx zzg;
    private zzihf zzk;
    private boolean zzl;
    private boolean zzo;
    private boolean zzp;
    private zzihm zzv;
    private boolean zzw;
    private byte zzQ = 2;
    private String zzd = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private String zze = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private String zzf = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private zzicd zzh = zzibr.zzbM();
    private zzicd zzi = zzibr.zzbM();
    private String zzj = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private zzicd zzm = zzibr.zzbM();
    private String zzn = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private zzian zzu = zzian.zza;
    private String zzx = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private zzicd zzy = zzibr.zzbM();
    private zzicd zzz = zzibr.zzbM();
    private zzicd zzB = zzibr.zzbM();
    private String zzD = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private zzicd zzF = zzibr.zzbM();
    private zzicd zzI = zzibr.zzbM();
    private zzicd zzJ = zzibr.zzbM();
    private String zzN = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private zzicd zzP = zzibr.zzbM();

    static {
        zzihz zzihzVar = new zzihz();
        zzR = zzihzVar;
        zzibr.zzbu(zzihz.class, zzihzVar);
    }

    private zzihz() {
    }

    public static zzifv zzg() {
        return (zzifv) zzR.zzbn();
    }

    public final String zzc() {
        return this.zzd;
    }

    public final List zzd() {
        return this.zzh;
    }

    @Override // com.google.android.gms.internal.ads.zzibr
    public final Object zzdc(zzibq zzibqVar, Object obj, Object obj2) {
        byte[] bArr = null;
        switch (zzibqVar) {
            case GET_MEMOIZED_IS_INITIALIZED:
                return Byte.valueOf(this.zzQ);
            case SET_MEMOIZED_IS_INITIALIZED:
                this.zzQ = obj == null ? (byte) 0 : (byte) 1;
                return null;
            case BUILD_MESSAGE_INFO:
                return zzibr.zzbv(zzR, "\u0001%\u0000\u0001\u0001%%\u0000\n\u0001\u0001ဈ\u0002\u0002ဈ\u0003\u0003ဈ\u0004\u0004Л\u0005ဇ\b\u0006\u001a\u0007ဈ\t\bဇ\n\tဇ\u000b\n᠌\u0000\u000b᠌\u0001\fဉ\u0005\rဈ\u0006\u000eဉ\u0007\u000fည\f\u0010\u001b\u0011ဉ\r\u0012ဇ\u000e\u0013ဈ\u000f\u0014\u001a\u0015\u001a\u0016ဉ\u0010\u0017\u001b\u0018ဉ\u0011\u0019ဈ\u0012\u001aဉ\u0013\u001b\u001b\u001cဉ\u0014\u001d᠌\u0015\u001e\u001b\u001f\u001b ဂ\u0016!ဉ\u0017\"ဉ\u0018#ဈ\u0019$ဉ\u001a%\u001b", new Object[]{"zza", "zzd", "zze", "zzf", "zzh", zzihk.class, "zzl", "zzm", "zzn", "zzo", "zzp", "zzb", zzihg.zza, "zzc", zzifu.zza, "zzg", "zzj", "zzk", "zzu", "zzi", zziid.class, "zzv", "zzw", "zzx", "zzy", "zzz", "zzA", "zzB", zziij.class, "zzC", "zzD", "zzE", "zzF", zzigf.class, "zzG", "zzH", zziht.zza, "zzI", zzigx.class, "zzJ", zzihc.class, "zzK", "zzL", "zzM", "zzN", "zzO", "zzP", zzihp.class});
            case NEW_MUTABLE_INSTANCE:
                return new zzihz();
            case NEW_BUILDER:
                return new zzifv(bArr);
            case GET_DEFAULT_INSTANCE:
                return zzR;
            case GET_PARSER:
                zzidk zzibmVar = zzS;
                if (zzibmVar == null) {
                    synchronized (zzihz.class) {
                        try {
                            zzibmVar = zzS;
                            if (zzibmVar == null) {
                                zzibmVar = new zzibm(zzR);
                                zzS = zzibmVar;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                }
                return zzibmVar;
            default:
                throw null;
        }
    }

    public final String zze() {
        return this.zzj;
    }

    public final /* synthetic */ void zzh(String str) {
        this.zza |= 4;
        this.zzd = str;
    }

    public final /* synthetic */ void zzi(String str) {
        this.zza |= 8;
        this.zze = str;
    }

    public final /* synthetic */ void zzj(zzifx zzifxVar) {
        zzifxVar.getClass();
        this.zzg = zzifxVar;
        this.zza |= 32;
    }

    public final /* synthetic */ void zzk(zzihk zzihkVar) {
        zzihkVar.getClass();
        zzicd zzicdVar = this.zzh;
        if (!zzicdVar.zza()) {
            this.zzh = zzibr.zzbN(zzicdVar);
        }
        this.zzh.add(zzihkVar);
    }

    public final /* synthetic */ void zzl(String str) {
        this.zza |= 64;
        this.zzj = str;
    }

    public final /* synthetic */ void zzm() {
        this.zza &= -65;
        this.zzj = zzR.zzj;
    }

    public final /* synthetic */ void zzn(zzihf zzihfVar) {
        zzihfVar.getClass();
        this.zzk = zzihfVar;
        this.zza |= UserVerificationMethods.USER_VERIFY_PATTERN;
    }

    public final /* synthetic */ void zzo(zzihm zzihmVar) {
        zzihmVar.getClass();
        this.zzv = zzihmVar;
        this.zza |= 8192;
    }

    public final /* synthetic */ void zzp(Iterable iterable) {
        zzicd zzicdVar = this.zzy;
        if (!zzicdVar.zza()) {
            this.zzy = zzibr.zzbN(zzicdVar);
        }
        zzhzw.zzaW(iterable, this.zzy);
    }

    public final /* synthetic */ void zzq(Iterable iterable) {
        zzicd zzicdVar = this.zzz;
        if (!zzicdVar.zza()) {
            this.zzz = zzibr.zzbN(zzicdVar);
        }
        zzhzw.zzaW(iterable, this.zzz);
    }

    public final /* synthetic */ void zzs(int i) {
        this.zzb = i - 1;
        this.zza |= 1;
    }
}
