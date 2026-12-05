package com.bytedance.sdk.openadsdk.core.vvw.kq.kq;

import android.content.Context;
import android.text.TextUtils;
import java.io.IOException;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class oq {
    public static com.bytedance.sdk.openadsdk.core.vvw.kq kq(Context context, XmlPullParser xmlPullParser, List<com.bytedance.sdk.openadsdk.core.vvw.oq.bob> list, int i, double d) throws XmlPullParserException, IOException {
        xmlPullParser.require(2, csi.rjo, "InLine");
        com.bytedance.sdk.openadsdk.core.vvw.kq kqVar = new com.bytedance.sdk.openadsdk.core.vvw.kq();
        while (true) {
            if (xmlPullParser.next() == 3 && "InLine".equals(xmlPullParser.getName())) {
                kqVar.kq().nn(list);
                return kqVar;
            }
            if (xmlPullParser.getEventType() == 2) {
                String name = xmlPullParser.getName();
                name.hashCode();
                switch (name) {
                    case "AdVerifications":
                        kqVar.kq(fou.kq(xmlPullParser));
                        continue;
                        break;
                    case "Creatives":
                        if (!TextUtils.isEmpty(kqVar.rjo()) && kqVar.bob() != null) {
                            break;
                        } else {
                            while (xmlPullParser.next() != 3) {
                                if (xmlPullParser.getEventType() == 2) {
                                    if ("Creative".equals(xmlPullParser.getName())) {
                                        kq(context, xmlPullParser, kqVar, i, d);
                                    } else {
                                        csi.kq(xmlPullParser);
                                    }
                                }
                            }
                            break;
                        }
                        break;
                    case "Description":
                        kqVar.oq(csi.oq(xmlPullParser, name));
                        continue;
                        break;
                    case "Error":
                        list.addAll(csi.kq(xmlPullParser, name));
                        continue;
                        break;
                    case "Extensions":
                        while (true) {
                            if (xmlPullParser.getEventType() == 3 && "Extensions".equals(xmlPullParser.getName())) {
                                continue;
                                break;
                            } else {
                                xmlPullParser.next();
                                if (xmlPullParser.getEventType() == 2 && "AdVerifications".equals(xmlPullParser.getName())) {
                                    kqVar.kq(fou.kq(xmlPullParser));
                                }
                            }
                        }
                        break;
                    case "AdTitle":
                        kqVar.kq(csi.oq(xmlPullParser, name));
                        continue;
                        break;
                    case "Impression":
                        kqVar.kq().kq(csi.kq(xmlPullParser, name));
                        continue;
                        break;
                }
                csi.kq(xmlPullParser);
            }
        }
    }

    public static void kq(Context context, XmlPullParser xmlPullParser, com.bytedance.sdk.openadsdk.core.vvw.kq kqVar, int i, double d) throws XmlPullParserException, IOException {
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                if ("Linear".equals(xmlPullParser.getName()) && TextUtils.isEmpty(kqVar.rjo())) {
                    bob.kq(xmlPullParser, kqVar, i, d);
                } else if ("CompanionAds".equals(xmlPullParser.getName()) && kqVar.bob() == null) {
                    kqVar.kq(kq.kq(context, xmlPullParser));
                } else {
                    csi.kq(xmlPullParser);
                }
            }
        }
    }
}
