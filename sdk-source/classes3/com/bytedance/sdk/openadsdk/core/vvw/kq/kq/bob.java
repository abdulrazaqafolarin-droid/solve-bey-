package com.bytedance.sdk.openadsdk.core.vvw.kq.kq;

import android.text.TextUtils;
import com.blankj.utilcode.constant.CacheConstants;
import com.bumptech.glide.request.target.Target;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.facebook.internal.security.CertificateUtil;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class bob {
    private static List<com.bytedance.sdk.openadsdk.core.vvw.oq.bob> bob(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        return kq(xmlPullParser, false);
    }

    public static void kq(XmlPullParser xmlPullParser, com.bytedance.sdk.openadsdk.core.vvw.kq kqVar, int i, double d) throws XmlPullParserException, IOException {
        boolean z2 = false;
        while (true) {
            if (xmlPullParser.next() != 3 || !xmlPullParser.getName().equals("Linear")) {
                if (xmlPullParser.getEventType() == 2) {
                    if (z2 && TextUtils.isEmpty(kqVar.rjo())) {
                        csi.kq(xmlPullParser);
                    }
                    String name = xmlPullParser.getName();
                    name.hashCode();
                    switch (name) {
                        case "VideoClicks":
                            kq(xmlPullParser, kqVar);
                            break;
                        case "Duration":
                            kqVar.kq(oq(xmlPullParser));
                            break;
                        case "MediaFiles":
                            kq(xmlPullParser, i, d, kqVar);
                            z2 = true;
                            break;
                        case "Icons":
                            com.bytedance.sdk.openadsdk.core.vvw.oq oqVarKq = kq(xmlPullParser);
                            if (oqVarKq != null && kqVar.oq() == null) {
                                kqVar.kq(oqVarKq);
                                break;
                            } else {
                                break;
                            }
                            break;
                        case "TrackingEvents":
                            kq(xmlPullParser, kqVar.kq());
                            break;
                        default:
                            csi.kq(xmlPullParser);
                            break;
                    }
                }
            } else {
                return;
            }
        }
    }

    public static double oq(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        String[] strArrSplit = csi.oq(xmlPullParser, "Duration").split(CertificateUtil.DELIMITER);
        if (strArrSplit.length != 3) {
            return 0.0d;
        }
        try {
            return (Integer.parseInt(strArrSplit[0].trim()) * CacheConstants.HOUR) + (Integer.parseInt(strArrSplit[1].trim()) * 60) + Float.parseFloat(strArrSplit[2].trim());
        } catch (Exception unused) {
            return 0.0d;
        }
    }

    private static String kq(XmlPullParser xmlPullParser, int i, double d, com.bytedance.sdk.openadsdk.core.vvw.kq kqVar) throws XmlPullParserException, IOException {
        double d2 = Double.NEGATIVE_INFINITY;
        String str = null;
        int i2 = Target.SIZE_ORIGINAL;
        int i3 = Integer.MIN_VALUE;
        while (true) {
            if (xmlPullParser.next() == 3 && xmlPullParser.getName().equals("MediaFiles")) {
                break;
            }
            if (xmlPullParser.getEventType() == 2 && xmlPullParser.getName().equals("MediaFile")) {
                String str2 = csi.rjo;
                String attributeValue = xmlPullParser.getAttributeValue(str2, "type");
                int iOq = csi.oq(xmlPullParser.getAttributeValue(str2, ViewHierarchyConstants.DIMENSION_WIDTH_KEY));
                int iOq2 = csi.oq(xmlPullParser.getAttributeValue(str2, ViewHierarchyConstants.DIMENSION_HEIGHT_KEY));
                int iOq3 = csi.oq(xmlPullParser.getAttributeValue(str2, "bitrate"));
                String strOq = csi.oq(xmlPullParser, "MediaFile");
                if (iOq > 0 && iOq2 > 0 && com.bytedance.sdk.openadsdk.core.vvw.bob.fou.kq.contains(attributeValue) && !TextUtils.isEmpty(strOq)) {
                    double dKq = com.bytedance.sdk.openadsdk.core.vvw.bob.fou.kq(i, d, iOq, iOq2, iOq3, attributeValue);
                    if (dKq > d2) {
                        str = strOq;
                        d2 = dKq;
                        i2 = iOq;
                        i3 = iOq2;
                    }
                }
            }
        }
        if (!TextUtils.isEmpty(str)) {
            kqVar.fou(str);
            kqVar.kq(i2);
            kqVar.oq(i3);
        }
        return str;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00ff A[PHI: r3 r4 r7 r8 r18
  0x00ff: PHI (r3v13 java.lang.String) = (r3v7 java.lang.String), (r3v8 java.lang.String), (r3v9 java.lang.String), (r3v14 java.lang.String) binds: [B:59:0x016b, B:56:0x0150, B:51:0x013e, B:39:0x00fd] A[DONT_GENERATE, DONT_INLINE]
  0x00ff: PHI (r4v18 java.lang.String) = (r4v11 java.lang.String), (r4v12 java.lang.String), (r4v13 java.lang.String), (r4v19 java.lang.String) binds: [B:59:0x016b, B:56:0x0150, B:51:0x013e, B:39:0x00fd] A[DONT_GENERATE, DONT_INLINE]
  0x00ff: PHI (r7v19 java.lang.String) = (r7v11 java.lang.String), (r7v12 java.lang.String), (r7v13 java.lang.String), (r28v1 java.lang.String) binds: [B:59:0x016b, B:56:0x0150, B:51:0x013e, B:39:0x00fd] A[DONT_GENERATE, DONT_INLINE]
  0x00ff: PHI (r8v19 java.lang.String) = (r8v10 java.lang.String), (r8v12 java.lang.String), (r8v13 java.lang.String), (r27v1 java.lang.String) binds: [B:59:0x016b, B:56:0x0150, B:51:0x013e, B:39:0x00fd] A[DONT_GENERATE, DONT_INLINE]
  0x00ff: PHI (r18v11 int) = (r18v2 int), (r18v4 int), (r18v5 int), (r8v6 int) binds: [B:59:0x016b, B:56:0x0150, B:51:0x013e, B:39:0x00fd] A[DONT_GENERATE, DONT_INLINE]] */
    public static com.bytedance.sdk.openadsdk.core.vvw.oq kq(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        String str;
        com.bytedance.sdk.openadsdk.core.vvw.oq oqVar;
        String str2;
        int i;
        com.bytedance.sdk.openadsdk.core.vvw.bob.kq.EnumC0079kq enumC0079kq;
        String str3 = "HTMLResource";
        String str4 = "IconClicks";
        String str5 = "StaticResource";
        String str6 = "IFrameResource";
        String str7 = "IconViewTracking";
        int i2 = 2;
        int i3 = 3;
        com.bytedance.sdk.openadsdk.core.vvw.oq oqVar2 = null;
        while (true) {
            if (xmlPullParser.getEventType() == i3 && xmlPullParser.getName().equals("Icons")) {
                return oqVar2;
            }
            xmlPullParser.next();
            if (xmlPullParser.getEventType() == i2 && xmlPullParser.getName().equals("Icon")) {
                String str8 = csi.rjo;
                int iOq = csi.oq(xmlPullParser.getAttributeValue(str8, ViewHierarchyConstants.DIMENSION_WIDTH_KEY));
                int iOq2 = csi.oq(xmlPullParser.getAttributeValue(str8, ViewHierarchyConstants.DIMENSION_HEIGHT_KEY));
                if (iOq > 0 && iOq <= 300 && iOq2 > 0 && iOq2 <= 300) {
                    int iKq = com.bytedance.sdk.openadsdk.core.vvw.oq.kq.kq(xmlPullParser.getAttributeValue(str8, "offset"));
                    int iKq2 = com.bytedance.sdk.openadsdk.core.vvw.oq.kq.kq(xmlPullParser.getAttributeValue(str8, "duration"));
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    String str9 = str6;
                    String str10 = str7;
                    csi.kq kqVar = null;
                    String strOq = null;
                    while (true) {
                        if (xmlPullParser.next() == i3 && xmlPullParser.getName().equals("Icon")) {
                            if (kqVar != null && (oqVar2 == null || TextUtils.isEmpty(oqVar2.rhi()))) {
                                com.bytedance.sdk.openadsdk.core.vvw.oq oqVar3 = new com.bytedance.sdk.openadsdk.core.vvw.oq(iOq, iOq2, iKq, iKq2, kqVar.oq, kqVar.bob, kqVar.kq, arrayList, arrayList2, strOq);
                                csi.kq(xmlPullParser, "Icons", i3);
                                oqVar2 = oqVar3;
                            }
                            str7 = str10;
                            str6 = str9;
                            str4 = str4;
                            str5 = str5;
                            i2 = 2;
                        } else {
                            String str11 = str4;
                            String str12 = str5;
                            if (xmlPullParser.getEventType() == 2) {
                                String name = xmlPullParser.getName();
                                name.hashCode();
                                switch (name.hashCode()) {
                                    case -1044238411:
                                        iKq2 = iKq2;
                                        str10 = str10;
                                        str9 = str9;
                                        str2 = str11;
                                        str5 = str12;
                                        if (!name.equals(str10)) {
                                            i = -1;
                                        } else {
                                            i = 0;
                                        }
                                        break;
                                    case -375340334:
                                        str9 = str9;
                                        str2 = str11;
                                        str5 = str12;
                                        if (!name.equals(str9)) {
                                            iKq2 = iKq2;
                                            str10 = str10;
                                            i = -1;
                                        } else {
                                            i = 1;
                                            iKq2 = iKq2;
                                            str10 = str10;
                                        }
                                        break;
                                    case 676623548:
                                        str2 = str11;
                                        str5 = str12;
                                        iKq2 = iKq2;
                                        str10 = str10;
                                        str9 = str9;
                                        if (!name.equals(str5)) {
                                            i = -1;
                                        } else {
                                            i = 2;
                                        }
                                        break;
                                    case 1030746596:
                                        str2 = str11;
                                        if (!name.equals(str2)) {
                                            str5 = str12;
                                            i = -1;
                                        } else {
                                            i = i3;
                                            str5 = str12;
                                        }
                                        break;
                                    case 1928285401:
                                        if (name.equals(str3)) {
                                            i = 4;
                                            str2 = str11;
                                            str5 = str12;
                                            break;
                                        }
                                    default:
                                        str2 = str11;
                                        str5 = str12;
                                        i = -1;
                                        break;
                                }
                                switch (i) {
                                    case 0:
                                        str = str3;
                                        oqVar = oqVar2;
                                        arrayList2.add(new com.bytedance.sdk.openadsdk.core.vvw.oq.bob.kq(csi.oq(xmlPullParser, str10)).kq());
                                        break;
                                    case 1:
                                        str = str3;
                                        oqVar = oqVar2;
                                        if (kqVar == null) {
                                            kqVar = new csi.kq(csi.oq(xmlPullParser, str9), com.bytedance.sdk.openadsdk.core.vvw.bob.kq.EnumC0079kq.NONE, com.bytedance.sdk.openadsdk.core.vvw.bob.kq.oq.IFRAME_RESOURCE);
                                        } else {
                                            csi.kq(xmlPullParser);
                                        }
                                        break;
                                    case 2:
                                        str = str3;
                                        oqVar = oqVar2;
                                        com.bytedance.sdk.openadsdk.core.vvw.bob.kq.EnumC0079kq enumC0079kq2 = com.bytedance.sdk.openadsdk.core.vvw.bob.kq.EnumC0079kq.NONE;
                                        String lowerCase = xmlPullParser.getAttributeValue(csi.rjo, "creativeType").toLowerCase();
                                        Set<String> set = com.bytedance.sdk.openadsdk.core.vvw.bob.kq.kq;
                                        String strOq2 = (set.contains(lowerCase) || com.bytedance.sdk.openadsdk.core.vvw.bob.kq.oq.contains(lowerCase)) ? csi.oq(xmlPullParser, str5) : null;
                                        if (set.contains(lowerCase)) {
                                            enumC0079kq = com.bytedance.sdk.openadsdk.core.vvw.bob.kq.EnumC0079kq.IMAGE;
                                        } else {
                                            enumC0079kq = com.bytedance.sdk.openadsdk.core.vvw.bob.kq.EnumC0079kq.JAVASCRIPT;
                                        }
                                        kqVar = new csi.kq(strOq2, enumC0079kq, com.bytedance.sdk.openadsdk.core.vvw.bob.kq.oq.STATIC_RESOURCE);
                                        break;
                                    case 3:
                                        str = str3;
                                        oqVar = oqVar2;
                                        while (true) {
                                            if (xmlPullParser.next() != 3 || !xmlPullParser.getName().equals(str2)) {
                                                if (xmlPullParser.getEventType() == 2) {
                                                    if (xmlPullParser.getName().equals("IconClickThrough")) {
                                                        strOq = csi.oq(xmlPullParser, "IconClickThrough");
                                                    } else if (xmlPullParser.getName().equals("IconClickTracking")) {
                                                        arrayList.add(new com.bytedance.sdk.openadsdk.core.vvw.oq.bob.kq(csi.oq(xmlPullParser, "IconClickTracking")).kq());
                                                    }
                                                }
                                            }
                                        }
                                        break;
                                    case 4:
                                        if (kqVar != null) {
                                            oqVar = oqVar2;
                                            if (kqVar.bob != com.bytedance.sdk.openadsdk.core.vvw.bob.kq.oq.IFRAME_RESOURCE) {
                                                str = str3;
                                                csi.kq(xmlPullParser);
                                                break;
                                            }
                                        } else {
                                            oqVar = oqVar2;
                                        }
                                        str = str3;
                                        kqVar = new csi.kq(csi.oq(xmlPullParser, str3), com.bytedance.sdk.openadsdk.core.vvw.bob.kq.EnumC0079kq.NONE, com.bytedance.sdk.openadsdk.core.vvw.bob.kq.oq.HTML_RESOURCE);
                                        break;
                                    default:
                                        str = str3;
                                        oqVar = oqVar2;
                                        csi.kq(xmlPullParser);
                                        break;
                                }
                            } else {
                                str = str3;
                                iKq2 = iKq2;
                                oqVar = oqVar2;
                                str10 = str10;
                                str9 = str9;
                                str2 = str11;
                                str5 = str12;
                            }
                            str4 = str2;
                            str9 = str9;
                            str10 = str10;
                            oqVar2 = oqVar;
                            iKq2 = iKq2;
                            str3 = str;
                            i3 = 3;
                        }
                    }
                } else {
                    csi.kq(xmlPullParser);
                    str4 = str4;
                    str6 = str6;
                    str7 = str7;
                    oqVar2 = oqVar2;
                    str3 = str3;
                    i2 = 2;
                    i3 = 3;
                }
            } else {
                str4 = str4;
                str6 = str6;
                str7 = str7;
                oqVar2 = oqVar2;
                str3 = str3;
                i2 = 2;
                i3 = 3;
            }
        }
    }

    public static void kq(XmlPullParser xmlPullParser, com.bytedance.sdk.openadsdk.core.vvw.fou fouVar) throws XmlPullParserException, IOException {
        while (true) {
            if (xmlPullParser.next() == 3 && xmlPullParser.getName().equals("TrackingEvents")) {
                return;
            }
            if (xmlPullParser.getEventType() == 2) {
                if ("Tracking".equals(xmlPullParser.getName())) {
                    String attributeValue = xmlPullParser.getAttributeValue(csi.rjo, "event");
                    if (TextUtils.isEmpty(attributeValue)) {
                        csi.kq(xmlPullParser, "Tracking", 3);
                    } else {
                        attributeValue.hashCode();
                        switch (attributeValue) {
                            case "midpoint":
                                fouVar.kq(csi.oq(xmlPullParser, "Tracking"), 0.5f);
                                break;
                            case "thirdQuartile":
                                fouVar.kq(csi.oq(xmlPullParser, "Tracking"), 0.75f);
                                break;
                            case "resume":
                                fouVar.bob(kq(xmlPullParser, true));
                                break;
                            case "unmute":
                                fouVar.vvw(kq(xmlPullParser, true));
                                break;
                            case "complete":
                                fouVar.fou(bob(xmlPullParser));
                                break;
                            case "mute":
                                fouVar.ubx(kq(xmlPullParser, true));
                                break;
                            case "skip":
                                fouVar.rhi(bob(xmlPullParser));
                                break;
                            case "close":
                                fouVar.csi(bob(xmlPullParser));
                                break;
                            case "pause":
                                fouVar.oq(kq(xmlPullParser, true));
                                break;
                            case "start":
                            case "creativeView":
                                fouVar.kq(csi.oq(xmlPullParser, "Tracking"), 0L);
                                break;
                            case "firstQuartile":
                                fouVar.kq(csi.oq(xmlPullParser, "Tracking"), 0.25f);
                                break;
                        }
                    }
                } else if (xmlPullParser.getEventType() == 4) {
                    xmlPullParser.nextTag();
                } else {
                    csi.kq(xmlPullParser);
                }
            }
        }
    }

    private static void kq(XmlPullParser xmlPullParser, com.bytedance.sdk.openadsdk.core.vvw.kq kqVar) throws XmlPullParserException, IOException {
        while (true) {
            if (xmlPullParser.next() == 3 && xmlPullParser.getName().equals("VideoClicks")) {
                return;
            }
            if (xmlPullParser.getEventType() == 2) {
                String name = xmlPullParser.getName();
                name.hashCode();
                if (!name.equals("ClickThrough")) {
                    if (name.equals("ClickTracking")) {
                        kqVar.kq().rjo(csi.kq(xmlPullParser, "ClickTracking"));
                    } else {
                        csi.kq(xmlPullParser);
                    }
                } else {
                    kqVar.bob(csi.oq(xmlPullParser, "ClickThrough"));
                }
            }
        }
    }

    private static List<com.bytedance.sdk.openadsdk.core.vvw.oq.bob> kq(XmlPullParser xmlPullParser, boolean z2) throws XmlPullParserException, IOException {
        return csi.kq(xmlPullParser, "Tracking", z2);
    }
}
