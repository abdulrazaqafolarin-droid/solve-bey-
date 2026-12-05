package com.bytedance.adsdk.oq.csi;

import android.graphics.PointF;
import android.util.JsonReader;
import android.util.JsonToken;
import java.io.IOException;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class bob {
    /* JADX WARN: Multi-variable type inference failed */
    private static boolean bob(com.bytedance.adsdk.oq.bob.kq.oq oqVar) {
        if (oqVar != null) {
            return oqVar.oq() && ((Float) ((com.bytedance.adsdk.oq.rjo.kq) oqVar.bob().get(0)).kq).floatValue() == 0.0f;
        }
        return true;
    }

    public static com.bytedance.adsdk.oq.bob.kq.vvw kq(JsonReader jsonReader, com.bytedance.adsdk.oq.rjo rjoVar) throws IOException {
        boolean z2 = jsonReader.peek() == JsonToken.BEGIN_OBJECT;
        if (z2) {
            jsonReader.beginObject();
        }
        com.bytedance.adsdk.oq.bob.kq.oq oqVar = null;
        com.bytedance.adsdk.oq.bob.kq.csi csiVarKq = null;
        com.bytedance.adsdk.oq.bob.kq.wki<PointF, PointF> wkiVarOq = null;
        com.bytedance.adsdk.oq.bob.kq.rjo rjoVarFou = null;
        com.bytedance.adsdk.oq.bob.kq.oq oqVarKq = null;
        com.bytedance.adsdk.oq.bob.kq.oq oqVarKq2 = null;
        com.bytedance.adsdk.oq.bob.kq.fou fouVarOq = null;
        com.bytedance.adsdk.oq.bob.kq.oq oqVarKq3 = null;
        com.bytedance.adsdk.oq.bob.kq.oq oqVarKq4 = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "a":
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        String strNextName2 = jsonReader.nextName();
                        strNextName2.hashCode();
                        if (strNextName2.equals("k")) {
                            csiVarKq = kq.kq(jsonReader, rjoVar);
                        } else {
                            jsonReader.skipValue();
                        }
                    }
                    jsonReader.endObject();
                    continue;
                    break;
                case "o":
                    fouVarOq = fou.oq(jsonReader, rjoVar);
                    continue;
                    break;
                case "p":
                    wkiVarOq = kq.oq(jsonReader, rjoVar);
                    continue;
                    break;
                case "r":
                    break;
                case "s":
                    rjoVarFou = fou.fou(jsonReader, rjoVar);
                    continue;
                    break;
                case "eo":
                    oqVarKq4 = fou.kq(jsonReader, rjoVar, false);
                    continue;
                    break;
                case "rz":
                    rjoVar.kq("Lottie doesn't support 3D layers.");
                    break;
                case "sa":
                    oqVarKq2 = fou.kq(jsonReader, rjoVar, false);
                    continue;
                    break;
                case "sk":
                    oqVarKq = fou.kq(jsonReader, rjoVar, false);
                    continue;
                    break;
                case "so":
                    oqVarKq3 = fou.kq(jsonReader, rjoVar, false);
                    continue;
                    break;
                default:
                    jsonReader.skipValue();
                    continue;
                    break;
            }
            com.bytedance.adsdk.oq.bob.kq.oq oqVarKq5 = fou.kq(jsonReader, rjoVar, false);
            if (oqVarKq5.bob().isEmpty()) {
                oqVarKq5.bob().add(new com.bytedance.adsdk.oq.rjo.kq(rjoVar, Float.valueOf(0.0f), Float.valueOf(0.0f), null, 0.0f, Float.valueOf(rjoVar.rjo())));
            } else if (((com.bytedance.adsdk.oq.rjo.kq) oqVarKq5.bob().get(0)).kq == 0) {
                oqVarKq5.bob().set(0, new com.bytedance.adsdk.oq.rjo.kq(rjoVar, Float.valueOf(0.0f), Float.valueOf(0.0f), null, 0.0f, Float.valueOf(rjoVar.rjo())));
            }
            oqVar = oqVarKq5;
        }
        if (z2) {
            jsonReader.endObject();
        }
        com.bytedance.adsdk.oq.bob.kq.csi csiVar = kq(csiVarKq) ? null : csiVarKq;
        if (kq(wkiVarOq)) {
            wkiVarOq = null;
        }
        return new com.bytedance.adsdk.oq.bob.kq.vvw(csiVar, wkiVarOq, kq(rjoVarFou) ? null : rjoVarFou, kq(oqVar) ? null : oqVar, fouVarOq, oqVarKq3, oqVarKq4, oq(oqVarKq) ? null : oqVarKq, bob(oqVarKq2) ? null : oqVarKq2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean oq(com.bytedance.adsdk.oq.bob.kq.oq oqVar) {
        if (oqVar != null) {
            return oqVar.oq() && ((Float) ((com.bytedance.adsdk.oq.rjo.kq) oqVar.bob().get(0)).kq).floatValue() == 0.0f;
        }
        return true;
    }

    private static boolean kq(com.bytedance.adsdk.oq.bob.kq.csi csiVar) {
        if (csiVar != null) {
            return csiVar.oq() && csiVar.bob().get(0).kq.equals(0.0f, 0.0f);
        }
        return true;
    }

    private static boolean kq(com.bytedance.adsdk.oq.bob.kq.wki<PointF, PointF> wkiVar) {
        if (wkiVar != null) {
            return !(wkiVar instanceof com.bytedance.adsdk.oq.bob.kq.dgq) && wkiVar.oq() && wkiVar.bob().get(0).kq.equals(0.0f, 0.0f);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean kq(com.bytedance.adsdk.oq.bob.kq.oq oqVar) {
        if (oqVar != null) {
            return oqVar.oq() && ((Float) ((com.bytedance.adsdk.oq.rjo.kq) oqVar.bob().get(0)).kq).floatValue() == 0.0f;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean kq(com.bytedance.adsdk.oq.bob.kq.rjo rjoVar) {
        if (rjoVar != null) {
            return rjoVar.oq() && ((com.bytedance.adsdk.oq.rjo.bob) ((com.bytedance.adsdk.oq.rjo.kq) rjoVar.bob().get(0)).kq).oq(1.0f, 1.0f);
        }
        return true;
    }
}
