package com.bytedance.sdk.openadsdk.vvw.kq;

import com.bytedance.sdk.openadsdk.core.wf;
import java.util.Arrays;
import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class vvw extends com.bytedance.sdk.component.kq.wcx<JSONObject, JSONObject> {
    private static final HashSet<String> kq = new HashSet<>(Arrays.asList("popupShow", "popupDismiss", "changeCountdownStatus", "getCurrentCountdownStatus", "popupRenderDidFinish"));
    private final wf oq;

    public vvw(wf wfVar) {
        this.oq = wfVar;
    }

    public static void kq(com.bytedance.sdk.component.kq.nze nzeVar, wf wfVar) {
        nzeVar.kq(kq, new vvw(wfVar));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.bytedance.sdk.component.kq.fou
    public JSONObject kq(String str, JSONObject jSONObject, com.bytedance.sdk.component.kq.csi csiVar) throws Exception {
        str.hashCode();
        switch (str) {
            case "popupDismiss":
                this.oq.mxq();
                return null;
            case "popupShow":
                this.oq.nze();
                return null;
            case "getCurrentCountdownStatus":
                return this.oq.sns();
            case "popupRenderDidFinish":
                this.oq.wcx();
                return null;
            case "changeCountdownStatus":
                this.oq.ubx(jSONObject);
                return null;
            default:
                return null;
        }
    }
}
