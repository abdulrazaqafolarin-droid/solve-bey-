package com.google.android.gms.internal.ads;

import android.annotation.SuppressLint;
import android.media.MediaCodecInfo;
import android.os.Build;
import android.util.Pair;
import androidx.annotation.CheckResult;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
@SuppressLint({"InlinedApi"})
public final class zzvg {
    public static final /* synthetic */ int zza = 0;

    @GuardedBy("MediaCodecUtil.class")
    private static final HashMap zzb = new HashMap();

    @Nullable
    public static zzun zza() throws zzuy {
        List listZzb = zzb("audio/raw", false, false);
        if (listZzb.isEmpty()) {
            return null;
        }
        return (zzun) listZzb.get(0);
    }

    public static synchronized List zzb(String str, boolean z, boolean z2) throws zzuy {
        try {
            zzux zzuxVar = new zzux(str, z, z2);
            HashMap map = zzb;
            List list = (List) map.get(zzuxVar);
            if (list != null) {
                return list;
            }
            ArrayList arrayListZzh = zzh(zzuxVar, new zzvb(z, z2, str.equals("video/mv-hevc")));
            if (z) {
                arrayListZzh.isEmpty();
            }
            if ("audio/raw".equals(str)) {
                zzj(arrayListZzh, zzvc.zza);
            }
            if (Build.VERSION.SDK_INT < 32 && arrayListZzh.size() > 1 && "OMX.qti.audio.decoder.flac".equals(((zzun) arrayListZzh.get(0)).zza)) {
                arrayListZzh.add((zzun) arrayListZzh.remove(0));
            }
            zzguf zzgufVarZzq = zzguf.zzq(arrayListZzh);
            map.put(zzuxVar, zzgufVarZzq);
            return zzgufVarZzq;
        } catch (Throwable th) {
            throw th;
        }
    }

    @RequiresNonNull({"#2.sampleMimeType"})
    public static List zzc(zzuw zzuwVar, zzv zzvVar, boolean z, boolean z2) throws zzuy {
        List listZza = zzuwVar.zza(zzvVar.zzo, z, z2);
        List listZzd = zzd(zzuwVar, zzvVar, z, z2);
        int i = zzguf.zzd;
        zzguc zzgucVar = new zzguc();
        zzgucVar.zzh(listZza);
        zzgucVar.zzh(listZzd);
        return zzgucVar.zzi();
    }

    public static List zzd(zzuw zzuwVar, zzv zzvVar, boolean z, boolean z2) throws zzuy {
        String strZzg = zzg(zzvVar);
        return strZzg == null ? zzguf.zzi() : zzuwVar.zza(strZzg, z, z2);
    }

    @CheckResult
    public static List zze(List list, final zzv zzvVar) {
        ArrayList arrayList = new ArrayList(list);
        zzj(arrayList, new zzvf() { // from class: com.google.android.gms.internal.ads.zzve
            @Override // com.google.android.gms.internal.ads.zzvf
            public final /* synthetic */ int zza(Object obj) {
                int i = zzvg.zza;
                return ((zzun) obj).zzd(zzvVar) ? 1 : 0;
            }
        });
        return arrayList;
    }

    public static MediaCodecInfo.CodecProfileLevel zzf(int i, int i2) {
        MediaCodecInfo.CodecProfileLevel codecProfileLevel = new MediaCodecInfo.CodecProfileLevel();
        codecProfileLevel.profile = i;
        codecProfileLevel.level = i2;
        return codecProfileLevel;
    }

    @Nullable
    public static String zzg(zzv zzvVar) {
        Pair pairZzd;
        String str = zzvVar.zzo;
        if ("audio/eac3-joc".equals(str)) {
            return "audio/eac3";
        }
        if ("video/dolby-vision".equals(str) && (pairZzd = zzdo.zzd(zzvVar)) != null) {
            int iIntValue = ((Integer) pairZzd.first).intValue();
            if (iIntValue == 16 || iIntValue == 256) {
                return "video/hevc";
            }
            if (iIntValue == 512) {
                return "video/avc";
            }
            if (iIntValue == 1024) {
                return "video/av01";
            }
        }
        if ("video/mv-hevc".equals(str)) {
            return "video/hevc";
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:107:0x01ac A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:129:0x0211 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x0097 A[EDGE_INSN: B:34:0x0097->B:59:0x00f1 BREAK  A[LOOP:1: B:19:0x005f->B:23:0x006e]] */
    /* JADX WARN: Code duplicated, block: B:72:0x0125  */
    /* JADX WARN: Code duplicated, block: B:73:0x0127 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x0129  */
    /* JADX WARN: Code duplicated, block: B:77:0x0131 A[Catch: Exception -> 0x0136, TryCatch #3 {Exception -> 0x0136, blocks: (B:61:0x00f5, B:69:0x0117, B:75:0x012b, B:77:0x0131, B:84:0x0145, B:86:0x014f, B:87:0x0154, B:89:0x0164, B:91:0x016c, B:80:0x013a), top: B:124:0x00f5 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x013a A[Catch: Exception -> 0x0136, TryCatch #3 {Exception -> 0x0136, blocks: (B:61:0x00f5, B:69:0x0117, B:75:0x012b, B:77:0x0131, B:84:0x0145, B:86:0x014f, B:87:0x0154, B:89:0x0164, B:91:0x016c, B:80:0x013a), top: B:124:0x00f5 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x0140  */
    /* JADX WARN: Code duplicated, block: B:83:0x0143  */
    /* JADX WARN: Code duplicated, block: B:86:0x014f A[Catch: Exception -> 0x0136, TryCatch #3 {Exception -> 0x0136, blocks: (B:61:0x00f5, B:69:0x0117, B:75:0x012b, B:77:0x0131, B:84:0x0145, B:86:0x014f, B:87:0x0154, B:89:0x0164, B:91:0x016c, B:80:0x013a), top: B:124:0x00f5 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x0154 A[Catch: Exception -> 0x0136, TryCatch #3 {Exception -> 0x0136, blocks: (B:61:0x00f5, B:69:0x0117, B:75:0x012b, B:77:0x0131, B:84:0x0145, B:86:0x014f, B:87:0x0154, B:89:0x0164, B:91:0x016c, B:80:0x013a), top: B:124:0x00f5 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x0164 A[Catch: Exception -> 0x0136, TryCatch #3 {Exception -> 0x0136, blocks: (B:61:0x00f5, B:69:0x0117, B:75:0x012b, B:77:0x0131, B:84:0x0145, B:86:0x014f, B:87:0x0154, B:89:0x0164, B:91:0x016c, B:80:0x013a), top: B:124:0x00f5 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x0177  */
    /* JADX WARN: Code duplicated, block: B:96:0x017b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:97:0x017d  */
    /* JADX WARN: Code duplicated, block: B:99:0x0181 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:9:0x0033  */
    private static ArrayList zzh(zzux zzuxVar, zzuz zzuzVar) throws zzuy {
        String str;
        String str2;
        String str3;
        int i;
        String str4;
        int i2;
        String str5;
        boolean zZzd;
        boolean z;
        int i3;
        boolean zA;
        boolean zZzi;
        String strZza;
        boolean zA2;
        zzux zzuxVar2 = zzuxVar;
        String str6 = "secure-playback";
        String str7 = "tunneled-playback";
        try {
            ArrayList arrayList = new ArrayList();
            String str8 = zzuxVar2.zza;
            int iZza = zzuzVar.zza();
            boolean zZzc = zzuzVar.zzc();
            int i4 = 0;
            while (i4 < iZza) {
                MediaCodecInfo mediaCodecInfoZzb = zzuzVar.zzb(i4);
                if (Build.VERSION.SDK_INT < 29 || !androidx.media3.exoplayer.mediacodec.o.a(mediaCodecInfoZzb)) {
                    String name = mediaCodecInfoZzb.getName();
                    if (mediaCodecInfoZzb.isEncoder() || (!zZzc && name.endsWith(".secure"))) {
                        str6 = str6;
                        str3 = str7;
                        i2 = i4;
                        i = iZza;
                        str4 = str8;
                    } else {
                        String[] supportedTypes = mediaCodecInfoZzb.getSupportedTypes();
                        int length = supportedTypes.length;
                        int i5 = i4;
                        int i6 = 0;
                        while (true) {
                            if (i6 < length) {
                                int i7 = length;
                                str = supportedTypes[i6];
                                if (!str.equalsIgnoreCase(str8)) {
                                    i6++;
                                    length = i7;
                                }
                            } else if (str8.equals("video/dolby-vision")) {
                                if (!"OMX.MS.HEVCDV.Decoder".equals(name)) {
                                    if (!"OMX.RTK.video.decoder".equals(name) && !"OMX.realtek.video.decoder.tunneled".equals(name)) {
                                        str2 = null;
                                        break;
                                    }
                                    str = "video/dv_hevc";
                                } else {
                                    str = "video/hevcdv";
                                }
                            } else if (str8.equals("video/mv-hevc")) {
                                if (!"c2.qti.mvhevc.decoder".equals(name) && !"c2.qti.mvhevc.decoder.secure".equals(name)) {
                                    str2 = null;
                                    break;
                                }
                                str = "video/x-mvhevc";
                            } else if (str8.equals("audio/alac") && "OMX.lge.alac.decoder".equals(name)) {
                                str = "audio/x-lg-alac";
                            } else if (str8.equals("audio/flac") && "OMX.lge.flac.decoder".equals(name)) {
                                str = "audio/x-lg-flac";
                            } else {
                                if (!str8.equals("audio/ac3") || !"OMX.lge.ac3.decoder".equals(name)) {
                                    str2 = null;
                                    break;
                                }
                                str = "audio/lg-ac3";
                            }
                            str2 = str;
                            break;
                        }
                        if (str2 != null) {
                            try {
                                MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfoZzb.getCapabilitiesForType(str2);
                                boolean zZzd2 = zzuzVar.zzd(str7, str2, capabilitiesForType);
                                boolean zZze = zzuzVar.zze(str7, str2, capabilitiesForType);
                                str3 = str7;
                                if (zzuxVar2.zzc) {
                                    if (zZzd2) {
                                        zZzd = zzuzVar.zzd(str6, str2, capabilitiesForType);
                                        boolean zZze2 = zzuzVar.zze(str6, str2, capabilitiesForType);
                                        z = zzuxVar2.zzb;
                                        if (z) {
                                            if (z) {
                                                if (zZzd) {
                                                    zZzd = true;
                                                }
                                            }
                                            i3 = Build.VERSION.SDK_INT;
                                            if (i3 >= 29) {
                                                zA = androidx.media3.exoplayer.mediacodec.m.a(mediaCodecInfoZzb);
                                            } else if (zzi(mediaCodecInfoZzb, str8)) {
                                                zA = false;
                                            } else {
                                                zA = true;
                                            }
                                            zZzi = zzi(mediaCodecInfoZzb, str8);
                                            str6 = str6;
                                            if (i3 >= 29) {
                                                zA2 = androidx.media3.exoplayer.mediacodec.n.a(mediaCodecInfoZzb);
                                            } else {
                                                strZza = zzgql.zza(mediaCodecInfoZzb.getName());
                                                if (strZza.startsWith("omx.google.")) {
                                                    zA2 = false;
                                                } else {
                                                    zA2 = false;
                                                }
                                            }
                                            if (zZzc) {
                                                if (z != zZzd) {
                                                    zZzd = true;
                                                }
                                                i2 = i5;
                                                i = iZza;
                                                str4 = str8;
                                                arrayList.add(zzun.zza(name, str8, str2, capabilitiesForType, zA, zZzi, zA2, false, false));
                                            }
                                            if (!zZzc) {
                                            }
                                            str5 = name;
                                            i = iZza;
                                            str4 = str8;
                                            i2 = i5;
                                            if (zZzc) {
                                                continue;
                                            }
                                        } else {
                                            if (z) {
                                                if (zZzd) {
                                                    zZzd = true;
                                                }
                                            }
                                            i3 = Build.VERSION.SDK_INT;
                                            if (i3 >= 29) {
                                                zA = androidx.media3.exoplayer.mediacodec.m.a(mediaCodecInfoZzb);
                                            } else if (zzi(mediaCodecInfoZzb, str8)) {
                                                zA = true;
                                            } else {
                                                zA = false;
                                            }
                                            zZzi = zzi(mediaCodecInfoZzb, str8);
                                            str6 = str6;
                                            if (i3 >= 29) {
                                                zA2 = androidx.media3.exoplayer.mediacodec.n.a(mediaCodecInfoZzb);
                                            } else {
                                                strZza = zzgql.zza(mediaCodecInfoZzb.getName());
                                                if (strZza.startsWith("omx.google.")) {
                                                    zA2 = false;
                                                } else {
                                                    zA2 = false;
                                                }
                                            }
                                            if (zZzc) {
                                                if (z != zZzd) {
                                                    zZzd = true;
                                                }
                                                i2 = i5;
                                                i = iZza;
                                                str4 = str8;
                                                arrayList.add(zzun.zza(name, str8, str2, capabilitiesForType, zA, zZzi, zA2, false, false));
                                            }
                                            if (!zZzc) {
                                            }
                                            str5 = name;
                                            i = iZza;
                                            str4 = str8;
                                            i2 = i5;
                                            if (zZzc) {
                                                continue;
                                            }
                                        }
                                    }
                                } else if (!zZze) {
                                    zZzd = zzuzVar.zzd(str6, str2, capabilitiesForType);
                                    boolean zZze3 = zzuzVar.zze(str6, str2, capabilitiesForType);
                                    z = zzuxVar2.zzb;
                                    if (z || !zZze3) {
                                        if (z) {
                                            if (zZzd) {
                                                zZzd = true;
                                            }
                                        }
                                        i3 = Build.VERSION.SDK_INT;
                                        if (i3 >= 29) {
                                            zA = androidx.media3.exoplayer.mediacodec.m.a(mediaCodecInfoZzb);
                                        } else if (zzi(mediaCodecInfoZzb, str8)) {
                                            zA = true;
                                        } else {
                                            zA = false;
                                        }
                                        zZzi = zzi(mediaCodecInfoZzb, str8);
                                        str6 = str6;
                                        if (i3 >= 29) {
                                            zA2 = androidx.media3.exoplayer.mediacodec.n.a(mediaCodecInfoZzb);
                                        } else {
                                            strZza = zzgql.zza(mediaCodecInfoZzb.getName());
                                            if (strZza.startsWith("omx.google.") || strZza.startsWith("c2.android.") || strZza.startsWith("c2.google.")) {
                                                zA2 = false;
                                            } else {
                                                zA2 = true;
                                            }
                                        }
                                        try {
                                            if (zZzc) {
                                                if (z != zZzd) {
                                                    zZzd = true;
                                                }
                                                i2 = i5;
                                                i = iZza;
                                                str4 = str8;
                                                arrayList.add(zzun.zza(name, str8, str2, capabilitiesForType, zA, zZzi, zA2, false, false));
                                            }
                                            arrayList.add(zzun.zza(name, str8, str2, capabilitiesForType, zA, zZzi, zA2, false, false));
                                        } catch (Exception e) {
                                            e = e;
                                            str5 = name;
                                            StringBuilder sb = new StringBuilder(String.valueOf(str5).length() + 24 + str2.length() + 1);
                                            sb.append("Failed to query codec ");
                                            sb.append(str5);
                                            sb.append(" (");
                                            sb.append(str2);
                                            sb.append(")");
                                            zzee.zze("MediaCodecUtil", sb.toString());
                                            throw e;
                                        }
                                        if (!zZzc || z) {
                                            str5 = name;
                                            i = iZza;
                                            str4 = str8;
                                            i2 = i5;
                                            if (zZzc && zZzd) {
                                                try {
                                                    StringBuilder sb2 = new StringBuilder(String.valueOf(str5).length() + 7);
                                                    sb2.append(str5);
                                                    sb2.append(".secure");
                                                    arrayList.add(zzun.zza(sb2.toString(), str4, str2, capabilitiesForType, zA, zZzi, zA2, false, true));
                                                    break;
                                                } catch (Exception e2) {
                                                    e = e2;
                                                    StringBuilder sb3 = new StringBuilder(String.valueOf(str5).length() + 24 + str2.length() + 1);
                                                    sb3.append("Failed to query codec ");
                                                    sb3.append(str5);
                                                    sb3.append(" (");
                                                    sb3.append(str2);
                                                    sb3.append(")");
                                                    zzee.zze("MediaCodecUtil", sb3.toString());
                                                    throw e;
                                                }
                                            }
                                        }
                                        i2 = i5;
                                        i = iZza;
                                        str4 = str8;
                                    }
                                }
                            } catch (Exception e3) {
                                e = e3;
                                str5 = name;
                            }
                        } else {
                            str3 = str7;
                        }
                        i = iZza;
                        str4 = str8;
                        i2 = i5;
                    }
                } else {
                    str6 = str6;
                    str3 = str7;
                    i2 = i4;
                    i = iZza;
                    str4 = str8;
                }
                i4 = i2 + 1;
                zzuxVar2 = zzuxVar;
                str7 = str3;
                str6 = str6;
                iZza = i;
                str8 = str4;
            }
            return arrayList;
        } catch (Exception e4) {
            throw new zzuy(e4, null);
        }
    }

    private static boolean zzi(MediaCodecInfo mediaCodecInfo, String str) {
        if (Build.VERSION.SDK_INT >= 29) {
            return androidx.media3.exoplayer.mediacodec.l.a(mediaCodecInfo);
        }
        if (zzas.zza(str)) {
            return true;
        }
        String strZza = zzgql.zza(mediaCodecInfo.getName());
        if (strZza.startsWith("arc.")) {
            return false;
        }
        if (strZza.startsWith("omx.google.") || strZza.startsWith("omx.ffmpeg.")) {
            return true;
        }
        if ((strZza.startsWith("omx.sec.") && strZza.contains(".sw.")) || strZza.equals("omx.qcom.video.decoder.hevcswvdec") || strZza.startsWith("c2.android.") || strZza.startsWith("c2.google.")) {
            return true;
        }
        return (strZza.startsWith("omx.") || strZza.startsWith("c2.")) ? false : true;
    }

    private static void zzj(List list, final zzvf zzvfVar) {
        Collections.sort(list, new Comparator() { // from class: com.google.android.gms.internal.ads.zzvd
            @Override // java.util.Comparator
            public final /* synthetic */ int compare(Object obj, Object obj2) {
                int i = zzvg.zza;
                zzvf zzvfVar2 = zzvfVar;
                return zzvfVar2.zza(obj2) - zzvfVar2.zza(obj);
            }
        });
    }
}
