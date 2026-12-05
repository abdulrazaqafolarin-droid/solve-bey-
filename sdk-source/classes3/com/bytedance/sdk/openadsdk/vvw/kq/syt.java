package com.bytedance.sdk.openadsdk.vvw.kq;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.core.wf;
import java.util.Arrays;
import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class syt extends com.bytedance.sdk.component.kq.wcx<JSONObject, JSONObject> {
    public static final HashSet<String> kq = new HashSet<>(Arrays.asList("appInfo", "adInfo", "sendLog", "playable_style", "getTemplateInfo", "getTeMaiAds", "isViewable", "getScreenSize", "getCloseButtonInfo", "getVolume", "removeLoading", "sendReward", "subscribe_app_ad", "download_app_ad", "cancel_download_app_ad", "unsubscribe_app_ad", "landscape_click", "clickEvent", "renderDidFinish", "dynamicTrack", "skipVideo", "muteVideo", "changeVideoState", "getCurrentVideoState", "send_temai_product_ids", "getMaterialMeta", "endcard_load", "pauseWebView", "pauseWebViewTimers", "webview_time_track", "getDownloadStatus", "openPrivacy", "openAdLandPageLinks", "getNativeSiteCustomData", "close"));
    private final wf oq;

    public syt(wf wfVar) {
        this.oq = wfVar;
    }

    public static void kq(com.bytedance.sdk.component.kq.nze nzeVar, wf wfVar) {
        nzeVar.kq(kq, new syt(wfVar));
    }

    @Override // com.bytedance.sdk.component.kq.fou
    @Nullable
    public JSONObject kq(String str, @NonNull JSONObject jSONObject, @NonNull com.bytedance.sdk.component.kq.csi csiVar) throws Exception {
        wf.oq oqVar = new wf.oq();
        oqVar.kq = "call";
        oqVar.bob = str;
        oqVar.fou = jSONObject;
        return this.oq.kq(oqVar, 3);
    }
}
