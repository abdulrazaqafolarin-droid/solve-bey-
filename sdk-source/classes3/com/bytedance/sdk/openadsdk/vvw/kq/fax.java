package com.bytedance.sdk.openadsdk.vvw.kq;

import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.core.wf;
import com.bytedance.sdk.openadsdk.core.xn;
import com.bytedance.sdk.openadsdk.utils.nz;
import com.facebook.GraphResponse;
import java.util.Arrays;
import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class fax extends com.bytedance.sdk.component.kq.wcx<JSONObject, JSONObject> {
    public static final HashSet<String> kq = new HashSet<>(Arrays.asList("closeWebview", "makeVisible", "getCurrentVisibleState"));
    private wf bob;
    private uml fou;
    private com.bytedance.sdk.component.dgq.rhi oq;

    public fax(com.bytedance.sdk.component.dgq.rhi rhiVar, wf wfVar, uml umlVar) {
        this.oq = rhiVar;
        this.bob = wfVar;
        this.fou = umlVar;
    }

    public static void kq(com.bytedance.sdk.component.kq.nze nzeVar, com.bytedance.sdk.component.dgq.rhi rhiVar, wf wfVar, uml umlVar) {
        nzeVar.kq(kq, new fax(rhiVar, wfVar, umlVar));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.bytedance.sdk.component.kq.fou
    public JSONObject kq(String str, JSONObject jSONObject, com.bytedance.sdk.component.kq.csi csiVar) throws Exception {
        JSONObject jSONObject2 = new JSONObject();
        str.hashCode();
        switch (str) {
            case "getCurrentVisibleState":
                uml umlVar = this.fou;
                if (umlVar != null) {
                    jSONObject2.put("visibleState", !xn.kq(this.oq, 20, umlVar.uc(), false) ? 1 : 0);
                }
                return jSONObject2;
            case "closeWebview":
                nz.kq(new Runnable() { // from class: com.bytedance.sdk.openadsdk.vvw.kq.fax.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (fax.this.oq != null) {
                            fax.this.oq.setVisibility(8);
                            ViewGroup viewGroup = (ViewGroup) fax.this.oq.getParent();
                            if (viewGroup != null) {
                                viewGroup.removeView(fax.this.oq);
                            }
                        }
                    }
                });
                jSONObject2.put(GraphResponse.SUCCESS_KEY, true);
                return jSONObject2;
            case "makeVisible":
                if (this.oq != null) {
                    jSONObject2.put(GraphResponse.SUCCESS_KEY, true);
                    nz.kq(new Runnable() { // from class: com.bytedance.sdk.openadsdk.vvw.kq.fax.2
                        @Override // java.lang.Runnable
                        public void run() {
                            if (fax.this.oq != null) {
                                fax.this.oq.setVisibility(0);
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
