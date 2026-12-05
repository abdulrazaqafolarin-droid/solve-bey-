package com.bytedance.sdk.openadsdk.vvw.kq;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.core.wf;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class ubx extends com.bytedance.sdk.component.kq.fou<JSONObject, JSONObject> {
    private final wf kq;

    public ubx(wf wfVar) {
        this.kq = wfVar;
    }

    public static void kq(com.bytedance.sdk.component.kq.nze nzeVar, wf wfVar) {
        nzeVar.kq("overlayRenderFinish", new ubx(wfVar));
    }

    @Override // com.bytedance.sdk.component.kq.fou
    @Nullable
    public JSONObject kq(String str, @NonNull JSONObject jSONObject, @NonNull com.bytedance.sdk.component.kq.csi csiVar) throws Exception {
        this.kq.wki();
        return null;
    }
}
