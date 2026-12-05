package com.bytedance.sdk.openadsdk.fou;

import android.app.Application;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.WorkerThread;
import com.bykv.vk.openvk.preload.falconx.loader.ILoader;
import com.bytedance.sdk.component.utils.fax;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.core.ibd;
import com.bytedance.sdk.openadsdk.core.model.ha;
import com.bytedance.sdk.openadsdk.core.model.ktb;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.nz;
import com.bytedance.sdk.openadsdk.utils.wol;
import com.bytedance.sdk.openadsdk.utils.yyl;
import com.facebook.GraphResponse;
import com.facebook.appevents.integrity.IntegrityManager;
import com.facebook.devicerequests.internal.DeviceRequestsHelper;
import com.pgl.ssdk.ces.out.DungeonFlag;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class bob {
    public static void bob(uml umlVar, String str, final long j) {
        kq(System.currentTimeMillis(), umlVar, str, "load_feeling_duration", new com.bytedance.sdk.openadsdk.mxq.bob.kq() { // from class: com.bytedance.sdk.openadsdk.fou.bob.6
            @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
            public JSONObject oq() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("duration", j);
                } catch (Throwable th) {
                    fax.bob("TTAD.AdEvent", th.getMessage());
                }
                jSONObject.toString();
                return jSONObject;
            }
        });
    }

    public static void csi(uml umlVar, final com.bytedance.sdk.openadsdk.mxq.kq.kq kqVar, final String str) {
        kq(System.currentTimeMillis(), umlVar, str, "web_behavior_click", new com.bytedance.sdk.openadsdk.mxq.bob.kq() { // from class: com.bytedance.sdk.openadsdk.fou.bob.30
            @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
            public JSONObject bob() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("arbi_current_url", kqVar.bob());
                    jSONObject.put("current_url_index", kqVar.fou());
                    jSONObject.put("arbi_start_x", kqVar.csi());
                    jSONObject.put("arbi_start_y", kqVar.rhi());
                    jSONObject.put("click_duration", kqVar.rjo());
                    jSONObject.put("is_trigger_jump", kqVar.syt());
                    jSONObject.put("click_type", String.valueOf(kqVar.gm()));
                } catch (Throwable th) {
                    fax.bob("TTAD.AdEvent", "onWebBehaviorClick", th.getMessage());
                }
                return jSONObject;
            }

            @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
            public JSONObject kq() {
                try {
                    com.bytedance.sdk.openadsdk.mxq.kq.kq kqVar2 = kqVar;
                    if (kqVar2 == null || kqVar2.kq() == -1) {
                        return null;
                    }
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("hit_type", kqVar.kq());
                    jSONObject.put("hit_extra", kqVar.oq());
                    return jSONObject;
                } catch (Throwable unused) {
                    return null;
                }
            }
        });
    }

    public static void fou(final uml umlVar, final String str, final int i) {
        kq(System.currentTimeMillis(), umlVar, str, "material_status", new com.bytedance.sdk.openadsdk.mxq.bob.kq() { // from class: com.bytedance.sdk.openadsdk.fou.bob.13
            @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
            public JSONObject kq() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("trigger_type", i);
                    jSONObject.put("image_mode", umlVar.pcj());
                } catch (Throwable unused) {
                }
                return jSONObject;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static JSONObject oq(uml umlVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        if (ha.oq(umlVar) && umlVar.bpo()) {
            try {
                jSONObject.put("is_new_playable", 1);
            } catch (Throwable th) {
                fax.bob(th.getMessage(), new Object[0]);
            }
        }
        kq(jSONObject);
        return jSONObject;
    }

    public static void rhi(uml umlVar, String str, final JSONObject jSONObject) {
        kq(System.currentTimeMillis(), umlVar, str, "click_playable_button", new com.bytedance.sdk.openadsdk.mxq.bob.kq() { // from class: com.bytedance.sdk.openadsdk.fou.bob.47
            @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
            public JSONObject kq() {
                return jSONObject;
            }
        });
    }

    public static void bob(uml umlVar, String str, final int i) {
        kq(System.currentTimeMillis(), umlVar, str, "check_meta_more", new com.bytedance.sdk.openadsdk.mxq.bob.kq() { // from class: com.bytedance.sdk.openadsdk.fou.bob.8
            @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
            public JSONObject bob() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("error_code", i);
                    jSONObject.put("check_url", com.bytedance.sdk.openadsdk.core.settings.ubx.bob().nb());
                } catch (Throwable th) {
                    fax.bob(th.toString(), new Object[0]);
                }
                return jSONObject;
            }
        });
    }

    public static void csi(uml umlVar, String str, final JSONObject jSONObject) {
        kq(System.currentTimeMillis(), umlVar, str, "click_next_ad_button", new com.bytedance.sdk.openadsdk.mxq.bob.kq() { // from class: com.bytedance.sdk.openadsdk.fou.bob.46
            @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
            public JSONObject kq() {
                return jSONObject;
            }
        });
    }

    public static void fou(uml umlVar, final com.bytedance.sdk.openadsdk.mxq.kq.kq kqVar, final String str) {
        kq(System.currentTimeMillis(), umlVar, str, "web_behavior_scroll", new com.bytedance.sdk.openadsdk.mxq.bob.kq() { // from class: com.bytedance.sdk.openadsdk.fou.bob.29
            @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
            public JSONObject bob() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("arbi_current_url", kqVar.bob());
                    jSONObject.put("current_url_index", kqVar.fou());
                    jSONObject.put("trigger_scroll_x", kqVar.dgq());
                    jSONObject.put("trigger_scroll_y", kqVar.nn());
                    jSONObject.put("arbi_offset_y", kqVar.ubx());
                    jSONObject.put("scroll_type", kqVar.vvw());
                    jSONObject.put("scroll_duration", kqVar.wki());
                } catch (Throwable th) {
                    fax.bob("TTAD.AdEvent", "onWebBehaviorScroll", th.getMessage());
                }
                return jSONObject;
            }
        });
    }

    @WorkerThread
    public static void kq() {
        try {
            Class.forName(bob.class.getName());
        } catch (ClassNotFoundException unused) {
        }
    }

    public static class kq {
        public static void kq(String str, final JSONObject jSONObject, uml umlVar) {
            String strKq = wol.kq(umlVar);
            if (strKq == null) {
                return;
            }
            bob.kq(System.currentTimeMillis(), umlVar, strKq + "_landingpage", str, new com.bytedance.sdk.openadsdk.mxq.bob.kq() { // from class: com.bytedance.sdk.openadsdk.fou.bob.kq.1
                @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
                public JSONObject bob() {
                    return jSONObject;
                }
            });
        }

        public static void kq(final int i, final int i2, uml umlVar) {
            String strKq = wol.kq(umlVar);
            if (strKq == null) {
                return;
            }
            bob.kq(System.currentTimeMillis(), umlVar, strKq + "_landingpage", "local_res_hit_rate", new com.bytedance.sdk.openadsdk.mxq.bob.kq() { // from class: com.bytedance.sdk.openadsdk.fou.bob.kq.2
                @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
                public JSONObject bob() {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("all_times", i2);
                        jSONObject.put("hit_times", i);
                    } catch (Throwable th) {
                        Log.d("TTAD.AdEvent", "Gecko.localResHitRate error", th);
                    }
                    return jSONObject;
                }
            });
        }

        public static void kq(final long j, final uml umlVar, String str, final ILoader iLoader, final String str2) {
            if (str == null) {
                return;
            }
            bob.kq(System.currentTimeMillis(), umlVar, str, "landingpage_init", new com.bytedance.sdk.openadsdk.mxq.bob.kq() { // from class: com.bytedance.sdk.openadsdk.fou.bob.kq.3
                @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
                public JSONObject bob() {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        int iKq = com.bytedance.sdk.openadsdk.rjo.oq.kq().kq(iLoader, str2);
                        jSONObject.put("url", umlVar.ze());
                        jSONObject.put("channel_name", umlVar.ugp());
                        jSONObject.put("interceptor_status", (TextUtils.isEmpty(umlVar.ugp()) || iKq <= 0) ? 0 : 1);
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("resource_count", iKq);
                        jSONObject.put("resource_info", jSONObject2);
                    } catch (Throwable th) {
                        Log.d("TTAD.AdEvent", "Gecko.localResHitRate error", th);
                    }
                    return jSONObject;
                }

                @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
                public JSONObject kq() {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put(uml.oq, umlVar.ayo() ? 1 : 0);
                        return jSONObject;
                    } catch (Throwable unused) {
                        return null;
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
                public JSONObject oq() {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("duration", j);
                    } catch (Throwable th) {
                        Log.d("TTAD.AdEvent", "Gecko.localResHitRate error", th);
                    }
                    return jSONObject;
                }
            });
        }

        public static void kq(final int i, final int i2, final int i3, final int i4, final uml umlVar, String str, final int i5) {
            if (str == null || TextUtils.isEmpty(umlVar.ugp())) {
                return;
            }
            bob.kq(System.currentTimeMillis(), umlVar, str, "landing_page_resource_detail", new com.bytedance.sdk.openadsdk.mxq.bob.kq() { // from class: com.bytedance.sdk.openadsdk.fou.bob.kq.4
                @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
                public JSONObject bob() {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("next_url", umlVar.ze());
                        jSONObject.put("channel_name", umlVar.ugp());
                        jSONObject.put("preload_status", i <= 0 ? 0 : 2);
                        jSONObject.put("first_page", i5);
                        jSONObject.put("preload_h5_type", umlVar.wol());
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("channel_response", i);
                        jSONObject2.put("failResourceCount", i2);
                        jSONObject2.put("successCount", i3);
                        jSONObject2.put("failCount", i4);
                        jSONObject.put("resource_info", jSONObject2);
                    } catch (Throwable th) {
                        Log.d("TTAD.AdEvent", "Gecko.localResHitRate error", th);
                    }
                    return jSONObject;
                }
            });
        }
    }

    public static void bob(final uml umlVar, String str) {
        if (umlVar == null || !uml.bob(umlVar) || umlVar.nz() == null) {
            return;
        }
        kq(System.currentTimeMillis(), umlVar, str, "endcard_show", new com.bytedance.sdk.openadsdk.mxq.bob.kq() { // from class: com.bytedance.sdk.openadsdk.fou.bob.25
            @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
            public JSONObject bob() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.putOpt("url", umlVar.nz().bob());
                    jSONObject.putOpt("id", umlVar.nz().kq());
                    jSONObject.putOpt("md5", umlVar.nz().oq());
                    if (umlVar.job() != null) {
                        jSONObject.putOpt("render_type", Integer.valueOf(umlVar.job().fou()));
                    }
                } catch (Exception unused) {
                }
                return jSONObject;
            }
        });
    }

    public static void fou(uml umlVar, String str, final JSONObject jSONObject) {
        kq(System.currentTimeMillis(), umlVar, str, "show_next_ad_hint", new com.bytedance.sdk.openadsdk.mxq.bob.kq() { // from class: com.bytedance.sdk.openadsdk.fou.bob.45
            @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
            public JSONObject kq() {
                return jSONObject;
            }
        });
    }

    public static void kq(uml umlVar, String str, final int i) {
        kq(System.currentTimeMillis(), umlVar, str, "open_url_h5", new com.bytedance.sdk.openadsdk.mxq.bob.kq() { // from class: com.bytedance.sdk.openadsdk.fou.bob.1
            @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
            public JSONObject bob() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.putOpt("render_type", "h5");
                    jSONObject.putOpt("render_type_2", 0);
                    jSONObject.putOpt("preload_status", Integer.valueOf(i));
                } catch (Exception unused) {
                }
                return jSONObject;
            }
        });
    }

    public static void kq(final uml umlVar, String str) {
        kq(System.currentTimeMillis(), umlVar, str, "endcard_load_start", new com.bytedance.sdk.openadsdk.mxq.bob.kq() { // from class: com.bytedance.sdk.openadsdk.fou.bob.12
            @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
            public JSONObject bob() {
                JSONObject jSONObject = new JSONObject();
                try {
                    if (uml.bob(umlVar)) {
                        if (umlVar.nz() != null) {
                            jSONObject.putOpt("url", umlVar.nz().bob());
                            jSONObject.putOpt("id", umlVar.nz().kq());
                            jSONObject.putOpt("md5", umlVar.nz().oq());
                        }
                        if (umlVar.job() != null) {
                            jSONObject.putOpt("render_type", 7);
                        }
                    } else {
                        jSONObject.putOpt("url", umlVar.job().vvw());
                        jSONObject.putOpt("style_id", umlVar.wf());
                        if (umlVar.job() != null) {
                            jSONObject.putOpt("render_type", 0);
                        }
                    }
                } catch (Exception e) {
                    fax.bob(e.getMessage(), new Object[0]);
                }
                return jSONObject;
            }
        });
    }

    public static void bob(uml umlVar, final com.bytedance.sdk.openadsdk.mxq.kq.kq kqVar, final String str) {
        kq(System.currentTimeMillis(), umlVar, str, "web_behavior_stay", new com.bytedance.sdk.openadsdk.mxq.bob.kq() { // from class: com.bytedance.sdk.openadsdk.fou.bob.28
            @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
            public JSONObject bob() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("arbi_current_url", kqVar.bob());
                    jSONObject.put("current_url_index", kqVar.fou());
                    jSONObject.put("arbi_stay_duration", kqVar.suf());
                    jSONObject.put("browsing_percentage", kqVar.nze());
                    jSONObject.put("out_focus_scene", kqVar.mxq());
                } catch (Throwable th) {
                    fax.bob("TTAD.AdEvent", "onWebBehaviorStay", th.getMessage());
                }
                return jSONObject;
            }
        });
    }

    public static void kq(final uml umlVar, String str, final long j) {
        kq(System.currentTimeMillis(), umlVar, str, "endcard_load_finish", new com.bytedance.sdk.openadsdk.mxq.bob.kq() { // from class: com.bytedance.sdk.openadsdk.fou.bob.22
            @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
            public JSONObject bob() {
                JSONObject jSONObject = new JSONObject();
                try {
                    if (uml.bob(umlVar)) {
                        if (umlVar.nz() != null) {
                            jSONObject.putOpt("url", umlVar.nz().bob());
                            jSONObject.putOpt("id", umlVar.nz().kq());
                            jSONObject.putOpt("md5", umlVar.nz().oq());
                        }
                        if (umlVar.job() != null) {
                            jSONObject.putOpt("render_type", 7);
                        }
                    } else {
                        jSONObject.putOpt("url", umlVar.job().vvw());
                        jSONObject.putOpt("style_id", umlVar.wf());
                        if (umlVar.job() != null) {
                            jSONObject.putOpt("render_type", 0);
                        }
                    }
                } catch (Exception e) {
                    fax.bob(e.getMessage(), new Object[0]);
                }
                return jSONObject;
            }

            @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
            public JSONObject oq() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("duration", j);
                } catch (Throwable unused) {
                }
                return jSONObject;
            }
        });
    }

    public static void bob(uml umlVar, String str, String str2, final JSONObject jSONObject) {
        if (umlVar == null || jSONObject == null) {
            return;
        }
        kq(System.currentTimeMillis(), umlVar, str, str2, new com.bytedance.sdk.openadsdk.mxq.bob.kq() { // from class: com.bytedance.sdk.openadsdk.fou.bob.35
            @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
            public JSONObject bob() {
                return jSONObject;
            }
        });
    }

    public static void kq(final uml umlVar, String str, final long j, final int i, final String str2, final String str3) {
        kq(System.currentTimeMillis(), umlVar, str, "endcard_load_fail", new com.bytedance.sdk.openadsdk.mxq.bob.kq() { // from class: com.bytedance.sdk.openadsdk.fou.bob.32
            @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
            public JSONObject bob() {
                JSONObject jSONObject = new JSONObject();
                try {
                    if (uml.bob(umlVar)) {
                        if (umlVar.nz() != null) {
                            jSONObject.putOpt("url", umlVar.nz().bob());
                            jSONObject.putOpt("id", umlVar.nz().kq());
                            jSONObject.putOpt("md5", umlVar.nz().oq());
                        }
                        if (umlVar.job() != null) {
                            jSONObject.putOpt("render_type", 7);
                        }
                    } else {
                        jSONObject.putOpt("url", umlVar.job().vvw());
                        jSONObject.putOpt("style_id", umlVar.wf());
                        if (!TextUtils.isEmpty(str3)) {
                            jSONObject.putOpt("error_url", str3);
                        }
                        if (umlVar.job() != null) {
                            jSONObject.putOpt("render_type", 0);
                        }
                    }
                    jSONObject.put("error_code", i);
                    jSONObject.put("error_msg", str2);
                } catch (Exception e) {
                    fax.bob(e.getMessage(), new Object[0]);
                }
                return jSONObject;
            }

            @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
            public JSONObject oq() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("duration", j);
                } catch (Throwable unused) {
                }
                return jSONObject;
            }
        });
    }

    public static void oq(uml umlVar, String str, final long j) {
        if (umlVar != null && j > 0 && j < 200000) {
            kq(System.currentTimeMillis(), umlVar, str, "video_click_duration", new com.bytedance.sdk.openadsdk.mxq.bob.kq() { // from class: com.bytedance.sdk.openadsdk.fou.bob.3
                @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
                public JSONObject bob() {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("video_click_duration_time", j);
                    } catch (Throwable unused) {
                    }
                    return jSONObject;
                }
            });
        }
    }

    public static void bob(uml umlVar, String str, JSONObject jSONObject) {
        if (umlVar == null) {
            return;
        }
        kq(umlVar, str, -1L, jSONObject, (JSONObject) null);
    }

    public static void kq(final uml umlVar, String str, final long j, final int i, final int i2) {
        kq(System.currentTimeMillis(), umlVar, str, "load", new com.bytedance.sdk.openadsdk.mxq.bob.kq() { // from class: com.bytedance.sdk.openadsdk.fou.bob.43
            @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
            public JSONObject bob() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.putOpt("render_type", "h5");
                    jSONObject.putOpt("render_type_2", 0);
                    jSONObject.putOpt("interaction_method", Integer.valueOf(umlVar.uaj()));
                    jSONObject.put("first_page", i2);
                    jSONObject.put("preload_h5_type", umlVar.wol());
                    int i3 = i;
                    if (i3 >= 0) {
                        jSONObject.putOpt("preload_status", Integer.valueOf(i3));
                    }
                } catch (Exception unused) {
                }
                return jSONObject;
            }

            @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
            public JSONObject oq() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("duration", Math.min(j, 600000L));
                } catch (Throwable unused) {
                }
                return jSONObject;
            }
        });
    }

    public static void oq(uml umlVar, String str, final int i) {
        kq(System.currentTimeMillis(), umlVar, str, "check_meta", new com.bytedance.sdk.openadsdk.mxq.bob.kq() { // from class: com.bytedance.sdk.openadsdk.fou.bob.7
            @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
            public JSONObject bob() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("error_code", i);
                    jSONObject.put("check_url", com.bytedance.sdk.openadsdk.core.settings.ubx.bob().nb());
                } catch (Throwable th) {
                    fax.bob(th.toString(), new Object[0]);
                }
                return jSONObject;
            }
        });
    }

    public static void kq(String str, uml umlVar, String str2, final Map<String, Object> map) {
        kq(System.currentTimeMillis(), umlVar, str2, str, new com.bytedance.sdk.openadsdk.mxq.bob.kq() { // from class: com.bytedance.sdk.openadsdk.fou.bob.48
            @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
            public JSONObject bob() {
                try {
                    if (map == null) {
                        return null;
                    }
                    JSONObject jSONObject = new JSONObject();
                    for (Map.Entry entry : map.entrySet()) {
                        jSONObject.put((String) entry.getKey(), entry.getValue());
                    }
                    return jSONObject;
                } catch (Exception unused) {
                    return null;
                }
            }
        });
    }

    public static void oq(final uml umlVar, String str) {
        kq(System.currentTimeMillis(), umlVar, str, "picture_click", new com.bytedance.sdk.openadsdk.mxq.bob.kq() { // from class: com.bytedance.sdk.openadsdk.fou.bob.14
            @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
            public JSONObject bob() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("ad_slot_type", umlVar.ain());
                    jSONObject.put("interaction_method", umlVar.uaj());
                } catch (Throwable th) {
                    fax.bob(th.toString(), new Object[0]);
                }
                return jSONObject;
            }
        });
    }

    @DungeonFlag
    public static void kq(uml umlVar, String str, JSONObject jSONObject, JSONObject jSONObject2) {
        kq(umlVar, "show", str, jSONObject, jSONObject2);
    }

    public static void oq(uml umlVar, String str, String str2, final JSONObject jSONObject) {
        kq(System.currentTimeMillis(), umlVar, str, str2, new com.bytedance.sdk.openadsdk.mxq.bob.kq() { // from class: com.bytedance.sdk.openadsdk.fou.bob.18
            @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
            public JSONObject bob() {
                return jSONObject;
            }
        });
    }

    @DungeonFlag
    private static void kq(final uml umlVar, final String str, final String str2, final JSONObject jSONObject, final JSONObject jSONObject2) {
        if (umlVar == null || TextUtils.isEmpty(str)) {
            return;
        }
        if (umlVar.syw() && "show".equals(str)) {
            return;
        }
        if ("show".equals(str)) {
            umlVar.syt(true);
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        kq(new com.bytedance.sdk.component.syt.syt("onShow") { // from class: com.bytedance.sdk.openadsdk.fou.bob.49
            @Override // java.lang.Runnable
            public void run() {
                final String strKq;
                if (com.bytedance.sdk.openadsdk.core.sns.fou().fax()) {
                    strKq = com.bytedance.sdk.openadsdk.core.nn.kq.kq.kq((Application) com.bytedance.sdk.openadsdk.core.sns.kq()).kq(str2, DeviceUtils.kq(), umlVar.tt());
                } else {
                    strKq = IntegrityManager.INTEGRITY_TYPE_NONE;
                }
                bob.kq(jCurrentTimeMillis, umlVar, str2, str, new com.bytedance.sdk.openadsdk.mxq.bob.kq() { // from class: com.bytedance.sdk.openadsdk.fou.bob.49.1
                    @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
                    public JSONObject bob() {
                        try {
                            AnonymousClass49 anonymousClass49 = AnonymousClass49.this;
                            JSONObject jSONObject3 = jSONObject;
                            if (jSONObject3 != null) {
                                jSONObject3.put("interaction_method", umlVar.uaj());
                                AnonymousClass49 anonymousClass410 = AnonymousClass49.this;
                                jSONObject.put("real_interaction_method", umlVar.ui());
                                jSONObject.put("video_skip_result", com.bytedance.sdk.openadsdk.core.sns.fou().wki(String.valueOf(umlVar.tt())));
                                jSONObject.put("au_show", strKq);
                                return jSONObject;
                            }
                            JSONObject jSONObject4 = new JSONObject();
                            jSONObject4.put("interaction_method", umlVar.uaj());
                            jSONObject4.put("real_interaction_method", umlVar.ui());
                            jSONObject4.put("video_skip_result", com.bytedance.sdk.openadsdk.core.sns.fou().wki(String.valueOf(umlVar.tt())));
                            jSONObject4.put("au_show", strKq);
                            return jSONObject4;
                        } catch (Throwable unused) {
                            return null;
                        }
                    }

                    @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
                    public JSONObject kq() {
                        AnonymousClass49 anonymousClass49 = AnonymousClass49.this;
                        JSONObject jSONObject3 = jSONObject2;
                        return jSONObject3 == null ? bob.oq(umlVar, new JSONObject()) : bob.oq(umlVar, jSONObject3);
                    }

                    @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
                    public JSONObject oq() {
                        Object obj;
                        try {
                            ibd.oq(umlVar);
                            JSONObject jSONObject3 = new JSONObject();
                            try {
                                jSONObject3.putOpt("log_extra", umlVar.jnr());
                                float fFloatValue = Double.valueOf((System.currentTimeMillis() / 1000) - umlVar.lku()).floatValue();
                                if (fFloatValue <= 0.0f) {
                                    fFloatValue = 0.0f;
                                }
                                jSONObject3.putOpt("show_time", Float.valueOf(fFloatValue));
                                long jElapsedRealtime = SystemClock.elapsedRealtime() - umlVar.dgq();
                                if (jElapsedRealtime > 0) {
                                    jSONObject3.put("duration", jElapsedRealtime);
                                }
                                jSONObject3.putOpt("ua_policy", Integer.valueOf(umlVar.oz()));
                                String strRul = umlVar.rul();
                                if (!TextUtils.isEmpty(strRul) && !TextUtils.isEmpty(strRul)) {
                                    try {
                                        jSONObject3.put("ttdsp_price", Math.round(Float.parseFloat(strRul) * 100000.0f));
                                    } catch (Throwable th) {
                                        jSONObject3.put("ttdsp_price", 0);
                                        fax.bob("TTAD.AdEvent", th.getMessage());
                                    }
                                }
                                if (umlVar.ll() == null) {
                                    return jSONObject3;
                                }
                                try {
                                    Object obj2 = umlVar.ll().get(TTAdConstant.SDK_BIDDING_TYPE);
                                    if (obj2 == null || Integer.parseInt(obj2.toString()) != 2 || (obj = umlVar.ll().get("price")) == null) {
                                        return jSONObject3;
                                    }
                                    jSONObject3.put("ttdsp_price", Math.round(Double.parseDouble(obj.toString()) * 100000.0d));
                                    return jSONObject3;
                                } catch (Throwable th2) {
                                    fax.kq("TTAD.AdEvent", "client bidding price error: ", th2);
                                    return jSONObject3;
                                }
                                return jSONObject3;
                            } catch (Exception unused) {
                                return jSONObject3;
                            }
                        } catch (Exception unused2) {
                            return null;
                        }
                    }
                });
                if ("show".equals(str)) {
                    if (!umlVar.gec()) {
                        if (umlVar.wk()) {
                            com.bytedance.sdk.openadsdk.core.vvw.oq.bob.kq(umlVar.jvy(), new com.bytedance.sdk.openadsdk.core.vvw.oq.bob.oq("show_urls", umlVar));
                        } else {
                            bob.kq(umlVar);
                        }
                    }
                    JSONObject jSONObject3 = jSONObject;
                    if (jSONObject3 != null) {
                        int iOptInt = jSONObject3.optInt("dynamic_show_type");
                        if (umlVar.wbn() == 1 && (iOptInt == 7 || iOptInt == 10)) {
                            com.bytedance.sdk.component.utils.dgq.kq().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.fou.bob.49.2
                                @Override // java.lang.Runnable
                                public void run() {
                                    JSONObject jSONObject4 = new JSONObject();
                                    try {
                                        jSONObject4.put("auto_click", true);
                                        AnonymousClass49 anonymousClass49 = AnonymousClass49.this;
                                        bob.oq(umlVar, str2, "click", jSONObject4);
                                    } catch (Exception unused) {
                                        fax.bob("TTAD.AdEvent", "ugen click exception");
                                    }
                                }
                            }, com.bytedance.sdk.openadsdk.core.settings.ubx.bob().evn());
                        }
                    }
                    com.bytedance.sdk.openadsdk.core.nn.bob.kq(umlVar, strKq);
                }
            }
        });
    }

    public static void oq(final long j, final uml umlVar, String str, final String str2) {
        kq(System.currentTimeMillis(), umlVar, str, "endcard_feeling_duraion", new com.bytedance.sdk.openadsdk.mxq.bob.kq() { // from class: com.bytedance.sdk.openadsdk.fou.bob.24
            @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
            public JSONObject bob() {
                JSONObject jSONObject = new JSONObject();
                try {
                    if (uml.bob(umlVar)) {
                        if (umlVar.nz() != null) {
                            jSONObject.putOpt("url", umlVar.nz().bob());
                            jSONObject.putOpt("id", umlVar.nz().kq());
                            jSONObject.putOpt("md5", umlVar.nz().oq());
                        }
                        jSONObject.putOpt("from", str2);
                        if (umlVar.job() != null) {
                            jSONObject.putOpt("render_type", 7);
                        }
                    } else {
                        jSONObject.put("url", umlVar.job().vvw());
                        jSONObject.put("style_id", umlVar.wf());
                        if (umlVar.job() != null) {
                            jSONObject.putOpt("render_type", 0);
                        }
                    }
                } catch (Exception e) {
                    fax.bob(e.getMessage(), new Object[0]);
                }
                return jSONObject;
            }

            @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
            public JSONObject oq() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("duration", j);
                } catch (Exception e) {
                    fax.bob(e.getMessage(), new Object[0]);
                }
                return jSONObject;
            }
        });
    }

    public static void oq(uml umlVar, final com.bytedance.sdk.openadsdk.mxq.kq.kq kqVar, final String str) {
        kq(System.currentTimeMillis(), umlVar, str, "web_behavior_load", new com.bytedance.sdk.openadsdk.mxq.bob.kq() { // from class: com.bytedance.sdk.openadsdk.fou.bob.27
            @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
            public JSONObject bob() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("arbi_current_url", kqVar.bob());
                    jSONObject.put("current_url_index", kqVar.fou());
                    jSONObject.put("arbi_load_duration", kqVar.wcx());
                } catch (Throwable th) {
                    fax.bob("TTAD.AdEvent", "onWebBehaviorLoad", th.getMessage());
                }
                return jSONObject;
            }
        });
    }

    public static void oq(uml umlVar, String str, String str2, final JSONObject jSONObject, final long j) {
        if (umlVar == null || jSONObject == null) {
            return;
        }
        kq(System.currentTimeMillis(), umlVar, str, str2, new com.bytedance.sdk.openadsdk.mxq.bob.kq() { // from class: com.bytedance.sdk.openadsdk.fou.bob.34
            @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
            public JSONObject bob() {
                return jSONObject;
            }

            @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
            public JSONObject oq() {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("duration", j);
                } catch (Throwable unused) {
                }
                return jSONObject2;
            }
        });
    }

    public static void oq(uml umlVar, String str, final JSONObject jSONObject) {
        kq(System.currentTimeMillis(), umlVar, str, oq.rhi, new com.bytedance.sdk.openadsdk.mxq.bob.kq() { // from class: com.bytedance.sdk.openadsdk.fou.bob.37
            @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
            public JSONObject kq() {
                return jSONObject;
            }
        });
    }

    public static void oq(uml umlVar, String str, JSONObject jSONObject, JSONObject jSONObject2) {
        kq(umlVar, "activity_recreate", str, jSONObject, jSONObject2);
    }

    private static void kq(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            JSONObject jSONObjectKq = syt.kq();
            if (jSONObjectKq != null) {
                Iterator<String> itKeys = jSONObjectKq.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObject.put(next, jSONObjectKq.get(next));
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static void oq(uml umlVar, String str, int i, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            jSONObject.put("type", i);
        } catch (JSONException unused) {
        }
        oq(umlVar, str, "download_app_ad_track", jSONObject);
    }

    public static void kq(uml umlVar) {
        if (TextUtils.isEmpty(com.bytedance.sdk.openadsdk.core.vvw.kq(com.bytedance.sdk.openadsdk.core.sns.kq()))) {
            return;
        }
        com.bytedance.sdk.openadsdk.fou.kq.oq.kq(com.bytedance.sdk.openadsdk.ou.kq.kq(umlVar.jvy(), true), 1, umlVar.dra());
    }

    @DungeonFlag
    public static void kq(final String str, final uml umlVar, final String str2, final rjo rjoVar) {
        if (umlVar == null || rjoVar == null || !rjoVar.kq()) {
            return;
        }
        kq(System.currentTimeMillis(), umlVar, str2, "ad_show_time", new com.bytedance.sdk.openadsdk.mxq.bob.kq() { // from class: com.bytedance.sdk.openadsdk.fou.bob.50
            @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
            public JSONObject bob() {
                try {
                    rjo rjoVar2 = rjoVar;
                    if (rjoVar2 == null || rjoVar2.oq() == null) {
                        return null;
                    }
                    JSONObject jSONObjectOq = rjoVar.oq();
                    if (str2.equals("open_ad")) {
                        jSONObjectOq.put("is_icon_only", umlVar.fgm() ? 1 : 0);
                    }
                    return jSONObjectOq;
                } catch (Throwable unused) {
                    return null;
                }
            }

            @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
            public JSONObject oq() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("duration", str);
                } catch (Throwable unused) {
                }
                return jSONObject;
            }
        });
    }

    public static void kq(final uml umlVar, final String str, final yyl yylVar) {
        if (umlVar == null) {
            return;
        }
        final long jFou = yylVar.fou();
        kq(System.currentTimeMillis(), umlVar, str, "stay_duration", new com.bytedance.sdk.openadsdk.mxq.bob.kq() { // from class: com.bytedance.sdk.openadsdk.fou.bob.2
            @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
            public JSONObject bob() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("click_stay_time", jFou);
                    jSONObject.put("click_time", yylVar.kq);
                    if (str.equals("open_ad")) {
                        jSONObject.put("is_icon_only", umlVar.fgm() ? 1 : 0);
                    }
                } catch (Throwable unused) {
                }
                return jSONObject;
            }
        });
    }

    public static void kq(uml umlVar, final String str, final int i, final String str2, final long j, final boolean z2, final int i2, final long j2) {
        kq(System.currentTimeMillis(), umlVar, str, oq.fou, new com.bytedance.sdk.openadsdk.mxq.bob.kq() { // from class: com.bytedance.sdk.openadsdk.fou.bob.4
            @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
            public JSONObject bob() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("invisible_scene", i);
                    jSONObject.put("arbi_current_url", str2);
                    jSONObject.put("loading_visible_time", j);
                    jSONObject.put("arbi_trigger_start", z2);
                    jSONObject.put("arbi_convert_count", i2);
                    jSONObject.put("loading_start_timestamp", j2);
                } catch (Throwable th) {
                    fax.bob(th.toString(), new Object[0]);
                }
                return jSONObject;
            }
        });
    }

    public static void kq(uml umlVar, String str, final long j, final boolean z2) {
        kq(System.currentTimeMillis(), umlVar, str, "lp_loading", new com.bytedance.sdk.openadsdk.mxq.bob.kq() { // from class: com.bytedance.sdk.openadsdk.fou.bob.5
            @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
            public JSONObject bob() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("if_lp_loading_success", z2 ? 1 : 2);
                } catch (Throwable th) {
                    fax.bob(th.toString(), new Object[0]);
                }
                return jSONObject;
            }

            @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
            public JSONObject oq() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("duration", j);
                } catch (Throwable th) {
                    fax.bob(th.toString(), new Object[0]);
                }
                return jSONObject;
            }
        });
    }

    public static void kq(uml umlVar, String str, final int i, final String str2, final int i2) {
        kq(System.currentTimeMillis(), umlVar, str, oq.kq, new com.bytedance.sdk.openadsdk.mxq.bob.kq() { // from class: com.bytedance.sdk.openadsdk.fou.bob.9
            @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
            public JSONObject bob() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("index", i);
                    jSONObject.put("arbi_current_url", str2);
                } catch (Throwable unused) {
                }
                return jSONObject;
            }

            @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
            public JSONObject kq() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("new_index", i2);
                } catch (Throwable unused) {
                }
                return jSONObject;
            }
        });
    }

    public static void kq(uml umlVar, final String str, final int i, final String str2, final float f) {
        kq(System.currentTimeMillis(), umlVar, str, oq.oq, new com.bytedance.sdk.openadsdk.mxq.bob.kq() { // from class: com.bytedance.sdk.openadsdk.fou.bob.10
            @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
            public JSONObject bob() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("index", i);
                    jSONObject.put("arbi_current_url", str2);
                    jSONObject.put("arbi_load_duration", f);
                } catch (Throwable th) {
                    fax.bob(th.toString(), new Object[0]);
                }
                return jSONObject;
            }
        });
    }

    public static void kq(uml umlVar, final String str, final int i, final String str2, final String str3, final int i2) {
        kq(System.currentTimeMillis(), umlVar, str, oq.bob, new com.bytedance.sdk.openadsdk.mxq.bob.kq() { // from class: com.bytedance.sdk.openadsdk.fou.bob.11
            @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
            public JSONObject bob() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("index", i);
                    jSONObject.put("arbi_current_url", str2);
                    jSONObject.put("load_url", str3);
                    jSONObject.put("url_flag", i2);
                } catch (Throwable th) {
                    fax.bob(th.toString(), new Object[0]);
                }
                return jSONObject;
            }
        });
    }

    @DungeonFlag
    public static void kq(final String str, final uml umlVar, final com.bytedance.sdk.openadsdk.core.model.vvw vvwVar, final String str2, final boolean z2, final Map<String, Object> map, final int i) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        kq(new com.bytedance.sdk.component.syt.syt("onClick") { // from class: com.bytedance.sdk.openadsdk.fou.bob.15
            @Override // java.lang.Runnable
            public void run() {
                uml umlVar2 = umlVar;
                if (umlVar2 == null) {
                    return;
                }
                bob.kq(jCurrentTimeMillis, umlVar2, str2, str, new com.bytedance.sdk.openadsdk.mxq.bob.kq() { // from class: com.bytedance.sdk.openadsdk.fou.bob.15.1
                    @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
                    public JSONObject oq() {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            com.bytedance.sdk.openadsdk.core.model.vvw vvwVar2 = vvwVar;
                            if (vvwVar2 != null) {
                                JSONObject jSONObjectKq = vvwVar2.kq();
                                jSONObjectKq.put("is_valid", z2);
                                int i2 = i;
                                if (i2 > 0 && i2 <= 2) {
                                    jSONObjectKq.put("user_behavior_type", i2);
                                }
                                Map map2 = map;
                                if (map2 != null) {
                                    if (map2.containsKey("duration")) {
                                        jSONObject.put("duration", map.get("duration"));
                                    }
                                    for (Map.Entry entry : map.entrySet()) {
                                        if (!"duration".equals(entry.getKey())) {
                                            jSONObjectKq.put((String) entry.getKey(), entry.getValue());
                                        }
                                    }
                                }
                                jSONObjectKq.put("interaction_method", umlVar.uaj());
                                if (str2.equals("open_ad")) {
                                    jSONObjectKq.put("is_icon_only", umlVar.fgm() ? 1 : 0);
                                }
                                jSONObject.put("ad_extra_data", jSONObjectKq.toString());
                            }
                            jSONObject.putOpt("log_extra", umlVar.jnr());
                            float fFloatValue = Double.valueOf((System.currentTimeMillis() / 1000) - umlVar.lku()).floatValue();
                            if (fFloatValue <= 0.0f) {
                                fFloatValue = 0.0f;
                            }
                            jSONObject.putOpt("show_time", Float.valueOf(fFloatValue));
                            jSONObject.putOpt("ua_policy", Integer.valueOf(umlVar.oz()));
                        } catch (Exception unused) {
                        }
                        return jSONObject;
                    }
                });
                if (!TextUtils.isEmpty(com.bytedance.sdk.openadsdk.core.vvw.kq(com.bytedance.sdk.openadsdk.core.sns.kq())) && "click".equals(str)) {
                    com.bytedance.sdk.openadsdk.fou.kq.oq.kq(com.bytedance.sdk.openadsdk.ou.kq.kq(umlVar.lqo(), true), 2, umlVar.dra());
                }
                if ("click".equals(str)) {
                    ibd.bob(umlVar);
                }
            }
        });
    }

    public static void kq(uml umlVar, String str, String str2, final JSONObject jSONObject) {
        kq(System.currentTimeMillis(), umlVar, str, str2, new com.bytedance.sdk.openadsdk.mxq.bob.kq() { // from class: com.bytedance.sdk.openadsdk.fou.bob.16
            @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
            public JSONObject bob() {
                return jSONObject;
            }

            @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
            public JSONObject oq() {
                if (jSONObject == null) {
                    return null;
                }
                JSONObject jSONObject2 = new JSONObject();
                try {
                    if (jSONObject.has("duration")) {
                        jSONObject2.put("duration", jSONObject.get("duration"));
                    }
                } catch (Exception e) {
                    fax.bob("TTAD.AdEvent", e.getMessage());
                }
                return jSONObject2;
            }
        });
        if ("click".equals(str2)) {
            ibd.bob(umlVar);
        }
    }

    public static void kq(uml umlVar, String str, final String str2, final long j, final int i, JSONObject jSONObject, final rjo rjoVar) {
        final JSONObject jSONObject2 = jSONObject == null ? new JSONObject() : jSONObject;
        kq(System.currentTimeMillis(), umlVar, str, str2, new com.bytedance.sdk.openadsdk.mxq.bob.kq() { // from class: com.bytedance.sdk.openadsdk.fou.bob.17
            @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
            public JSONObject bob() {
                rjo rjoVar2;
                try {
                    if (("feed_break".equals(str2) || "feed_over".equals(str2)) && (rjoVar2 = rjoVar) != null) {
                        rjoVar2.kq(jSONObject2);
                    }
                    return jSONObject2;
                } catch (Throwable unused) {
                    return null;
                }
            }

            @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
            public JSONObject oq() {
                JSONObject jSONObject3 = new JSONObject();
                try {
                    jSONObject3.put("duration", j);
                    jSONObject3.put("percent", i);
                } catch (Throwable unused) {
                }
                return jSONObject3;
            }
        });
    }

    public static void kq(uml umlVar, String str, String str2, final JSONObject jSONObject, final long j) {
        kq(System.currentTimeMillis(), umlVar, str, str2, new com.bytedance.sdk.openadsdk.mxq.bob.kq() { // from class: com.bytedance.sdk.openadsdk.fou.bob.19
            @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
            public JSONObject bob() {
                return jSONObject;
            }

            @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
            public JSONObject oq() {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("duration", j);
                } catch (Exception unused) {
                }
                return jSONObject2;
            }
        });
    }

    public static void kq(final uml umlVar, String str, String str2, final Map<String, Object> map) {
        kq(System.currentTimeMillis(), umlVar, str, str2, new com.bytedance.sdk.openadsdk.mxq.bob.kq() { // from class: com.bytedance.sdk.openadsdk.fou.bob.20
            @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
            public JSONObject bob() {
                JSONObject jSONObject = new JSONObject();
                try {
                    Map map2 = map;
                    if (map2 != null) {
                        for (Map.Entry entry : map2.entrySet()) {
                            jSONObject.put((String) entry.getKey(), entry.getValue());
                        }
                    }
                    jSONObject.put("dp_creative_type", umlVar.ty());
                } catch (Exception unused) {
                }
                return jSONObject;
            }

            @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
            public JSONObject oq() {
                JSONObject jSONObject = new JSONObject();
                try {
                    Map map2 = map;
                    if (map2 != null) {
                        Object obj = map2.get("duration");
                        if (obj instanceof Long) {
                            jSONObject.put("duration", obj);
                        }
                    }
                } catch (Exception unused) {
                }
                return jSONObject;
            }
        });
    }

    @DungeonFlag
    public static void kq(long j, uml umlVar, String str, String str2) {
        kq(j, umlVar, str, str2, (com.bytedance.sdk.openadsdk.mxq.bob.oq) null);
    }

    @DungeonFlag
    public static void kq(final long j, final uml umlVar, final String str, final String str2, final com.bytedance.sdk.openadsdk.mxq.bob.oq oqVar) {
        if (umlVar == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || kq(umlVar.ye(), str2)) {
            return;
        }
        kq(new com.bytedance.sdk.component.syt.syt(str2) { // from class: com.bytedance.sdk.openadsdk.fou.bob.21
            @Override // java.lang.Runnable
            public void run() {
                JSONObject jSONObject;
                try {
                    com.bytedance.sdk.openadsdk.mxq.bob.oq oqVar2 = oqVar;
                    if (oqVar2 != null) {
                        jSONObject = oqVar2.oq();
                        if (jSONObject == null) {
                            try {
                                jSONObject = new JSONObject();
                            } catch (Exception unused) {
                            }
                        }
                    } else {
                        jSONObject = new JSONObject();
                    }
                    com.bytedance.sdk.openadsdk.mxq.bob.oq oqVar3 = oqVar;
                    if (oqVar3 != null) {
                        JSONObject jSONObjectKq = oqVar3.kq();
                        JSONObject jSONObjectBob = oqVar.bob();
                        if (jSONObjectKq != null) {
                            if (jSONObjectBob == null) {
                                jSONObjectBob = new JSONObject();
                            }
                            jSONObjectBob.put("pag_json_data", jSONObjectKq.toString());
                            jSONObject.put("ad_extra_data", jSONObjectBob.toString());
                        } else if (jSONObjectBob != null) {
                            jSONObject.put("ad_extra_data", jSONObjectBob.toString());
                        }
                    }
                    jSONObject.putOpt("log_extra", umlVar.jnr());
                    jSONObject.putOpt("ua_policy", Integer.valueOf(umlVar.oz()));
                } catch (Exception unused2) {
                    jSONObject = null;
                }
                new com.bytedance.sdk.openadsdk.fou.kq.C0090kq(j, umlVar).oq(str).bob(str2).csi(umlVar.dra()).syt(umlVar.pfu()).kq(umlVar.ma()).kq(jSONObject).rjo(umlVar.jp()).kq((com.bytedance.sdk.openadsdk.fou.oq.kq) null);
            }
        });
    }

    public static void kq(uml umlVar, String str, final String str2, final int i) {
        kq(System.currentTimeMillis(), umlVar, str, "playable_track", new com.bytedance.sdk.openadsdk.mxq.bob.kq() { // from class: com.bytedance.sdk.openadsdk.fou.bob.23
            @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
            public JSONObject bob() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("playable_event", str2);
                } catch (Exception unused) {
                }
                return jSONObject;
            }

            @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
            public JSONObject kq() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("is_new_playable", 1);
                    jSONObject.put("is_pre_render", i);
                } catch (Exception unused) {
                }
                return jSONObject;
            }
        });
    }

    public static void kq(uml umlVar, final com.bytedance.sdk.openadsdk.mxq.kq.kq kqVar, final String str) {
        kq(System.currentTimeMillis(), umlVar, str, "web_behavior_keyword", new com.bytedance.sdk.openadsdk.mxq.bob.kq() { // from class: com.bytedance.sdk.openadsdk.fou.bob.26
            @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
            public JSONObject bob() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("arbi_current_url", kqVar.bob());
                    jSONObject.put("keyword", kqVar.sns());
                } catch (Throwable th) {
                    fax.bob("TTAD.AdEvent", "onWebBehaviorKeyword", th.getMessage());
                }
                return jSONObject;
            }
        });
    }

    public static void kq(final long j, final uml umlVar, String str) {
        if (umlVar == null || !uml.bob(umlVar) || umlVar.nz() == null) {
            return;
        }
        kq(System.currentTimeMillis(), umlVar, str, "endcard_close", new com.bytedance.sdk.openadsdk.mxq.bob.kq() { // from class: com.bytedance.sdk.openadsdk.fou.bob.31
            @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
            public JSONObject bob() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.putOpt("url", umlVar.nz().bob());
                    jSONObject.putOpt("id", umlVar.nz().kq());
                    jSONObject.putOpt("md5", umlVar.nz().oq());
                    if (umlVar.job() != null) {
                        jSONObject.putOpt("render_type", Integer.valueOf(umlVar.job().fou()));
                    }
                } catch (Exception e) {
                    fax.bob(e.getMessage(), new Object[0]);
                }
                return jSONObject;
            }

            @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
            public JSONObject oq() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("duration", j);
                } catch (Exception e) {
                    fax.bob(e.getMessage(), new Object[0]);
                }
                return jSONObject;
            }
        });
    }

    public static void kq(uml umlVar, String str, String str2, final long j, final JSONObject jSONObject) {
        if (umlVar == null || jSONObject == null) {
            return;
        }
        kq(System.currentTimeMillis(), umlVar, str, str2, new com.bytedance.sdk.openadsdk.mxq.bob.kq() { // from class: com.bytedance.sdk.openadsdk.fou.bob.33
            @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
            public JSONObject bob() {
                return jSONObject;
            }

            @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
            public JSONObject oq() {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("duration", j);
                } catch (Exception e) {
                    fax.bob("TTAD.AdEvent", e.getMessage());
                }
                return jSONObject2;
            }
        });
    }

    public static void kq(uml umlVar, String str, final JSONObject jSONObject) {
        kq(System.currentTimeMillis(), umlVar, str, oq.csi, new com.bytedance.sdk.openadsdk.mxq.bob.kq() { // from class: com.bytedance.sdk.openadsdk.fou.bob.36
            @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
            public JSONObject kq() {
                return jSONObject;
            }
        });
    }

    public static void kq(String str, long j) {
        com.bytedance.sdk.openadsdk.core.syt.bob.kq(str, j);
    }

    @DungeonFlag
    public static void kq(final uml umlVar, final String str, final String str2, final String str3, final long j, final long j2, final JSONObject jSONObject, final boolean z2) {
        if (umlVar == null || kq(umlVar.ye(), str3)) {
            return;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        kq(new com.bytedance.sdk.component.syt.syt("sendJsAdEvent") { // from class: com.bytedance.sdk.openadsdk.fou.bob.38
            @Override // java.lang.Runnable
            public void run() {
                JSONArray jSONArrayOptJSONArray;
                String strMa = umlVar.ma();
                if (jSONObject != null) {
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        String strOptString = jSONObject.optString("ad_extra_data");
                        if (!TextUtils.isEmpty(strOptString)) {
                            jSONObject2 = new JSONObject(strOptString);
                        }
                        if (!"click".equals(str3)) {
                            jSONObject2.put(DeviceRequestsHelper.DEVICE_INFO_DEVICE, DeviceUtils.rjo(com.bytedance.sdk.openadsdk.core.sns.kq()).toString());
                        }
                        if ("click".equals(str3)) {
                            if (z2) {
                                jSONObject2.put("click_scence", 1);
                            } else if (ha.oq(umlVar)) {
                                jSONObject2.put("click_scence", 3);
                            }
                        }
                        if (umlVar.bpo()) {
                            try {
                                JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("pag_json_data");
                                if (jSONObjectOptJSONObject == null) {
                                    jSONObjectOptJSONObject = new JSONObject();
                                }
                                jSONObjectOptJSONObject.put("is_new_playable", 1);
                                if (umlVar.tq()) {
                                    jSONObjectOptJSONObject.put("is_pre_render", 1);
                                }
                                jSONObject2.put("pag_json_data", jSONObjectOptJSONObject.toString());
                            } catch (Throwable unused) {
                            }
                        }
                        int i = 0;
                        if (com.bytedance.sdk.openadsdk.suf.kq.bob(umlVar)) {
                            JSONObject jSONObjectOptJSONObject2 = jSONObject2.optJSONObject("pag_json_data");
                            if (jSONObjectOptJSONObject2 == null) {
                                jSONObjectOptJSONObject2 = new JSONObject();
                            }
                            jSONObjectOptJSONObject2.put("is_lp_pre_render", umlVar.vsm() ? 1 : 0);
                            jSONObject2.put("pag_json_data", jSONObjectOptJSONObject2.toString());
                        }
                        jSONObject.put("ad_extra_data", jSONObject2.toString());
                        jSONObject.put("tag", str2);
                        int iOptInt = jSONObject2.optInt("agg_request_type", -1);
                        if (z2 && iOptInt == 2) {
                            strMa = jSONObject2.optString("app_log_url");
                        }
                        if ("click".equals(str3)) {
                            ibd.bob(umlVar);
                            float fFloatValue = Double.valueOf((System.currentTimeMillis() / 1000) - uml.oq(jSONObject.optString("log_extra"))).floatValue();
                            JSONObject jSONObject3 = jSONObject;
                            if (fFloatValue <= 0.0f) {
                                fFloatValue = 0.0f;
                            }
                            jSONObject3.putOpt("show_time", Float.valueOf(fFloatValue));
                            if (!TextUtils.isEmpty(com.bytedance.sdk.openadsdk.core.vvw.kq(com.bytedance.sdk.openadsdk.core.sns.kq()))) {
                                if (z2 && iOptInt == 2) {
                                    JSONArray jSONArrayOptJSONArray2 = jSONObject2.optJSONArray("click_tracking_url");
                                    if (jSONArrayOptJSONArray2 != null) {
                                        ArrayList arrayList = new ArrayList();
                                        while (i < jSONArrayOptJSONArray2.length()) {
                                            arrayList.add(jSONArrayOptJSONArray2.optString(i));
                                            i++;
                                        }
                                        com.bytedance.sdk.openadsdk.fou.kq.oq.kq(com.bytedance.sdk.openadsdk.ou.kq.kq(arrayList, true), 2, String.valueOf(j));
                                    }
                                } else {
                                    uml umlVar2 = umlVar;
                                    if (umlVar2 != null) {
                                        com.bytedance.sdk.openadsdk.fou.kq.oq.kq(com.bytedance.sdk.openadsdk.ou.kq.kq(umlVar2.lqo(), true), 2, umlVar.dra());
                                    }
                                }
                            }
                        } else if ("show".equals(str3) && !TextUtils.isEmpty(com.bytedance.sdk.openadsdk.core.vvw.kq(com.bytedance.sdk.openadsdk.core.sns.kq())) && z2 && iOptInt == 2 && (jSONArrayOptJSONArray = jSONObject2.optJSONArray("show_tracking_url")) != null) {
                            ArrayList arrayList2 = new ArrayList();
                            while (i < jSONArrayOptJSONArray.length()) {
                                arrayList2.add(jSONArrayOptJSONArray.optString(i));
                                i++;
                            }
                            com.bytedance.sdk.openadsdk.fou.kq.oq.kq(com.bytedance.sdk.openadsdk.ou.kq.kq(arrayList2, true), 1, String.valueOf(j));
                        }
                    } catch (Exception unused2) {
                    }
                }
                new com.bytedance.sdk.openadsdk.fou.kq.C0090kq(jCurrentTimeMillis, umlVar).fou(str).oq(str2).bob(str3).csi(String.valueOf(j)).rhi(String.valueOf(j2)).kq(strMa).kq(jSONObject).syt(umlVar.pfu()).rjo(umlVar.jp()).kq((com.bytedance.sdk.openadsdk.fou.oq.kq) null);
            }
        });
    }

    public static void kq(final uml umlVar, String str, final long j, final JSONObject jSONObject, final JSONObject jSONObject2) {
        kq(System.currentTimeMillis(), umlVar, "open_ad", str, new com.bytedance.sdk.openadsdk.mxq.bob.kq() { // from class: com.bytedance.sdk.openadsdk.fou.bob.39
            @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
            public JSONObject bob() {
                try {
                    JSONObject jSONObject3 = jSONObject;
                    return jSONObject3 != null ? jSONObject3 : new JSONObject();
                } catch (Exception unused) {
                    return null;
                }
            }

            @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
            public JSONObject kq() {
                JSONObject jSONObject3 = jSONObject2;
                if (jSONObject3 == null) {
                    jSONObject3 = new JSONObject();
                }
                try {
                    uml umlVar2 = umlVar;
                    if (umlVar2 != null) {
                        int iNn = umlVar2.nn();
                        jSONObject3.putOpt("start_type", Integer.valueOf(iNn == 1 ? 1 : 2));
                        jSONObject3.putOpt("load_index", Integer.valueOf(iNn));
                        if (iNn == 1) {
                            jSONObject3.putOpt("init_to_ad_load_time", Long.valueOf(SystemClock.elapsedRealtime() - com.bytedance.sdk.openadsdk.core.suf.fou));
                        }
                    }
                    jSONObject3.putOpt("start_type_backup", Integer.valueOf(com.bytedance.sdk.openadsdk.component.rjo.kq.fou()));
                    jSONObject3.putOpt("app_running_time", Long.valueOf(com.bytedance.sdk.openadsdk.component.rjo.kq.oq()));
                } catch (Exception e) {
                    e.getMessage();
                }
                return jSONObject3;
            }

            @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
            public JSONObject oq() {
                JSONObject jSONObject3 = new JSONObject();
                try {
                    long j2 = j;
                    if (j2 != -1) {
                        jSONObject3.put("duration", j2);
                    }
                } catch (Exception e) {
                    fax.bob("TTAD.AdEvent", e.getMessage());
                }
                return jSONObject3;
            }
        });
    }

    public static void kq(final com.bytedance.sdk.component.syt.syt sytVar) {
        if (sytVar == null) {
            return;
        }
        if (nz.rhi()) {
            com.bytedance.sdk.component.utils.dgq.kq().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.fou.bob.40
                @Override // java.lang.Runnable
                public void run() {
                    nz.oq(sytVar, 10);
                }
            });
        } else if (!nz.rjo()) {
            nz.oq(sytVar, 10);
        } else {
            sytVar.run();
        }
    }

    public static void kq(final com.bytedance.sdk.openadsdk.mxq.kq.oq oqVar) {
        if (oqVar == null || oqVar.oq() == null) {
            return;
        }
        final uml umlVarOq = oqVar.oq();
        final int iWqw = umlVarOq.wqw();
        if (iWqw == 2 || iWqw == 8 || (wol.fou(umlVarOq) && oq.kq.fou.equals(oqVar.kq()))) {
            kq(System.currentTimeMillis(), umlVarOq, oqVar.bob(), "open_browser", new com.bytedance.sdk.openadsdk.mxq.bob.kq() { // from class: com.bytedance.sdk.openadsdk.fou.bob.41
                @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
                public JSONObject bob() {
                    JSONArray jSONArrayOptJSONArray;
                    JSONObject jSONObject = new JSONObject();
                    try {
                        int iFou = oqVar.fou();
                        jSONObject.put("count", wol.nn(com.bytedance.sdk.openadsdk.core.sns.kq()));
                        jSONObject.put("interceptor", iFou);
                        jSONObject.put(GraphResponse.SUCCESS_KEY, oqVar.csi());
                        jSONObject.put("link", oqVar.kq());
                        jSONObject.put("interaction_type", iWqw);
                        jSONObject.put("real_interaction_type", oqVar.rjo());
                        if (oqVar.fou() == 9) {
                            jSONObject.put("is_act_signals_api_available", oqVar.syt());
                            jSONObject.put("is_act_signals_callback", oqVar.dgq());
                        }
                        if (!TextUtils.isEmpty(oqVar.rhi())) {
                            jSONObject.put("exception_msg", oqVar.rhi());
                        }
                        if (iFou == 2 || iFou == 5) {
                            String strSb = umlVarOq.sb();
                            if (!TextUtils.isEmpty(strSb) && (jSONArrayOptJSONArray = new JSONObject(strSb).optJSONArray("creatives")) != null && jSONArrayOptJSONArray.length() > 0) {
                                jSONObject.put("meta", jSONArrayOptJSONArray.optJSONObject(umlVarOq.bob()));
                            }
                        }
                    } catch (Throwable th) {
                        fax.bob("TTAD.AdEvent", th.getMessage());
                    }
                    return jSONObject;
                }
            });
        }
    }

    public static void kq(JSONObject jSONObject, int i, int i2) {
        try {
            jSONObject.put("skip_show_time", i);
            jSONObject.put("skip_time", i2);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("skip_after_time", i2 - (i * 1000));
            jSONObject.put("pag_json_data", jSONObject2.toString());
        } catch (JSONException unused) {
        }
    }

    public static void kq(uml umlVar, String str, int i, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            jSONObject.put("type", i);
        } catch (JSONException unused) {
        }
        oq(umlVar, str, "open_ad_land_page_links", jSONObject);
    }

    public static void kq(uml umlVar, String str, final boolean z2, final boolean z3, final boolean z4, final boolean z5, final int i, final Map<String, Object> map) {
        kq(System.currentTimeMillis(), umlVar, str, "start_show_plb", new com.bytedance.sdk.openadsdk.mxq.bob.kq() { // from class: com.bytedance.sdk.openadsdk.fou.bob.42
            @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
            public JSONObject bob() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("isSkip", z2);
                    jSONObject.put("force", z3);
                    jSONObject.put("isFromLandingPage", z4);
                    jSONObject.put("finishing", z5);
                    jSONObject.put("from", i);
                    Map map2 = map;
                    if (map2 != null) {
                        for (Map.Entry entry : map2.entrySet()) {
                            jSONObject.put((String) entry.getKey(), entry.getValue());
                        }
                    }
                } catch (Throwable unused) {
                }
                return jSONObject;
            }
        });
    }

    public static void kq(final uml umlVar, final boolean z2, String str, final String str2, final long j, final String str3, final String str4, final int i, final String str5) {
        if (TextUtils.isEmpty(str4)) {
            return;
        }
        kq(System.currentTimeMillis(), umlVar, str, "load_ugen_template", new com.bytedance.sdk.openadsdk.mxq.bob.kq() { // from class: com.bytedance.sdk.openadsdk.fou.bob.44
            /* JADX WARN: Code duplicated, block: B:21:0x0041  */
            @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
            public JSONObject bob() {
                byte b;
                ktb ktbVarYo;
                JSONObject jSONObject = new JSONObject();
                try {
                    String str6 = str4;
                    int iHashCode = str6.hashCode();
                    if (iHashCode != -1606803861) {
                        if (iHashCode != 3107) {
                            if (iHashCode == 2989536 && str6.equals("adv3")) {
                                b = 2;
                            } else {
                                b = -1;
                            }
                        } else if (str6.equals("ad")) {
                            b = 1;
                        } else {
                            b = -1;
                        }
                    } else if (str6.equals("endcard")) {
                        b = 0;
                    } else {
                        b = -1;
                    }
                    if (b != 0) {
                        if (b == 1) {
                            uml.kq kqVarZp = umlVar.zp();
                            if (kqVarZp != null) {
                                jSONObject.putOpt("url", kqVarZp.wki());
                                jSONObject.putOpt("id", kqVarZp.fou());
                                jSONObject.putOpt("md5", kqVarZp.suf());
                            }
                        } else if (b == 2 && (ktbVarYo = umlVar.yo()) != null) {
                            jSONObject.putOpt("url", ktbVarYo.bob());
                            jSONObject.putOpt("id", ktbVarYo.kq());
                            jSONObject.putOpt("md5", ktbVarYo.oq());
                        }
                    } else if (z2) {
                        com.bytedance.sdk.openadsdk.core.ubx.syt.kq kqVarYyl = umlVar.yyl();
                        if (kqVarYyl != null) {
                            jSONObject.putOpt("url", kqVarYyl.bob());
                            jSONObject.putOpt("id", kqVarYyl.kq());
                            jSONObject.putOpt("md5", kqVarYyl.oq());
                        }
                    } else {
                        com.bytedance.sdk.openadsdk.core.ubx.syt.kq kqVarNz = umlVar.nz();
                        if (kqVarNz != null) {
                            jSONObject.putOpt("url", kqVarNz.bob());
                            jSONObject.putOpt("id", kqVarNz.kq());
                            jSONObject.putOpt("md5", kqVarNz.oq());
                        }
                    }
                    jSONObject.put("ugen_status", str2);
                    jSONObject.put("from", str3);
                    jSONObject.put("ugen_scene", str4);
                    if ("fail".equals(str2)) {
                        jSONObject.put("error_code", i);
                        jSONObject.put("error_msg", str5);
                    }
                } catch (Throwable th) {
                    try {
                        jSONObject.put("error_code", 133);
                        jSONObject.put("error_msg", "send template error " + th.getMessage());
                    } catch (Throwable unused) {
                    }
                }
                return jSONObject;
            }

            @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
            public JSONObject oq() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("duration", j);
                } catch (Throwable unused) {
                }
                return jSONObject;
            }
        });
    }

    private static boolean kq(int i, String str) {
        int iOq;
        try {
            Set<String> setUl = com.bytedance.sdk.openadsdk.core.settings.ubx.bob().ul();
            if ((i == 1 && setUl != null && setUl.contains(str)) || (iOq = com.bytedance.sdk.openadsdk.core.settings.ubx.bob().oq(str)) == 0) {
                return true;
            }
            return iOq != 100 && ((int) ((Math.random() * 100.0d) + 1.0d)) > iOq;
        } catch (Throwable th) {
            fax.bob("TTAD.AdEvent", th.getMessage());
            return false;
        }
    }

    public static JSONObject kq(int i) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("ad_show_order", i);
            return jSONObject;
        } catch (Throwable unused) {
            return null;
        }
    }
}
