package com.bytedance.adsdk.kq.oq.oq.kq;

import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class csi extends sns {
    public csi() {
        super(com.bytedance.adsdk.kq.oq.fou.bob.GT_EQ);
    }

    @Override // com.bytedance.adsdk.kq.oq.oq.kq
    public Object kq(Map<String, JSONObject> map) {
        Object objKq;
        Object objKq2 = this.kq.kq(map);
        if (objKq2 == null || (objKq = this.oq.kq(map)) == null) {
            return null;
        }
        return Boolean.valueOf(!((Boolean) com.bytedance.adsdk.kq.oq.csi.kq.fou.kq(objKq2, (Number) objKq)).booleanValue());
    }
}
