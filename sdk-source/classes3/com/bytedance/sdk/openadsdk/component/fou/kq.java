package com.bytedance.sdk.openadsdk.component.fou;

import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.sdk.component.syt.syt;
import com.bytedance.sdk.component.utils.fax;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.core.model.zfx;
import com.bytedance.sdk.openadsdk.core.sns;
import com.bytedance.sdk.openadsdk.core.suf;
import com.bytedance.sdk.openadsdk.mxq.bob;
import com.bytedance.sdk.openadsdk.mxq.kq.fou;
import com.bytedance.sdk.openadsdk.mxq.oq;
import com.bytedance.sdk.openadsdk.utils.nz;
import com.bytedance.sdk.openadsdk.utils.yyl;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class kq {
    public static void kq(final int i, final int i2, final zfx zfxVar) {
        bob.kq("openad_load_ad_timeout", false, new oq() { // from class: com.bytedance.sdk.openadsdk.component.fou.kq.1
            @Override // com.bytedance.sdk.openadsdk.mxq.oq
            public com.bytedance.sdk.openadsdk.mxq.kq.bob kq() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("timeout_type", i);
                jSONObject.put("user_timeout_time", i2);
                zfx zfxVar2 = zfxVar;
                if (zfxVar2 != null) {
                    jSONObject.put("start_type", zfxVar2.nn() == 1);
                    jSONObject.put("load_index", zfxVar.nn());
                }
                jSONObject.put("start_type_backup", com.bytedance.sdk.openadsdk.component.rjo.kq.fou());
                jSONObject.put("app_running_time", com.bytedance.sdk.openadsdk.component.rjo.kq.oq());
                return fou.oq().kq("openad_load_ad_timeout").oq(jSONObject.toString());
            }
        });
    }

    public static void oq(uml umlVar) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("openad_creative_type", uml.csi(umlVar) ? "video_normal_ad" : "image_normal_ad");
        } catch (JSONException e) {
            fax.kq("TTAppOpenAdReport", "reportCacheLoss json error", e);
        }
        com.bytedance.sdk.openadsdk.fou.bob.bob(umlVar, "cache_loss", jSONObject);
    }

    public static void kq(uml umlVar, int i, int i2, float f) {
        JSONObject jSONObject = new JSONObject();
        try {
            kq(jSONObject, umlVar);
            jSONObject.put("openad_creative_type", uml.csi(umlVar) ? "video_normal_ad" : "image_normal_ad");
            jSONObject.put("total_time", f);
            com.bytedance.sdk.openadsdk.fou.bob.kq(jSONObject, i2, i);
        } catch (JSONException e) {
            fax.kq("TTAppOpenAdReport", "reportSkip json error", e);
        }
        com.bytedance.sdk.openadsdk.fou.bob.kq(umlVar, "skip", i, jSONObject, (JSONObject) null);
    }

    public static void oq(uml umlVar, long j, boolean z2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("size", umlVar.job().csi());
            jSONObject.put("video_duration", umlVar.job().rhi());
            jSONObject.put("order", z2 ? 1 : 2);
        } catch (JSONException unused) {
        }
        com.bytedance.sdk.openadsdk.fou.bob.kq(umlVar, "download_video_duration", j, jSONObject, (JSONObject) null);
    }

    public static void kq(uml umlVar, long j, float f, boolean z2) {
        JSONObject jSONObject = new JSONObject();
        try {
            kq(jSONObject, umlVar);
            jSONObject.put("openad_creative_type", uml.csi(umlVar) ? "video_normal_ad" : "image_normal_ad");
            if (z2) {
                double d = f;
                jSONObject.put("video_duration", d);
                jSONObject.put("video_percent", (int) (((j * 1.0d) / 10.0d) / d));
            } else {
                jSONObject.put("image_duration", f);
            }
        } catch (JSONException e) {
            fax.kq("TTAppOpenAdReport", "reportDestroy json error", e);
        }
        com.bytedance.sdk.openadsdk.fou.bob.bob(umlVar, "destroy", jSONObject);
    }

    public static void kq(uml umlVar) {
        com.bytedance.sdk.openadsdk.fou.bob.bob(umlVar, "cache_expire", (JSONObject) null);
    }

    public static void kq(final String str, final int i, final int i2, final boolean z2) {
        nz.bob(new syt("opencache") { // from class: com.bytedance.sdk.openadsdk.component.fou.kq.2
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.sdk.openadsdk.core.model.kq kqVarOq;
                try {
                    if (TextUtils.isEmpty(str)) {
                        return;
                    }
                    JSONObject jSONObject = new JSONObject(str);
                    if (jSONObject.has("cypher")) {
                        jSONObject = sns.bob().kq(jSONObject);
                    }
                    if (jSONObject == null || !jSONObject.has("creatives") || (kqVarOq = com.bytedance.sdk.openadsdk.core.model.kq.oq(jSONObject)) == null || !kqVarOq.csi()) {
                        return;
                    }
                    kq.kq(kqVarOq.rhi(), i, i2, z2);
                } catch (Throwable unused) {
                }
            }
        });
    }

    public static void kq(uml umlVar, int i, int i2, boolean z2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("cache_lib", i);
            jSONObject.put("cache_replace", z2 ? 1 : 0);
            jSONObject.put("cache_refresh_scene", i2);
            if (i2 == 0) {
                jSONObject.put("cache_preload", 0);
            } else {
                jSONObject.put("cache_preload", 1);
            }
            jSONObject.put("aoa_cache_count", com.bytedance.sdk.openadsdk.component.rjo.kq.syt());
            com.bytedance.sdk.openadsdk.fou.bob.kq(umlVar, "cache_refresh", -1L, (JSONObject) null, jSONObject);
        } catch (JSONException e) {
            fax.kq("TTAppOpenAdReport", "reportCacheRefresh json error", e);
        }
    }

    public static void kq(uml umlVar, long j, boolean z2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("order", z2 ? 1 : 2);
        } catch (JSONException unused) {
        }
        com.bytedance.sdk.openadsdk.fou.bob.kq(umlVar, "download_image_duration", j, jSONObject, (JSONObject) null);
    }

    public static void kq(uml umlVar, int i, zfx zfxVar) {
        JSONObject jSONObject = new JSONObject();
        long jRhi = 0;
        try {
            jSONObject.put("openad_creative_type", uml.csi(umlVar) ? "video_normal_ad" : "image_normal_ad");
            jSONObject.put("open_ad_cache_type", i);
            if (zfxVar != null) {
                zfxVar.oq(yyl.oq());
                kq(jSONObject, umlVar);
                jSONObject.put("client_start_time", zfxVar.oq());
                jSONObject.put("sever_time", zfxVar.fou());
                jSONObject.put("network_time", zfxVar.bob());
                jSONObject.put("client_end_time", zfxVar.csi());
                jSONObject.put("download_resource_duration", zfxVar.rjo());
                jSONObject.put("resource_source", zfxVar.syt());
                jSONObject.put("is_bidding", zfxVar.kq ? 1 : 0);
                if (zfxVar.kq) {
                    jSONObject.put("load_wait_time", zfxVar.oq);
                }
                jRhi = zfxVar.rhi();
            }
        } catch (JSONException e) {
            fax.kq("TTAppOpenAdReport", "reportLoadNetDuration json error", e);
        }
        com.bytedance.sdk.openadsdk.fou.bob.kq(umlVar, "load_net_duration", jRhi, jSONObject, (JSONObject) null);
    }

    public static void kq(uml umlVar, long j) {
        JSONObject jSONObject = new JSONObject();
        try {
            kq(jSONObject, umlVar);
            jSONObject.put("openad_creative_type", uml.csi(umlVar) ? "video_normal_ad" : "image_normal_ad");
        } catch (JSONException unused) {
            fax.bob("TTAppOpenAdReport", "reportLoadCacheDuration json error");
        }
        com.bytedance.sdk.openadsdk.fou.bob.kq(umlVar, "load_cache_duration", j, jSONObject, (JSONObject) null);
    }

    public static void kq(final zfx zfxVar, final int i, final int i2) {
        if (zfxVar != null) {
            bob.kq("app_running_time", false, new oq() { // from class: com.bytedance.sdk.openadsdk.component.fou.kq.3
                @Override // com.bytedance.sdk.openadsdk.mxq.oq
                public com.bytedance.sdk.openadsdk.mxq.kq.bob kq() throws Exception {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("app_running_time", zfxVar.dgq());
                    jSONObject.put("loaded_app_running_time", com.bytedance.sdk.openadsdk.component.rjo.kq.oq());
                    jSONObject.put("load_time", zfxVar.kq().fou());
                    jSONObject.put("load_from", i);
                    jSONObject.put("load_result", i2);
                    int iNn = zfxVar.nn();
                    jSONObject.put("load_index", iNn);
                    if (iNn == 1) {
                        jSONObject.put("init_to_ad_load_time", SystemClock.elapsedRealtime() - suf.fou);
                    }
                    return fou.oq().kq("app_running_time").oq(jSONObject.toString());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:9:0x000e  */
    private static void kq(JSONObject jSONObject, uml umlVar) {
        int i;
        if (umlVar != null) {
            try {
                if (umlVar.fgm()) {
                    i = 1;
                } else {
                    i = 0;
                }
            } catch (JSONException e) {
                fax.bob("TTAppOpenAdReport", e.getMessage());
                return;
            }
        } else {
            i = 0;
        }
        jSONObject.put("is_icon_only", i);
    }
}
