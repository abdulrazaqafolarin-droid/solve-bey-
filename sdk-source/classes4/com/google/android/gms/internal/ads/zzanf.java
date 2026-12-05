package com.google.android.gms.internal.ads;

import android.text.Layout;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.fido.fido2.api.common.DevicePublicKeyStringDef;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzanf implements zzamf {
    private final XmlPullParserFactory zzi;
    private static final Pattern zzc = Pattern.compile("^([0-9][0-9]+):([0-9][0-9]):([0-9][0-9])(?:(\\.[0-9]+)|:([0-9][0-9])(?:\\.([0-9]+))?)?$");
    private static final Pattern zzd = Pattern.compile("^([0-9]+(?:\\.[0-9]+)?)(h|m|s|ms|f|t)$");
    private static final Pattern zze = Pattern.compile("^(([0-9]*.)?[0-9]+)(px|em|%)$");
    static final Pattern zza = Pattern.compile("^([-+]?\\d+\\.?\\d*?)%$");
    static final Pattern zzb = Pattern.compile("^([-+]?\\d+\\.?\\d*?)% ([-+]?\\d+\\.?\\d*?)%$");
    private static final Pattern zzf = Pattern.compile("^([-+]?\\d+\\.?\\d*?)px ([-+]?\\d+\\.?\\d*?)px$");
    private static final Pattern zzg = Pattern.compile("^(\\d+) (\\d+)$");
    private static final zzand zzh = new zzand(30.0f, 1, 1);

    public zzanf() {
        try {
            XmlPullParserFactory xmlPullParserFactoryNewInstance = XmlPullParserFactory.newInstance();
            this.zzi = xmlPullParserFactoryNewInstance;
            xmlPullParserFactoryNewInstance.setNamespaceAware(true);
        } catch (XmlPullParserException e) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e);
        }
    }

    private static String[] zzc(String str) {
        String strTrim = str.trim();
        if (strTrim.isEmpty()) {
            return new String[0];
        }
        String str2 = zzfj.zza;
        return strTrim.split("\\s+", -1);
    }

    /* JADX WARN: Code duplicated, block: B:194:0x034c  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v19 */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r11v21 */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v23 */
    /* JADX WARN: Type inference failed for: r11v24 */
    /* JADX WARN: Type inference failed for: r11v25 */
    /* JADX WARN: Type inference failed for: r11v26 */
    /* JADX WARN: Type inference failed for: r11v27 */
    /* JADX WARN: Type inference failed for: r11v28 */
    /* JADX WARN: Type inference failed for: r11v29 */
    /* JADX WARN: Type inference failed for: r11v30 */
    /* JADX WARN: Type inference failed for: r11v31 */
    /* JADX WARN: Type inference failed for: r11v32 */
    /* JADX WARN: Type inference failed for: r11v33 */
    /* JADX WARN: Type inference failed for: r11v34 */
    /* JADX WARN: Type inference failed for: r11v35 */
    /* JADX WARN: Type inference failed for: r11v36 */
    /* JADX WARN: Type inference failed for: r11v37 */
    /* JADX WARN: Type inference failed for: r11v38 */
    /* JADX WARN: Type inference failed for: r11v39 */
    /* JADX WARN: Type inference failed for: r11v40 */
    /* JADX WARN: Type inference failed for: r11v41 */
    /* JADX WARN: Type inference failed for: r11v42 */
    /* JADX WARN: Type inference failed for: r11v43 */
    /* JADX WARN: Type inference failed for: r11v44 */
    /* JADX WARN: Type inference failed for: r11v45 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v25 */
    /* JADX WARN: Type inference failed for: r7v27 */
    /* JADX WARN: Type inference failed for: r7v28 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v30 */
    /* JADX WARN: Type inference failed for: r7v31 */
    /* JADX WARN: Type inference failed for: r7v33 */
    /* JADX WARN: Type inference failed for: r7v34 */
    /* JADX WARN: Type inference failed for: r7v36 */
    /* JADX WARN: Type inference failed for: r7v37 */
    /* JADX WARN: Type inference failed for: r7v39 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v40 */
    /* JADX WARN: Type inference failed for: r7v42 */
    /* JADX WARN: Type inference failed for: r7v43 */
    /* JADX WARN: Type inference failed for: r7v45 */
    /* JADX WARN: Type inference failed for: r7v46 */
    /* JADX WARN: Type inference failed for: r7v48 */
    /* JADX WARN: Type inference failed for: r7v49 */
    /* JADX WARN: Type inference failed for: r7v50 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v87 */
    /* JADX WARN: Type inference failed for: r7v88 */
    /* JADX WARN: Type inference failed for: r7v9 */
    private static zzani zzd(XmlPullParser xmlPullParser, zzani zzaniVar) {
        ?? r7;
        Matcher matcher;
        byte b;
        int attributeCount = xmlPullParser.getAttributeCount();
        boolean z = false;
        zzani zzaniVarZze = zzaniVar;
        int i = 0;
        while (i < attributeCount) {
            String attributeValue = xmlPullParser.getAttributeValue(i);
            String attributeName = xmlPullParser.getAttributeName(i);
            ?? r11 = -1;
             = -1;
             = -1;
             = -1;
             = -1;
            ?? r12 = -1;
             = -1;
             = -1;
            ?? r13 = -1;
             = -1;
             = -1;
             = -1;
             = -1;
             = -1;
             = -1;
            ?? r14 = -1;
            r11 = -1;
            r11 = -1;
            switch (attributeName.hashCode()) {
                case -1550943582:
                    r7 = !attributeName.equals("fontStyle") ? -1 : 6;
                    break;
                case -1289044182:
                    r7 = !attributeName.equals("extent") ? -1 : 16;
                    break;
                case -1224696685:
                    r7 = !attributeName.equals("fontFamily") ? -1 : 3;
                    break;
                case -1065511464:
                    r7 = !attributeName.equals("textAlign") ? -1 : 7;
                    break;
                case -1008619738:
                    r7 = !attributeName.equals("origin") ? -1 : 15;
                    break;
                case -879295043:
                    r7 = !attributeName.equals("textDecoration") ? -1 : 12;
                    break;
                case -734428249:
                    r7 = !attributeName.equals("fontWeight") ? -1 : 5;
                    break;
                case 3355:
                    r7 = !attributeName.equals("id") ? -1 : z;
                    break;
                case 3511770:
                    r7 = !attributeName.equals("ruby") ? -1 : 10;
                    break;
                case 94842723:
                    r7 = !attributeName.equals("color") ? -1 : 2;
                    break;
                case 109403361:
                    r7 = !attributeName.equals("shear") ? -1 : 14;
                    break;
                case 110138194:
                    r7 = !attributeName.equals("textCombine") ? -1 : 9;
                    break;
                case 365601008:
                    r7 = !attributeName.equals("fontSize") ? -1 : 4;
                    break;
                case 921125321:
                    r7 = !attributeName.equals("textEmphasis") ? -1 : 13;
                    break;
                case 1115953443:
                    r7 = !attributeName.equals("rubyPosition") ? -1 : 11;
                    break;
                case 1287124693:
                    r7 = !attributeName.equals("backgroundColor") ? -1 : 1;
                    break;
                case 1754920356:
                    r7 = !attributeName.equals("multiRowAlign") ? -1 : 8;
                    break;
                default:
                    r7 = -1;
                    break;
            }
            switch (r7) {
                case 0:
                    if ("style".equals(xmlPullParser.getName())) {
                        zzaniVarZze = zze(zzaniVarZze);
                        zzaniVarZze.zzs(attributeValue);
                    }
                    break;
                case 1:
                    zzaniVarZze = zze(zzaniVarZze);
                    try {
                        zzaniVarZze.zzn(zzdp.zza(attributeValue));
                    } catch (IllegalArgumentException unused) {
                        zzee.zzc("TtmlParser", "Failed parsing background value: ".concat(String.valueOf(attributeValue)));
                    }
                    break;
                case 2:
                    zzaniVarZze = zze(zzaniVarZze);
                    try {
                        zzaniVarZze.zzk(zzdp.zza(attributeValue));
                    } catch (IllegalArgumentException unused2) {
                        zzee.zzc("TtmlParser", "Failed parsing color value: ".concat(String.valueOf(attributeValue)));
                    }
                    break;
                case 3:
                    zzaniVarZze = zze(zzaniVarZze);
                    zzaniVarZze.zzi(attributeValue);
                    break;
                case 4:
                    try {
                        zzaniVarZze = zze(zzaniVarZze);
                        String str = zzfj.zza;
                        String[] strArrSplit = attributeValue.split("\\s+", -1);
                        int length = strArrSplit.length;
                        if (length == 1) {
                            matcher = zze.matcher(attributeValue);
                        } else {
                            if (length != 2) {
                                StringBuilder sb = new StringBuilder(String.valueOf(length).length() + 41);
                                sb.append("Invalid number of entries for fontSize: ");
                                sb.append(length);
                                sb.append(".");
                                throw new zzamb(sb.toString());
                            }
                            matcher = zze.matcher(strArrSplit[1]);
                            zzee.zzc("TtmlParser", "Multiple values in fontSize attribute. Picking the second value for vertical font size and ignoring the first.");
                        }
                        if (!matcher.matches()) {
                            StringBuilder sb2 = new StringBuilder(attributeValue.length() + 36);
                            sb2.append("Invalid expression for fontSize: '");
                            sb2.append(attributeValue);
                            sb2.append("'.");
                            throw new zzamb(sb2.toString());
                        }
                        String strGroup = matcher.group(3);
                        if (strGroup == null) {
                            throw null;
                        }
                        int iHashCode = strGroup.hashCode();
                        if (iHashCode != 37) {
                            if (iHashCode != 3240) {
                                if (iHashCode == 3592 && strGroup.equals("px")) {
                                    b = 0;
                                } else {
                                    b = -1;
                                }
                            } else if (strGroup.equals("em")) {
                                b = 1;
                            } else {
                                b = -1;
                            }
                        } else if (strGroup.equals("%")) {
                            b = 2;
                        } else {
                            b = -1;
                        }
                        if (b == 0) {
                            zzaniVarZze.zzH(1);
                        } else if (b == 1) {
                            zzaniVarZze.zzH(2);
                        } else {
                            if (b != 2) {
                                StringBuilder sb3 = new StringBuilder(strGroup.length() + 30);
                                sb3.append("Invalid unit for fontSize: '");
                                sb3.append(strGroup);
                                sb3.append("'.");
                                throw new zzamb(sb3.toString());
                            }
                            zzaniVarZze.zzH(3);
                        }
                        String strGroup2 = matcher.group(1);
                        if (strGroup2 == null) {
                            throw null;
                        }
                        zzaniVarZze.zzG(Float.parseFloat(strGroup2));
                    } catch (zzamb unused3) {
                        zzee.zzc("TtmlParser", "Failed parsing fontSize value: ".concat(String.valueOf(attributeValue)));
                    }
                    break;
                case 5:
                    zzaniVarZze = zze(zzaniVarZze);
                    zzaniVarZze.zzf("bold".equalsIgnoreCase(attributeValue));
                    break;
                case 6:
                    zzaniVarZze = zze(zzaniVarZze);
                    zzaniVarZze.zzg("italic".equalsIgnoreCase(attributeValue));
                    break;
                case 7:
                    zzaniVarZze = zze(zzaniVarZze);
                    zzaniVarZze.zzz(zzf(attributeValue));
                    break;
                case 8:
                    zzaniVarZze = zze(zzaniVarZze);
                    zzaniVarZze.zzB(zzf(attributeValue));
                    break;
                case 9:
                    String strZza = zzgql.zza(attributeValue);
                    int iHashCode2 = strZza.hashCode();
                    if (iHashCode2 != 96673) {
                        if (iHashCode2 == 3387192 && strZza.equals(DevicePublicKeyStringDef.NONE)) {
                            r11 = z;
                        }
                    } else if (strZza.equals("all")) {
                        r11 = 1;
                    }
                    if (r11 == 0) {
                        zzaniVarZze = zze(zzaniVarZze);
                        zzaniVarZze.zzD(z);
                    } else if (r11 == 1) {
                        zzaniVarZze = zze(zzaniVarZze);
                        zzaniVarZze.zzD(true);
                    }
                    break;
                case 10:
                    String strZza2 = zzgql.zza(attributeValue);
                    switch (strZza2.hashCode()) {
                        case -618561360:
                            if (strZza2.equals("baseContainer")) {
                                r14 = 2;
                            }
                            break;
                        case -410956671:
                            if (strZza2.equals("container")) {
                                r14 = z;
                            }
                            break;
                        case -250518009:
                            if (strZza2.equals("delimiter")) {
                                r14 = 5;
                            }
                            break;
                        case -136074796:
                            if (strZza2.equals("textContainer")) {
                                r14 = 4;
                            }
                            break;
                        case 3016401:
                            if (strZza2.equals("base")) {
                                r14 = 1;
                            }
                            break;
                        case 3556653:
                            if (strZza2.equals("text")) {
                                r14 = 3;
                            }
                            break;
                    }
                    if (r14 == 0) {
                        zzaniVarZze = zze(zzaniVarZze);
                        zzaniVarZze.zzu(1);
                    } else if (r14 == 1 || r14 == 2) {
                        zzaniVarZze = zze(zzaniVarZze);
                        zzaniVarZze.zzu(2);
                    } else if (r14 == 3 || r14 == 4) {
                        zzaniVarZze = zze(zzaniVarZze);
                        zzaniVarZze.zzu(3);
                    } else if (r14 == 5) {
                        zzaniVarZze = zze(zzaniVarZze);
                        zzaniVarZze.zzu(4);
                    }
                    break;
                case 11:
                    String strZza3 = zzgql.zza(attributeValue);
                    int iHashCode3 = strZza3.hashCode();
                    if (iHashCode3 != -1392885889) {
                        if (iHashCode3 == 92734940 && strZza3.equals("after")) {
                            r13 = 1;
                        }
                    } else if (strZza3.equals("before")) {
                        r13 = z;
                    }
                    if (r13 == 0) {
                        zzaniVarZze = zze(zzaniVarZze);
                        zzaniVarZze.zzw(1);
                    } else if (r13 == 1) {
                        zzaniVarZze = zze(zzaniVarZze);
                        zzaniVarZze.zzw(2);
                    }
                    break;
                case 12:
                    String strZza4 = zzgql.zza(attributeValue);
                    switch (strZza4.hashCode()) {
                        case -1461280213:
                            if (strZza4.equals("nounderline")) {
                                r12 = 3;
                            }
                            break;
                        case -1026963764:
                            if (strZza4.equals("underline")) {
                                r12 = 2;
                            }
                            break;
                        case 913457136:
                            if (strZza4.equals("nolinethrough")) {
                                r12 = 1;
                            }
                            break;
                        case 1679736913:
                            if (strZza4.equals("linethrough")) {
                                r12 = z;
                            }
                            break;
                    }
                    if (r12 == 0) {
                        zzaniVarZze = zze(zzaniVarZze);
                        zzaniVarZze.zzc(true);
                    } else if (r12 == 1) {
                        zzaniVarZze = zze(zzaniVarZze);
                        zzaniVarZze.zzc(z);
                    } else if (r12 == 2) {
                        zzaniVarZze = zze(zzaniVarZze);
                        zzaniVarZze.zze(true);
                    } else if (r12 == 3) {
                        zzaniVarZze = zze(zzaniVarZze);
                        zzaniVarZze.zze(z);
                    }
                    break;
                case 13:
                    zzaniVarZze = zze(zzaniVarZze);
                    zzaniVarZze.zzF(zzanb.zza(attributeValue));
                    break;
                case 14:
                    zzani zzaniVarZze2 = zze(zzaniVarZze);
                    Matcher matcher2 = zza.matcher(attributeValue);
                    float fMin = Float.MAX_VALUE;
                    if (matcher2.matches()) {
                        try {
                            String strGroup3 = matcher2.group(1);
                            if (strGroup3 == null) {
                                throw null;
                            }
                            fMin = Math.min(100.0f, Math.max(-100.0f, Float.parseFloat(strGroup3)));
                        } catch (NumberFormatException e) {
                            zzee.zzd("TtmlParser", "Failed to parse shear: ".concat(String.valueOf(attributeValue)), e);
                        }
                    } else {
                        zzee.zzc("TtmlParser", "Invalid value for shear: ".concat(String.valueOf(attributeValue)));
                    }
                    zzaniVarZze2.zzp(fMin);
                    zzaniVarZze = zzaniVarZze2;
                    break;
                case 15:
                    zzaniVarZze = zze(zzaniVarZze);
                    zzaniVarZze.zzK(attributeValue);
                    break;
                case 16:
                    zzaniVarZze = zze(zzaniVarZze);
                    zzaniVarZze.zzM(attributeValue);
                    break;
            }
            i++;
            z = false;
        }
        return zzaniVarZze;
    }

    private static zzani zze(@Nullable zzani zzaniVar) {
        return zzaniVar == null ? new zzani() : zzaniVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:20:0x0042  */
    @Nullable
    private static Layout.Alignment zzf(String str) {
        byte b;
        switch (zzgql.zza(str)) {
            case "center":
                b = 4;
                break;
            case "end":
                b = 3;
                break;
            case "left":
                b = 0;
                break;
            case "right":
                b = 2;
                break;
            case "start":
                b = 1;
                break;
            default:
                b = -1;
                break;
        }
        if (b == 0 || b == 1) {
            return Layout.Alignment.ALIGN_NORMAL;
        }
        if (b == 2 || b == 3) {
            return Layout.Alignment.ALIGN_OPPOSITE;
        }
        if (b != 4) {
            return null;
        }
        return Layout.Alignment.ALIGN_CENTER;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00f2  */
    private static long zzg(String str, zzand zzandVar) throws zzamb {
        double d;
        double d2;
        Matcher matcher = zzc.matcher(str);
        byte b = 2;
        if (matcher.matches()) {
            String strGroup = matcher.group(1);
            strGroup.getClass();
            long j = Long.parseLong(strGroup) * 3600;
            String strGroup2 = matcher.group(2);
            strGroup2.getClass();
            long j2 = Long.parseLong(strGroup2) * 60;
            String strGroup3 = matcher.group(3);
            strGroup3.getClass();
            double d3 = j + j2;
            double d4 = Long.parseLong(strGroup3);
            String strGroup4 = matcher.group(4);
            double d5 = 0.0d;
            double d6 = strGroup4 != null ? Double.parseDouble(strGroup4) : 0.0d;
            double d7 = d3 + d4;
            String strGroup5 = matcher.group(5);
            double d8 = strGroup5 != null ? Long.parseLong(strGroup5) / zzandVar.zza : 0.0d;
            double d9 = d7 + d6;
            String strGroup6 = matcher.group(6);
            if (strGroup6 != null) {
                d5 = (Long.parseLong(strGroup6) / ((double) zzandVar.zzb)) / ((double) zzandVar.zza);
            }
            return (long) ((d9 + d8 + d5) * 1000000.0d);
        }
        Matcher matcher2 = zzd.matcher(str);
        if (!matcher2.matches()) {
            throw new zzamb("Malformed time expression: ".concat(String.valueOf(str)));
        }
        String strGroup7 = matcher2.group(1);
        strGroup7.getClass();
        double d10 = Double.parseDouble(strGroup7);
        String strGroup8 = matcher2.group(2);
        strGroup8.getClass();
        int iHashCode = strGroup8.hashCode();
        if (iHashCode != 102) {
            if (iHashCode != 104) {
                if (iHashCode != 109) {
                    if (iHashCode != 3494) {
                        if (iHashCode != 115) {
                            if (iHashCode == 116 && strGroup8.equals("t")) {
                                b = 5;
                            } else {
                                b = -1;
                            }
                        } else if (!strGroup8.equals("s")) {
                            b = -1;
                        }
                    } else if (strGroup8.equals("ms")) {
                        b = 3;
                    } else {
                        b = -1;
                    }
                } else if (strGroup8.equals("m")) {
                    b = 1;
                } else {
                    b = -1;
                }
            } else if (strGroup8.equals("h")) {
                b = 0;
            } else {
                b = -1;
            }
        } else if (strGroup8.equals("f")) {
            b = 4;
        } else {
            b = -1;
        }
        if (b != 0) {
            if (b != 1) {
                if (b == 3) {
                    d2 = 1000.0d;
                } else if (b == 4) {
                    d2 = zzandVar.zza;
                } else if (b == 5) {
                    d2 = zzandVar.zzc;
                }
                d10 /= d2;
            } else {
                d = 60.0d;
            }
            return (long) (d10 * 1000000.0d);
        }
        d = 3600.0d;
        d10 *= d;
        return (long) (d10 * 1000000.0d);
    }

    @Override // com.google.android.gms.internal.ads.zzamf
    public final void zza(byte[] bArr, int i, int i2, zzame zzameVar, zzdr zzdrVar) {
        zzalz.zza(zzb(bArr, i, i2), zzameVar, zzdrVar);
    }

    /* JADX WARN: Code duplicated, block: B:151:0x0320 A[Catch: IOException -> 0x0097, XmlPullParserException -> 0x009b, TRY_LEAVE, TryCatch #17 {IOException -> 0x0097, XmlPullParserException -> 0x009b, blocks: (B:3:0x0009, B:5:0x0069, B:7:0x0074, B:10:0x007c, B:13:0x008a, B:15:0x0092, B:21:0x00a1, B:23:0x00a9, B:27:0x00be, B:29:0x00da, B:31:0x00e4, B:32:0x00e8, B:34:0x00f4, B:36:0x00ff, B:65:0x0176, B:85:0x01d1, B:88:0x01e5, B:90:0x01eb, B:92:0x01f3, B:94:0x01fb, B:96:0x0203, B:98:0x020b, B:100:0x0213, B:102:0x0219, B:104:0x0221, B:106:0x0229, B:108:0x022f, B:110:0x0235, B:112:0x023b, B:114:0x0243, B:117:0x024c, B:426:0x0773, B:119:0x027d, B:121:0x0283, B:123:0x028c, B:125:0x029b, B:127:0x02a8, B:129:0x02be, B:131:0x02c4, B:291:0x056c, B:133:0x02d3, B:136:0x02df, B:275:0x051c, B:140:0x02fb, B:142:0x0303, B:144:0x030b, B:146:0x0313, B:151:0x0320, B:154:0x0339, B:156:0x033f, B:158:0x034c, B:184:0x03b4, B:186:0x03ba, B:188:0x03c0, B:190:0x03c8, B:192:0x03ce, B:195:0x03e1, B:197:0x03e7, B:199:0x03f4, B:223:0x046c, B:225:0x0474, B:245:0x04c0, B:247:0x04c8, B:273:0x050f, B:201:0x0400, B:203:0x0402, B:204:0x0403, B:205:0x0410, B:208:0x0418, B:211:0x0426, B:213:0x042c, B:215:0x0437, B:217:0x044b, B:219:0x044d, B:220:0x044e, B:221:0x045b, B:161:0x0356, B:163:0x0358, B:164:0x0359, B:166:0x0363, B:169:0x036d, B:172:0x0376, B:174:0x037c, B:176:0x0387, B:178:0x0398, B:180:0x039a, B:181:0x039b, B:182:0x03a3, B:278:0x052f, B:280:0x053c, B:282:0x0547, B:284:0x054d, B:286:0x0559, B:296:0x058d, B:299:0x05af, B:333:0x0619, B:335:0x0621, B:353:0x0667, B:403:0x0709, B:341:0x0635, B:344:0x063f, B:348:0x064d, B:351:0x0657, B:352:0x065f, B:358:0x0678, B:388:0x06db, B:390:0x06e9, B:392:0x06ee, B:379:0x06c4, B:68:0x0183, B:70:0x018f, B:73:0x0198, B:75:0x019e, B:77:0x01a9, B:79:0x01b6, B:81:0x01b8, B:82:0x01b9, B:40:0x0118, B:42:0x0124, B:45:0x012d, B:47:0x0133, B:49:0x013a, B:51:0x0140, B:57:0x0156, B:64:0x016e, B:60:0x0164, B:63:0x016d, B:407:0x0729, B:409:0x0736, B:412:0x073a, B:414:0x0744, B:416:0x074e, B:418:0x0755, B:419:0x0756, B:422:0x0768, B:425:0x0770, B:430:0x078f), top: B:461:0x0009, inners: #4, #6, #8, #9, #16 }] */
    /* JADX WARN: Code duplicated, block: B:153:0x0336  */
    /* JADX WARN: Code duplicated, block: B:156:0x033f A[Catch: IOException -> 0x0097, XmlPullParserException -> 0x009b, NumberFormatException -> 0x0359, TryCatch #8 {NumberFormatException -> 0x0359, blocks: (B:154:0x0339, B:156:0x033f, B:158:0x034c, B:161:0x0356, B:163:0x0358), top: B:449:0x0339, outer: #17 }] */
    /* JADX WARN: Code duplicated, block: B:158:0x034c A[Catch: IOException -> 0x0097, XmlPullParserException -> 0x009b, NumberFormatException -> 0x0359, TryCatch #8 {NumberFormatException -> 0x0359, blocks: (B:154:0x0339, B:156:0x033f, B:158:0x034c, B:161:0x0356, B:163:0x0358), top: B:449:0x0339, outer: #17 }] */
    /* JADX WARN: Code duplicated, block: B:166:0x0363 A[Catch: IOException -> 0x0097, XmlPullParserException -> 0x009b, TryCatch #17 {IOException -> 0x0097, XmlPullParserException -> 0x009b, blocks: (B:3:0x0009, B:5:0x0069, B:7:0x0074, B:10:0x007c, B:13:0x008a, B:15:0x0092, B:21:0x00a1, B:23:0x00a9, B:27:0x00be, B:29:0x00da, B:31:0x00e4, B:32:0x00e8, B:34:0x00f4, B:36:0x00ff, B:65:0x0176, B:85:0x01d1, B:88:0x01e5, B:90:0x01eb, B:92:0x01f3, B:94:0x01fb, B:96:0x0203, B:98:0x020b, B:100:0x0213, B:102:0x0219, B:104:0x0221, B:106:0x0229, B:108:0x022f, B:110:0x0235, B:112:0x023b, B:114:0x0243, B:117:0x024c, B:426:0x0773, B:119:0x027d, B:121:0x0283, B:123:0x028c, B:125:0x029b, B:127:0x02a8, B:129:0x02be, B:131:0x02c4, B:291:0x056c, B:133:0x02d3, B:136:0x02df, B:275:0x051c, B:140:0x02fb, B:142:0x0303, B:144:0x030b, B:146:0x0313, B:151:0x0320, B:154:0x0339, B:156:0x033f, B:158:0x034c, B:184:0x03b4, B:186:0x03ba, B:188:0x03c0, B:190:0x03c8, B:192:0x03ce, B:195:0x03e1, B:197:0x03e7, B:199:0x03f4, B:223:0x046c, B:225:0x0474, B:245:0x04c0, B:247:0x04c8, B:273:0x050f, B:201:0x0400, B:203:0x0402, B:204:0x0403, B:205:0x0410, B:208:0x0418, B:211:0x0426, B:213:0x042c, B:215:0x0437, B:217:0x044b, B:219:0x044d, B:220:0x044e, B:221:0x045b, B:161:0x0356, B:163:0x0358, B:164:0x0359, B:166:0x0363, B:169:0x036d, B:172:0x0376, B:174:0x037c, B:176:0x0387, B:178:0x0398, B:180:0x039a, B:181:0x039b, B:182:0x03a3, B:278:0x052f, B:280:0x053c, B:282:0x0547, B:284:0x054d, B:286:0x0559, B:296:0x058d, B:299:0x05af, B:333:0x0619, B:335:0x0621, B:353:0x0667, B:403:0x0709, B:341:0x0635, B:344:0x063f, B:348:0x064d, B:351:0x0657, B:352:0x065f, B:358:0x0678, B:388:0x06db, B:390:0x06e9, B:392:0x06ee, B:379:0x06c4, B:68:0x0183, B:70:0x018f, B:73:0x0198, B:75:0x019e, B:77:0x01a9, B:79:0x01b6, B:81:0x01b8, B:82:0x01b9, B:40:0x0118, B:42:0x0124, B:45:0x012d, B:47:0x0133, B:49:0x013a, B:51:0x0140, B:57:0x0156, B:64:0x016e, B:60:0x0164, B:63:0x016d, B:407:0x0729, B:409:0x0736, B:412:0x073a, B:414:0x0744, B:416:0x074e, B:418:0x0755, B:419:0x0756, B:422:0x0768, B:425:0x0770, B:430:0x078f), top: B:461:0x0009, inners: #4, #6, #8, #9, #16 }] */
    /* JADX WARN: Code duplicated, block: B:168:0x036b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:169:0x036d A[Catch: IOException -> 0x0097, XmlPullParserException -> 0x009b, TRY_LEAVE, TryCatch #17 {IOException -> 0x0097, XmlPullParserException -> 0x009b, blocks: (B:3:0x0009, B:5:0x0069, B:7:0x0074, B:10:0x007c, B:13:0x008a, B:15:0x0092, B:21:0x00a1, B:23:0x00a9, B:27:0x00be, B:29:0x00da, B:31:0x00e4, B:32:0x00e8, B:34:0x00f4, B:36:0x00ff, B:65:0x0176, B:85:0x01d1, B:88:0x01e5, B:90:0x01eb, B:92:0x01f3, B:94:0x01fb, B:96:0x0203, B:98:0x020b, B:100:0x0213, B:102:0x0219, B:104:0x0221, B:106:0x0229, B:108:0x022f, B:110:0x0235, B:112:0x023b, B:114:0x0243, B:117:0x024c, B:426:0x0773, B:119:0x027d, B:121:0x0283, B:123:0x028c, B:125:0x029b, B:127:0x02a8, B:129:0x02be, B:131:0x02c4, B:291:0x056c, B:133:0x02d3, B:136:0x02df, B:275:0x051c, B:140:0x02fb, B:142:0x0303, B:144:0x030b, B:146:0x0313, B:151:0x0320, B:154:0x0339, B:156:0x033f, B:158:0x034c, B:184:0x03b4, B:186:0x03ba, B:188:0x03c0, B:190:0x03c8, B:192:0x03ce, B:195:0x03e1, B:197:0x03e7, B:199:0x03f4, B:223:0x046c, B:225:0x0474, B:245:0x04c0, B:247:0x04c8, B:273:0x050f, B:201:0x0400, B:203:0x0402, B:204:0x0403, B:205:0x0410, B:208:0x0418, B:211:0x0426, B:213:0x042c, B:215:0x0437, B:217:0x044b, B:219:0x044d, B:220:0x044e, B:221:0x045b, B:161:0x0356, B:163:0x0358, B:164:0x0359, B:166:0x0363, B:169:0x036d, B:172:0x0376, B:174:0x037c, B:176:0x0387, B:178:0x0398, B:180:0x039a, B:181:0x039b, B:182:0x03a3, B:278:0x052f, B:280:0x053c, B:282:0x0547, B:284:0x054d, B:286:0x0559, B:296:0x058d, B:299:0x05af, B:333:0x0619, B:335:0x0621, B:353:0x0667, B:403:0x0709, B:341:0x0635, B:344:0x063f, B:348:0x064d, B:351:0x0657, B:352:0x065f, B:358:0x0678, B:388:0x06db, B:390:0x06e9, B:392:0x06ee, B:379:0x06c4, B:68:0x0183, B:70:0x018f, B:73:0x0198, B:75:0x019e, B:77:0x01a9, B:79:0x01b6, B:81:0x01b8, B:82:0x01b9, B:40:0x0118, B:42:0x0124, B:45:0x012d, B:47:0x0133, B:49:0x013a, B:51:0x0140, B:57:0x0156, B:64:0x016e, B:60:0x0164, B:63:0x016d, B:407:0x0729, B:409:0x0736, B:412:0x073a, B:414:0x0744, B:416:0x074e, B:418:0x0755, B:419:0x0756, B:422:0x0768, B:425:0x0770, B:430:0x078f), top: B:461:0x0009, inners: #4, #6, #8, #9, #16 }] */
    /* JADX WARN: Code duplicated, block: B:171:0x0375  */
    /* JADX WARN: Code duplicated, block: B:174:0x037c A[Catch: IOException -> 0x0097, XmlPullParserException -> 0x009b, NumberFormatException -> 0x039b, TryCatch #9 {NumberFormatException -> 0x039b, blocks: (B:172:0x0376, B:174:0x037c, B:176:0x0387, B:178:0x0398, B:180:0x039a), top: B:450:0x0376, outer: #17 }] */
    /* JADX WARN: Code duplicated, block: B:176:0x0387 A[Catch: IOException -> 0x0097, XmlPullParserException -> 0x009b, NumberFormatException -> 0x039b, TryCatch #9 {NumberFormatException -> 0x039b, blocks: (B:172:0x0376, B:174:0x037c, B:176:0x0387, B:178:0x0398, B:180:0x039a), top: B:450:0x0376, outer: #17 }] */
    /* JADX WARN: Code duplicated, block: B:182:0x03a3 A[Catch: IOException -> 0x0097, XmlPullParserException -> 0x009b, TryCatch #17 {IOException -> 0x0097, XmlPullParserException -> 0x009b, blocks: (B:3:0x0009, B:5:0x0069, B:7:0x0074, B:10:0x007c, B:13:0x008a, B:15:0x0092, B:21:0x00a1, B:23:0x00a9, B:27:0x00be, B:29:0x00da, B:31:0x00e4, B:32:0x00e8, B:34:0x00f4, B:36:0x00ff, B:65:0x0176, B:85:0x01d1, B:88:0x01e5, B:90:0x01eb, B:92:0x01f3, B:94:0x01fb, B:96:0x0203, B:98:0x020b, B:100:0x0213, B:102:0x0219, B:104:0x0221, B:106:0x0229, B:108:0x022f, B:110:0x0235, B:112:0x023b, B:114:0x0243, B:117:0x024c, B:426:0x0773, B:119:0x027d, B:121:0x0283, B:123:0x028c, B:125:0x029b, B:127:0x02a8, B:129:0x02be, B:131:0x02c4, B:291:0x056c, B:133:0x02d3, B:136:0x02df, B:275:0x051c, B:140:0x02fb, B:142:0x0303, B:144:0x030b, B:146:0x0313, B:151:0x0320, B:154:0x0339, B:156:0x033f, B:158:0x034c, B:184:0x03b4, B:186:0x03ba, B:188:0x03c0, B:190:0x03c8, B:192:0x03ce, B:195:0x03e1, B:197:0x03e7, B:199:0x03f4, B:223:0x046c, B:225:0x0474, B:245:0x04c0, B:247:0x04c8, B:273:0x050f, B:201:0x0400, B:203:0x0402, B:204:0x0403, B:205:0x0410, B:208:0x0418, B:211:0x0426, B:213:0x042c, B:215:0x0437, B:217:0x044b, B:219:0x044d, B:220:0x044e, B:221:0x045b, B:161:0x0356, B:163:0x0358, B:164:0x0359, B:166:0x0363, B:169:0x036d, B:172:0x0376, B:174:0x037c, B:176:0x0387, B:178:0x0398, B:180:0x039a, B:181:0x039b, B:182:0x03a3, B:278:0x052f, B:280:0x053c, B:282:0x0547, B:284:0x054d, B:286:0x0559, B:296:0x058d, B:299:0x05af, B:333:0x0619, B:335:0x0621, B:353:0x0667, B:403:0x0709, B:341:0x0635, B:344:0x063f, B:348:0x064d, B:351:0x0657, B:352:0x065f, B:358:0x0678, B:388:0x06db, B:390:0x06e9, B:392:0x06ee, B:379:0x06c4, B:68:0x0183, B:70:0x018f, B:73:0x0198, B:75:0x019e, B:77:0x01a9, B:79:0x01b6, B:81:0x01b8, B:82:0x01b9, B:40:0x0118, B:42:0x0124, B:45:0x012d, B:47:0x0133, B:49:0x013a, B:51:0x0140, B:57:0x0156, B:64:0x016e, B:60:0x0164, B:63:0x016d, B:407:0x0729, B:409:0x0736, B:412:0x073a, B:414:0x0744, B:416:0x074e, B:418:0x0755, B:419:0x0756, B:422:0x0768, B:425:0x0770, B:430:0x078f), top: B:461:0x0009, inners: #4, #6, #8, #9, #16 }] */
    /* JADX WARN: Code duplicated, block: B:183:0x03ab  */
    /* JADX WARN: Code duplicated, block: B:192:0x03ce A[Catch: IOException -> 0x0097, XmlPullParserException -> 0x009b, TRY_LEAVE, TryCatch #17 {IOException -> 0x0097, XmlPullParserException -> 0x009b, blocks: (B:3:0x0009, B:5:0x0069, B:7:0x0074, B:10:0x007c, B:13:0x008a, B:15:0x0092, B:21:0x00a1, B:23:0x00a9, B:27:0x00be, B:29:0x00da, B:31:0x00e4, B:32:0x00e8, B:34:0x00f4, B:36:0x00ff, B:65:0x0176, B:85:0x01d1, B:88:0x01e5, B:90:0x01eb, B:92:0x01f3, B:94:0x01fb, B:96:0x0203, B:98:0x020b, B:100:0x0213, B:102:0x0219, B:104:0x0221, B:106:0x0229, B:108:0x022f, B:110:0x0235, B:112:0x023b, B:114:0x0243, B:117:0x024c, B:426:0x0773, B:119:0x027d, B:121:0x0283, B:123:0x028c, B:125:0x029b, B:127:0x02a8, B:129:0x02be, B:131:0x02c4, B:291:0x056c, B:133:0x02d3, B:136:0x02df, B:275:0x051c, B:140:0x02fb, B:142:0x0303, B:144:0x030b, B:146:0x0313, B:151:0x0320, B:154:0x0339, B:156:0x033f, B:158:0x034c, B:184:0x03b4, B:186:0x03ba, B:188:0x03c0, B:190:0x03c8, B:192:0x03ce, B:195:0x03e1, B:197:0x03e7, B:199:0x03f4, B:223:0x046c, B:225:0x0474, B:245:0x04c0, B:247:0x04c8, B:273:0x050f, B:201:0x0400, B:203:0x0402, B:204:0x0403, B:205:0x0410, B:208:0x0418, B:211:0x0426, B:213:0x042c, B:215:0x0437, B:217:0x044b, B:219:0x044d, B:220:0x044e, B:221:0x045b, B:161:0x0356, B:163:0x0358, B:164:0x0359, B:166:0x0363, B:169:0x036d, B:172:0x0376, B:174:0x037c, B:176:0x0387, B:178:0x0398, B:180:0x039a, B:181:0x039b, B:182:0x03a3, B:278:0x052f, B:280:0x053c, B:282:0x0547, B:284:0x054d, B:286:0x0559, B:296:0x058d, B:299:0x05af, B:333:0x0619, B:335:0x0621, B:353:0x0667, B:403:0x0709, B:341:0x0635, B:344:0x063f, B:348:0x064d, B:351:0x0657, B:352:0x065f, B:358:0x0678, B:388:0x06db, B:390:0x06e9, B:392:0x06ee, B:379:0x06c4, B:68:0x0183, B:70:0x018f, B:73:0x0198, B:75:0x019e, B:77:0x01a9, B:79:0x01b6, B:81:0x01b8, B:82:0x01b9, B:40:0x0118, B:42:0x0124, B:45:0x012d, B:47:0x0133, B:49:0x013a, B:51:0x0140, B:57:0x0156, B:64:0x016e, B:60:0x0164, B:63:0x016d, B:407:0x0729, B:409:0x0736, B:412:0x073a, B:414:0x0744, B:416:0x074e, B:418:0x0755, B:419:0x0756, B:422:0x0768, B:425:0x0770, B:430:0x078f), top: B:461:0x0009, inners: #4, #6, #8, #9, #16 }] */
    /* JADX WARN: Code duplicated, block: B:194:0x03e0  */
    /* JADX WARN: Code duplicated, block: B:197:0x03e7 A[Catch: IOException -> 0x0097, XmlPullParserException -> 0x009b, NumberFormatException -> 0x0403, TryCatch #4 {NumberFormatException -> 0x0403, blocks: (B:195:0x03e1, B:197:0x03e7, B:199:0x03f4, B:201:0x0400, B:203:0x0402), top: B:443:0x03e1, outer: #17 }] */
    /* JADX WARN: Code duplicated, block: B:199:0x03f4 A[Catch: IOException -> 0x0097, XmlPullParserException -> 0x009b, NumberFormatException -> 0x0403, TryCatch #4 {NumberFormatException -> 0x0403, blocks: (B:195:0x03e1, B:197:0x03e7, B:199:0x03f4, B:201:0x0400, B:203:0x0402), top: B:443:0x03e1, outer: #17 }] */
    /* JADX WARN: Code duplicated, block: B:205:0x0410 A[Catch: IOException -> 0x0097, XmlPullParserException -> 0x009b, TryCatch #17 {IOException -> 0x0097, XmlPullParserException -> 0x009b, blocks: (B:3:0x0009, B:5:0x0069, B:7:0x0074, B:10:0x007c, B:13:0x008a, B:15:0x0092, B:21:0x00a1, B:23:0x00a9, B:27:0x00be, B:29:0x00da, B:31:0x00e4, B:32:0x00e8, B:34:0x00f4, B:36:0x00ff, B:65:0x0176, B:85:0x01d1, B:88:0x01e5, B:90:0x01eb, B:92:0x01f3, B:94:0x01fb, B:96:0x0203, B:98:0x020b, B:100:0x0213, B:102:0x0219, B:104:0x0221, B:106:0x0229, B:108:0x022f, B:110:0x0235, B:112:0x023b, B:114:0x0243, B:117:0x024c, B:426:0x0773, B:119:0x027d, B:121:0x0283, B:123:0x028c, B:125:0x029b, B:127:0x02a8, B:129:0x02be, B:131:0x02c4, B:291:0x056c, B:133:0x02d3, B:136:0x02df, B:275:0x051c, B:140:0x02fb, B:142:0x0303, B:144:0x030b, B:146:0x0313, B:151:0x0320, B:154:0x0339, B:156:0x033f, B:158:0x034c, B:184:0x03b4, B:186:0x03ba, B:188:0x03c0, B:190:0x03c8, B:192:0x03ce, B:195:0x03e1, B:197:0x03e7, B:199:0x03f4, B:223:0x046c, B:225:0x0474, B:245:0x04c0, B:247:0x04c8, B:273:0x050f, B:201:0x0400, B:203:0x0402, B:204:0x0403, B:205:0x0410, B:208:0x0418, B:211:0x0426, B:213:0x042c, B:215:0x0437, B:217:0x044b, B:219:0x044d, B:220:0x044e, B:221:0x045b, B:161:0x0356, B:163:0x0358, B:164:0x0359, B:166:0x0363, B:169:0x036d, B:172:0x0376, B:174:0x037c, B:176:0x0387, B:178:0x0398, B:180:0x039a, B:181:0x039b, B:182:0x03a3, B:278:0x052f, B:280:0x053c, B:282:0x0547, B:284:0x054d, B:286:0x0559, B:296:0x058d, B:299:0x05af, B:333:0x0619, B:335:0x0621, B:353:0x0667, B:403:0x0709, B:341:0x0635, B:344:0x063f, B:348:0x064d, B:351:0x0657, B:352:0x065f, B:358:0x0678, B:388:0x06db, B:390:0x06e9, B:392:0x06ee, B:379:0x06c4, B:68:0x0183, B:70:0x018f, B:73:0x0198, B:75:0x019e, B:77:0x01a9, B:79:0x01b6, B:81:0x01b8, B:82:0x01b9, B:40:0x0118, B:42:0x0124, B:45:0x012d, B:47:0x0133, B:49:0x013a, B:51:0x0140, B:57:0x0156, B:64:0x016e, B:60:0x0164, B:63:0x016d, B:407:0x0729, B:409:0x0736, B:412:0x073a, B:414:0x0744, B:416:0x074e, B:418:0x0755, B:419:0x0756, B:422:0x0768, B:425:0x0770, B:430:0x078f), top: B:461:0x0009, inners: #4, #6, #8, #9, #16 }] */
    /* JADX WARN: Code duplicated, block: B:207:0x0416 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:208:0x0418 A[Catch: IOException -> 0x0097, XmlPullParserException -> 0x009b, TRY_LEAVE, TryCatch #17 {IOException -> 0x0097, XmlPullParserException -> 0x009b, blocks: (B:3:0x0009, B:5:0x0069, B:7:0x0074, B:10:0x007c, B:13:0x008a, B:15:0x0092, B:21:0x00a1, B:23:0x00a9, B:27:0x00be, B:29:0x00da, B:31:0x00e4, B:32:0x00e8, B:34:0x00f4, B:36:0x00ff, B:65:0x0176, B:85:0x01d1, B:88:0x01e5, B:90:0x01eb, B:92:0x01f3, B:94:0x01fb, B:96:0x0203, B:98:0x020b, B:100:0x0213, B:102:0x0219, B:104:0x0221, B:106:0x0229, B:108:0x022f, B:110:0x0235, B:112:0x023b, B:114:0x0243, B:117:0x024c, B:426:0x0773, B:119:0x027d, B:121:0x0283, B:123:0x028c, B:125:0x029b, B:127:0x02a8, B:129:0x02be, B:131:0x02c4, B:291:0x056c, B:133:0x02d3, B:136:0x02df, B:275:0x051c, B:140:0x02fb, B:142:0x0303, B:144:0x030b, B:146:0x0313, B:151:0x0320, B:154:0x0339, B:156:0x033f, B:158:0x034c, B:184:0x03b4, B:186:0x03ba, B:188:0x03c0, B:190:0x03c8, B:192:0x03ce, B:195:0x03e1, B:197:0x03e7, B:199:0x03f4, B:223:0x046c, B:225:0x0474, B:245:0x04c0, B:247:0x04c8, B:273:0x050f, B:201:0x0400, B:203:0x0402, B:204:0x0403, B:205:0x0410, B:208:0x0418, B:211:0x0426, B:213:0x042c, B:215:0x0437, B:217:0x044b, B:219:0x044d, B:220:0x044e, B:221:0x045b, B:161:0x0356, B:163:0x0358, B:164:0x0359, B:166:0x0363, B:169:0x036d, B:172:0x0376, B:174:0x037c, B:176:0x0387, B:178:0x0398, B:180:0x039a, B:181:0x039b, B:182:0x03a3, B:278:0x052f, B:280:0x053c, B:282:0x0547, B:284:0x054d, B:286:0x0559, B:296:0x058d, B:299:0x05af, B:333:0x0619, B:335:0x0621, B:353:0x0667, B:403:0x0709, B:341:0x0635, B:344:0x063f, B:348:0x064d, B:351:0x0657, B:352:0x065f, B:358:0x0678, B:388:0x06db, B:390:0x06e9, B:392:0x06ee, B:379:0x06c4, B:68:0x0183, B:70:0x018f, B:73:0x0198, B:75:0x019e, B:77:0x01a9, B:79:0x01b6, B:81:0x01b8, B:82:0x01b9, B:40:0x0118, B:42:0x0124, B:45:0x012d, B:47:0x0133, B:49:0x013a, B:51:0x0140, B:57:0x0156, B:64:0x016e, B:60:0x0164, B:63:0x016d, B:407:0x0729, B:409:0x0736, B:412:0x073a, B:414:0x0744, B:416:0x074e, B:418:0x0755, B:419:0x0756, B:422:0x0768, B:425:0x0770, B:430:0x078f), top: B:461:0x0009, inners: #4, #6, #8, #9, #16 }] */
    /* JADX WARN: Code duplicated, block: B:210:0x0425  */
    /* JADX WARN: Code duplicated, block: B:213:0x042c A[Catch: IOException -> 0x0097, XmlPullParserException -> 0x009b, NumberFormatException -> 0x044e, TryCatch #16 {NumberFormatException -> 0x044e, blocks: (B:211:0x0426, B:213:0x042c, B:215:0x0437, B:217:0x044b, B:219:0x044d), top: B:460:0x0426, outer: #17 }] */
    /* JADX WARN: Code duplicated, block: B:215:0x0437 A[Catch: IOException -> 0x0097, XmlPullParserException -> 0x009b, NumberFormatException -> 0x044e, TryCatch #16 {NumberFormatException -> 0x044e, blocks: (B:211:0x0426, B:213:0x042c, B:215:0x0437, B:217:0x044b, B:219:0x044d), top: B:460:0x0426, outer: #17 }] */
    /* JADX WARN: Code duplicated, block: B:221:0x045b A[Catch: IOException -> 0x0097, XmlPullParserException -> 0x009b, TryCatch #17 {IOException -> 0x0097, XmlPullParserException -> 0x009b, blocks: (B:3:0x0009, B:5:0x0069, B:7:0x0074, B:10:0x007c, B:13:0x008a, B:15:0x0092, B:21:0x00a1, B:23:0x00a9, B:27:0x00be, B:29:0x00da, B:31:0x00e4, B:32:0x00e8, B:34:0x00f4, B:36:0x00ff, B:65:0x0176, B:85:0x01d1, B:88:0x01e5, B:90:0x01eb, B:92:0x01f3, B:94:0x01fb, B:96:0x0203, B:98:0x020b, B:100:0x0213, B:102:0x0219, B:104:0x0221, B:106:0x0229, B:108:0x022f, B:110:0x0235, B:112:0x023b, B:114:0x0243, B:117:0x024c, B:426:0x0773, B:119:0x027d, B:121:0x0283, B:123:0x028c, B:125:0x029b, B:127:0x02a8, B:129:0x02be, B:131:0x02c4, B:291:0x056c, B:133:0x02d3, B:136:0x02df, B:275:0x051c, B:140:0x02fb, B:142:0x0303, B:144:0x030b, B:146:0x0313, B:151:0x0320, B:154:0x0339, B:156:0x033f, B:158:0x034c, B:184:0x03b4, B:186:0x03ba, B:188:0x03c0, B:190:0x03c8, B:192:0x03ce, B:195:0x03e1, B:197:0x03e7, B:199:0x03f4, B:223:0x046c, B:225:0x0474, B:245:0x04c0, B:247:0x04c8, B:273:0x050f, B:201:0x0400, B:203:0x0402, B:204:0x0403, B:205:0x0410, B:208:0x0418, B:211:0x0426, B:213:0x042c, B:215:0x0437, B:217:0x044b, B:219:0x044d, B:220:0x044e, B:221:0x045b, B:161:0x0356, B:163:0x0358, B:164:0x0359, B:166:0x0363, B:169:0x036d, B:172:0x0376, B:174:0x037c, B:176:0x0387, B:178:0x0398, B:180:0x039a, B:181:0x039b, B:182:0x03a3, B:278:0x052f, B:280:0x053c, B:282:0x0547, B:284:0x054d, B:286:0x0559, B:296:0x058d, B:299:0x05af, B:333:0x0619, B:335:0x0621, B:353:0x0667, B:403:0x0709, B:341:0x0635, B:344:0x063f, B:348:0x064d, B:351:0x0657, B:352:0x065f, B:358:0x0678, B:388:0x06db, B:390:0x06e9, B:392:0x06ee, B:379:0x06c4, B:68:0x0183, B:70:0x018f, B:73:0x0198, B:75:0x019e, B:77:0x01a9, B:79:0x01b6, B:81:0x01b8, B:82:0x01b9, B:40:0x0118, B:42:0x0124, B:45:0x012d, B:47:0x0133, B:49:0x013a, B:51:0x0140, B:57:0x0156, B:64:0x016e, B:60:0x0164, B:63:0x016d, B:407:0x0729, B:409:0x0736, B:412:0x073a, B:414:0x0744, B:416:0x074e, B:418:0x0755, B:419:0x0756, B:422:0x0768, B:425:0x0770, B:430:0x078f), top: B:461:0x0009, inners: #4, #6, #8, #9, #16 }] */
    /* JADX WARN: Code duplicated, block: B:222:0x0468  */
    /* JADX WARN: Code duplicated, block: B:225:0x0474 A[Catch: IOException -> 0x0097, XmlPullParserException -> 0x009b, TRY_LEAVE, TryCatch #17 {IOException -> 0x0097, XmlPullParserException -> 0x009b, blocks: (B:3:0x0009, B:5:0x0069, B:7:0x0074, B:10:0x007c, B:13:0x008a, B:15:0x0092, B:21:0x00a1, B:23:0x00a9, B:27:0x00be, B:29:0x00da, B:31:0x00e4, B:32:0x00e8, B:34:0x00f4, B:36:0x00ff, B:65:0x0176, B:85:0x01d1, B:88:0x01e5, B:90:0x01eb, B:92:0x01f3, B:94:0x01fb, B:96:0x0203, B:98:0x020b, B:100:0x0213, B:102:0x0219, B:104:0x0221, B:106:0x0229, B:108:0x022f, B:110:0x0235, B:112:0x023b, B:114:0x0243, B:117:0x024c, B:426:0x0773, B:119:0x027d, B:121:0x0283, B:123:0x028c, B:125:0x029b, B:127:0x02a8, B:129:0x02be, B:131:0x02c4, B:291:0x056c, B:133:0x02d3, B:136:0x02df, B:275:0x051c, B:140:0x02fb, B:142:0x0303, B:144:0x030b, B:146:0x0313, B:151:0x0320, B:154:0x0339, B:156:0x033f, B:158:0x034c, B:184:0x03b4, B:186:0x03ba, B:188:0x03c0, B:190:0x03c8, B:192:0x03ce, B:195:0x03e1, B:197:0x03e7, B:199:0x03f4, B:223:0x046c, B:225:0x0474, B:245:0x04c0, B:247:0x04c8, B:273:0x050f, B:201:0x0400, B:203:0x0402, B:204:0x0403, B:205:0x0410, B:208:0x0418, B:211:0x0426, B:213:0x042c, B:215:0x0437, B:217:0x044b, B:219:0x044d, B:220:0x044e, B:221:0x045b, B:161:0x0356, B:163:0x0358, B:164:0x0359, B:166:0x0363, B:169:0x036d, B:172:0x0376, B:174:0x037c, B:176:0x0387, B:178:0x0398, B:180:0x039a, B:181:0x039b, B:182:0x03a3, B:278:0x052f, B:280:0x053c, B:282:0x0547, B:284:0x054d, B:286:0x0559, B:296:0x058d, B:299:0x05af, B:333:0x0619, B:335:0x0621, B:353:0x0667, B:403:0x0709, B:341:0x0635, B:344:0x063f, B:348:0x064d, B:351:0x0657, B:352:0x065f, B:358:0x0678, B:388:0x06db, B:390:0x06e9, B:392:0x06ee, B:379:0x06c4, B:68:0x0183, B:70:0x018f, B:73:0x0198, B:75:0x019e, B:77:0x01a9, B:79:0x01b6, B:81:0x01b8, B:82:0x01b9, B:40:0x0118, B:42:0x0124, B:45:0x012d, B:47:0x0133, B:49:0x013a, B:51:0x0140, B:57:0x0156, B:64:0x016e, B:60:0x0164, B:63:0x016d, B:407:0x0729, B:409:0x0736, B:412:0x073a, B:414:0x0744, B:416:0x074e, B:418:0x0755, B:419:0x0756, B:422:0x0768, B:425:0x0770, B:430:0x078f), top: B:461:0x0009, inners: #4, #6, #8, #9, #16 }] */
    /* JADX WARN: Code duplicated, block: B:228:0x0481  */
    /* JADX WARN: Code duplicated, block: B:234:0x0491  */
    /* JADX WARN: Code duplicated, block: B:236:0x0499  */
    /* JADX WARN: Code duplicated, block: B:237:0x049c  */
    /* JADX WARN: Code duplicated, block: B:239:0x049f  */
    /* JADX WARN: Code duplicated, block: B:241:0x04a2  */
    /* JADX WARN: Code duplicated, block: B:242:0x04a9  */
    /* JADX WARN: Code duplicated, block: B:243:0x04b2  */
    /* JADX WARN: Code duplicated, block: B:247:0x04c8 A[Catch: IOException -> 0x0097, XmlPullParserException -> 0x009b, TRY_LEAVE, TryCatch #17 {IOException -> 0x0097, XmlPullParserException -> 0x009b, blocks: (B:3:0x0009, B:5:0x0069, B:7:0x0074, B:10:0x007c, B:13:0x008a, B:15:0x0092, B:21:0x00a1, B:23:0x00a9, B:27:0x00be, B:29:0x00da, B:31:0x00e4, B:32:0x00e8, B:34:0x00f4, B:36:0x00ff, B:65:0x0176, B:85:0x01d1, B:88:0x01e5, B:90:0x01eb, B:92:0x01f3, B:94:0x01fb, B:96:0x0203, B:98:0x020b, B:100:0x0213, B:102:0x0219, B:104:0x0221, B:106:0x0229, B:108:0x022f, B:110:0x0235, B:112:0x023b, B:114:0x0243, B:117:0x024c, B:426:0x0773, B:119:0x027d, B:121:0x0283, B:123:0x028c, B:125:0x029b, B:127:0x02a8, B:129:0x02be, B:131:0x02c4, B:291:0x056c, B:133:0x02d3, B:136:0x02df, B:275:0x051c, B:140:0x02fb, B:142:0x0303, B:144:0x030b, B:146:0x0313, B:151:0x0320, B:154:0x0339, B:156:0x033f, B:158:0x034c, B:184:0x03b4, B:186:0x03ba, B:188:0x03c0, B:190:0x03c8, B:192:0x03ce, B:195:0x03e1, B:197:0x03e7, B:199:0x03f4, B:223:0x046c, B:225:0x0474, B:245:0x04c0, B:247:0x04c8, B:273:0x050f, B:201:0x0400, B:203:0x0402, B:204:0x0403, B:205:0x0410, B:208:0x0418, B:211:0x0426, B:213:0x042c, B:215:0x0437, B:217:0x044b, B:219:0x044d, B:220:0x044e, B:221:0x045b, B:161:0x0356, B:163:0x0358, B:164:0x0359, B:166:0x0363, B:169:0x036d, B:172:0x0376, B:174:0x037c, B:176:0x0387, B:178:0x0398, B:180:0x039a, B:181:0x039b, B:182:0x03a3, B:278:0x052f, B:280:0x053c, B:282:0x0547, B:284:0x054d, B:286:0x0559, B:296:0x058d, B:299:0x05af, B:333:0x0619, B:335:0x0621, B:353:0x0667, B:403:0x0709, B:341:0x0635, B:344:0x063f, B:348:0x064d, B:351:0x0657, B:352:0x065f, B:358:0x0678, B:388:0x06db, B:390:0x06e9, B:392:0x06ee, B:379:0x06c4, B:68:0x0183, B:70:0x018f, B:73:0x0198, B:75:0x019e, B:77:0x01a9, B:79:0x01b6, B:81:0x01b8, B:82:0x01b9, B:40:0x0118, B:42:0x0124, B:45:0x012d, B:47:0x0133, B:49:0x013a, B:51:0x0140, B:57:0x0156, B:64:0x016e, B:60:0x0164, B:63:0x016d, B:407:0x0729, B:409:0x0736, B:412:0x073a, B:414:0x0744, B:416:0x074e, B:418:0x0755, B:419:0x0756, B:422:0x0768, B:425:0x0770, B:430:0x078f), top: B:461:0x0009, inners: #4, #6, #8, #9, #16 }] */
    /* JADX WARN: Code duplicated, block: B:250:0x04d4  */
    /* JADX WARN: Code duplicated, block: B:252:0x04d9  */
    /* JADX WARN: Code duplicated, block: B:258:0x04e9  */
    /* JADX WARN: Code duplicated, block: B:260:0x04f1  */
    /* JADX WARN: Code duplicated, block: B:261:0x04f3  */
    /* JADX WARN: Code duplicated, block: B:263:0x04fb  */
    /* JADX WARN: Code duplicated, block: B:264:0x04fe  */
    /* JADX WARN: Code duplicated, block: B:270:0x0507  */
    /* JADX WARN: Code duplicated, block: B:272:0x050d  */
    /* JADX WARN: Code duplicated, block: B:275:0x051c A[Catch: IOException -> 0x0097, XmlPullParserException -> 0x009b, TryCatch #17 {IOException -> 0x0097, XmlPullParserException -> 0x009b, blocks: (B:3:0x0009, B:5:0x0069, B:7:0x0074, B:10:0x007c, B:13:0x008a, B:15:0x0092, B:21:0x00a1, B:23:0x00a9, B:27:0x00be, B:29:0x00da, B:31:0x00e4, B:32:0x00e8, B:34:0x00f4, B:36:0x00ff, B:65:0x0176, B:85:0x01d1, B:88:0x01e5, B:90:0x01eb, B:92:0x01f3, B:94:0x01fb, B:96:0x0203, B:98:0x020b, B:100:0x0213, B:102:0x0219, B:104:0x0221, B:106:0x0229, B:108:0x022f, B:110:0x0235, B:112:0x023b, B:114:0x0243, B:117:0x024c, B:426:0x0773, B:119:0x027d, B:121:0x0283, B:123:0x028c, B:125:0x029b, B:127:0x02a8, B:129:0x02be, B:131:0x02c4, B:291:0x056c, B:133:0x02d3, B:136:0x02df, B:275:0x051c, B:140:0x02fb, B:142:0x0303, B:144:0x030b, B:146:0x0313, B:151:0x0320, B:154:0x0339, B:156:0x033f, B:158:0x034c, B:184:0x03b4, B:186:0x03ba, B:188:0x03c0, B:190:0x03c8, B:192:0x03ce, B:195:0x03e1, B:197:0x03e7, B:199:0x03f4, B:223:0x046c, B:225:0x0474, B:245:0x04c0, B:247:0x04c8, B:273:0x050f, B:201:0x0400, B:203:0x0402, B:204:0x0403, B:205:0x0410, B:208:0x0418, B:211:0x0426, B:213:0x042c, B:215:0x0437, B:217:0x044b, B:219:0x044d, B:220:0x044e, B:221:0x045b, B:161:0x0356, B:163:0x0358, B:164:0x0359, B:166:0x0363, B:169:0x036d, B:172:0x0376, B:174:0x037c, B:176:0x0387, B:178:0x0398, B:180:0x039a, B:181:0x039b, B:182:0x03a3, B:278:0x052f, B:280:0x053c, B:282:0x0547, B:284:0x054d, B:286:0x0559, B:296:0x058d, B:299:0x05af, B:333:0x0619, B:335:0x0621, B:353:0x0667, B:403:0x0709, B:341:0x0635, B:344:0x063f, B:348:0x064d, B:351:0x0657, B:352:0x065f, B:358:0x0678, B:388:0x06db, B:390:0x06e9, B:392:0x06ee, B:379:0x06c4, B:68:0x0183, B:70:0x018f, B:73:0x0198, B:75:0x019e, B:77:0x01a9, B:79:0x01b6, B:81:0x01b8, B:82:0x01b9, B:40:0x0118, B:42:0x0124, B:45:0x012d, B:47:0x0133, B:49:0x013a, B:51:0x0140, B:57:0x0156, B:64:0x016e, B:60:0x0164, B:63:0x016d, B:407:0x0729, B:409:0x0736, B:412:0x073a, B:414:0x0744, B:416:0x074e, B:418:0x0755, B:419:0x0756, B:422:0x0768, B:425:0x0770, B:430:0x078f), top: B:461:0x0009, inners: #4, #6, #8, #9, #16 }] */
    /* JADX WARN: Code duplicated, block: B:277:0x052c  */
    /* JADX WARN: Code duplicated, block: B:374:0x06b5  */
    /* JADX WARN: Code duplicated, block: B:376:0x06b9  */
    /* JADX WARN: Code duplicated, block: B:377:0x06c0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:378:0x06c2  */
    /* JADX WARN: Code duplicated, block: B:382:0x06ca  */
    /* JADX WARN: Code duplicated, block: B:386:0x06d4  */
    /* JADX WARN: Code duplicated, block: B:387:0x06d7  */
    /* JADX WARN: Code duplicated, block: B:392:0x06ee A[Catch: IOException -> 0x0097, XmlPullParserException -> 0x009b, zzamb -> 0x06f2, TRY_LEAVE, TryCatch #13 {zzamb -> 0x06f2, blocks: (B:390:0x06e9, B:392:0x06ee), top: B:455:0x06e9 }] */
    /* JADX WARN: Code duplicated, block: B:467:0x0357 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:468:0x0355 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:469:0x0399 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:470:0x0397 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:471:0x0401 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:472:0x03ff A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:473:0x044c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:474:0x044a A[SYNTHETIC] */
    public final zzama zzb(byte[] bArr, int i, int i2) {
        String str;
        String str2;
        HashMap map;
        ArrayDeque arrayDeque;
        HashMap map2;
        int i3;
        int i4;
        String str3;
        zzand zzandVar;
        zzamb zzambVar;
        zzanc zzancVar;
        long j;
        zzanc zzancVar2;
        long j2;
        long j3;
        zzanc zzancVarZzb;
        long j4;
        Object obj;
        byte b;
        String str4;
        String str5;
        String str6;
        String strZzc;
        String str7;
        String strZzL;
        HashMap map3;
        String str8;
        float f;
        float f2;
        String strZzc2;
        float f3;
        float f4;
        String strZzc3;
        float f5;
        int i5;
        String strZzc4;
        int i6;
        zzang zzangVar;
        String strZza;
        int iHashCode;
        byte b2;
        String strZza2;
        int iHashCode2;
        byte b3;
        Matcher matcher;
        Matcher matcher2;
        String strGroup;
        int i7;
        String strGroup2;
        String strGroup3;
        float f6;
        String strGroup4;
        String strZzc5;
        zzani zzaniVar;
        Matcher matcher3;
        Matcher matcher4;
        String strGroup5;
        int i8;
        String strGroup6;
        float f7;
        String strGroup7;
        String strGroup8;
        zzani zzaniVar2;
        float f8;
        boolean z;
        int i9 = 1;
        String str9 = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
        String str10 = "http://www.w3.org/ns/ttml#parameter";
        String str11 = "Ignoring unsupported tag: ";
        try {
            XmlPullParser xmlPullParserNewPullParser = this.zzi.newPullParser();
            HashMap map4 = new HashMap();
            HashMap map5 = new HashMap();
            HashMap map6 = new HashMap();
            map5.put(RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED, new zzang(RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED, -3.4028235E38f, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE));
            xmlPullParserNewPullParser.setInput(new ByteArrayInputStream(bArr, i, i2), null);
            ArrayDeque arrayDeque2 = new ArrayDeque();
            int eventType = xmlPullParserNewPullParser.getEventType();
            zzand zzandVar2 = zzh;
            zzanj zzanjVar = null;
            zzane zzaneVar = null;
            zzand zzandVar3 = zzandVar2;
            int i10 = 15;
            int i11 = 0;
            while (eventType != i9) {
                zzanc zzancVar3 = (zzanc) arrayDeque2.peek();
                if (i11 == 0) {
                    String name = xmlPullParserNewPullParser.getName();
                    if (eventType == 2) {
                        str = str9;
                        if ("tt".equals(name)) {
                            String attributeValue = xmlPullParserNewPullParser.getAttributeValue(str10, "frameRate");
                            int i12 = attributeValue != null ? Integer.parseInt(attributeValue) : 30;
                            String attributeValue2 = xmlPullParserNewPullParser.getAttributeValue(str10, "frameRateMultiplier");
                            if (attributeValue2 != null) {
                                String str12 = zzfj.zza;
                                String[] strArrSplit = attributeValue2.split(" ", -1);
                                zzgrc.zzb(strArrSplit.length == 2, "frameRateMultiplier doesn't have 2 parts");
                                f8 = Integer.parseInt(strArrSplit[0]) / Integer.parseInt(strArrSplit[1]);
                            } else {
                                f8 = 1.0f;
                            }
                            int i13 = zzandVar2.zzb;
                            String attributeValue3 = xmlPullParserNewPullParser.getAttributeValue(str10, "subFrameRate");
                            if (attributeValue3 != null) {
                                i13 = Integer.parseInt(attributeValue3);
                            }
                            int i14 = zzandVar2.zzc;
                            String attributeValue4 = xmlPullParserNewPullParser.getAttributeValue(str10, "tickRate");
                            zzandVar3 = new zzand(i12 * f8, i13, attributeValue4 != null ? Integer.parseInt(attributeValue4) : i14);
                            String attributeValue5 = xmlPullParserNewPullParser.getAttributeValue(str10, "cellResolution");
                            if (attributeValue5 == null) {
                                str2 = str10;
                                zzandVar3 = zzandVar3;
                                i10 = 15;
                            } else {
                                Matcher matcher5 = zzg.matcher(attributeValue5);
                                if (matcher5.matches()) {
                                    try {
                                        String strGroup9 = matcher5.group(1);
                                        if (strGroup9 == null) {
                                            throw null;
                                        }
                                        int i15 = Integer.parseInt(strGroup9);
                                        str2 = str10;
                                        try {
                                            String strGroup10 = matcher5.group(2);
                                            if (strGroup10 == null) {
                                                throw null;
                                            }
                                            int i16 = Integer.parseInt(strGroup10);
                                            if (i15 == 0) {
                                                z = false;
                                            } else if (i16 != 0) {
                                                z = true;
                                            } else {
                                                i16 = 0;
                                                z = false;
                                            }
                                            try {
                                                zzgrc.zzg(z, "Invalid cell resolution %s %s", i15, i16);
                                                i10 = i16;
                                            } catch (NumberFormatException unused) {
                                                zzee.zzc("TtmlParser", "Ignoring malformed cell resolution: ".concat(attributeValue5));
                                                i10 = 15;
                                            }
                                        } catch (NumberFormatException unused2) {
                                            zzandVar3 = zzandVar3;
                                        }
                                    } catch (NumberFormatException unused3) {
                                        str2 = str10;
                                    }
                                    zzandVar3 = zzandVar3;
                                    zzee.zzc("TtmlParser", "Ignoring malformed cell resolution: ".concat(attributeValue5));
                                    i10 = 15;
                                } else {
                                    zzee.zzc("TtmlParser", "Ignoring malformed cell resolution: ".concat(attributeValue5));
                                    str2 = str10;
                                    zzandVar3 = zzandVar3;
                                    i10 = 15;
                                }
                            }
                            String strZzc6 = zzfq.zzc(xmlPullParserNewPullParser, "extent");
                            if (strZzc6 == null) {
                                zzaneVar = null;
                            } else {
                                Matcher matcher6 = zzf.matcher(strZzc6);
                                if (matcher6.matches()) {
                                    try {
                                        String strGroup11 = matcher6.group(1);
                                        if (strGroup11 == null) {
                                            throw null;
                                        }
                                        int i17 = Integer.parseInt(strGroup11);
                                        String strGroup12 = matcher6.group(2);
                                        if (strGroup12 == null) {
                                            throw null;
                                        }
                                        zzaneVar = new zzane(i17, Integer.parseInt(strGroup12));
                                    } catch (NumberFormatException unused4) {
                                        zzee.zzc("TtmlParser", "Ignoring malformed tts extent: ".concat(strZzc6));
                                        zzaneVar = null;
                                    }
                                } else {
                                    zzee.zzc("TtmlParser", "Ignoring non-pixel tts extent: ".concat(strZzc6));
                                }
                                zzaneVar = null;
                            }
                        } else {
                            zzancVar3 = zzancVar3;
                            arrayDeque2 = arrayDeque2;
                            str2 = str10;
                            zzandVar2 = zzandVar2;
                        }
                        zzaneVar = zzaneVar;
                        int i18 = i10;
                        String str13 = "image";
                        String str14 = "metadata";
                        String str15 = "region";
                        zzandVar3 = zzandVar3;
                        String str16 = "head";
                        HashMap map7 = map6;
                        if (name.equals("tt") || name.equals("head") || name.equals("body") || name.equals("div") || name.equals("p") || name.equals("span") || name.equals("br") || name.equals("style") || name.equals("styling") || name.equals("layout") || name.equals("region") || name.equals("metadata") || name.equals("image") || name.equals("data") || name.equals("information")) {
                            if ("head".equals(name)) {
                                while (true) {
                                    xmlPullParserNewPullParser.next();
                                    if (zzfq.zzb(xmlPullParserNewPullParser, "style")) {
                                        String strZzc7 = zzfq.zzc(xmlPullParserNewPullParser, "style");
                                        zzani zzaniVarZzd = zzd(xmlPullParserNewPullParser, new zzani());
                                        if (strZzc7 != null) {
                                            String[] strArrZzc = zzc(strZzc7);
                                            int i19 = 0;
                                            for (int length = strArrZzc.length; i19 < length; length = length) {
                                                zzaniVarZzd.zzr((zzani) map4.get(strArrZzc[i19]));
                                                i19++;
                                            }
                                        }
                                        String strZzt = zzaniVarZzd.zzt();
                                        if (strZzt != null) {
                                            map4.put(strZzt, zzaniVarZzd);
                                        }
                                        i4 = i18;
                                        str5 = str13;
                                        map = map5;
                                        str4 = str14;
                                        str6 = str16;
                                        map2 = map7;
                                    } else {
                                        String str17 = str16;
                                        str11 = str11;
                                        if (zzfq.zzb(xmlPullParserNewPullParser, str15)) {
                                            String str18 = str13;
                                            String strZzc8 = zzfq.zzc(xmlPullParserNewPullParser, "id");
                                            if (strZzc8 == null) {
                                                i4 = i18;
                                                map3 = map5;
                                                str8 = str14;
                                            } else {
                                                String strZzc9 = zzfq.zzc(xmlPullParserNewPullParser, "origin");
                                                if (strZzc9 == null) {
                                                    str7 = strZzc9;
                                                    String strZzc10 = zzfq.zzc(xmlPullParserNewPullParser, "style");
                                                    if (strZzc10 != null && (zzaniVar2 = (zzani) map4.get(strZzc10)) != null) {
                                                        strZzL = zzaniVar2.zzL();
                                                    }
                                                    if (strZzL != null) {
                                                        str8 = str14;
                                                        matcher3 = zzb.matcher(strZzL);
                                                        map3 = map5;
                                                        matcher4 = zzf.matcher(strZzL);
                                                        if (matcher3.matches()) {
                                                            i4 = i18;
                                                            try {
                                                                strGroup7 = matcher3.group(1);
                                                                if (strGroup7 != null) {
                                                                    throw null;
                                                                }
                                                                f7 = Float.parseFloat(strGroup7) / 100.0f;
                                                                strGroup8 = matcher3.group(2);
                                                                if (strGroup8 != null) {
                                                                    throw null;
                                                                }
                                                                f = Float.parseFloat(strGroup8) / 100.0f;
                                                                f2 = f7;
                                                            } catch (NumberFormatException unused5) {
                                                                zzee.zzc("TtmlParser", "Ignoring region with malformed origin: ".concat(strZzL));
                                                            }
                                                        } else {
                                                            i4 = i18;
                                                            if (matcher4.matches()) {
                                                                zzee.zzc("TtmlParser", "Ignoring region with unsupported origin: ".concat(strZzL));
                                                            } else if (zzaneVar == null) {
                                                                zzee.zzc("TtmlParser", "Ignoring region with missing tts:extent: ".concat(strZzL));
                                                            } else {
                                                                try {
                                                                    strGroup5 = matcher4.group(1);
                                                                    if (strGroup5 != null) {
                                                                        throw null;
                                                                    }
                                                                    i8 = Integer.parseInt(strGroup5);
                                                                    strGroup6 = matcher4.group(2);
                                                                    if (strGroup6 != null) {
                                                                        throw null;
                                                                    }
                                                                    int i20 = Integer.parseInt(strGroup6);
                                                                    f7 = i8 / zzaneVar.zza;
                                                                    f = i20 / zzaneVar.zzb;
                                                                    f2 = f7;
                                                                } catch (NumberFormatException unused6) {
                                                                    zzee.zzc("TtmlParser", "Ignoring region with malformed origin: ".concat(strZzL));
                                                                }
                                                            }
                                                            i4 = i4;
                                                        }
                                                    } else {
                                                        i4 = i18;
                                                        map3 = map5;
                                                        str8 = str14;
                                                        f = 0.0f;
                                                        f2 = 0.0f;
                                                    }
                                                    strZzc2 = zzfq.zzc(xmlPullParserNewPullParser, "extent");
                                                    if (strZzc2 == null && (strZzc5 = zzfq.zzc(xmlPullParserNewPullParser, "style")) != null && (zzaniVar = (zzani) map4.get(strZzc5)) != null) {
                                                        strZzc2 = zzaniVar.zzN();
                                                    }
                                                    if (strZzc2 != null) {
                                                        matcher = zzb.matcher(strZzc2);
                                                        matcher2 = zzf.matcher(strZzc2);
                                                        if (matcher.matches()) {
                                                            try {
                                                                strGroup3 = matcher.group(1);
                                                                if (strGroup3 != null) {
                                                                    throw null;
                                                                }
                                                                f6 = Float.parseFloat(strGroup3) / 100.0f;
                                                                strGroup4 = matcher.group(2);
                                                                if (strGroup4 != null) {
                                                                    throw null;
                                                                }
                                                                f4 = Float.parseFloat(strGroup4) / 100.0f;
                                                                f3 = f6;
                                                            } catch (NumberFormatException unused7) {
                                                                zzee.zzc("TtmlParser", "Ignoring region with malformed extent: ".concat(String.valueOf(strZzL)));
                                                                i4 = i4;
                                                                zzangVar = null;
                                                            }
                                                        } else {
                                                            if (matcher2.matches()) {
                                                                zzee.zzc("TtmlParser", "Ignoring region with unsupported extent: ".concat(String.valueOf(strZzL)));
                                                            } else if (zzaneVar == null) {
                                                                zzee.zzc("TtmlParser", "Ignoring region with missing tts:extent: ".concat(String.valueOf(strZzL)));
                                                            } else {
                                                                try {
                                                                    strGroup = matcher2.group(1);
                                                                    if (strGroup != null) {
                                                                        throw null;
                                                                    }
                                                                    i7 = Integer.parseInt(strGroup);
                                                                    strGroup2 = matcher2.group(2);
                                                                    if (strGroup2 != null) {
                                                                        throw null;
                                                                    }
                                                                    int i21 = Integer.parseInt(strGroup2);
                                                                    float f9 = i7 / zzaneVar.zza;
                                                                    f4 = i21 / zzaneVar.zzb;
                                                                    f3 = f9;
                                                                } catch (NumberFormatException unused8) {
                                                                    zzee.zzc("TtmlParser", "Ignoring region with malformed extent: ".concat(String.valueOf(strZzL)));
                                                                    i4 = i4;
                                                                    zzangVar = null;
                                                                }
                                                            }
                                                            i4 = i4;
                                                        }
                                                    } else {
                                                        f3 = 1.0f;
                                                        f4 = 1.0f;
                                                    }
                                                    strZzc3 = zzfq.zzc(xmlPullParserNewPullParser, "displayAlign");
                                                    if (strZzc3 != null) {
                                                        strZza2 = zzgql.zza(strZzc3);
                                                        iHashCode2 = strZza2.hashCode();
                                                        if (iHashCode2 != -1364013995) {
                                                            if (iHashCode2 != 92734940 && strZza2.equals("after")) {
                                                                b3 = 1;
                                                            } else {
                                                                b3 = -1;
                                                            }
                                                        } else if (strZza2.equals("center")) {
                                                            b3 = 0;
                                                        } else {
                                                            b3 = -1;
                                                        }
                                                        if (b3 != 0) {
                                                            f5 = f + (f4 / 2.0f);
                                                            i5 = 1;
                                                        } else if (b3 != 1) {
                                                            f5 = f;
                                                            i5 = 0;
                                                        } else {
                                                            f5 = f + f4;
                                                            i5 = 2;
                                                        }
                                                    } else {
                                                        f5 = f;
                                                        i5 = 0;
                                                    }
                                                    float f10 = 1.0f / i4;
                                                    strZzc4 = zzfq.zzc(xmlPullParserNewPullParser, "writingMode");
                                                    if (strZzc4 != null) {
                                                        strZza = zzgql.zza(strZzc4);
                                                        iHashCode = strZza.hashCode();
                                                        if (iHashCode != 3694) {
                                                            if (iHashCode != 3553396) {
                                                                if (iHashCode != 3553576 && strZza.equals("tbrl")) {
                                                                    b2 = 2;
                                                                } else {
                                                                    b2 = -1;
                                                                }
                                                            } else if (strZza.equals("tblr")) {
                                                                b2 = 1;
                                                            } else {
                                                                b2 = -1;
                                                            }
                                                        } else if (strZza.equals("tb")) {
                                                            b2 = 0;
                                                        } else {
                                                            b2 = -1;
                                                        }
                                                        if (b2 != 0 || b2 == 1) {
                                                            i6 = 2;
                                                        } else if (b2 != 2) {
                                                            i6 = Integer.MIN_VALUE;
                                                        } else {
                                                            i6 = 1;
                                                        }
                                                    } else {
                                                        i6 = Integer.MIN_VALUE;
                                                    }
                                                    zzangVar = new zzang(strZzc8, f2, f5, 0, i5, f3, f4, 1, f10, i6);
                                                    if (zzangVar != null) {
                                                        map = map3;
                                                        map.put(zzangVar.zza, zzangVar);
                                                    } else {
                                                        map = map3;
                                                    }
                                                    str6 = str17;
                                                    map2 = map7;
                                                    str5 = str18;
                                                    str4 = str8;
                                                } else {
                                                    str7 = strZzc9;
                                                }
                                                strZzL = str7;
                                                if (strZzL != null) {
                                                    str8 = str14;
                                                    matcher3 = zzb.matcher(strZzL);
                                                    map3 = map5;
                                                    matcher4 = zzf.matcher(strZzL);
                                                    if (matcher3.matches()) {
                                                        i4 = i18;
                                                        strGroup7 = matcher3.group(1);
                                                        if (strGroup7 != null) {
                                                            throw null;
                                                        }
                                                        f7 = Float.parseFloat(strGroup7) / 100.0f;
                                                        strGroup8 = matcher3.group(2);
                                                        if (strGroup8 != null) {
                                                            throw null;
                                                        }
                                                        f = Float.parseFloat(strGroup8) / 100.0f;
                                                        f2 = f7;
                                                    } else {
                                                        i4 = i18;
                                                        if (matcher4.matches()) {
                                                            zzee.zzc("TtmlParser", "Ignoring region with unsupported origin: ".concat(strZzL));
                                                        } else if (zzaneVar == null) {
                                                            zzee.zzc("TtmlParser", "Ignoring region with missing tts:extent: ".concat(strZzL));
                                                        } else {
                                                            strGroup5 = matcher4.group(1);
                                                            if (strGroup5 != null) {
                                                                throw null;
                                                            }
                                                            i8 = Integer.parseInt(strGroup5);
                                                            strGroup6 = matcher4.group(2);
                                                            if (strGroup6 != null) {
                                                                throw null;
                                                            }
                                                            int i22 = Integer.parseInt(strGroup6);
                                                            f7 = i8 / zzaneVar.zza;
                                                            f = i22 / zzaneVar.zzb;
                                                            f2 = f7;
                                                        }
                                                        i4 = i4;
                                                    }
                                                } else {
                                                    i4 = i18;
                                                    map3 = map5;
                                                    str8 = str14;
                                                    f = 0.0f;
                                                    f2 = 0.0f;
                                                }
                                                strZzc2 = zzfq.zzc(xmlPullParserNewPullParser, "extent");
                                                if (strZzc2 == null) {
                                                    strZzc2 = zzaniVar.zzN();
                                                }
                                                if (strZzc2 != null) {
                                                    matcher = zzb.matcher(strZzc2);
                                                    matcher2 = zzf.matcher(strZzc2);
                                                    if (matcher.matches()) {
                                                        strGroup3 = matcher.group(1);
                                                        if (strGroup3 != null) {
                                                            throw null;
                                                        }
                                                        f6 = Float.parseFloat(strGroup3) / 100.0f;
                                                        strGroup4 = matcher.group(2);
                                                        if (strGroup4 != null) {
                                                            throw null;
                                                        }
                                                        f4 = Float.parseFloat(strGroup4) / 100.0f;
                                                        f3 = f6;
                                                    } else {
                                                        if (matcher2.matches()) {
                                                            zzee.zzc("TtmlParser", "Ignoring region with unsupported extent: ".concat(String.valueOf(strZzL)));
                                                        } else if (zzaneVar == null) {
                                                            zzee.zzc("TtmlParser", "Ignoring region with missing tts:extent: ".concat(String.valueOf(strZzL)));
                                                        } else {
                                                            strGroup = matcher2.group(1);
                                                            if (strGroup != null) {
                                                                throw null;
                                                            }
                                                            i7 = Integer.parseInt(strGroup);
                                                            strGroup2 = matcher2.group(2);
                                                            if (strGroup2 != null) {
                                                                throw null;
                                                            }
                                                            int i23 = Integer.parseInt(strGroup2);
                                                            float f11 = i7 / zzaneVar.zza;
                                                            f4 = i23 / zzaneVar.zzb;
                                                            f3 = f11;
                                                        }
                                                        i4 = i4;
                                                    }
                                                } else {
                                                    f3 = 1.0f;
                                                    f4 = 1.0f;
                                                }
                                                strZzc3 = zzfq.zzc(xmlPullParserNewPullParser, "displayAlign");
                                                if (strZzc3 != null) {
                                                    strZza2 = zzgql.zza(strZzc3);
                                                    iHashCode2 = strZza2.hashCode();
                                                    if (iHashCode2 != -1364013995) {
                                                        if (iHashCode2 != 92734940) {
                                                            b3 = -1;
                                                        } else {
                                                            b3 = 1;
                                                        }
                                                    } else if (strZza2.equals("center")) {
                                                        b3 = 0;
                                                    } else {
                                                        b3 = -1;
                                                    }
                                                    if (b3 != 0) {
                                                        f5 = f + (f4 / 2.0f);
                                                        i5 = 1;
                                                    } else if (b3 != 1) {
                                                        f5 = f;
                                                        i5 = 0;
                                                    } else {
                                                        f5 = f + f4;
                                                        i5 = 2;
                                                    }
                                                } else {
                                                    f5 = f;
                                                    i5 = 0;
                                                }
                                                float f12 = 1.0f / i4;
                                                strZzc4 = zzfq.zzc(xmlPullParserNewPullParser, "writingMode");
                                                if (strZzc4 != null) {
                                                    strZza = zzgql.zza(strZzc4);
                                                    iHashCode = strZza.hashCode();
                                                    if (iHashCode != 3694) {
                                                        if (iHashCode != 3553396) {
                                                            if (iHashCode != 3553576) {
                                                                b2 = -1;
                                                            } else {
                                                                b2 = 2;
                                                            }
                                                        } else if (strZza.equals("tblr")) {
                                                            b2 = 1;
                                                        } else {
                                                            b2 = -1;
                                                        }
                                                    } else if (strZza.equals("tb")) {
                                                        b2 = 0;
                                                    } else {
                                                        b2 = -1;
                                                    }
                                                    if (b2 != 0) {
                                                        i6 = 2;
                                                    } else {
                                                        i6 = 2;
                                                    }
                                                } else {
                                                    i6 = Integer.MIN_VALUE;
                                                }
                                                zzangVar = new zzang(strZzc8, f2, f5, 0, i5, f3, f4, 1, f12, i6);
                                                if (zzangVar != null) {
                                                    map = map3;
                                                    map.put(zzangVar.zza, zzangVar);
                                                } else {
                                                    map = map3;
                                                }
                                                str6 = str17;
                                                map2 = map7;
                                                str5 = str18;
                                                str4 = str8;
                                            }
                                            zzangVar = null;
                                            if (zzangVar != null) {
                                                map = map3;
                                                map.put(zzangVar.zza, zzangVar);
                                            } else {
                                                map = map3;
                                            }
                                            str6 = str17;
                                            map2 = map7;
                                            str5 = str18;
                                            str4 = str8;
                                        } else {
                                            i4 = i18;
                                            String str19 = str13;
                                            map = map5;
                                            str4 = str14;
                                            if (zzfq.zzb(xmlPullParserNewPullParser, str4)) {
                                                while (true) {
                                                    xmlPullParserNewPullParser.next();
                                                    str5 = str19;
                                                    if (!zzfq.zzb(xmlPullParserNewPullParser, str5) || (strZzc = zzfq.zzc(xmlPullParserNewPullParser, "id")) == null) {
                                                        map2 = map7;
                                                    } else {
                                                        map2 = map7;
                                                        map2.put(strZzc, xmlPullParserNewPullParser.nextText());
                                                    }
                                                    if (!zzfq.zza(xmlPullParserNewPullParser, str4)) {
                                                        str19 = str5;
                                                        map7 = map2;
                                                    }
                                                }
                                            } else {
                                                map2 = map7;
                                                str5 = str19;
                                            }
                                            str6 = str17;
                                        }
                                    }
                                    if (zzfq.zza(xmlPullParserNewPullParser, str6)) {
                                        zzandVar = zzandVar3;
                                        arrayDeque = arrayDeque2;
                                    } else {
                                        str14 = str4;
                                        map5 = map;
                                        str13 = str5;
                                        map7 = map2;
                                        str15 = str15;
                                        str11 = str11;
                                        i18 = i4;
                                        str16 = str6;
                                    }
                                }
                            } else {
                                i4 = i18;
                                str11 = str11;
                                map = map5;
                                Object obj2 = "region";
                                map2 = map7;
                                try {
                                    int attributeCount = xmlPullParserNewPullParser.getAttributeCount();
                                    zzani zzaniVarZzd2 = zzd(xmlPullParserNewPullParser, null);
                                    int i24 = 0;
                                    String str20 = str;
                                    long jZzg = -9223372036854775807L;
                                    long jZzg2 = -9223372036854775807L;
                                    String[] strArr = null;
                                    String strSubstring = null;
                                    long jZzg3 = -9223372036854775807L;
                                    while (i24 < attributeCount) {
                                        try {
                                            String attributeName = xmlPullParserNewPullParser.getAttributeName(i24);
                                            String attributeValue6 = xmlPullParserNewPullParser.getAttributeValue(i24);
                                            switch (attributeName.hashCode()) {
                                                case -934795532:
                                                    obj = obj2;
                                                    b = attributeName.equals(obj) ? (byte) 4 : (byte) -1;
                                                    break;
                                                case 99841:
                                                    if (attributeName.equals("dur")) {
                                                        obj = obj2;
                                                        b = 2;
                                                    } else {
                                                        obj = obj2;
                                                    }
                                                    break;
                                                case 100571:
                                                    if (attributeName.equals("end")) {
                                                        obj = obj2;
                                                        b = 1;
                                                    } else {
                                                        obj = obj2;
                                                    }
                                                    break;
                                                case 93616297:
                                                    if (attributeName.equals("begin")) {
                                                        b = 0;
                                                        obj = obj2;
                                                    } else {
                                                        obj = obj2;
                                                    }
                                                    break;
                                                case 109780401:
                                                    if (attributeName.equals("style")) {
                                                        obj = obj2;
                                                        b = 3;
                                                    } else {
                                                        obj = obj2;
                                                    }
                                                    break;
                                                case 1292595405:
                                                    if (attributeName.equals("backgroundImage")) {
                                                        obj = obj2;
                                                        b = 5;
                                                    } else {
                                                        obj = obj2;
                                                    }
                                                    break;
                                                default:
                                                    obj = obj2;
                                                    break;
                                            }
                                            if (b == 0) {
                                                zzandVar = zzandVar3;
                                                jZzg2 = zzg(attributeValue6, zzandVar);
                                            } else if (b == 1) {
                                                zzandVar = zzandVar3;
                                                jZzg = zzg(attributeValue6, zzandVar);
                                            } else if (b != 2) {
                                                if (b == 3) {
                                                    String[] strArrZzc2 = zzc(attributeValue6);
                                                    if (strArrZzc2.length > 0) {
                                                        strArr = strArrZzc2;
                                                    }
                                                } else if (b != 4) {
                                                    if (b == 5) {
                                                        try {
                                                            if (attributeValue6.startsWith("#")) {
                                                                strSubstring = attributeValue6.substring(1);
                                                            }
                                                        } catch (zzamb e) {
                                                            zzambVar = e;
                                                            str3 = "TtmlParser";
                                                            zzandVar = zzandVar3;
                                                            arrayDeque = arrayDeque2;
                                                            zzee.zzd(str3, "Suppressing parser error", zzambVar);
                                                            i10 = i4;
                                                            zzandVar3 = zzandVar;
                                                            i3 = 1;
                                                            i11 = 1;
                                                            xmlPullParserNewPullParser.next();
                                                            eventType = xmlPullParserNewPullParser.getEventType();
                                                            i9 = i3;
                                                            arrayDeque2 = arrayDeque;
                                                            map5 = map;
                                                            map6 = map2;
                                                            str9 = str;
                                                            zzandVar2 = zzandVar2;
                                                            str10 = str2;
                                                            str11 = str11;
                                                        }
                                                    }
                                                } else if (map.containsKey(attributeValue6)) {
                                                    str20 = attributeValue6;
                                                }
                                                zzandVar = zzandVar3;
                                            } else {
                                                zzandVar = zzandVar3;
                                                jZzg3 = zzg(attributeValue6, zzandVar);
                                            }
                                            try {
                                                i24++;
                                                zzandVar3 = zzandVar;
                                                obj2 = obj;
                                            } catch (zzamb e2) {
                                                e = e2;
                                                zzambVar = e;
                                                str3 = "TtmlParser";
                                                arrayDeque = arrayDeque2;
                                                zzee.zzd(str3, "Suppressing parser error", zzambVar);
                                                i10 = i4;
                                                zzandVar3 = zzandVar;
                                                i3 = 1;
                                                i11 = 1;
                                                xmlPullParserNewPullParser.next();
                                                eventType = xmlPullParserNewPullParser.getEventType();
                                                i9 = i3;
                                                arrayDeque2 = arrayDeque;
                                                map5 = map;
                                                map6 = map2;
                                                str9 = str;
                                                zzandVar2 = zzandVar2;
                                                str10 = str2;
                                                str11 = str11;
                                            }
                                        } catch (zzamb e3) {
                                            e = e3;
                                            zzandVar = zzandVar3;
                                        }
                                    }
                                    zzandVar = zzandVar3;
                                    try {
                                        try {
                                            if (zzancVar3 != null) {
                                                zzancVar = zzancVar3;
                                                long j5 = zzancVar.zzd;
                                                if (j5 != -9223372036854775807L) {
                                                    j = jZzg2 != -9223372036854775807L ? jZzg2 + j5 : -9223372036854775807L;
                                                    if (jZzg != -9223372036854775807L) {
                                                        jZzg += j5;
                                                        zzancVar2 = zzancVar;
                                                    } else {
                                                        zzancVar2 = zzancVar;
                                                        j2 = -9223372036854775807L;
                                                        jZzg = -9223372036854775807L;
                                                    }
                                                    if (jZzg == j2) {
                                                        str3 = "TtmlParser";
                                                        j3 = jZzg;
                                                    } else if (jZzg3 != j2) {
                                                        str3 = "TtmlParser";
                                                        j3 = j + jZzg3;
                                                    } else {
                                                        if (zzancVar2 != null) {
                                                            str3 = "TtmlParser";
                                                            try {
                                                                j4 = zzancVar2.zze;
                                                                if (j4 != j2) {
                                                                    j3 = j4;
                                                                }
                                                            } catch (zzamb e4) {
                                                                zzambVar = e4;
                                                                arrayDeque = arrayDeque2;
                                                                zzee.zzd(str3, "Suppressing parser error", zzambVar);
                                                                i10 = i4;
                                                                zzandVar3 = zzandVar;
                                                                i3 = 1;
                                                                i11 = 1;
                                                            }
                                                        } else {
                                                            str3 = "TtmlParser";
                                                        }
                                                        j3 = j2;
                                                    }
                                                    zzancVarZzb = zzanc.zzb(xmlPullParserNewPullParser.getName(), j, j3, zzaniVarZzd2, strArr, str20, strSubstring, zzancVar2);
                                                    arrayDeque = arrayDeque2;
                                                    arrayDeque.push(zzancVarZzb);
                                                    if (zzancVar != null) {
                                                        zzancVar.zzd(zzancVarZzb);
                                                    }
                                                } else {
                                                    zzancVar2 = zzancVar;
                                                    j = jZzg2;
                                                }
                                            } else {
                                                zzancVar = zzancVar3;
                                                j = jZzg2;
                                                zzancVar2 = null;
                                            }
                                            arrayDeque.push(zzancVarZzb);
                                            if (zzancVar != null) {
                                                zzancVar.zzd(zzancVarZzb);
                                            }
                                        } catch (zzamb e5) {
                                            e = e5;
                                            zzambVar = e;
                                            zzee.zzd(str3, "Suppressing parser error", zzambVar);
                                            i10 = i4;
                                            zzandVar3 = zzandVar;
                                            i3 = 1;
                                            i11 = 1;
                                        }
                                        zzancVarZzb = zzanc.zzb(xmlPullParserNewPullParser.getName(), j, j3, zzaniVarZzd2, strArr, str20, strSubstring, zzancVar2);
                                        arrayDeque = arrayDeque2;
                                    } catch (zzamb e6) {
                                        e = e6;
                                        arrayDeque = arrayDeque2;
                                        zzambVar = e;
                                        zzee.zzd(str3, "Suppressing parser error", zzambVar);
                                        i10 = i4;
                                        zzandVar3 = zzandVar;
                                        i3 = 1;
                                        i11 = 1;
                                        xmlPullParserNewPullParser.next();
                                        eventType = xmlPullParserNewPullParser.getEventType();
                                        i9 = i3;
                                        arrayDeque2 = arrayDeque;
                                        map5 = map;
                                        map6 = map2;
                                        str9 = str;
                                        zzandVar2 = zzandVar2;
                                        str10 = str2;
                                        str11 = str11;
                                    }
                                    j2 = -9223372036854775807L;
                                    if (jZzg == j2) {
                                        str3 = "TtmlParser";
                                        j3 = jZzg;
                                    } else if (jZzg3 != j2) {
                                        str3 = "TtmlParser";
                                        j3 = j + jZzg3;
                                    } else {
                                        if (zzancVar2 != null) {
                                            str3 = "TtmlParser";
                                            j4 = zzancVar2.zze;
                                            if (j4 != j2) {
                                                j3 = j4;
                                            }
                                        } else {
                                            str3 = "TtmlParser";
                                        }
                                        j3 = j2;
                                    }
                                } catch (zzamb e7) {
                                    e = e7;
                                    str3 = "TtmlParser";
                                    zzandVar = zzandVar3;
                                }
                            }
                            i10 = i4;
                            zzaneVar = zzaneVar;
                            zzandVar3 = zzandVar;
                        } else {
                            String name2 = xmlPullParserNewPullParser.getName();
                            StringBuilder sb = new StringBuilder(String.valueOf(name2).length() + 26);
                            sb.append(str11);
                            sb.append(name2);
                            zzee.zzb("TtmlParser", sb.toString());
                            i10 = i18;
                            str11 = str11;
                            map = map5;
                            arrayDeque = arrayDeque2;
                            map2 = map7;
                        }
                        i3 = 1;
                        i11 = 1;
                    } else {
                        str = str9;
                        str2 = str10;
                        str11 = str11;
                        map = map5;
                        zzandVar2 = zzandVar2;
                        arrayDeque = arrayDeque2;
                        map2 = map6;
                        if (eventType == 4) {
                            if (zzancVar3 == null) {
                                throw null;
                            }
                            zzancVar3.zzd(zzanc.zza(xmlPullParserNewPullParser.getText()));
                        } else if (eventType == 3) {
                            if (xmlPullParserNewPullParser.getName().equals("tt")) {
                                zzanc zzancVar4 = (zzanc) arrayDeque.peek();
                                if (zzancVar4 == null) {
                                    throw null;
                                }
                                zzanjVar = new zzanj(zzancVar4, map4, map, map2);
                            }
                            arrayDeque.pop();
                        }
                    }
                    i3 = 1;
                } else {
                    str = str9;
                    str2 = str10;
                    str11 = str11;
                    map = map5;
                    zzandVar2 = zzandVar2;
                    arrayDeque = arrayDeque2;
                    map2 = map6;
                    if (eventType == 2) {
                        i3 = 1;
                        i11++;
                    } else {
                        i3 = 1;
                        if (eventType == 3) {
                            i11--;
                        }
                    }
                }
                xmlPullParserNewPullParser.next();
                eventType = xmlPullParserNewPullParser.getEventType();
                i9 = i3;
                arrayDeque2 = arrayDeque;
                map5 = map;
                map6 = map2;
                str9 = str;
                zzandVar2 = zzandVar2;
                str10 = str2;
                str11 = str11;
            }
            if (zzanjVar != null) {
                return zzanjVar;
            }
            throw null;
        } catch (IOException e8) {
            throw new IllegalStateException("Unexpected error when reading input.", e8);
        } catch (XmlPullParserException e9) {
            throw new IllegalStateException("Unable to decode source", e9);
        }
    }
}
