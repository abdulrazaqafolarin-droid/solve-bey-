package com.bytedance.adsdk.oq.csi;

import android.util.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class wcx implements tvh<Integer> {
    public static final wcx kq = new wcx();

    private wcx() {
    }

    @Override // com.bytedance.adsdk.oq.csi.tvh
    /* JADX INFO: renamed from: kq, reason: merged with bridge method [inline-methods] */
    public Integer oq(JsonReader jsonReader, float f) throws IOException {
        return Integer.valueOf(Math.round(gm.oq(jsonReader) * f));
    }
}
