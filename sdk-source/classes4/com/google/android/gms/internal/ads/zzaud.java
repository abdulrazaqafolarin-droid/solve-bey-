package com.google.android.gms.internal.ads;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Optional;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final /* synthetic */ class zzaud implements zzauy {
    public static final /* synthetic */ zzaud zza;
    public static final /* synthetic */ zzaud zzb;
    public static final /* synthetic */ zzaud zzc;
    public static final /* synthetic */ zzaud zzd;
    public static final /* synthetic */ zzaud zze;
    public static final /* synthetic */ zzaud zzf;
    public static final /* synthetic */ zzaud zzg;
    public static final /* synthetic */ zzaud zzh;
    public static final /* synthetic */ zzaud zzi;
    public static final /* synthetic */ zzaud zzj;
    public static final /* synthetic */ zzaud zzk;
    public static final /* synthetic */ zzaud zzl;
    public static final /* synthetic */ zzaud zzm;
    public static final /* synthetic */ zzaud zzn;
    public static final /* synthetic */ zzaud zzo;
    public static final /* synthetic */ zzaud zzp;
    public static final /* synthetic */ zzaud zzq;
    public static final /* synthetic */ zzaud zzr;
    public static final /* synthetic */ zzaud zzs;
    public static final /* synthetic */ zzaud zzt;
    public static final /* synthetic */ zzaud zzu;
    private final /* synthetic */ int zzv;

    static {
        int i = (((((~1272469786) & 1097507524) | 723881402) + ((1272469786 & 1078604356) | 746642480)) - (-1830851820)) ^ (1544617505 % 243268139);
        int i2 = (((((~1722060049) & 1087578905) | 70644109) + ((1722060049 & 1625428690) | 673239279)) - 1747544094) ^ (860516127 % 777720504);
        int i3 = (((((~168057522) & 567809569) | 2007585082) + ((168057522 & 1112917761) | 1200484666)) - (-1753249985)) ^ (1761250573 % 1089653714);
        int i4 = (((((~386839851) & 502322088) | 1879579687) + ((386839851 & 1341449096) | 1376723987)) - (-1804183292)) ^ (2118801173 % 1119399015);
        int i5 = (((((~627992393) & 399075139) | 1263590114) + ((627992393 & 1418280193) | 1644468862)) - (-1502362592)) ^ (1449228398 % 989241888);
        int i6 = (((((~1687776787) & 1627592001) | 771768986) + ((1687776787 & 1226806633) | 136094264)) - 1910482017) ^ (992028067 % 180785147);
        int i7 = (((((~1111088131) & 1881672142) | 1222111317) + ((1111088131 & 807995786) | 38123124)) - 1508183881) ^ (1348361729 % 788380902);
        zzu = new zzaud((((((~636453333) & 363983206) | 1075208291) + ((636453333 & 2146013964) | 1783382730)) - (-1139191409)) ^ (1564003050 % 99885196));
        zzt = new zzaud((((((~338346092) & 646267944) | 2030210865) + ((338346092 & 109431182) | 1768591350)) - (-956795148)) ^ (1912163036 % 671068506));
        zzs = new zzaud((((((~1374600938) & 269492393) | 962980710) + ((1374600938 & (-2079309685)) | (-1096234186))) - (-724963331)) ^ (1587992726 % 995234140));
        zzr = new zzaud(i7);
        zzq = new zzaud(i4);
        zzp = new zzaud(i5);
        zzaud zzaudVar = new zzaud(i6);
        int i8 = (((((~406011017) & 1269108768) | 73167649) + ((406011017 & 2074166272) | 872470299)) - 1878158194) ^ (1615935710 % 639806732);
        int i9 = (((((~257675105) & 286888065) | 1680106172) + ((257675105 & 353998857) | 216033710)) - (-2120570644)) ^ (2033505236 % 29777560);
        int i10 = (((((~2137100237) & 243279585) | 1476690352) + ((2137100237 & 1182836297) | 1215531406)) - (-1785612177)) ^ (1251300606 % 959372260);
        int i11 = (((((~1280321648) & 1509448282) | 1074834725) + ((1280321648 & 434689663) | 67544101)) - 1396684682) ^ (1309383303 % 1129033333);
        int i12 = (((((~1635905385) & 436500164) | 1627617040) + ((1635905385 & 1527677388) | 1092341018)) - (-1251599253)) ^ (1253207672 % 570073850);
        int i13 = (((((~2058657199) & 1077280871) | 426331554) + ((2058657199 & 1242960213) | 260153146)) - 1453981149) ^ (711845894 % 404158660);
        int i14 = (((((~2077486715) & 1348527492) | 196553360) + ((2077486715 & 1547749134) | 218380923)) - 1621461405) ^ (1713258270 % 1573363368);
        int i15 = (((((~1194953865) & 541827704) | 1410336387) + ((1194953865 & 676044922) | 221517442)) - 2090845028) ^ (485560280 % 402724286);
        int i16 = (((((~1424268980) & 433259076) | 136627722) + ((1424268980 & 299303110) | 33824130)) - 448747429) ^ (1129566413 % 184803526);
        zzo = zzaudVar;
        zzn = new zzaud(i3);
        zzm = new zzaud(i8);
        zzl = new zzaud(i9);
        zzk = new zzaud(i10);
        zzj = new zzaud(i2);
        zzi = new zzaud(i11);
        zzh = new zzaud(i12);
        zzg = new zzaud(i13);
        zzf = new zzaud(i);
        zze = new zzaud(i14);
        zzd = new zzaud(i15);
        zzc = new zzaud(i16);
        zzb = new zzaud(1);
        zza = new zzaud(0);
    }

    private /* synthetic */ zzaud(int i) {
        this.zzv = i;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:96:0x01e2 A[Catch: zzauw -> 0x005f, zzaut | zzauv -> 0x00f1, ClassNotFoundException -> 0x01ef, zzavd -> 0x01f3, TryCatch #7 {zzaut | zzauv -> 0x00f1, blocks: (B:5:0x0034, B:9:0x0050, B:11:0x0058, B:16:0x0066, B:18:0x006f, B:32:0x00e1, B:19:0x0078, B:20:0x007d, B:21:0x007e, B:24:0x00a6, B:25:0x00ab, B:29:0x00b4, B:31:0x00bc, B:34:0x00ea, B:35:0x00ef, B:36:0x00f0, B:41:0x0100, B:42:0x0110, B:44:0x0116, B:46:0x0124, B:47:0x0126, B:48:0x012c, B:49:0x0132, B:51:0x014a, B:52:0x014d, B:58:0x0168, B:63:0x0187, B:97:0x01e6, B:67:0x0192, B:71:0x019d, B:75:0x01a8, B:79:0x01b3, B:83:0x01be, B:87:0x01c9, B:91:0x01d4, B:95:0x01df, B:96:0x01e2, B:102:0x01fb, B:106:0x0212, B:115:0x024e, B:115:0x024e, B:120:0x0271, B:128:0x029b, B:130:0x02b1, B:131:0x02b3, B:132:0x02b9, B:133:0x02be, B:136:0x02c7, B:138:0x02df, B:139:0x02e2, B:142:0x032c, B:160:0x040d, B:162:0x0437, B:163:0x043f, B:166:0x0449, B:168:0x044f, B:172:0x046b, B:174:0x0471, B:175:0x0483, B:177:0x0488, B:193:0x04d7, B:198:0x0502, B:201:0x051f, B:204:0x0568, B:207:0x057f, B:218:0x05c1, B:219:0x05db, B:222:0x05e3, B:225:0x05ff), top: B:238:0x000d }] */
    @Override // java.util.function.Function
    public final /* synthetic */ Object apply(Object obj) throws zzaum, zzauo {
        zzatq zzatqVar;
        zzaux zzauxVar;
        zzavg zzavgVarZzb;
        zzaux zzauxVar2;
        zzavg zzavgVarZzb2;
        zzaux zzauxVar3;
        zzavg zzavgVarZza;
        zzatq zzatqVar2;
        zzaux zzauxVar4;
        zzavg zzavgVarZzj;
        Class<?> cls;
        zzatq zzatqVar3;
        long j = 1;
        int i = 0;
        try {
            try {
                try {
                    try {
                        switch (this.zzv) {
                            case 0:
                                zzauxVar = ((zzavb) obj).zzb;
                                zzavgVarZzb = zzavg.zzb(zzauxVar.zzc().zzm() + zzauxVar.zzc().zzm());
                                zzauxVar.zzb(zzavgVarZzb);
                                return Optional.empty();
                            case 1:
                                zzauxVar = ((zzavb) obj).zzb;
                                zzavgVarZzb = zzavg.zzc(zzauxVar.zzc().zzq() + zzauxVar.zzc().zzq());
                                zzauxVar.zzb(zzavgVarZzb);
                                return Optional.empty();
                            case 2:
                                zzauxVar = ((zzavb) obj).zzb;
                                zzavgVarZzb = zzavg.zzd(zzauxVar.zzc().zzn().zzd(zzauxVar.zzc().zzn()));
                                zzauxVar.zzb(zzavgVarZzb);
                                return Optional.empty();
                            case 3:
                                zzavb zzavbVar = (zzavb) obj;
                                try {
                                    long jZze = zzavbVar.zzd.zze();
                                    for (long j2 = 0; j2 < jZze; j2++) {
                                        zzavbVar.zzb.zzb(zzavg.zza(null));
                                    }
                                    return Optional.empty();
                                } catch (zzauw unused) {
                                    zzatqVar = zzatq.zza;
                                    return Optional.of(zzatqVar);
                                }
                            case 4:
                                zzauxVar2 = ((zzavb) obj).zzb;
                                zzavgVarZzb2 = zzavg.zzb(zzauxVar2.zzc().zzm() & zzauxVar2.zzc().zzm());
                                zzauxVar2.zzb(zzavgVarZzb2);
                                return Optional.empty();
                            case 5:
                                long[] jArr = {916768482, 1259538933, 805446160, -15648283, -1266372608, 883303887, 6538657, 384868448, 102194872};
                                long j3 = jArr[0];
                                long j4 = jArr[1];
                                long j5 = jArr[2];
                                long j6 = jArr[3];
                                long j7 = jArr[4];
                                long j8 = jArr[5];
                                long j9 = jArr[6];
                                long j10 = jArr[7];
                                long j11 = j9 + (((((~j3) & j4) | j5) + ((j3 & j6) | j7)) - j8);
                                long j12 = j10 % 102194872;
                                zzauxVar2 = ((zzavb) obj).zzb;
                                zzavgVarZzb2 = zzavg.zzb(zzauxVar2.zzc().zzm() ^ (j11 ^ j12));
                                zzauxVar2.zzb(zzavgVarZzb2);
                                return Optional.empty();
                            case 6:
                                zzauxVar2 = ((zzavb) obj).zzb;
                                zzavgVarZzb2 = zzavg.zzb(zzauxVar2.zzc().zzm() | zzauxVar2.zzc().zzm());
                                zzauxVar2.zzb(zzavgVarZzb2);
                                return Optional.empty();
                            case 7:
                                zzauxVar2 = ((zzavb) obj).zzb;
                                zzavgVarZzb2 = zzavg.zzb(zzauxVar2.zzc().zzm() ^ zzauxVar2.zzc().zzm());
                                zzauxVar2.zzb(zzavgVarZzb2);
                                return Optional.empty();
                            case 8:
                                zzavb zzavbVar2 = (zzavb) obj;
                                try {
                                    zzaux zzauxVar5 = zzavbVar2.zzb;
                                    long jZzm = zzauxVar5.zzc().zzm();
                                    zzauu zzauuVar = zzavbVar2.zzc;
                                    zzaup zzaupVar = zzavbVar2.zzd;
                                    zzauuVar.zza(zzaupVar.zzb(), 0L, zzauxVar5.zzb);
                                    zzaupVar.zza(jZzm);
                                    return Optional.empty();
                                } catch (zzaun | zzauo unused2) {
                                    zzatqVar = zzatq.zzr;
                                    return Optional.of(zzatqVar);
                                } catch (zzaus unused3) {
                                    zzatqVar = zzatq.zzB;
                                    return Optional.of(zzatqVar);
                                }
                            case 9:
                                zzavb zzavbVar3 = (zzavb) obj;
                                try {
                                    zzaux zzauxVar6 = zzavbVar3.zzb;
                                    long jZzm2 = zzauxVar6.zzc().zzm();
                                    List listZzo = zzauxVar6.zzc().zzo();
                                    int size = listZzo.size();
                                    Object objZzh = zzauxVar6.zzc().zzh();
                                    Object objZzl = zzauxVar6.zzc().zzl();
                                    if (objZzl instanceof Method) {
                                        Method method = (Method) objZzl;
                                        Class<?>[] parameterTypes = method.getParameterTypes();
                                        if (parameterTypes.length == size) {
                                            Object[] objArr = new Object[size];
                                            if (objZzh instanceof Constructor) {
                                                Class<?>[] parameterTypes2 = ((Constructor) objZzh).getParameterTypes();
                                                int length = parameterTypes2.length;
                                                Object[] objArr2 = new Object[length];
                                                List listZzo2 = ((zzavg) listZzo.get(0)).zzo();
                                                if (listZzo2.size() == length) {
                                                    for (int i2 = 0; i2 < listZzo2.size(); i2++) {
                                                        objArr2[i2] = ((zzavg) listZzo2.get(i2)).zzi(parameterTypes2[i2]);
                                                    }
                                                    objArr[0] = objArr2;
                                                }
                                            } else {
                                                while (i < size) {
                                                    objArr[i] = ((zzavg) listZzo.get(i)).zzi(parameterTypes[i]);
                                                    i++;
                                                }
                                            }
                                            try {
                                                Object objInvoke = method.invoke(objZzh, objArr);
                                                if (method.getReturnType() == Void.class || method.getReturnType() == Void.TYPE) {
                                                    zzauxVar3 = zzavbVar3.zzb;
                                                    zzavgVarZza = zzavg.zza(null);
                                                } else if (jZzm2 != 0) {
                                                    zzauxVar3 = zzavbVar3.zzb;
                                                    zzavgVarZza = zzavg.zzg(objInvoke);
                                                } else {
                                                    zzauxVar3 = zzavbVar3.zzb;
                                                    zzavgVarZza = zzavg.zza(objInvoke);
                                                }
                                                zzauxVar3.zzb(zzavgVarZza);
                                                return Optional.empty();
                                            } catch (Throwable unused4) {
                                                zzatqVar = zzatq.zzq;
                                                return Optional.of(zzatqVar);
                                            }
                                        }
                                    }
                                    return Optional.of(zzatq.zzp);
                                } catch (zzavd unused5) {
                                    zzatqVar = zzatq.zzp;
                                }
                                break;
                            case 10:
                                int i3 = ((((~2084546560) & 73475461) | 438076064) + ((2084546560 & 611428101) | 2023412224)) - (-1830321789);
                                int i4 = 1073781763 % 1003463633;
                                int i5 = ((((~461273879) & 107429921) | 378966045) + ((461273879 & 283197472) | 1937909388)) - 2133058944;
                                int i6 = 1917305981 % 575705360;
                                zzavb zzavbVar4 = (zzavb) obj;
                                zzaux zzauxVar7 = zzavbVar4.zzb;
                                int intExact = Math.toIntExact(zzauxVar7.zzc().zzm());
                                zzauk zzaukVarZzn = zzauxVar7.zzc().zzn();
                                zzauk zzaukVarZzn2 = zzauxVar7.zzc().zzn();
                                if (zzaukVarZzn.zza.length != (i3 ^ i4)) {
                                    return Optional.of(zzatq.zzH);
                                }
                                int[] iArr = new int[i5 ^ i6];
                                ByteBuffer.wrap(zzaukVarZzn.zza()).asIntBuffer().get(iArr);
                                zzauc zzaucVar = new zzauc(intExact, iArr);
                                int i7 = ((((~1183912267) & 781500673) | 1683555012) + ((1183912267 & 180666625) | 541077750)) - (-1949988574);
                                int i8 = 1527793660 % 245277883;
                                int i9 = ((((~95266356) & 568641509) | 183483904) + ((95266356 & 553669093) | 504469010)) - 874379764;
                                int i10 = 2026478004 % 1659239833;
                                byte[] bArrZza = zzaukVarZzn2.zza();
                                int i11 = (((((~1787189168) & 1360184381) | 611517270) + ((1787189168 & 1426637867) | 612056018)) - 1771476931) ^ (1821115873 % 1010014811);
                                byte[] bArr = new byte[i11];
                                int i12 = 0;
                                while (i12 < bArrZza.length) {
                                    if (i12 % i11 == 0) {
                                        zzaucVar.zza(i12 >>> (i7 ^ i8), bArr);
                                    } else if (i12 == 0) {
                                        i12 = 0;
                                        zzaucVar.zza(i12 >>> (i7 ^ i8), bArr);
                                    }
                                    int i13 = i9 ^ i10;
                                    bArrZza[i12] = (byte) (((bArrZza[i12] ^ bArr[i12 % i11]) << i13) >> i13);
                                    i12++;
                                }
                                zzauk zzaukVarZze = zzauk.zze(bArrZza);
                                zzauxVar3 = zzavbVar4.zzb;
                                zzavgVarZza = zzavg.zzd(zzaukVarZze);
                                zzauxVar3.zzb(zzavgVarZza);
                                return Optional.empty();
                            case 11:
                                zzauxVar2 = ((zzavb) obj).zzb;
                                double dZzq = zzauxVar2.zzc().zzq();
                                double dZzq2 = zzauxVar2.zzc().zzq();
                                if (dZzq == 0.0d) {
                                    zzatqVar2 = zzatq.zzF;
                                    return Optional.of(zzatqVar2);
                                }
                                zzavgVarZzb2 = zzavg.zzc(dZzq2 / dZzq);
                                zzauxVar2.zzb(zzavgVarZzb2);
                                return Optional.empty();
                            case 12:
                                zzauxVar2 = ((zzavb) obj).zzb;
                                long jZzm3 = zzauxVar2.zzc().zzm();
                                long jZzm4 = zzauxVar2.zzc().zzm();
                                if (jZzm3 == 0) {
                                    zzatqVar2 = zzatq.zzF;
                                    return Optional.of(zzatqVar2);
                                }
                                zzavgVarZzb2 = zzavg.zzb(jZzm4 / jZzm3);
                                zzauxVar2.zzb(zzavgVarZzb2);
                                return Optional.empty();
                            case 13:
                                try {
                                    ((zzavb) obj).zzb.zzc();
                                    return Optional.empty();
                                } catch (zzauv unused6) {
                                    zzatqVar = zzatq.zzA;
                                    return Optional.of(zzatqVar);
                                }
                            case 14:
                                zzavb zzavbVar5 = (zzavb) obj;
                                long jZzm5 = zzavbVar5.zzb.zzc().zzm();
                                zzaux zzauxVar8 = zzavbVar5.zzb;
                                zzauxVar8.zzb(zzavg.zzj(zzauxVar8.zzd(jZzm5)));
                                return Optional.empty();
                            case 15:
                                zzavb zzavbVar6 = (zzavb) obj;
                                long jZzm6 = zzavbVar6.zzc.zzb().zzb + zzavbVar6.zzb.zzc().zzm();
                                zzauxVar4 = zzavbVar6.zzb;
                                zzavgVarZzj = zzavg.zzj(zzauxVar4.zzd(-jZzm6));
                                zzauxVar4.zzb(zzavgVarZzj);
                                return Optional.empty();
                            case 16:
                                zzavb zzavbVar7 = (zzavb) obj;
                                long jZze2 = zzavbVar7.zzc.zzb().zzb + zzavbVar7.zzd.zze();
                                zzauxVar4 = zzavbVar7.zzb;
                                zzavgVarZzj = zzavg.zzj(zzauxVar4.zzd(-jZze2));
                                zzauxVar4.zzb(zzavgVarZzj);
                                return Optional.empty();
                            case 17:
                                try {
                                    zzaux zzauxVar9 = ((zzavb) obj).zzb;
                                    if (new zzavc(true).compare(zzauxVar9.zzc(), zzauxVar9.zzc()) != 0) {
                                        j = 0;
                                    }
                                    zzauxVar9.zzb(zzavg.zzb(j));
                                    return Optional.empty();
                                } catch (IllegalArgumentException unused7) {
                                    zzatqVar = zzatq.zzd;
                                    return Optional.of(zzatqVar);
                                }
                            case 18:
                                try {
                                    zzaux zzauxVar10 = ((zzavb) obj).zzb;
                                    String strZzc = zzauxVar10.zzc().zzn().zzc();
                                    switch (strZzc) {
                                        case "double":
                                            cls = Double.TYPE;
                                            break;
                                        case "int":
                                            cls = Integer.TYPE;
                                            break;
                                        case "byte":
                                            cls = Byte.TYPE;
                                            break;
                                        case "char":
                                            cls = Character.TYPE;
                                            break;
                                        case "long":
                                            cls = Long.TYPE;
                                            break;
                                        case "void":
                                            cls = Void.TYPE;
                                            break;
                                        case "boolean":
                                            cls = Boolean.TYPE;
                                            break;
                                        case "float":
                                            cls = Float.TYPE;
                                            break;
                                        case "short":
                                            cls = Short.TYPE;
                                            break;
                                        default:
                                            cls = Class.forName(strZzc);
                                            break;
                                    }
                                    zzauxVar10.zzb(zzavg.zza(cls));
                                    return Optional.empty();
                                } catch (zzavd unused8) {
                                    zzatqVar = zzatq.zzl;
                                    return Optional.of(zzatqVar);
                                } catch (ClassNotFoundException unused9) {
                                    zzatqVar = zzatq.zzm;
                                    return Optional.of(zzatqVar);
                                }
                            case 19:
                                try {
                                    zzaux zzauxVar11 = ((zzavb) obj).zzb;
                                    List listZzo3 = zzauxVar11.zzc().zzo();
                                    Class<?>[] clsArr = new Class[listZzo3.size()];
                                    while (i < listZzo3.size()) {
                                        Object objZzl2 = ((zzavg) listZzo3.get(i)).zzl();
                                        if (!(objZzl2 instanceof Class)) {
                                            zzatqVar3 = zzatq.zzn;
                                            return Optional.of(zzatqVar3);
                                        }
                                        clsArr[i] = (Class) objZzl2;
                                        i++;
                                    }
                                    String strZzc2 = zzauxVar11.zzc().zzn().zzc();
                                    Object objZzl3 = zzauxVar11.zzc().zzl();
                                    if (objZzl3 instanceof Class) {
                                        zzauxVar11.zzb(zzavg.zza(((Class) objZzl3).getMethod(strZzc2, clsArr)));
                                        return Optional.empty();
                                    }
                                    zzatqVar3 = zzatq.zzn;
                                    return Optional.of(zzatqVar3);
                                } catch (zzavd unused10) {
                                    zzatqVar = zzatq.zzn;
                                    return Optional.of(zzatqVar);
                                } catch (NoSuchMethodException unused11) {
                                    zzatqVar = zzatq.zzo;
                                    return Optional.of(zzatqVar);
                                } catch (SecurityException unused12) {
                                    zzatqVar = zzatq.zzC;
                                    return Optional.of(zzatqVar);
                                }
                            default:
                                int i14 = ((((~306851320) & 2040670728) | 1372152390) + ((306851320 & (-1473639347)) | (-2036492681))) - 244167092;
                                int i15 = 1764892438 % 764851988;
                                zzaux zzauxVar12 = ((zzavb) obj).zzb;
                                long jZzm7 = zzauxVar12.zzc().zzm();
                                zzavg zzavgVarZzc = zzauxVar12.zzc();
                                zzavg zzavgVarZzc2 = zzauxVar12.zzc();
                                int i16 = zzavgVarZzc2.zza;
                                int i17 = (i14 ^ i15) + i16;
                                if (i16 == 0) {
                                    throw null;
                                }
                                if (i17 == 3) {
                                    zzauk zzaukVarZzn3 = zzavgVarZzc2.zzn();
                                    int i18 = ((((~284327308) & 44384696) | 1708231444) + ((284327308 & 1647591593) | 1951966997)) - (-1088446899);
                                    int i19 = 2085308422 % 531900034;
                                    if (jZzm7 < 0) {
                                        jZzm7 += (long) zzaukVarZzn3.zza.length;
                                    }
                                    if (zzavgVarZzc.zza != (i18 ^ i19)) {
                                        throw new zzavd();
                                    }
                                    if (jZzm7 >= 0 && jZzm7 < zzaukVarZzn3.zza.length) {
                                        char cCharAt = zzaukVarZzn3.zzc().charAt((int) jZzm7);
                                        StringBuilder sb = new StringBuilder(String.valueOf(cCharAt).length());
                                        sb.append(cCharAt);
                                        zzavgVarZzc = zzavg.zzd(zzauk.zzf(sb.toString()));
                                    }
                                } else {
                                    if (i17 != 4) {
                                        throw new zzavd();
                                    }
                                    List listZzo4 = zzavgVarZzc2.zzo();
                                    if (jZzm7 < 0) {
                                        jZzm7 += (long) listZzo4.size();
                                    }
                                    if (jZzm7 >= 0 && jZzm7 < listZzo4.size()) {
                                        zzavgVarZzc = (zzavg) listZzo4.get((int) jZzm7);
                                    }
                                }
                                zzauxVar12.zzb(zzavgVarZzc);
                                return Optional.empty();
                        }
                    } catch (zzaut | zzauv unused13) {
                        zzatqVar = zzatq.zzx;
                    }
                } catch (zzaum | zzauo | zzavd unused14) {
                    zzatqVar = zzatq.zzy;
                }
            } catch (zzauw e) {
                throw new AssertionError(zzaui.zza("CEiv6BFfPnitUE+D"), e);
            }
        } catch (zzauv unused15) {
            zzatqVar = zzatq.zzf;
        }
    }
}
