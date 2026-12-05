package com.bytedance.adsdk.oq.csi;

import android.graphics.Color;
import android.graphics.Rect;
import android.util.JsonReader;
import com.facebook.appevents.UserDataStore;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class jhe {

    /* JADX INFO: renamed from: com.bytedance.adsdk.oq.csi.jhe$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] kq;

        static {
            int[] iArr = new int[com.bytedance.adsdk.oq.bob.bob.csi.oq.values().length];
            kq = iArr;
            try {
                iArr[com.bytedance.adsdk.oq.bob.bob.csi.oq.LUMA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                kq[com.bytedance.adsdk.oq.bob.bob.csi.oq.LUMA_INVERTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static com.bytedance.adsdk.oq.bob.bob.csi kq(com.bytedance.adsdk.oq.rjo rjoVar) {
        Rect rectFou = rjoVar.fou();
        return new com.bytedance.adsdk.oq.bob.bob.csi(Collections.emptyList(), rjoVar, "__container", -1L, com.bytedance.adsdk.oq.bob.bob.csi.kq.PRE_COMP, -1L, null, Collections.emptyList(), new com.bytedance.adsdk.oq.bob.kq.vvw(), 0, 0, 0, 0.0f, 0.0f, rectFou.width(), rectFou.height(), null, null, Collections.emptyList(), com.bytedance.adsdk.oq.bob.bob.csi.oq.NONE, null, false, null, null);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r38v1 */
    /* JADX WARN: Type inference failed for: r38v10 */
    /* JADX WARN: Type inference failed for: r38v11 */
    /* JADX WARN: Type inference failed for: r38v12 */
    /* JADX WARN: Type inference failed for: r38v13 */
    /* JADX WARN: Type inference failed for: r38v14 */
    /* JADX WARN: Type inference failed for: r38v15 */
    /* JADX WARN: Type inference failed for: r38v16 */
    /* JADX WARN: Type inference failed for: r38v17 */
    /* JADX WARN: Type inference failed for: r38v18 */
    /* JADX WARN: Type inference failed for: r38v19 */
    /* JADX WARN: Type inference failed for: r38v2 */
    /* JADX WARN: Type inference failed for: r38v20 */
    /* JADX WARN: Type inference failed for: r38v21 */
    /* JADX WARN: Type inference failed for: r38v22 */
    /* JADX WARN: Type inference failed for: r38v23 */
    /* JADX WARN: Type inference failed for: r38v24 */
    /* JADX WARN: Type inference failed for: r38v25 */
    /* JADX WARN: Type inference failed for: r38v26 */
    /* JADX WARN: Type inference failed for: r38v27 */
    /* JADX WARN: Type inference failed for: r38v28 */
    /* JADX WARN: Type inference failed for: r38v29 */
    /* JADX WARN: Type inference failed for: r38v30 */
    /* JADX WARN: Type inference failed for: r38v31 */
    /* JADX WARN: Type inference failed for: r38v32 */
    /* JADX WARN: Type inference failed for: r38v33 */
    /* JADX WARN: Type inference failed for: r38v34 */
    /* JADX WARN: Type inference failed for: r38v35 */
    /* JADX WARN: Type inference failed for: r38v36 */
    /* JADX WARN: Type inference failed for: r38v37 */
    /* JADX WARN: Type inference failed for: r38v38 */
    /* JADX WARN: Type inference failed for: r38v39 */
    /* JADX WARN: Type inference failed for: r38v4 */
    /* JADX WARN: Type inference failed for: r38v40 */
    /* JADX WARN: Type inference failed for: r38v41 */
    /* JADX WARN: Type inference failed for: r38v42 */
    /* JADX WARN: Type inference failed for: r38v43 */
    /* JADX WARN: Type inference failed for: r38v44 */
    /* JADX WARN: Type inference failed for: r38v45 */
    /* JADX WARN: Type inference failed for: r38v46 */
    /* JADX WARN: Type inference failed for: r38v47 */
    /* JADX WARN: Type inference failed for: r38v48 */
    /* JADX WARN: Type inference failed for: r38v49 */
    /* JADX WARN: Type inference failed for: r38v5 */
    /* JADX WARN: Type inference failed for: r38v6 */
    /* JADX WARN: Type inference failed for: r38v7 */
    /* JADX WARN: Type inference failed for: r38v8 */
    /* JADX WARN: Type inference failed for: r38v9 */
    public static com.bytedance.adsdk.oq.bob.bob.csi kq(JsonReader jsonReader, com.bytedance.adsdk.oq.rjo rjoVar) throws IOException {
        int i = 2;
        int i2 = 1;
        com.bytedance.adsdk.oq.bob.bob.csi.oq oqVar = com.bytedance.adsdk.oq.bob.bob.csi.oq.NONE;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        jsonReader.beginObject();
        long jNextInt = 0;
        boolean z2 = false;
        Float fValueOf = Float.valueOf(0.0f);
        Float fValueOf2 = Float.valueOf(1.0f);
        com.bytedance.adsdk.oq.bob.bob.csi.oq oqVar2 = oqVar;
        com.bytedance.adsdk.oq.bob.kq.vvw vvwVarKq = null;
        com.bytedance.adsdk.oq.bob.kq.nn nnVarRhi = null;
        com.bytedance.adsdk.oq.bob.kq.ubx ubxVarKq = null;
        com.bytedance.adsdk.oq.bob.kq.oq oqVarKq = null;
        com.bytedance.adsdk.oq.bob.oq.kq kqVarKq = null;
        nn nnVarKq = null;
        int iNextInt = 0;
        int iNextInt2 = 0;
        int color = 0;
        boolean zNextBoolean = false;
        float fNextDouble = 0.0f;
        float fNextDouble2 = 0.0f;
        float fNextDouble3 = 0.0f;
        float fRjo = 0.0f;
        long jNextInt2 = -1;
        float fNextDouble4 = 1.0f;
        com.bytedance.adsdk.oq.bob.bob.csi.kq kqVar = null;
        String strNextString = null;
        float fNextDouble5 = 0.0f;
        String strNextString2 = "UNSET";
        String strNextString3 = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            ?? r38 = -1;
            r38 = -1;
            r38 = -1;
            r38 = -1;
            r38 = -1;
            r38 = -1;
            r38 = -1;
            r38 = -1;
            r38 = -1;
            r38 = -1;
            r38 = -1;
            r38 = -1;
            r38 = -1;
            r38 = -1;
            r38 = -1;
            r38 = -1;
            r38 = -1;
            r38 = -1;
            r38 = -1;
            r38 = -1;
            r38 = -1;
            r38 = -1;
            r38 = -1;
            r38 = -1;
            switch (strNextName.hashCode()) {
                case -995424086:
                    if (strNextName.equals("parent")) {
                        r38 = z2;
                    }
                    break;
                case -903568142:
                    if (strNextName.equals("shapes")) {
                        r38 = i2;
                    }
                    break;
                case 104:
                    if (strNextName.equals("h")) {
                        r38 = i;
                    }
                    break;
                case 116:
                    if (strNextName.equals("t")) {
                        r38 = 3;
                    }
                    break;
                case 119:
                    if (strNextName.equals("w")) {
                        r38 = 4;
                    }
                    break;
                case 3177:
                    if (strNextName.equals("cl")) {
                        r38 = 5;
                    }
                    break;
                case 3233:
                    if (strNextName.equals("ef")) {
                        r38 = 6;
                    }
                    break;
                case 3324:
                    if (strNextName.equals("hd")) {
                        r38 = 7;
                    }
                    break;
                case 3367:
                    if (strNextName.equals("ip")) {
                        r38 = 8;
                    }
                    break;
                case 3432:
                    if (strNextName.equals("ks")) {
                        r38 = 9;
                    }
                    break;
                case 3519:
                    if (strNextName.equals("nm")) {
                        r38 = 10;
                    }
                    break;
                case 3553:
                    if (strNextName.equals("op")) {
                        r38 = 11;
                    }
                    break;
                case 3664:
                    if (strNextName.equals("sc")) {
                        r38 = 12;
                    }
                    break;
                case 3669:
                    if (strNextName.equals("sh")) {
                        r38 = 13;
                    }
                    break;
                case 3679:
                    if (strNextName.equals("sr")) {
                        r38 = 14;
                    }
                    break;
                case 3681:
                    if (strNextName.equals(UserDataStore.STATE)) {
                        r38 = 15;
                    }
                    break;
                case 3684:
                    if (strNextName.equals("sw")) {
                        r38 = 16;
                    }
                    break;
                case 3705:
                    if (strNextName.equals("tm")) {
                        r38 = 17;
                    }
                    break;
                case 3712:
                    if (strNextName.equals("tt")) {
                        r38 = 18;
                    }
                    break;
                case 3717:
                    if (strNextName.equals("ty")) {
                        r38 = 19;
                    }
                    break;
                case 104415:
                    if (strNextName.equals("ind")) {
                        r38 = 20;
                    }
                    break;
                case 108390670:
                    if (strNextName.equals("refId")) {
                        r38 = 21;
                    }
                    break;
                case 1441620890:
                    if (strNextName.equals("masksProperties")) {
                        r38 = 22;
                    }
                    break;
            }
            switch (r38) {
                case 0:
                    jNextInt2 = jsonReader.nextInt();
                    i = 2;
                    i2 = 1;
                    z2 = false;
                    break;
                case 1:
                    jsonReader.beginArray();
                    while (jsonReader.hasNext()) {
                        com.bytedance.adsdk.oq.bob.oq.bob bobVarKq = syt.kq(jsonReader, rjoVar);
                        if (bobVarKq != null) {
                            arrayList2.add(bobVarKq);
                        }
                    }
                    jsonReader.endArray();
                    i = 2;
                    i2 = 1;
                    z2 = false;
                    break;
                case 2:
                    fNextDouble3 = (float) (jsonReader.nextDouble() * ((double) com.bytedance.adsdk.oq.rhi.rhi.kq()));
                    i = 2;
                    i2 = 1;
                    z2 = false;
                    break;
                case 3:
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        String strNextName2 = jsonReader.nextName();
                        strNextName2.hashCode();
                        if (strNextName2.equals("a")) {
                            jsonReader.beginArray();
                            if (jsonReader.hasNext()) {
                                ubxVarKq = oq.kq(jsonReader, rjoVar);
                            }
                            while (jsonReader.hasNext()) {
                                jsonReader.skipValue();
                            }
                            jsonReader.endArray();
                        } else if (!strNextName2.equals("d")) {
                            jsonReader.skipValue();
                        } else {
                            nnVarRhi = fou.rhi(jsonReader, rjoVar);
                        }
                    }
                    jsonReader.endObject();
                    i = 2;
                    i2 = 1;
                    z2 = false;
                    break;
                case 4:
                    fNextDouble2 = (float) (jsonReader.nextDouble() * ((double) com.bytedance.adsdk.oq.rhi.rhi.kq()));
                    i = 2;
                    i2 = 1;
                    z2 = false;
                    break;
                case 5:
                    strNextString3 = jsonReader.nextString();
                    i = 2;
                    i2 = 1;
                    break;
                case 6:
                    jsonReader.beginArray();
                    ArrayList arrayList3 = new ArrayList();
                    while (jsonReader.hasNext()) {
                        jsonReader.beginObject();
                        while (jsonReader.hasNext()) {
                            String strNextName3 = jsonReader.nextName();
                            strNextName3.hashCode();
                            if (!strNextName3.equals("nm")) {
                                if (!strNextName3.equals("ty")) {
                                    jsonReader.skipValue();
                                } else {
                                    int iNextInt3 = jsonReader.nextInt();
                                    if (iNextInt3 == 29) {
                                        kqVarKq = csi.kq(jsonReader, rjoVar);
                                    } else if (iNextInt3 == 25) {
                                        nnVarKq = new ubx().kq(jsonReader, rjoVar);
                                    }
                                }
                            } else {
                                arrayList3.add(jsonReader.nextString());
                            }
                        }
                        jsonReader.endObject();
                    }
                    jsonReader.endArray();
                    rjoVar.kq("Lottie doesn't support layer effects. If you are using them for  fills, strokes, trim paths etc. then try adding them directly as contents  in your shape. Found: ".concat(String.valueOf(arrayList3)));
                    i = 2;
                    i2 = 1;
                    break;
                case 7:
                    zNextBoolean = jsonReader.nextBoolean();
                    i = 2;
                    i2 = 1;
                    break;
                case 8:
                    fNextDouble5 = (float) jsonReader.nextDouble();
                    i = 2;
                    i2 = 1;
                    break;
                case 9:
                    vvwVarKq = bob.kq(jsonReader, rjoVar);
                    i = 2;
                    i2 = 1;
                    break;
                case 10:
                    strNextString2 = jsonReader.nextString();
                    i = 2;
                    i2 = 1;
                    break;
                case 11:
                    fRjo = (float) jsonReader.nextDouble();
                    i = 2;
                    i2 = 1;
                    break;
                case 12:
                    color = Color.parseColor(jsonReader.nextString());
                    i = 2;
                    i2 = 1;
                    break;
                case 13:
                    iNextInt2 = (int) (jsonReader.nextInt() * com.bytedance.adsdk.oq.rhi.rhi.kq());
                    i = 2;
                    i2 = 1;
                    break;
                case 14:
                    fNextDouble4 = (float) jsonReader.nextDouble();
                    i = 2;
                    i2 = 1;
                    break;
                case 15:
                    fNextDouble = (float) jsonReader.nextDouble();
                    i = 2;
                    i2 = 1;
                    break;
                case 16:
                    iNextInt = (int) (jsonReader.nextInt() * com.bytedance.adsdk.oq.rhi.rhi.kq());
                    break;
                case 17:
                    oqVarKq = fou.kq(jsonReader, rjoVar, z2);
                    break;
                case 18:
                    int iNextInt4 = jsonReader.nextInt();
                    if (iNextInt4 >= com.bytedance.adsdk.oq.bob.bob.csi.oq.values().length) {
                        rjoVar.kq("Unsupported matte type: ".concat(String.valueOf(iNextInt4)));
                        i = 2;
                        i2 = 1;
                        z2 = false;
                    } else {
                        oqVar2 = com.bytedance.adsdk.oq.bob.bob.csi.oq.values()[iNextInt4];
                        int i3 = AnonymousClass1.kq[oqVar2.ordinal()];
                        if (i3 == i2) {
                            rjoVar.kq("Unsupported matte type: Luma");
                        } else if (i3 == i) {
                            rjoVar.kq("Unsupported matte type: Luma Inverted");
                        }
                        rjoVar.kq(i2);
                    }
                    break;
                case 19:
                    int iNextInt5 = jsonReader.nextInt();
                    kqVar = com.bytedance.adsdk.oq.bob.bob.csi.kq.UNKNOWN;
                    if (iNextInt5 < kqVar.ordinal()) {
                        kqVar = com.bytedance.adsdk.oq.bob.bob.csi.kq.values()[iNextInt5];
                    }
                    break;
                case 20:
                    jNextInt = jsonReader.nextInt();
                    break;
                case 21:
                    strNextString = jsonReader.nextString();
                    break;
                case 22:
                    jsonReader.beginArray();
                    while (jsonReader.hasNext()) {
                        arrayList.add(nb.kq(jsonReader, rjoVar));
                    }
                    rjoVar.kq(arrayList.size());
                    jsonReader.endArray();
                    i = 2;
                    i2 = 1;
                    z2 = false;
                    break;
                default:
                    jsonReader.skipValue();
                    i = 2;
                    i2 = 1;
                    z2 = false;
                    break;
            }
        }
        jsonReader.endObject();
        ArrayList arrayList4 = new ArrayList();
        if (fNextDouble5 > 0.0f) {
            arrayList4.add(new com.bytedance.adsdk.oq.rjo.kq(rjoVar, fValueOf, fValueOf, null, 0.0f, Float.valueOf(fNextDouble5)));
        }
        if (fRjo <= 0.0f) {
            fRjo = rjoVar.rjo();
        }
        arrayList4.add(new com.bytedance.adsdk.oq.rjo.kq(rjoVar, fValueOf2, fValueOf2, null, fNextDouble5, Float.valueOf(fRjo)));
        arrayList4.add(new com.bytedance.adsdk.oq.rjo.kq(rjoVar, fValueOf, fValueOf, null, fRjo, Float.valueOf(Float.MAX_VALUE)));
        if (strNextString2.endsWith(".ai") || "ai".equals(strNextString3)) {
            rjoVar.kq("Convert your Illustrator layers to shape layers.");
        }
        return new com.bytedance.adsdk.oq.bob.bob.csi(arrayList2, rjoVar, strNextString2, jNextInt, kqVar, jNextInt2, strNextString, arrayList, vvwVarKq, iNextInt, iNextInt2, color, fNextDouble4, fNextDouble, fNextDouble2, fNextDouble3, nnVarRhi, ubxVarKq, arrayList4, oqVar2, oqVarKq, zNextBoolean, kqVarKq, nnVarKq);
    }
}
