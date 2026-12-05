package com.bytedance.adsdk.oq.csi;

import android.util.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class vvw implements tvh<Float> {
    public static final vvw kq = new vvw();

    private vvw() {
    }

    @Override // com.bytedance.adsdk.oq.csi.tvh
    /* JADX INFO: renamed from: kq, reason: merged with bridge method [inline-methods] */
    public Float oq(JsonReader jsonReader, float f) throws IOException {
        return Float.valueOf(gm.oq(jsonReader) * f);
    }
}
