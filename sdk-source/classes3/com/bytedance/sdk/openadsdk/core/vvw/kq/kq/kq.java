package com.bytedance.sdk.openadsdk.core.vvw.kq.kq;

import android.content.Context;
import android.graphics.Point;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import java.io.IOException;
import java.util.Set;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class kq {
    public static com.bytedance.sdk.openadsdk.core.vvw.bob kq(Context context, XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        int i;
        Context context2;
        String str;
        csi.kq kqVar;
        String str2;
        String str3;
        byte b;
        Context context3 = context;
        XmlPullParser xmlPullParser2 = xmlPullParser;
        String str4 = "HTMLResource";
        String str5 = "IFrameResource";
        int i2 = 2;
        int i3 = 3;
        if (context3 == null) {
            csi.kq(xmlPullParser);
            return null;
        }
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        int i4 = displayMetrics.widthPixels;
        int i5 = displayMetrics.heightPixels;
        float f = displayMetrics.density;
        int i6 = (int) (i4 / f);
        int i7 = (int) (i5 / f);
        float f2 = Float.MIN_VALUE;
        com.bytedance.sdk.openadsdk.core.vvw.bob bobVar = null;
        while (true) {
            if (xmlPullParser.getEventType() == i3 && xmlPullParser.getName().equals("CompanionAds")) {
                return bobVar;
            }
            xmlPullParser.next();
            if (xmlPullParser.getEventType() == i2) {
                String str6 = "Companion";
                if (xmlPullParser.getName().equals("Companion")) {
                    String str7 = csi.rjo;
                    int iOq = csi.oq(xmlPullParser2.getAttributeValue(str7, ViewHierarchyConstants.DIMENSION_WIDTH_KEY));
                    int iOq2 = csi.oq(xmlPullParser2.getAttributeValue(str7, ViewHierarchyConstants.DIMENSION_HEIGHT_KEY));
                    if (iOq < 300 || iOq2 < 250) {
                        i = 2;
                        csi.kq(xmlPullParser);
                        i2 = i;
                        str5 = str5;
                        str4 = str4;
                        i6 = i6;
                        i3 = i3;
                        context3 = context3;
                        xmlPullParser2 = xmlPullParser2;
                        i7 = i7;
                    } else {
                        csi.kq kqVar2 = new csi.kq();
                        while (true) {
                            if (xmlPullParser.getEventType() == i3 && xmlPullParser.getName().equals(str6)) {
                                if (!TextUtils.isEmpty(kqVar2.kq) && kqVar2.rjo >= f2) {
                                    com.bytedance.sdk.openadsdk.core.vvw.bob bobVar2 = new com.bytedance.sdk.openadsdk.core.vvw.bob(iOq, iOq2, kqVar2.oq, kqVar2.bob, kqVar2.kq, kqVar2.csi, kqVar2.rhi, kqVar2.fou);
                                    f2 = kqVar2.rjo;
                                    bobVar = bobVar2;
                                }
                                context3 = context;
                                xmlPullParser2 = xmlPullParser;
                                i7 = i7;
                                i6 = i6;
                                i2 = 2;
                                i3 = 3;
                            } else {
                                i7 = i7;
                                i6 = i6;
                                xmlPullParser.next();
                                if (xmlPullParser.getEventType() == 2) {
                                    String name = xmlPullParser.getName();
                                    name.hashCode();
                                    byte b2 = -1;
                                    switch (name.hashCode()) {
                                        case -375340334:
                                            if (name.equals(str5)) {
                                                b = 0;
                                                b2 = b;
                                                break;
                                            }
                                            break;
                                        case -348198615:
                                            if (name.equals("CompanionClickThrough")) {
                                                b = 1;
                                                b2 = b;
                                                break;
                                            }
                                            break;
                                        case 611554000:
                                            if (name.equals("TrackingEvents")) {
                                                b2 = 2;
                                            }
                                            break;
                                        case 676623548:
                                            if (name.equals("StaticResource")) {
                                                b2 = 3;
                                            }
                                            break;
                                        case 1877773523:
                                            if (name.equals("CompanionClickTracking")) {
                                                b = 4;
                                                b2 = b;
                                                break;
                                            }
                                            break;
                                        case 1928285401:
                                            if (name.equals(str4)) {
                                                b = 5;
                                                b2 = b;
                                                break;
                                            }
                                            break;
                                    }
                                    switch (b2) {
                                        case 0:
                                            str3 = str4;
                                            String str8 = str5;
                                            csi.kq kqVar3 = kqVar2;
                                            str2 = str6;
                                            Point pointKq = com.bytedance.sdk.openadsdk.core.vvw.bob.kq.kq(context, iOq, iOq2, com.bytedance.sdk.openadsdk.core.vvw.bob.kq.oq.HTML_RESOURCE);
                                            int i8 = pointKq.x;
                                            int i9 = pointKq.y;
                                            com.bytedance.sdk.openadsdk.core.vvw.bob.kq.oq oqVar = com.bytedance.sdk.openadsdk.core.vvw.bob.kq.oq.IFRAME_RESOURCE;
                                            com.bytedance.sdk.openadsdk.core.vvw.bob.kq.EnumC0079kq enumC0079kq = com.bytedance.sdk.openadsdk.core.vvw.bob.kq.EnumC0079kq.NONE;
                                            float fKq = com.bytedance.sdk.openadsdk.core.vvw.bob.kq(i6, i7, i8, i9, oqVar, enumC0079kq);
                                            String strOq = csi.oq(xmlPullParser, str8);
                                            if (!TextUtils.isEmpty(strOq) && fKq > kqVar3.rjo && fKq > f2) {
                                                kqVar3.rjo = fKq;
                                                kqVar3.kq(strOq, enumC0079kq, oqVar);
                                                kqVar2 = kqVar3;
                                                str5 = str8;
                                                str6 = str2;
                                                str4 = str3;
                                            } else {
                                                csi.kq(xmlPullParser, str8, 3);
                                                kqVar2 = kqVar3;
                                                str5 = str8;
                                                str6 = str2;
                                                str4 = str3;
                                                i3 = 3;
                                            }
                                            break;
                                        case 1:
                                            str3 = str4;
                                            kqVar2.fou = csi.oq(xmlPullParser, "CompanionClickThrough");
                                            str5 = str5;
                                            str4 = str3;
                                            break;
                                        case 2:
                                            context2 = context;
                                            str3 = str4;
                                            str = str5;
                                            kqVar = kqVar2;
                                            str2 = str6;
                                            while (true) {
                                                if (xmlPullParser.next() == 3 && xmlPullParser.getName().equals("TrackingEvents")) {
                                                    kqVar2 = kqVar;
                                                    str5 = str;
                                                    str6 = str2;
                                                    str4 = str3;
                                                    break;
                                                } else if (xmlPullParser.getEventType() == 2 && xmlPullParser.getName().equals("Tracking")) {
                                                    kqVar.oq(csi.oq(xmlPullParser, "Tracking"));
                                                }
                                            }
                                            break;
                                        case 3:
                                            context2 = context;
                                            str = str5;
                                            kqVar = kqVar2;
                                            str2 = str6;
                                            com.bytedance.sdk.openadsdk.core.vvw.bob.kq.EnumC0079kq enumC0079kq2 = com.bytedance.sdk.openadsdk.core.vvw.bob.kq.EnumC0079kq.NONE;
                                            String lowerCase = xmlPullParser.getAttributeValue(csi.rjo, "creativeType").toLowerCase();
                                            Set<String> set = com.bytedance.sdk.openadsdk.core.vvw.bob.kq.kq;
                                            com.bytedance.sdk.openadsdk.core.vvw.bob.kq.EnumC0079kq enumC0079kq3 = set.contains(lowerCase) ? com.bytedance.sdk.openadsdk.core.vvw.bob.kq.EnumC0079kq.IMAGE : com.bytedance.sdk.openadsdk.core.vvw.bob.kq.EnumC0079kq.JAVASCRIPT;
                                            com.bytedance.sdk.openadsdk.core.vvw.bob.kq.oq oqVar2 = com.bytedance.sdk.openadsdk.core.vvw.bob.kq.oq.STATIC_RESOURCE;
                                            Point pointKq2 = com.bytedance.sdk.openadsdk.core.vvw.bob.kq.kq(context2, iOq, iOq2, oqVar2);
                                            str3 = str4;
                                            float fKq2 = com.bytedance.sdk.openadsdk.core.vvw.bob.kq(i6, i7, pointKq2.x, pointKq2.y, oqVar2, enumC0079kq3);
                                            String strOq2 = (set.contains(lowerCase) || com.bytedance.sdk.openadsdk.core.vvw.bob.kq.oq.contains(lowerCase)) ? csi.oq(xmlPullParser, "StaticResource") : null;
                                            if (fKq2 >= kqVar.rjo && fKq2 > f2 && !TextUtils.isEmpty(strOq2)) {
                                                kqVar.rjo = fKq2;
                                                kqVar.kq(strOq2, enumC0079kq3, oqVar2);
                                                kqVar2 = kqVar;
                                                str5 = str;
                                                str6 = str2;
                                                str4 = str3;
                                            } else {
                                                csi.kq(xmlPullParser, "StaticResource", 3);
                                                i3 = 3;
                                                kqVar2 = kqVar;
                                                str5 = str;
                                                str6 = str2;
                                                str4 = str3;
                                            }
                                            break;
                                        case 4:
                                            kqVar2.kq(csi.oq(xmlPullParser, "CompanionClickTracking"));
                                            str5 = str5;
                                            break;
                                        case 5:
                                            com.bytedance.sdk.openadsdk.core.vvw.bob.kq.oq oqVar3 = com.bytedance.sdk.openadsdk.core.vvw.bob.kq.oq.HTML_RESOURCE;
                                            Point pointKq3 = com.bytedance.sdk.openadsdk.core.vvw.bob.kq.kq(context, iOq, iOq2, oqVar3);
                                            int i10 = pointKq3.x;
                                            int i11 = pointKq3.y;
                                            com.bytedance.sdk.openadsdk.core.vvw.bob.kq.EnumC0079kq enumC0079kq4 = com.bytedance.sdk.openadsdk.core.vvw.bob.kq.EnumC0079kq.NONE;
                                            String str9 = str5;
                                            csi.kq kqVar4 = kqVar2;
                                            String str10 = str6;
                                            float fKq3 = com.bytedance.sdk.openadsdk.core.vvw.bob.kq(i6, i7, i10, i11, oqVar3, enumC0079kq4);
                                            String strOq3 = csi.oq(xmlPullParser, str4);
                                            if (!TextUtils.isEmpty(strOq3) && fKq3 > kqVar4.rjo && fKq3 > f2) {
                                                kqVar4.rjo = fKq3;
                                                kqVar4.kq(strOq3, enumC0079kq4, oqVar3);
                                                kqVar2 = kqVar4;
                                                str5 = str9;
                                                str6 = str10;
                                            } else {
                                                csi.kq(xmlPullParser, str4, 3);
                                                i3 = 3;
                                                kqVar2 = kqVar4;
                                                str5 = str9;
                                                str6 = str10;
                                            }
                                            break;
                                        default:
                                            csi.kq(xmlPullParser);
                                            context2 = context;
                                            str3 = str4;
                                            str = str5;
                                            kqVar = kqVar2;
                                            str2 = str6;
                                            kqVar2 = kqVar;
                                            str5 = str;
                                            str6 = str2;
                                            str4 = str3;
                                            break;
                                    }
                                }
                                i3 = 3;
                            }
                        }
                    }
                }
            }
            i = i2;
            i2 = i;
            str5 = str5;
            str4 = str4;
            i6 = i6;
            i3 = i3;
            context3 = context3;
            xmlPullParser2 = xmlPullParser2;
            i7 = i7;
        }
    }
}
