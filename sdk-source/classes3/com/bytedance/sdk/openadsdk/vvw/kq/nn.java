package com.bytedance.sdk.openadsdk.vvw.kq;

import com.bytedance.sdk.openadsdk.core.wf;
import java.util.Arrays;
import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class nn extends com.bytedance.sdk.component.kq.wcx<JSONObject, JSONObject> {
    public static final HashSet<String> kq = new HashSet<>(Arrays.asList("endcardDynamicCreatives", "multiOpenCovert", "speedVideoOrTimer", "openPlayable", "skipToNextAd"));
    private final wf oq;

    public nn(wf wfVar) {
        this.oq = wfVar;
    }

    public static void kq(com.bytedance.sdk.component.kq.nze nzeVar, wf wfVar) {
        nzeVar.kq(kq, new nn(wfVar));
    }

    @Override // com.bytedance.sdk.component.kq.fou
    public JSONObject kq(String str, JSONObject jSONObject, com.bytedance.sdk.component.kq.csi csiVar) throws Exception {
        if ("endcardDynamicCreatives".equals(str)) {
            return this.oq.dgq(jSONObject);
        }
        if ("multiOpenCovert".equals(str)) {
            this.oq.nn(jSONObject);
            return null;
        }
        if ("skipToNextAd".equals(str)) {
            this.oq.kq(jSONObject, str);
            return null;
        }
        if ("speedVideoOrTimer".equals(str)) {
            return this.oq.syt(jSONObject);
        }
        if ("openPlayable".equals(str)) {
            return this.oq.rjo(jSONObject);
        }
        return null;
    }
}
