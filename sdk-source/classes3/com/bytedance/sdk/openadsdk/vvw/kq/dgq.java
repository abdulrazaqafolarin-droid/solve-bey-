package com.bytedance.sdk.openadsdk.vvw.kq;

import com.bytedance.sdk.openadsdk.core.wf;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class dgq extends com.bytedance.sdk.component.kq.fou<JSONObject, JSONObject> {
    private final wf kq;
    private String oq;

    public dgq(wf wfVar, String str) {
        this.kq = wfVar;
        this.oq = str;
    }

    public static void kq(com.bytedance.sdk.component.kq.nze nzeVar, wf wfVar) {
        nzeVar.kq("endcardDynamicCreatives", new dgq(wfVar, "endcardDynamicCreatives"));
        nzeVar.kq("multiOpenCovert", new dgq(wfVar, "multiOpenCovert"));
        nzeVar.kq("skipToNextAd", new dgq(wfVar, "skipToNextAd"));
        nzeVar.kq("speedVideoOrTimer", new dgq(wfVar, "speedVideoOrTimer"));
        nzeVar.kq("openPlayable", new dgq(wfVar, "openPlayable"));
    }

    @Override // com.bytedance.sdk.component.kq.fou
    public JSONObject kq(String str, JSONObject jSONObject, com.bytedance.sdk.component.kq.csi csiVar) throws Exception {
        if ("endcardDynamicCreatives".equals(this.oq)) {
            return this.kq.dgq(jSONObject);
        }
        if ("multiOpenCovert".equals(this.oq)) {
            this.kq.nn(jSONObject);
            return null;
        }
        if ("skipToNextAd".equals(this.oq)) {
            this.kq.kq(jSONObject, this.oq);
            return null;
        }
        if ("speedVideoOrTimer".equals(this.oq)) {
            return this.kq.syt(jSONObject);
        }
        if ("openPlayable".equals(this.oq)) {
            return this.kq.rjo(jSONObject);
        }
        return null;
    }
}
