package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzfou extends zzibr implements zzidd {
    private static final zzfou zzay;
    private static volatile zzidk zzaz;
    private int zzA;
    private int zzE;
    private int zzF;
    private int zzG;
    private long zzH;
    private boolean zzI;
    private boolean zzJ;
    private boolean zzK;
    private int zzL;
    private int zzS;
    private int zzT;
    private int zzV;
    private int zza;
    private long zzaf;
    private int zzah;
    private int zzai;
    private int zzaj;
    private zzfpv zzak;
    private int zzal;
    private zzfpr zzam;
    private zzfpa zzan;
    private zzfpg zzao;
    private zzfpe zzap;
    private zzfpt zzaq;
    private zzfpn zzar;
    private zzfpj zzas;
    private zziff zzat;
    private zzfpx zzav;
    private zzfpl zzaw;
    private zzfpc zzax;
    private int zzb;
    private int zzc;
    private long zze;
    private long zzf;
    private long zzg;
    private boolean zzi;
    private long zzj;
    private long zzk;
    private long zzl;
    private long zzm;
    private int zzn;
    private String zzd = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private zzibz zzh = zzibr.zzbC();
    private String zzo = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private String zzp = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private String zzu = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private String zzv = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private String zzw = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private String zzx = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private String zzy = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private String zzz = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private String zzB = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private String zzC = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private zzicc zzD = zzibr.zzbE();
    private String zzM = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private String zzN = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private String zzO = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private String zzP = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private String zzQ = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private String zzR = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private String zzU = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private String zzW = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private String zzX = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private String zzY = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private String zzZ = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private String zzaa = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private String zzab = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private String zzac = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private String zzad = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private String zzae = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private String zzag = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private String zzau = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;

    static {
        zzfou zzfouVar = new zzfou();
        zzay = zzfouVar;
        zzibr.zzbu(zzfou.class, zzfouVar);
    }

    private zzfou() {
    }

    public static zzfos zza() {
        return (zzfos) zzay.zzbn();
    }

    public final /* synthetic */ void zzA(int i) {
        if (i == 1) {
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }
        this.zzE = i - 2;
    }

    public final /* synthetic */ void zzB(int i) {
        if (i == 1) {
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }
        this.zzL = i - 2;
    }

    public final /* synthetic */ void zzb(boolean z) {
        this.zzi = z;
    }

    public final /* synthetic */ void zzc(long j) {
        this.zzj = j;
    }

    public final /* synthetic */ void zzd(long j) {
        this.zzk = j;
    }

    @Override // com.google.android.gms.internal.ads.zzibr
    public final Object zzdc(zzibq zzibqVar, Object obj, Object obj2) {
        int iOrdinal = zzibqVar.ordinal();
        if (iOrdinal == 0) {
            return (byte) 1;
        }
        if (iOrdinal == 2) {
            return zzibr.zzbv(zzay, "\u0004G\u0000\u0001\u0001GG\u0000\u0002\u0000\u0001\f\u0002\u0007\u0003\u0002\u0004\f\u0005Ȉ\u0006Ȉ\u0007Ȉ\b\u0004\t\f\n\u0004\u000b\u0002\f\f\rȈ\u000eȈ\u000fȈ\u0010Ȉ\u0011Ȉ\u0012Ȉ\u0013Ȉ\u0014Ȉ\u0015Ȉ\u0016Ȉ\u0017Ȉ\u0018Ȉ\u0019%\u001aȈ\u001bȈ\u001cȈ\u001d\u0002\u001eȈ\u001f\u0002 \u0002!\u0002\"\u0002#\u0002$\u0002%,&\f'\f(\f)ဉ\u0001*ဉ\u0002+\u0004,Ȉ-Ȉ.Ȉ/\f0\u00041\u00042Ȉ3Ȉ4ဉ\u00035\f6ဉ\u00047Ȉ8\u00049ဉ\u0000:ဉ\u0005;ဉ\u0006<Ȉ=ဉ\u0007>ဉ\b?Ȉ@ȈAဉ\tB\u0007C\u0007D\u0007Eဉ\nFȈGဉ\u000b", new Object[]{"zza", "zzb", "zzi", "zzj", "zzn", "zzo", "zzx", "zzz", "zzA", "zzE", "zzG", "zzH", "zzL", "zzM", "zzN", "zzZ", "zzaa", "zzab", "zzac", "zzad", "zzae", "zzp", "zzv", "zzB", "zzC", "zzD", "zzO", "zzP", "zzX", "zzaf", "zzd", "zze", "zzf", "zzg", "zzk", "zzl", "zzm", "zzh", "zzai", "zzaj", "zzc", "zzam", "zzan", "zzS", "zzU", "zzR", "zzQ", "zzal", "zzT", "zzV", "zzW", "zzy", "zzao", "zzF", "zzap", "zzag", "zzah", "zzak", "zzaq", "zzar", "zzY", "zzas", "zzat", "zzau", "zzw", "zzav", "zzI", "zzJ", "zzK", "zzaw", "zzu", "zzax"});
        }
        if (iOrdinal == 3) {
            return new zzfou();
        }
        byte[] bArr = null;
        if (iOrdinal == 4) {
            return new zzfos(bArr);
        }
        if (iOrdinal == 5) {
            return zzay;
        }
        if (iOrdinal != 6) {
            throw null;
        }
        zzidk zzibmVar = zzaz;
        if (zzibmVar == null) {
            synchronized (zzfou.class) {
                try {
                    zzibmVar = zzaz;
                    if (zzibmVar == null) {
                        zzibmVar = new zzibm(zzay);
                        zzaz = zzibmVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return zzibmVar;
    }

    public final /* synthetic */ void zze(String str) {
        str.getClass();
        this.zzo = str;
    }

    public final /* synthetic */ void zzg(String str) {
        str.getClass();
        this.zzx = str;
    }

    public final /* synthetic */ void zzh(String str) {
        str.getClass();
        this.zzz = str;
    }

    public final /* synthetic */ void zzi(int i) {
        this.zzA = i;
    }

    public final /* synthetic */ void zzj(Iterable iterable) {
        zzicc zziccVar = this.zzD;
        if (!zziccVar.zza()) {
            this.zzD = zzibr.zzbF(zziccVar);
        }
        zzhzw.zzaW(iterable, this.zzD);
    }

    public final /* synthetic */ void zzk(int i) {
        this.zzG = i;
    }

    public final /* synthetic */ void zzl(long j) {
        this.zzH = j;
    }

    public final /* synthetic */ void zzm(String str) {
        str.getClass();
        this.zzM = str;
    }

    public final /* synthetic */ void zzn(String str) {
        str.getClass();
        this.zzN = str;
    }

    public final /* synthetic */ void zzo(String str) {
        str.getClass();
        this.zzZ = str;
    }

    public final /* synthetic */ void zzp(String str) {
        this.zzaa = str;
    }

    public final /* synthetic */ void zzq(String str) {
        str.getClass();
        this.zzab = str;
    }

    public final /* synthetic */ void zzr(String str) {
        str.getClass();
        this.zzac = str;
    }

    public final /* synthetic */ void zzs(String str) {
        str.getClass();
        this.zzad = str;
    }

    public final /* synthetic */ void zzt(String str) {
        str.getClass();
        this.zzae = str;
    }

    public final /* synthetic */ void zzu(zzfot zzfotVar) {
        this.zzal = zzfotVar.zza();
    }

    public final /* synthetic */ void zzv(zziff zziffVar) {
        this.zzat = zziffVar;
        this.zza |= UserVerificationMethods.USER_VERIFY_HANDPRINT;
    }

    public final /* synthetic */ void zzw(String str) {
        this.zzau = str;
    }

    public final /* synthetic */ void zzy(int i) {
        this.zzb = i - 2;
    }

    public final /* synthetic */ void zzz(int i) {
        this.zzn = 1;
    }
}
