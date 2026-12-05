package com.bytedance.sdk.openadsdk.vvw.kq;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.core.wf;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class rjo extends com.bytedance.sdk.component.kq.fou<JSONObject, JSONObject> {
    private final wf kq;
    private final String oq;

    public rjo(String str, wf wfVar) {
        this.kq = wfVar;
        this.oq = str;
    }

    public static void kq(com.bytedance.sdk.component.kq.nze nzeVar, wf wfVar) {
        nzeVar.kq("appInfo", new rjo("appInfo", wfVar));
        nzeVar.kq("adInfo", new rjo("adInfo", wfVar));
        nzeVar.kq("sendLog", new rjo("sendLog", wfVar));
        nzeVar.kq("playable_style", new rjo("playable_style", wfVar));
        nzeVar.kq("getTemplateInfo", new rjo("getTemplateInfo", wfVar));
        nzeVar.kq("getTeMaiAds", new rjo("getTeMaiAds", wfVar));
        nzeVar.kq("isViewable", new rjo("isViewable", wfVar));
        nzeVar.kq("getScreenSize", new rjo("getScreenSize", wfVar));
        nzeVar.kq("getCloseButtonInfo", new rjo("getCloseButtonInfo", wfVar));
        nzeVar.kq("getVolume", new rjo("getVolume", wfVar));
        nzeVar.kq("removeLoading", new rjo("removeLoading", wfVar));
        nzeVar.kq("sendReward", new rjo("sendReward", wfVar));
        nzeVar.kq("subscribe_app_ad", new rjo("subscribe_app_ad", wfVar));
        nzeVar.kq("download_app_ad", new rjo("download_app_ad", wfVar));
        nzeVar.kq("cancel_download_app_ad", new rjo("cancel_download_app_ad", wfVar));
        nzeVar.kq("unsubscribe_app_ad", new rjo("unsubscribe_app_ad", wfVar));
        nzeVar.kq("landscape_click", new rjo("landscape_click", wfVar));
        nzeVar.kq("clickEvent", new rjo("clickEvent", wfVar));
        nzeVar.kq("renderDidFinish", new rjo("renderDidFinish", wfVar));
        nzeVar.kq("dynamicTrack", new rjo("dynamicTrack", wfVar));
        nzeVar.kq("skipVideo", new rjo("skipVideo", wfVar));
        nzeVar.kq("muteVideo", new rjo("muteVideo", wfVar));
        nzeVar.kq("changeVideoState", new rjo("changeVideoState", wfVar));
        nzeVar.kq("getCurrentVideoState", new rjo("getCurrentVideoState", wfVar));
        nzeVar.kq("send_temai_product_ids", new rjo("send_temai_product_ids", wfVar));
        nzeVar.kq("getMaterialMeta", new rjo("getMaterialMeta", wfVar));
        nzeVar.kq("endcard_load", new rjo("endcard_load", wfVar));
        nzeVar.kq("pauseWebView", new rjo("pauseWebView", wfVar));
        nzeVar.kq("pauseWebViewTimers", new rjo("pauseWebViewTimers", wfVar));
        nzeVar.kq("webview_time_track", new rjo("webview_time_track", wfVar));
        nzeVar.kq("openPrivacy", new rjo("openPrivacy", wfVar));
        nzeVar.kq("openAdLandPageLinks", new rjo("openAdLandPageLinks", wfVar));
        nzeVar.kq("getNativeSiteCustomData", new rjo("getNativeSiteCustomData", wfVar));
        nzeVar.kq("close", new rjo("close", wfVar));
    }

    @Override // com.bytedance.sdk.component.kq.fou
    @Nullable
    public JSONObject kq(String str, @NonNull JSONObject jSONObject, @NonNull com.bytedance.sdk.component.kq.csi csiVar) throws Exception {
        wf.oq oqVar = new wf.oq();
        oqVar.kq = "call";
        oqVar.bob = this.oq;
        oqVar.fou = jSONObject;
        return this.kq.kq(oqVar, 3);
    }
}
