package com.bytedance.sdk.openadsdk.vvw.kq;

import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.core.wf;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class kq extends com.bytedance.sdk.component.kq.bob<JSONObject, JSONObject> {
    private final WeakReference<wf> kq;

    public kq(wf wfVar) {
        this.kq = new WeakReference<>(wfVar);
    }

    public static void kq(com.bytedance.sdk.component.kq.nze nzeVar, final wf wfVar) {
        nzeVar.kq("getNetworkData", new com.bytedance.sdk.component.kq.bob.oq() { // from class: com.bytedance.sdk.openadsdk.vvw.kq.kq.1
            @Override // com.bytedance.sdk.component.kq.bob.oq
            public com.bytedance.sdk.component.kq.bob kq() {
                return new kq(wfVar);
            }
        });
    }

    @Override // com.bytedance.sdk.component.kq.bob
    public void kq(@NonNull JSONObject jSONObject, @NonNull com.bytedance.sdk.component.kq.csi csiVar) throws Exception {
        wf wfVar = this.kq.get();
        if (wfVar == null) {
            bob();
        } else {
            wfVar.kq(jSONObject, new com.bytedance.sdk.openadsdk.wki.fou() { // from class: com.bytedance.sdk.openadsdk.vvw.kq.kq.2
                @Override // com.bytedance.sdk.openadsdk.wki.fou
                public void kq(boolean z2, com.bytedance.sdk.openadsdk.core.model.kq kqVar) {
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        if (!z2) {
                            kq.this.kq(jSONObject2);
                        } else {
                            jSONObject2.put("creatives", wf.kq(kqVar));
                            kq.this.kq(jSONObject2);
                        }
                    } catch (Throwable unused) {
                    }
                }
            });
        }
    }
}
