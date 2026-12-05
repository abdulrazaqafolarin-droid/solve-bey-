package com.bytedance.adsdk.oq.csi;

import android.graphics.PointF;
import android.util.JsonReader;
import android.util.JsonToken;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class xn implements tvh<com.bytedance.adsdk.oq.bob.oq.suf> {
    public static final xn kq = new xn();

    private xn() {
    }

    @Override // com.bytedance.adsdk.oq.csi.tvh
    /* JADX INFO: renamed from: kq, reason: merged with bridge method [inline-methods] */
    public com.bytedance.adsdk.oq.bob.oq.suf oq(JsonReader jsonReader, float f) throws IOException {
        if (jsonReader.peek() == JsonToken.BEGIN_ARRAY) {
            jsonReader.beginArray();
        }
        jsonReader.beginObject();
        List<PointF> listKq = null;
        boolean zNextBoolean = false;
        List<PointF> listKq2 = null;
        List<PointF> listKq3 = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "c":
                    zNextBoolean = jsonReader.nextBoolean();
                    break;
                case "i":
                    listKq2 = gm.kq(jsonReader, f);
                    break;
                case "o":
                    listKq3 = gm.kq(jsonReader, f);
                    break;
                case "v":
                    listKq = gm.kq(jsonReader, f);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        if (jsonReader.peek() == JsonToken.END_ARRAY) {
            jsonReader.endArray();
        }
        if (listKq == null || listKq2 == null || listKq3 == null) {
            throw new IllegalArgumentException("Shape data was missing information.");
        }
        if (listKq.isEmpty()) {
            return new com.bytedance.adsdk.oq.bob.oq.suf(new PointF(), false, Collections.emptyList());
        }
        int size = listKq.size();
        PointF pointF = listKq.get(0);
        ArrayList arrayList = new ArrayList(size);
        for (int i = 1; i < size; i++) {
            PointF pointF2 = listKq.get(i);
            int i2 = i - 1;
            arrayList.add(new com.bytedance.adsdk.oq.bob.kq(com.bytedance.adsdk.oq.rhi.csi.kq(listKq.get(i2), listKq3.get(i2)), com.bytedance.adsdk.oq.rhi.csi.kq(pointF2, listKq2.get(i)), pointF2));
        }
        if (zNextBoolean) {
            PointF pointF3 = listKq.get(0);
            int i3 = size - 1;
            arrayList.add(new com.bytedance.adsdk.oq.bob.kq(com.bytedance.adsdk.oq.rhi.csi.kq(listKq.get(i3), listKq3.get(i3)), com.bytedance.adsdk.oq.rhi.csi.kq(pointF3, listKq2.get(0)), pointF3));
        }
        return new com.bytedance.adsdk.oq.bob.oq.suf(pointF, zNextBoolean, arrayList);
    }
}
