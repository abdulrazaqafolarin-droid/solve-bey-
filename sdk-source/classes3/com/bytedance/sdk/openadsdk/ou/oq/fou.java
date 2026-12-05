package com.bytedance.sdk.openadsdk.ou.oq;

import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.utils.nz;
import com.bytedance.sdk.openadsdk.utils.wol;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class fou {
    public static void kq(final uml umlVar, final kq kqVar, final csi.kq kqVar2) {
        umlVar.qad();
        nz.bob(new com.bytedance.sdk.component.syt.syt("mrc_report") { // from class: com.bytedance.sdk.openadsdk.ou.oq.fou.1
            @Override // java.lang.Runnable
            public void run() {
                if (umlVar.gec()) {
                    if (umlVar.wk()) {
                        com.bytedance.sdk.openadsdk.core.vvw.oq.bob.kq(umlVar.jvy(), new com.bytedance.sdk.openadsdk.core.vvw.oq.bob.oq("show_urls", umlVar));
                    } else {
                        com.bytedance.sdk.openadsdk.fou.bob.kq(umlVar);
                    }
                }
                String strKq = wol.kq(umlVar);
                final JSONObject jSONObject = new JSONObject();
                kq kqVar3 = kqVar;
                final JSONObject jSONObjectKq = null;
                if (kqVar3 != null) {
                    try {
                        jSONObject.put("root_view", kq.kq(kqVar3));
                        csi.kq kqVar4 = kqVar2;
                        if (kqVar4 != null) {
                            int i = kqVar4.kq;
                            if (i != -1) {
                                jSONObject.put("dynamic_show_type", i);
                            }
                            int i2 = kqVar2.oq;
                            if (i2 != -1) {
                                jSONObjectKq = com.bytedance.sdk.openadsdk.fou.bob.kq(i2 + 1);
                            }
                        }
                    } catch (Throwable unused) {
                    }
                }
                com.bytedance.sdk.openadsdk.fou.bob.kq(System.currentTimeMillis(), umlVar, strKq, "mrc_show", new com.bytedance.sdk.openadsdk.mxq.bob.kq() { // from class: com.bytedance.sdk.openadsdk.ou.oq.fou.1.1
                    @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
                    public JSONObject bob() {
                        return jSONObject;
                    }

                    @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
                    public JSONObject kq() {
                        return jSONObjectKq;
                    }
                });
            }
        });
    }
}
