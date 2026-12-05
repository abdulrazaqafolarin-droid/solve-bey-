package com.bytedance.sdk.openadsdk.vvw.kq;

import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.core.wf;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class suf extends com.bytedance.sdk.component.kq.bob<JSONObject, JSONObject> {
    private long bob;
    private HashSet<Integer> fou = new HashSet<>();
    private WeakReference<wf> kq;
    private uml oq;

    public suf(wf wfVar, uml umlVar) {
        this.kq = new WeakReference<>(wfVar);
        this.oq = umlVar;
    }

    public static void kq(com.bytedance.sdk.component.kq.nze nzeVar, final wf wfVar, final uml umlVar) {
        nzeVar.kq("requestDelayCallback", new com.bytedance.sdk.component.kq.bob.oq() { // from class: com.bytedance.sdk.openadsdk.vvw.kq.suf.1
            @Override // com.bytedance.sdk.component.kq.bob.oq
            public com.bytedance.sdk.component.kq.bob kq() {
                return new suf(wfVar, umlVar);
            }
        });
    }

    @Override // com.bytedance.sdk.component.kq.bob
    public void kq(JSONObject jSONObject, com.bytedance.sdk.component.kq.csi csiVar) throws Exception {
        wf wfVar = this.kq.get();
        if (wfVar != null && jSONObject != null) {
            wfVar.kq(new com.bytedance.sdk.openadsdk.wki.oq() { // from class: com.bytedance.sdk.openadsdk.vvw.kq.suf.2
                @Override // com.bytedance.sdk.openadsdk.wki.oq
                public void kq(int i) {
                    suf.this.fou.add(Integer.valueOf(i));
                    if (suf.this.fou.size() >= suf.this.bob) {
                        try {
                            suf.this.kq(new JSONObject());
                            suf.this.fou.clear();
                        } catch (Exception e) {
                            e.getMessage();
                        }
                    }
                }
            });
            int iOptInt = jSONObject.optInt("delay", -1);
            if (iOptInt < 0) {
                return;
            }
            this.bob = iOptInt / 1000;
            return;
        }
        bob();
    }
}
