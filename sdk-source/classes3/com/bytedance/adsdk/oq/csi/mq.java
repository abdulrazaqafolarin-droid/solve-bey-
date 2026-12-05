package com.bytedance.adsdk.oq.csi;

import android.util.JsonReader;
import android.util.JsonToken;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
class mq {
    public static <T> List<com.bytedance.adsdk.oq.rjo.kq<T>> kq(JsonReader jsonReader, com.bytedance.adsdk.oq.rjo rjoVar, float f, tvh<T> tvhVar, boolean z2) throws IOException {
        ArrayList arrayList = new ArrayList();
        if (jsonReader.peek() == JsonToken.STRING) {
            rjoVar.kq("Lottie doesn't support expressions.");
            return arrayList;
        }
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            if (!strNextName.equals("k")) {
                jsonReader.skipValue();
            } else if (jsonReader.peek() == JsonToken.BEGIN_ARRAY) {
                jsonReader.beginArray();
                if (jsonReader.peek() == JsonToken.NUMBER) {
                    arrayList.add(fax.kq(jsonReader, rjoVar, f, tvhVar, false, z2));
                } else {
                    while (jsonReader.hasNext()) {
                        arrayList.add(fax.kq(jsonReader, rjoVar, f, tvhVar, true, z2));
                    }
                }
                jsonReader.endArray();
            } else {
                arrayList.add(fax.kq(jsonReader, rjoVar, f, tvhVar, false, z2));
            }
        }
        jsonReader.endObject();
        kq(arrayList);
        return arrayList;
    }

    public static <T> void kq(List<? extends com.bytedance.adsdk.oq.rjo.kq<T>> list) {
        int i;
        T t2;
        int size = list.size();
        int i2 = 0;
        while (true) {
            i = size - 1;
            if (i2 >= i) {
                break;
            }
            com.bytedance.adsdk.oq.rjo.kq<T> kqVar = list.get(i2);
            i2++;
            com.bytedance.adsdk.oq.rjo.kq<T> kqVar2 = list.get(i2);
            kqVar.rjo = Float.valueOf(kqVar2.rhi);
            if (kqVar.oq == null && (t2 = kqVar2.kq) != null) {
                kqVar.oq = t2;
                if (kqVar instanceof com.bytedance.adsdk.oq.kq.oq.dgq) {
                    ((com.bytedance.adsdk.oq.kq.oq.dgq) kqVar).kq();
                }
            }
        }
        com.bytedance.adsdk.oq.rjo.kq<T> kqVar3 = list.get(i);
        if ((kqVar3.kq == null || kqVar3.oq == null) && list.size() > 1) {
            list.remove(kqVar3);
        }
    }
}
