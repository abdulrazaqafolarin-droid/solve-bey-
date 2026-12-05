package com.bytedance.adsdk.oq.csi;

import android.graphics.Rect;
import android.util.JsonReader;
import android.util.LongSparseArray;
import android.util.SparseArray;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class uml {
    /* JADX WARN: Code duplicated, block: B:21:0x0046  */
    private static JSONArray bob(JsonReader jsonReader) {
        byte b;
        JSONArray jSONArray = new JSONArray();
        try {
            jsonReader.beginArray();
            while (jsonReader.hasNext()) {
                JSONObject jSONObject = new JSONObject();
                jSONArray.put(jSONObject);
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    String strNextName = jsonReader.nextName();
                    int iHashCode = strNextName.hashCode();
                    if (iHashCode != 3324) {
                        if (iHashCode == 116753 && strNextName.equals("vid")) {
                            b = 0;
                        } else {
                            b = -1;
                        }
                    } else if (strNextName.equals("hd")) {
                        b = 1;
                    } else {
                        b = -1;
                    }
                    if (b == 0) {
                        jSONObject.put("vid", jsonReader.nextString());
                    } else if (b != 1) {
                        jsonReader.skipValue();
                    } else {
                        try {
                            jSONObject.put("hd", jsonReader.nextInt());
                        } catch (JSONException unused) {
                        }
                    }
                }
                jsonReader.endObject();
            }
            jsonReader.endArray();
        } catch (Exception unused2) {
        }
        return jSONArray;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0085  */
    private static List<com.bytedance.adsdk.oq.nn.kq> fou(JsonReader jsonReader) {
        try {
            ArrayList arrayList = new ArrayList();
            while (jsonReader.hasNext()) {
                com.bytedance.adsdk.oq.nn.kq kqVar = new com.bytedance.adsdk.oq.nn.kq();
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    switch (jsonReader.nextName()) {
                        case "l":
                            kqVar.kq = jsonReader.nextInt();
                            break;
                        case "le":
                            kqVar.oq = jsonReader.nextInt();
                            break;
                        case "s":
                            kqVar.csi = jsonReader.nextInt();
                            break;
                        case "c":
                            kqVar.bob = jsonReader.nextString();
                            break;
                        case "f":
                            kqVar.fou = jsonReader.nextString();
                            break;
                        case "bs":
                            kqVar.rhi = jsonReader.nextInt();
                            break;
                        case "ali":
                            kqVar.rjo = jsonReader.nextString();
                            break;
                        default:
                            jsonReader.skipValue();
                            break;
                    }
                }
                jsonReader.endObject();
                arrayList.add(kqVar);
            }
            return arrayList;
        } catch (Exception unused) {
            return null;
        }
    }

    public static com.bytedance.adsdk.oq.rjo kq(JsonReader jsonReader) throws IOException {
        float fKq = com.bytedance.adsdk.oq.rhi.rhi.kq();
        LongSparseArray<com.bytedance.adsdk.oq.bob.bob.csi> longSparseArray = new LongSparseArray<>();
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        ArrayList arrayList2 = new ArrayList();
        SparseArray<com.bytedance.adsdk.oq.bob.fou> sparseArray = new SparseArray<>();
        com.bytedance.adsdk.oq.rjo.bob bobVar = new com.bytedance.adsdk.oq.rjo.bob();
        com.bytedance.adsdk.oq.rjo.kq kqVar = new com.bytedance.adsdk.oq.rjo.kq();
        com.bytedance.adsdk.oq.rjo.oq oqVar = new com.bytedance.adsdk.oq.rjo.oq();
        com.bytedance.adsdk.oq.rjo rjoVar = new com.bytedance.adsdk.oq.rjo();
        jsonReader.beginObject();
        int iNextInt = 0;
        int iNextInt2 = 0;
        String strNextString = null;
        float fNextDouble = 0.0f;
        float fNextDouble2 = 0.0f;
        float fNextDouble3 = 0.0f;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "assets":
                    kq(jsonReader, rjoVar, map, map2);
                    continue;
                    break;
                case "layers":
                    kq(jsonReader, rjoVar, arrayList, longSparseArray);
                    continue;
                    break;
                case "globalEvent":
                    kq(jsonReader, oqVar);
                    continue;
                    break;
                case "h":
                    iNextInt2 = jsonReader.nextInt();
                    continue;
                    break;
                case "v":
                    String[] strArrSplit = jsonReader.nextString().split("\\.");
                    if (com.bytedance.adsdk.oq.rhi.rhi.kq(Integer.parseInt(strArrSplit[0]), Integer.parseInt(strArrSplit[1]), Integer.parseInt(strArrSplit[2]), 4, 4, 0)) {
                        continue;
                    } else {
                        rjoVar.kq("Lottie only supports bodymovin >= 4.4.0");
                    }
                    break;
                case "w":
                    iNextInt = jsonReader.nextInt();
                    continue;
                    break;
                case "dl":
                    strNextString = jsonReader.nextString();
                    continue;
                    break;
                case "fr":
                    fNextDouble3 = (float) jsonReader.nextDouble();
                    continue;
                    break;
                case "gc":
                    kq(jsonReader, kqVar);
                    break;
                case "ip":
                    fNextDouble2 = (float) jsonReader.nextDouble();
                    continue;
                    break;
                case "op":
                    fNextDouble = ((float) jsonReader.nextDouble()) - 0.01f;
                    continue;
                    break;
                case "chars":
                    kq(jsonReader, rjoVar, sparseArray);
                    break;
                case "fonts":
                    kq(jsonReader, map3);
                    break;
                case "timer":
                    kq(jsonReader, bobVar);
                    break;
                case "markers":
                    kq(jsonReader, arrayList2);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        rjoVar.kq(new Rect(0, 0, (int) (iNextInt * fKq), (int) (iNextInt2 * fKq)), fNextDouble2, fNextDouble, fNextDouble3, arrayList, longSparseArray, map, map2, sparseArray, map3, arrayList2, bobVar, strNextString, kqVar, oqVar);
        return rjoVar;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x003f  */
    private static void oq(JsonReader jsonReader, com.bytedance.adsdk.oq.rjo.kq kqVar) {
        byte b;
        try {
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                int iHashCode = strNextName.hashCode();
                if (iHashCode != 3239) {
                    if (iHashCode != 3276) {
                        if (iHashCode == 107027 && strNextName.equals("lel")) {
                            b = 2;
                        } else {
                            b = -1;
                        }
                    } else if (strNextName.equals("fr")) {
                        b = 0;
                    } else {
                        b = -1;
                    }
                } else if (strNextName.equals("el")) {
                    b = 1;
                } else {
                    b = -1;
                }
                if (b == 0) {
                    kqVar.csi = jsonReader.nextInt();
                } else if (b == 1) {
                    kqVar.rhi = jsonReader.nextString();
                } else if (b != 2) {
                    jsonReader.skipValue();
                } else {
                    kqVar.rjo = bob(jsonReader);
                }
            }
            jsonReader.endObject();
        } catch (IOException unused) {
        }
    }

    private static Map<String, Object> oq(JsonReader jsonReader) throws IOException {
        HashMap map = new HashMap();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            if (strNextName.equals("lel")) {
                map.put("lel", bob(jsonReader));
            } else if (!strNextName.equals("lottie_back")) {
                jsonReader.skipValue();
            } else {
                JSONObject jSONObject = new JSONObject();
                map.put("lottie_back", jSONObject);
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    String strNextName2 = jsonReader.nextName();
                    strNextName2.hashCode();
                    if (strNextName2.equals("hd")) {
                        try {
                            jSONObject.putOpt("hd", Integer.valueOf(jsonReader.nextInt()));
                            jSONObject.putOpt("vid", "lottie_back");
                        } catch (JSONException unused) {
                        }
                    } else {
                        jsonReader.skipValue();
                    }
                }
                jsonReader.endObject();
            }
        }
        jsonReader.endObject();
        Object objRemove = map.remove("lottie_back");
        if (objRemove instanceof JSONObject) {
            Object obj = map.get("lel");
            if (obj instanceof JSONArray) {
                ((JSONArray) obj).put(objRemove);
            } else {
                JSONArray jSONArray = new JSONArray();
                jSONArray.put(objRemove);
                map.put("lel", jSONArray);
            }
        }
        return map;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0042  */
    private static void kq(JsonReader jsonReader, com.bytedance.adsdk.oq.rjo.oq oqVar) {
        byte b;
        try {
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                int iHashCode = strNextName.hashCode();
                if (iHashCode != 3239) {
                    if (iHashCode != 107027) {
                        if (iHashCode == 3237004 && strNextName.equals("inel")) {
                            b = 0;
                        } else {
                            b = -1;
                        }
                    } else if (strNextName.equals("lel")) {
                        b = 2;
                    } else {
                        b = -1;
                    }
                } else if (strNextName.equals("el")) {
                    b = 1;
                } else {
                    b = -1;
                }
                if (b == 0) {
                    oqVar.oq = new int[][]{new int[]{-1, -1}};
                    jsonReader.beginArray();
                    if (jsonReader.hasNext()) {
                        jsonReader.beginArray();
                        for (int i = 0; i < 2; i++) {
                            if (jsonReader.hasNext()) {
                                oqVar.oq[0][i] = jsonReader.nextInt();
                            }
                        }
                        jsonReader.endArray();
                    }
                    jsonReader.endArray();
                } else if (b == 1) {
                    oqVar.kq = jsonReader.nextString();
                } else if (b != 2) {
                    jsonReader.skipValue();
                } else {
                    oqVar.bob = bob(jsonReader);
                }
            }
            jsonReader.endObject();
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x005d  */
    private static void kq(JsonReader jsonReader, com.bytedance.adsdk.oq.rjo.kq kqVar) {
        byte b;
        try {
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                int iHashCode = strNextName.hashCode();
                if (iHashCode != 3139) {
                    if (iHashCode != 3232) {
                        if (iHashCode != 3571) {
                            if (iHashCode != 3666) {
                                if (iHashCode == 98713 && strNextName.equals("cpf")) {
                                    b = 4;
                                } else {
                                    b = -1;
                                }
                            } else if (strNextName.equals("se")) {
                                b = 0;
                            } else {
                                b = -1;
                            }
                        } else if (strNextName.equals("pc")) {
                            b = 3;
                        } else {
                            b = -1;
                        }
                    } else if (strNextName.equals("ee")) {
                        b = 2;
                    } else {
                        b = -1;
                    }
                } else if (strNextName.equals("be")) {
                    b = 1;
                } else {
                    b = -1;
                }
                if (b == 0) {
                    kqVar.kq = jsonReader.nextInt();
                } else if (b == 1) {
                    kqVar.oq = oq(jsonReader);
                } else if (b == 2) {
                    kqVar.bob = oq(jsonReader);
                } else if (b == 3) {
                    kqVar.fou = jsonReader.nextInt();
                } else if (b != 4) {
                    jsonReader.skipValue();
                } else {
                    oq(jsonReader, kqVar);
                }
            }
            jsonReader.endObject();
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0079  */
    private static void kq(JsonReader jsonReader, com.bytedance.adsdk.oq.rjo.bob bobVar) {
        try {
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                switch (jsonReader.nextName()) {
                    case "ke":
                        bobVar.kq = jsonReader.nextInt();
                        break;
                    case "id":
                        bobVar.oq = jsonReader.nextString();
                        break;
                    case "tl":
                        bobVar.bob = jsonReader.nextString();
                        break;
                    case "at":
                        bobVar.fou = jsonReader.nextString();
                        break;
                    case "inel":
                        bobVar.csi = new int[]{-1, -1};
                        jsonReader.beginArray();
                        for (int i = 0; i < 2; i++) {
                            if (jsonReader.hasNext()) {
                                bobVar.csi[i] = jsonReader.nextInt();
                            }
                        }
                        jsonReader.endArray();
                        break;
                    case "el":
                        bobVar.rhi = jsonReader.nextString();
                        break;
                    case "lel":
                        bobVar.rjo = bob(jsonReader);
                        break;
                    default:
                        jsonReader.skipValue();
                        break;
                }
            }
            jsonReader.endObject();
        } catch (Exception unused) {
        }
    }

    private static void kq(JsonReader jsonReader, com.bytedance.adsdk.oq.rjo rjoVar, List<com.bytedance.adsdk.oq.bob.bob.csi> list, LongSparseArray<com.bytedance.adsdk.oq.bob.bob.csi> longSparseArray) throws IOException {
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            com.bytedance.adsdk.oq.bob.bob.csi csiVarKq = jhe.kq(jsonReader, rjoVar);
            csiVarKq.ubx();
            com.bytedance.adsdk.oq.bob.bob.csi.kq kqVar = com.bytedance.adsdk.oq.bob.bob.csi.kq.PRE_COMP;
            list.add(csiVarKq);
            longSparseArray.put(csiVarKq.csi(), csiVarKq);
        }
        jsonReader.endArray();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private static void kq(JsonReader jsonReader, com.bytedance.adsdk.oq.rjo rjoVar, Map<String, List<com.bytedance.adsdk.oq.bob.bob.csi>> map, Map<String, com.bytedance.adsdk.oq.nn> map2) throws IOException {
        int i;
        int i2 = 2;
        int i3 = -1;
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            ArrayList arrayList = new ArrayList();
            LongSparseArray longSparseArray = new LongSparseArray();
            jsonReader.beginObject();
            int iNextInt = 0;
            int iNextInt2 = 0;
            String strNextString = null;
            String strNextString2 = null;
            String strNextString3 = null;
            String strNextString4 = null;
            List<com.bytedance.adsdk.oq.nn.kq> listFou = null;
            String strNextString5 = null;
            int[][] iArr = null;
            JSONArray jSONArrayBob = null;
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                strNextName.hashCode();
                switch (strNextName.hashCode()) {
                    case -1109732030:
                        i = strNextName.equals("layers") ? 0 : i3;
                        break;
                    case 104:
                        i = strNextName.equals("h") ? 1 : i3;
                        break;
                    case 112:
                        i = strNextName.equals("p") ? i2 : i3;
                        break;
                    case 117:
                        i = strNextName.equals("u") ? 3 : i3;
                        break;
                    case 119:
                        i = strNextName.equals("w") ? 4 : i3;
                        break;
                    case 3239:
                        i = strNextName.equals("el") ? 5 : i3;
                        break;
                    case 3355:
                        i = strNextName.equals("id") ? 6 : i3;
                        break;
                    case 3695:
                        i = strNextName.equals("tc") ? 7 : i3;
                        break;
                    case 107027:
                        i = strNextName.equals("lel") ? 8 : i3;
                        break;
                    case 112793:
                        i = strNextName.equals("rel") ? 9 : i3;
                        break;
                    case 3237004:
                        i = strNextName.equals("inel") ? 10 : i3;
                        break;
                    default:
                        i = i3;
                        break;
                }
                switch (i) {
                    case 0:
                        jsonReader.beginArray();
                        while (jsonReader.hasNext()) {
                            com.bytedance.adsdk.oq.bob.bob.csi csiVarKq = jhe.kq(jsonReader, rjoVar);
                            longSparseArray.put(csiVarKq.csi(), csiVarKq);
                            arrayList.add(csiVarKq);
                        }
                        jsonReader.endArray();
                        i2 = 2;
                        i3 = -1;
                        break;
                    case 1:
                        iNextInt2 = jsonReader.nextInt();
                        break;
                    case 2:
                        strNextString2 = jsonReader.nextString();
                        break;
                    case 3:
                        strNextString3 = jsonReader.nextString();
                        break;
                    case 4:
                        iNextInt = jsonReader.nextInt();
                        break;
                    case 5:
                        strNextString5 = jsonReader.nextString();
                        break;
                    case 6:
                        strNextString = jsonReader.nextString();
                        break;
                    case 7:
                        jsonReader.beginArray();
                        listFou = fou(jsonReader);
                        jsonReader.endArray();
                        break;
                    case 8:
                        jSONArrayBob = bob(jsonReader);
                        break;
                    case 9:
                        strNextString4 = jsonReader.nextString();
                        break;
                    case 10:
                        int[][] iArr2 = {new int[]{i3, i3}};
                        jsonReader.beginArray();
                        if (jsonReader.hasNext()) {
                            jsonReader.beginArray();
                            for (int i4 = 0; i4 < i2; i4++) {
                                if (jsonReader.hasNext()) {
                                    iArr2[0][i4] = jsonReader.nextInt();
                                }
                            }
                            jsonReader.endArray();
                        }
                        jsonReader.endArray();
                        iArr = iArr2;
                        break;
                    default:
                        jsonReader.skipValue();
                        i2 = 2;
                        i3 = -1;
                        break;
                }
            }
            jsonReader.endObject();
            if (strNextString2 != null) {
                com.bytedance.adsdk.oq.nn nnVar = new com.bytedance.adsdk.oq.nn(iNextInt, iNextInt2, strNextString, strNextString2, strNextString3, strNextString4, listFou, strNextString5, iArr, jSONArrayBob);
                map2.put(nnVar.syt(), nnVar);
            } else {
                map.put(strNextString, arrayList);
            }
            i2 = 2;
            i3 = -1;
        }
        jsonReader.endArray();
    }

    private static void kq(JsonReader jsonReader, Map<String, com.bytedance.adsdk.oq.bob.bob> map) throws IOException {
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            if (!strNextName.equals("list")) {
                jsonReader.skipValue();
            } else {
                jsonReader.beginArray();
                while (jsonReader.hasNext()) {
                    com.bytedance.adsdk.oq.bob.bob bobVarKq = suf.kq(jsonReader);
                    map.put(bobVarKq.oq(), bobVarKq);
                }
                jsonReader.endArray();
            }
        }
        jsonReader.endObject();
    }

    private static void kq(JsonReader jsonReader, com.bytedance.adsdk.oq.rjo rjoVar, SparseArray<com.bytedance.adsdk.oq.bob.fou> sparseArray) throws IOException {
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            com.bytedance.adsdk.oq.bob.fou fouVarKq = wki.kq(jsonReader, rjoVar);
            sparseArray.put(fouVarKq.hashCode(), fouVarKq);
        }
        jsonReader.endArray();
    }

    private static void kq(JsonReader jsonReader, List<com.bytedance.adsdk.oq.bob.rhi> list) throws IOException {
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            jsonReader.beginObject();
            float fNextDouble = 0.0f;
            String strNextString = null;
            float fNextDouble2 = 0.0f;
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                strNextName.hashCode();
                switch (strNextName) {
                    case "cm":
                        strNextString = jsonReader.nextString();
                        break;
                    case "dr":
                        fNextDouble2 = (float) jsonReader.nextDouble();
                        break;
                    case "tm":
                        fNextDouble = (float) jsonReader.nextDouble();
                        break;
                    default:
                        jsonReader.skipValue();
                        break;
                }
            }
            jsonReader.endObject();
            list.add(new com.bytedance.adsdk.oq.bob.rhi(strNextString, fNextDouble, fNextDouble2));
        }
        jsonReader.endArray();
    }
}
