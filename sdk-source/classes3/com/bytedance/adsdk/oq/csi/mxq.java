package com.bytedance.adsdk.oq.csi;

import android.graphics.Path;
import android.util.JsonReader;
import java.io.IOException;
import java.util.Collections;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
class mxq {
    public static com.bytedance.adsdk.oq.bob.oq.csi kq(JsonReader jsonReader, com.bytedance.adsdk.oq.rjo rjoVar) throws IOException {
        com.bytedance.adsdk.oq.bob.kq.fou fouVarOq = null;
        Path.FillType fillType = Path.FillType.WINDING;
        String strNextString = null;
        com.bytedance.adsdk.oq.bob.oq.rjo rjoVar2 = null;
        com.bytedance.adsdk.oq.bob.kq.bob bobVarKq = null;
        com.bytedance.adsdk.oq.bob.kq.rhi rhiVarBob = null;
        com.bytedance.adsdk.oq.bob.kq.rhi rhiVarBob2 = null;
        boolean zNextBoolean = false;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "e":
                    rhiVarBob2 = fou.bob(jsonReader, rjoVar);
                    break;
                case "g":
                    jsonReader.beginObject();
                    int iNextInt = -1;
                    while (jsonReader.hasNext()) {
                        String strNextName2 = jsonReader.nextName();
                        strNextName2.hashCode();
                        if (strNextName2.equals("k")) {
                            bobVarKq = fou.kq(jsonReader, rjoVar, iNextInt);
                        } else if (strNextName2.equals("p")) {
                            iNextInt = jsonReader.nextInt();
                        } else {
                            jsonReader.skipValue();
                        }
                    }
                    jsonReader.endObject();
                    break;
                case "o":
                    fouVarOq = fou.oq(jsonReader, rjoVar);
                    break;
                case "r":
                    fillType = jsonReader.nextInt() == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD;
                    break;
                case "s":
                    rhiVarBob = fou.bob(jsonReader, rjoVar);
                    break;
                case "t":
                    rjoVar2 = jsonReader.nextInt() == 1 ? com.bytedance.adsdk.oq.bob.oq.rjo.LINEAR : com.bytedance.adsdk.oq.bob.oq.rjo.RADIAL;
                    break;
                case "hd":
                    zNextBoolean = jsonReader.nextBoolean();
                    break;
                case "nm":
                    strNextString = jsonReader.nextString();
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        return new com.bytedance.adsdk.oq.bob.oq.csi(strNextString, rjoVar2, fillType, bobVarKq, fouVarOq == null ? new com.bytedance.adsdk.oq.bob.kq.fou(Collections.singletonList(new com.bytedance.adsdk.oq.rjo.kq(100))) : fouVarOq, rhiVarBob, rhiVarBob2, null, null, zNextBoolean);
    }
}
