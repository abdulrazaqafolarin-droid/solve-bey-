package com.bytedance.sdk.openadsdk.vvw.kq;

import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.core.wf;
import com.bytedance.sdk.openadsdk.core.xn;
import com.bytedance.sdk.openadsdk.utils.nz;
import com.facebook.GraphResponse;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class gm extends com.bytedance.sdk.component.kq.fou<JSONObject, JSONObject> {
    private uml bob;
    private String fou;
    private com.bytedance.sdk.component.dgq.rhi kq;
    private wf oq;

    public gm(com.bytedance.sdk.component.dgq.rhi rhiVar, String str, wf wfVar, uml umlVar) {
        this.kq = rhiVar;
        this.fou = str;
        this.oq = wfVar;
        this.bob = umlVar;
    }

    public static void kq(com.bytedance.sdk.component.kq.nze nzeVar, com.bytedance.sdk.component.dgq.rhi rhiVar, wf wfVar, uml umlVar) {
        nzeVar.kq("closeWebview", new gm(rhiVar, "closeWebview", wfVar, umlVar));
        nzeVar.kq("makeVisible", new gm(rhiVar, "makeVisible", wfVar, umlVar));
        nzeVar.kq("getCurrentVisibleState", new gm(rhiVar, "getCurrentVisibleState", wfVar, umlVar));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.bytedance.sdk.component.kq.fou
    public JSONObject kq(String str, JSONObject jSONObject, com.bytedance.sdk.component.kq.csi csiVar) throws Exception {
        JSONObject jSONObject2 = new JSONObject();
        String str2 = this.fou;
        str2.hashCode();
        switch (str2) {
            case "getCurrentVisibleState":
                uml umlVar = this.bob;
                if (umlVar != null) {
                    jSONObject2.put("visibleState", !xn.kq(this.kq, 20, umlVar.uc(), false) ? 1 : 0);
                }
                return jSONObject2;
            case "closeWebview":
                nz.kq(new Runnable() { // from class: com.bytedance.sdk.openadsdk.vvw.kq.gm.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (gm.this.kq != null) {
                            gm.this.kq.setVisibility(8);
                            ViewGroup viewGroup = (ViewGroup) gm.this.kq.getParent();
                            if (viewGroup != null) {
                                viewGroup.removeView(gm.this.kq);
                            }
                        }
                    }
                });
                jSONObject2.put(GraphResponse.SUCCESS_KEY, true);
                return jSONObject2;
            case "makeVisible":
                if (this.kq != null) {
                    jSONObject2.put(GraphResponse.SUCCESS_KEY, true);
                    nz.kq(new Runnable() { // from class: com.bytedance.sdk.openadsdk.vvw.kq.gm.2
                        @Override // java.lang.Runnable
                        public void run() {
                            if (gm.this.kq != null) {
                                gm.this.kq.setVisibility(0);
                            }
                        }
                    });
                } else {
                    jSONObject2.put(GraphResponse.SUCCESS_KEY, false);
                }
                return jSONObject2;
            default:
                return jSONObject2;
        }
    }
}
