package com.bytedance.sdk.openadsdk.vvw.kq;

import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.core.wf;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class oq extends com.bytedance.sdk.component.kq.bob<JSONObject, JSONObject> {
    private final WeakReference<wf> kq;

    public oq(wf wfVar) {
        this.kq = new WeakReference<>(wfVar);
    }

    public static void kq(com.bytedance.sdk.component.kq.nze nzeVar, final wf wfVar) {
        nzeVar.kq("interstitial_webview_close", new com.bytedance.sdk.component.kq.bob.oq() { // from class: com.bytedance.sdk.openadsdk.vvw.kq.oq.1
            @Override // com.bytedance.sdk.component.kq.bob.oq
            public com.bytedance.sdk.component.kq.bob kq() {
                return new oq(wfVar);
            }
        });
    }

    @Override // com.bytedance.sdk.component.kq.bob
    public void kq(@NonNull JSONObject jSONObject, @NonNull com.bytedance.sdk.component.kq.csi csiVar) throws Exception {
        com.bytedance.sdk.openadsdk.core.dgq.oq().sns();
        wf wfVar = this.kq.get();
        if (wfVar == null) {
            bob();
        } else {
            wfVar.syt();
        }
    }
}
