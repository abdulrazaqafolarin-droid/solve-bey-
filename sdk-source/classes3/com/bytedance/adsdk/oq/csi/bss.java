package com.bytedance.adsdk.oq.csi;

import android.util.JsonReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
class bss {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:70:0x011b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0029  */
    public static com.bytedance.adsdk.oq.bob.oq.wcx kq(JsonReader jsonReader, com.bytedance.adsdk.oq.rjo rjoVar) throws IOException {
        String str;
        ArrayList arrayList = new ArrayList();
        float fNextDouble = 0.0f;
        String strNextString = null;
        com.bytedance.adsdk.oq.bob.kq.oq oqVar = null;
        com.bytedance.adsdk.oq.bob.kq.kq kqVarRjo = null;
        com.bytedance.adsdk.oq.bob.kq.oq oqVarKq = null;
        com.bytedance.adsdk.oq.bob.oq.wcx.kq kqVar = null;
        com.bytedance.adsdk.oq.bob.oq.wcx.oq oqVar2 = null;
        boolean zNextBoolean = false;
        com.bytedance.adsdk.oq.bob.kq.fou fouVarOq = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "c":
                    kqVarRjo = fou.rjo(jsonReader, rjoVar);
                    break;
                case "d":
                    str = strNextString;
                    jsonReader.beginArray();
                    while (jsonReader.hasNext()) {
                        jsonReader.beginObject();
                        com.bytedance.adsdk.oq.bob.kq.oq oqVarKq2 = null;
                        String strNextString2 = null;
                        while (jsonReader.hasNext()) {
                            String strNextName2 = jsonReader.nextName();
                            strNextName2.hashCode();
                            if (strNextName2.equals("n")) {
                                strNextString2 = jsonReader.nextString();
                            } else if (strNextName2.equals("v")) {
                                oqVarKq2 = fou.kq(jsonReader, rjoVar);
                            } else {
                                jsonReader.skipValue();
                            }
                        }
                        jsonReader.endObject();
                        strNextString2.hashCode();
                        switch (strNextString2) {
                            case "d":
                            case "g":
                                rjoVar.kq(true);
                                arrayList.add(oqVarKq2);
                                break;
                            case "o":
                                oqVar = oqVarKq2;
                                break;
                        }
                    }
                    jsonReader.endArray();
                    if (arrayList.size() == 1) {
                        arrayList.add(arrayList.get(0));
                    }
                    strNextString = str;
                    break;
                case "o":
                    fouVarOq = fou.oq(jsonReader, rjoVar);
                    break;
                case "w":
                    oqVarKq = fou.kq(jsonReader, rjoVar);
                    break;
                case "hd":
                    zNextBoolean = jsonReader.nextBoolean();
                    break;
                case "lc":
                    str = strNextString;
                    kqVar = com.bytedance.adsdk.oq.bob.oq.wcx.kq.values()[jsonReader.nextInt() - 1];
                    strNextString = str;
                    break;
                case "lj":
                    str = strNextString;
                    oqVar2 = com.bytedance.adsdk.oq.bob.oq.wcx.oq.values()[jsonReader.nextInt() - 1];
                    strNextString = str;
                    break;
                case "ml":
                    str = strNextString;
                    fNextDouble = (float) jsonReader.nextDouble();
                    strNextString = str;
                    break;
                case "nm":
                    strNextString = jsonReader.nextString();
                    break;
                default:
                    jsonReader.skipValue();
                    str = strNextString;
                    strNextString = str;
                    break;
            }
        }
        return new com.bytedance.adsdk.oq.bob.oq.wcx(strNextString, oqVar, arrayList, kqVarRjo, fouVarOq == null ? new com.bytedance.adsdk.oq.bob.kq.fou(Collections.singletonList(new com.bytedance.adsdk.oq.rjo.kq(100))) : fouVarOq, oqVarKq, kqVar, oqVar2, fNextDouble, zNextBoolean);
    }
}
