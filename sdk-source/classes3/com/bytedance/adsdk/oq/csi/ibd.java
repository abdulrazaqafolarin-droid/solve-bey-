package com.bytedance.adsdk.oq.csi;

import android.graphics.PointF;
import android.util.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class ibd implements tvh<PointF> {
    public static final ibd kq = new ibd();

    private ibd() {
    }

    @Override // com.bytedance.adsdk.oq.csi.tvh
    /* JADX INFO: renamed from: kq, reason: merged with bridge method [inline-methods] */
    public PointF oq(JsonReader jsonReader, float f) throws IOException {
        return gm.oq(jsonReader, f);
    }
}
