package com.bytedance.adsdk.oq.csi;

import android.util.JsonReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
class sns {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:7:0x0034  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static com.bytedance.adsdk.oq.bob.oq.rhi kq(JsonReader jsonReader, com.bytedance.adsdk.oq.rjo rjoVar) throws IOException {
        int i;
        com.bytedance.adsdk.oq.bob.oq.rjo rjoVar2;
        int i2;
        int i3;
        int i4 = 1;
        ArrayList arrayList = new ArrayList();
        float fNextDouble = 0.0f;
        String strNextString = null;
        com.bytedance.adsdk.oq.bob.oq.rjo rjoVar3 = null;
        com.bytedance.adsdk.oq.bob.kq.bob bobVarKq = null;
        com.bytedance.adsdk.oq.bob.kq.rhi rhiVarBob = null;
        com.bytedance.adsdk.oq.bob.kq.rhi rhiVarBob2 = null;
        com.bytedance.adsdk.oq.bob.kq.oq oqVarKq = null;
        com.bytedance.adsdk.oq.bob.oq.wcx.kq kqVar = null;
        com.bytedance.adsdk.oq.bob.oq.wcx.oq oqVar = null;
        com.bytedance.adsdk.oq.bob.kq.oq oqVar2 = null;
        boolean zNextBoolean = false;
        com.bytedance.adsdk.oq.bob.kq.fou fouVarOq = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName.hashCode()) {
                case 100:
                    if (!strNextName.equals("d")) {
                        i = -1;
                    } else {
                        i = 0;
                    }
                    break;
                case 101:
                    if (!strNextName.equals("e")) {
                        i = -1;
                    } else {
                        i = i4;
                    }
                    break;
                case 103:
                    if (!strNextName.equals("g")) {
                        i = -1;
                    } else {
                        i = 2;
                    }
                    break;
                case 111:
                    if (!strNextName.equals("o")) {
                        i = -1;
                    } else {
                        i = 3;
                    }
                    break;
                case 115:
                    if (!strNextName.equals("s")) {
                        i = -1;
                    } else {
                        i = 4;
                    }
                    break;
                case 116:
                    if (!strNextName.equals("t")) {
                        i = -1;
                    } else {
                        i = 5;
                    }
                    break;
                case 119:
                    if (!strNextName.equals("w")) {
                        i = -1;
                    } else {
                        i = 6;
                    }
                    break;
                case 3324:
                    if (!strNextName.equals("hd")) {
                        i = -1;
                    } else {
                        i = 7;
                    }
                    break;
                case 3447:
                    if (!strNextName.equals("lc")) {
                        i = -1;
                    } else {
                        i = 8;
                    }
                    break;
                case 3454:
                    if (!strNextName.equals("lj")) {
                        i = -1;
                    } else {
                        i = 9;
                    }
                    break;
                case 3487:
                    if (!strNextName.equals("ml")) {
                        i = -1;
                    } else {
                        i = 10;
                    }
                    break;
                case 3519:
                    if (!strNextName.equals("nm")) {
                        i = -1;
                    } else {
                        i = 11;
                    }
                    break;
                default:
                    i = -1;
                    break;
            }
            switch (i) {
                case 0:
                    rjoVar2 = rjoVar3;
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
                        if (strNextString2.equals("o")) {
                            oqVar2 = oqVarKq2;
                            i4 = 1;
                        } else {
                            if (strNextString2.equals("d") || strNextString2.equals("g")) {
                                i3 = 1;
                                rjoVar.kq(true);
                                arrayList.add(oqVarKq2);
                            } else {
                                i3 = 1;
                            }
                            i4 = i3;
                        }
                    }
                    i2 = i4;
                    jsonReader.endArray();
                    if (arrayList.size() == i2) {
                        arrayList.add(arrayList.get(0));
                    }
                    i4 = i2;
                    rjoVar3 = rjoVar2;
                    break;
                case 1:
                    rhiVarBob2 = fou.bob(jsonReader, rjoVar);
                    break;
                case 2:
                    rjoVar2 = rjoVar3;
                    jsonReader.beginObject();
                    int iNextInt = -1;
                    while (jsonReader.hasNext()) {
                        String strNextName3 = jsonReader.nextName();
                        strNextName3.hashCode();
                        if (strNextName3.equals("k")) {
                            bobVarKq = fou.kq(jsonReader, rjoVar, iNextInt);
                        } else if (strNextName3.equals("p")) {
                            iNextInt = jsonReader.nextInt();
                        } else {
                            jsonReader.skipValue();
                        }
                    }
                    jsonReader.endObject();
                    rjoVar3 = rjoVar2;
                    break;
                case 3:
                    fouVarOq = fou.oq(jsonReader, rjoVar);
                    break;
                case 4:
                    rhiVarBob = fou.bob(jsonReader, rjoVar);
                    break;
                case 5:
                    rjoVar3 = jsonReader.nextInt() == i4 ? com.bytedance.adsdk.oq.bob.oq.rjo.LINEAR : com.bytedance.adsdk.oq.bob.oq.rjo.RADIAL;
                    break;
                case 6:
                    oqVarKq = fou.kq(jsonReader, rjoVar);
                    break;
                case 7:
                    zNextBoolean = jsonReader.nextBoolean();
                    break;
                case 8:
                    kqVar = com.bytedance.adsdk.oq.bob.oq.wcx.kq.values()[jsonReader.nextInt() - i4];
                    break;
                case 9:
                    oqVar = com.bytedance.adsdk.oq.bob.oq.wcx.oq.values()[jsonReader.nextInt() - i4];
                    break;
                case 10:
                    rjoVar2 = rjoVar3;
                    fNextDouble = (float) jsonReader.nextDouble();
                    rjoVar3 = rjoVar2;
                    break;
                case 11:
                    strNextString = jsonReader.nextString();
                    break;
                default:
                    jsonReader.skipValue();
                    i2 = i4;
                    rjoVar2 = rjoVar3;
                    i4 = i2;
                    rjoVar3 = rjoVar2;
                    break;
            }
        }
        return new com.bytedance.adsdk.oq.bob.oq.rhi(strNextString, rjoVar3, bobVarKq, fouVarOq == null ? new com.bytedance.adsdk.oq.bob.kq.fou(Collections.singletonList(new com.bytedance.adsdk.oq.rjo.kq(100))) : fouVarOq, rhiVarBob, rhiVarBob2, oqVarKq, kqVar, oqVar, fNextDouble, arrayList, oqVar2, zNextBoolean);
    }
}
