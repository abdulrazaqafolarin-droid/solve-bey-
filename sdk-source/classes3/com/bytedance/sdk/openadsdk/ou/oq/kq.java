package com.bytedance.sdk.openadsdk.ou.oq;

import com.facebook.appevents.internal.ViewHierarchyConstants;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class kq {
    private final float bob;
    private final int kq;
    private final int oq;

    public kq(int i, int i2, float f) {
        this.kq = i;
        this.oq = i2;
        this.bob = f;
    }

    public static JSONObject kq(kq kqVar) throws Throwable {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(ViewHierarchyConstants.DIMENSION_WIDTH_KEY, kqVar.kq);
        jSONObject.put(ViewHierarchyConstants.DIMENSION_HEIGHT_KEY, kqVar.oq);
        jSONObject.put("alpha", kqVar.bob);
        return jSONObject;
    }
}
